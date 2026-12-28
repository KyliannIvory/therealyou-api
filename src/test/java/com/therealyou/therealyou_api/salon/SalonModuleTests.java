package com.therealyou.therealyou_api.salon;

import com.therealyou.therealyou_api.TestcontainersConfiguration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.*;

@ApplicationModuleTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@Transactional
@Sql("/test-data/salons.sql")
public class SalonModuleTests {

    private static final UUID SALON_ID = UUID.fromString("11111111-1111-4111-8111-111111111111");

    @Autowired
    SalonQueries salonQueries;

    @Autowired
    JdbcTemplate jdbc;

    @Autowired
    MockMvcTester mvc;

    @Test
    void findSalon_returnsSalonWithAddress_whenItExists() {
        Optional<SalonDto> result = salonQueries.findSalon(SALON_ID);

        assertThat(result).isPresent();
        assertThat(result.get().address().municipality()).isEqualTo("Cocody");
    }

    @Test
    void findSalon_returnsEmpty_whenItDoesNotExists() {
        assertThat(salonQueries.findSalon(UUID.randomUUID())).isEmpty();
    }

    @Test
    void findOfferingsBySalonId_returnsOnlyOfferingsOfThatSalon() {
        assertThat(salonQueries.findOfferingsBySalonId(SALON_ID)).hasSize(3);
    }

    @Test
    void database_rejectsOfferingWithZeroDuration() {
        assertThatThrownBy(() -> jdbc.update("""
                INSERT INTO offering (id, name, category, duration_in_minutes, price_xof, salon_id)
                VALUES (gen_random_uuid(), 'Test', 'BARBER', 0, 1000, ?)
                """, SALON_ID))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void findActiveBySlug_returnsSalonWithItsOfferings_whenSalonIsActive() {
        Optional<SalonDetailsDto> result = salonQueries.findActiveBySlug("atelier-naya");

        assertThat(result).isPresent();
        assertThat(result.get().name()).isEqualTo("Atelier Naya");
        assertThat(result.get().address().neighborhood()).isEqualTo("Angré");
    }

    @Test
    void findActiveBySlug_returnsEmpty_whenSlugIsUnknown() {
        assertThat(salonQueries.findActiveBySlug("unknown-salon")).isEmpty();
    }

    @Test
    void findActiveBySlug_returnsEmpty_whenSalonIsDraft() {
        assertThat(salonQueries.findActiveBySlug("barber-studio")).isEmpty();
    }

    @Test
    void findActiveBySlug_hidesInactiveOfferings() {
        SalonDetailsDto salon = salonQueries.findActiveBySlug("atelier-naya").orElseThrow();

        assertThat(salon.offerings())
                .extracting(OfferingDto::name)
                .containsExactlyInAnyOrder("Box braids", "Soin hydratant");
    }

    @Test
    void getSalon_returnsSalonAsJson_whenSalonIsActive() {
        assertThat(mvc.get().uri("/api/v1/public/salons/{slug}", "atelier-naya"))
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$.slug").isEqualTo("atelier-naya");
    }

    @Test
    void getSalon_returnsProblemDetail404_whenSlugIsUnknown() {
        assertThat(mvc.get().uri("/api/v1/public/salons/{slug}", "unknown-salon"))
                .hasStatus(HttpStatus.NOT_FOUND)
                .hasContentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .extractingPath("$.detail").isEqualTo("No salon found for slug 'unknown-salon'");
    }

    @Test
    void getSalon_returnsSame404_whenSalonIsDraft() {
        assertThat(mvc.get().uri("/api/v1/public/salons/{slug}", "barber-studio"))
                .hasStatus(HttpStatus.NOT_FOUND)
                .hasContentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON);
    }

    @Test
    void searchSalons_returnsOnlyActiveSalons_whenThereIsNoFilter() {
        assertThat(search(null, null)).containsExactly("atelier-naya");
        assertThat(search("", " ")).containsExactly("atelier-naya");
    }

    @ParameterizedTest
    @ValueSource(strings = {"NAYA", "specialise", "SPÉCIALISÉ", "box braids", " naya "})
    void searchSalons_matchesNameDescriptionAndOfferings_ignoringCaseAndAccents(String keyword) {
        assertThat(search(keyword, null)).containsExactly("atelier-naya");
    }

    @ParameterizedTest
    @ValueSource(strings = {"abidjan", "COCODY", "angre", "Angré"})
    void searchSalons_matchesCityMunicipalityAndNeighborhood(String location) {
        assertThat(search(null, location)).containsExactly("atelier-naya");
    }

