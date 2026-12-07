INSERT INTO salon (
    id,
    name,
    description,
    city,
    municipality,
    neighborhood,
    location_marker,
    phone,
    slug,
    status
) VALUES
      (
          '11111111-1111-4111-8111-111111111111',
          'Atelier Naya',
          'Salon spécialisé dans les tresses et les soins capillaires.',
          'Abidjan',
          'Cocody',
          'Angré',
          'Angré, près du nouveau CHU',
          '+2250701020304',
          'atelier-naya',
          'ACTIVE'
      ),
      (
          '22222222-2222-4222-8222-222222222222',
          'Barber Studio',
          'Espace dédié aux coupes homme et à l''entretien de la barbe.',
          'Abidjan',
          'Marcory',
          'Zone 4',
          'Zone 4, rue du Canal',
          '+2250506070809',
          'barber-studio',
          'DRAFT'
      );

INSERT INTO offering (
    id,
    name,
    category,
    duration_in_minutes,
    price_xof,
    salon_id,
    active
) VALUES
      (
          'aaaaaaaa-aaaa-4aaa-8aaa-aaaaaaaaaaaa',
          'Box braids',
          'BRAIDS',
          240,
          25000,
          '11111111-1111-4111-8111-111111111111',
          TRUE
      ),
      (
          'bbbbbbbb-bbbb-4bbb-8bbb-bbbbbbbbbbbb',
          'Soin hydratant',
          'HAIR_CARE',
          60,
          10000,
          '11111111-1111-4111-8111-111111111111',
          TRUE
      ),
      (
          'cccccccc-cccc-4ccc-8ccc-cccccccccccc',
          'Coupe classique',
          'BARBER',
          45,
          5000,
          '22222222-2222-4222-8222-222222222222',
          TRUE
      ),
      (
          'dddddddd-dddd-4ddd-8ddd-dddddddddddd',
          'Ancienne prestation',
          'BRAIDS',
          120,
          8000,
          '11111111-1111-4111-8111-111111111111',
          FALSE
      );
