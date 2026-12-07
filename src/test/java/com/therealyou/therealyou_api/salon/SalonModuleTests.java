package com.therealyou.therealyou_api.salon;

import com.therealyou.therealyou_api.TestcontainersConfiguration;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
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
}