    @Test
    void searchSalons_requiresBothFilters_whenBothAreGiven() {
        assertThat(search("braids", "angre")).containsExactly("atelier-naya");
        assertThat(search("braids", "marcory")).isEmpty();
        assertThat(search("unknown", "angre")).isEmpty();
    }

    @Test
    void searchSalons_ignoresDraftSalonsAndInactiveOfferings() {
        assertThat(search("barber", null)).isEmpty();
        assertThat(search("ancienne", null)).isEmpty();
    }

    @Test
    void searchSalons_treatsPercentAndUnderscoreAsNormalCharacters() {
        assertThat(search("%", null)).isEmpty();
        assertThat(search("_", null)).isEmpty();

        insertActiveSalon("promo", "Promo 100% x_y");

        assertThat(search("100%", null)).containsExactly("promo");
        assertThat(search("x_y", null)).containsExactly("promo");
    }

    @Test
    void searchSalons_countsSalonOnce_whenSeveralOfferingsMatch() {
        jdbc.update("""
                INSERT INTO offering (id, name, category, duration_in_minutes, price_xof, salon_id)
                VALUES (gen_random_uuid(), 'Box braids longues', 'BRAIDS', 300, 30000, ?)
                """, SALON_ID);

        Page<SalonSummaryDto> result = salonQueries.findSalonsByFilters("box braids", null, 0, 1);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalElements()).isEqualTo(1);
    }

    @Test
    void searchSalons_returnsEachSalonExactlyOnce_acrossPages() {
        for (int i = 1; i <= 4; i++) {
            insertActiveSalon("same-name-" + i, "Same name");
        }

        List<String> slugs = new ArrayList<>();
        for (int page = 0; page < 3; page++) {
            Page<SalonSummaryDto> result = salonQueries.findSalonsByFilters(null, null, page, 2);
            assertThat(result.getTotalElements()).isEqualTo(5);
            assertThat(result.getContent()).hasSize(page < 2 ? 2 : 1);
            result.forEach(salon -> slugs.add(salon.slug()));
        }

        assertThat(slugs).containsExactlyInAnyOrder(
                "atelier-naya", "same-name-1", "same-name-2", "same-name-3", "same-name-4");
    }

    @Test
    void searchSalons_returnsPagedJson_withDefaultPageAndSize() {
        assertThat(mvc.get().uri("/api/v1/public/salons?q=naya&location=angre"))
                .hasStatusOk()
                .bodyJson()
                .isStrictlyEqualTo("""
                        {
                          "content": [{
                            "name": "Atelier Naya",
                            "description": "Salon spécialisé dans les tresses et les soins capillaires.",
                            "address": {
                              "city": "Abidjan",
                              "municipality": "Cocody",
                              "neighborhood": "Angré",
                              "locationMarker": "Angré, près du nouveau CHU"
                            },
                            "slug": "atelier-naya"
                          }],
                          "page": {"size": 15, "number": 0, "totalElements": 1, "totalPages": 1}
                        }
                        """);
    }

    @ParameterizedTest
    @CsvSource({"1000, 15", "15, 15", "0, 1", "-5, 1"})
    void searchSalons_keepsSizeWithinLimits(int requested, int expected) {
        assertThat(mvc.get().uri("/api/v1/public/salons?size={size}", requested))
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$.page.size").isEqualTo(expected);
    }

    @Test
    void searchSalons_returnsFirstPage_whenPageIsNegative() {
        assertThat(mvc.get().uri("/api/v1/public/salons?page=-1"))
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$.page.number").isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(strings = {"q=unknown", "page=99", "page=2147483647"})
    void searchSalons_returnsEmptyContent_whenNothingMatchesOrPageIsPastTheEnd(String query) {
        assertThat(mvc.get().uri("/api/v1/public/salons?" + query))
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$.content").asArray().isEmpty();
    }

    private List<String> search(String keyword, String location) {
        return salonQueries.findSalonsByFilters(keyword, location, 0, 20)
                .map(SalonSummaryDto::slug)
                .getContent();
    }

    private void insertActiveSalon(String slug, String name) {
        jdbc.update("""
                INSERT INTO salon (id, name, description, city, municipality, neighborhood,
                                   location_marker, phone, slug, status)
                VALUES (gen_random_uuid(), ?, 'Description', 'Bouaké', 'Bouaké', 'Commerce',
                        'Marché', '+2250700000000', ?, 'ACTIVE')
                """, name, slug);
    }
}
