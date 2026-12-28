-- Dev seed data: fictional salons in Abidjan.
-- Repeatable migration: re-run by Flyway whenever this file changes,
-- so it starts by wiping the tables it fills.

DELETE FROM offering;
DELETE FROM salon;


-- Salons

INSERT INTO salon (id, name, description, city, municipality, neighborhood, location_marker, phone, slug, status) VALUES
                                                                                                        ('01936a00-0000-7000-8000-000000000001',
                                                                                                         'Belle Tresse Angré',
                                                                                                         'Salon spécialisé dans les tresses : box braids, knotless, nattes collées. Ambiance familiale, rendez-vous conseillé le week-end.',
                                                                                                         'Abidjan', 'Cocody', 'Angré', 'À côté de la pharmacie, en face de l''arrêt de gbaka', '+2250700000001', 'belle-tresse-angre', 'ACTIVE'),

                                                                                                        ('01936a00-0000-7000-8000-000000000002',
                                                                                                         'Le Barbier de la Riviera',
                                                                                                         'Barbershop moderne : coupes, dégradés, taille de barbe et soins homme. Sans rendez-vous en semaine.',
                                                                                                         'Abidjan', 'Cocody', 'Riviera 2', 'Au rez-de-chaussée de l''immeuble bleu, après le supermarché', '+2250500000002', 'le-barbier-de-la-riviera', 'ACTIVE'),

                                                                                                        ('01936a00-0000-7000-8000-000000000003',
                                                                                                         'Nappy Queen Niangon',
                                                                                                         'Spécialiste des cheveux naturels et des locks : création, entretien, soins hydratants.',
                                                                                                         'Abidjan', 'Yopougon', 'Niangon', 'Derrière l''école primaire, deuxième rue à gauche', '+2250100000003', 'nappy-queen-niangon', 'ACTIVE'),

                                                                                                        ('01936a00-0000-7000-8000-000000000004',
                                                                                                         'Maison Glamour Zone 4',
                                                                                                         'Salon haut de gamme : perruques, tissages, soins profonds et brushing.',
                                                                                                         'Abidjan', 'Marcory', 'Zone 4', 'Dans la galerie commerciale, premier étage', '+2250700000004', 'maison-glamour-zone-4', 'ACTIVE'),

                                                                                                        ('01936a00-0000-7000-8000-000000000005',
                                                                                                         'Studio Coiffure Abobo-Gare',
                                                                                                         'Salon mixte de quartier : tresses, coupes homme et soins à petits prix.',
                                                                                                         'Abidjan', 'Abobo', 'Abobo-Gare', 'Près du marché, en face de la station de taxis', '+2250500000005', 'studio-coiffure-abobo-gare', 'ACTIVE');


-- Offerings

INSERT INTO offering (id, name, category, duration_in_minutes, price_xof, salon_id) VALUES
                                                                                        -- Belle Tresse Angré
                                                                                        ('01936a00-0000-7000-9000-000000000101', 'Box braids mi-longues',      'BRAIDS',      300, 20000, '01936a00-0000-7000-8000-000000000001'),
                                                                                        ('01936a00-0000-7000-9000-000000000102', 'Knotless braids longues',    'BRAIDS',      360, 30000, '01936a00-0000-7000-8000-000000000001'),
                                                                                        ('01936a00-0000-7000-9000-000000000103', 'Nattes collées',             'BRAIDS',      120,  8000, '01936a00-0000-7000-8000-000000000001'),
                                                                                        ('01936a00-0000-7000-9000-000000000104', 'Soin hydratant avant tresse','HAIR_CARE',    45,  5000, '01936a00-0000-7000-8000-000000000001'),

                                                                                        -- Le Barbier de la Riviera
                                                                                        ('01936a00-0000-7000-9000-000000000201', 'Coupe classique',            'BARBER',       30,  3000, '01936a00-0000-7000-8000-000000000002'),
                                                                                        ('01936a00-0000-7000-9000-000000000202', 'Dégradé + contours',         'BARBER',       45,  5000, '01936a00-0000-7000-8000-000000000002'),
                                                                                        ('01936a00-0000-7000-9000-000000000203', 'Taille de barbe',            'BARBER',       20,  2000, '01936a00-0000-7000-8000-000000000002'),

                                                                                        -- Nappy Queen Niangon
                                                                                        ('01936a00-0000-7000-9000-000000000301', 'Création de locks',          'LOCKS',       240, 35000, '01936a00-0000-7000-8000-000000000003'),
                                                                                        ('01936a00-0000-7000-9000-000000000302', 'Entretien de locks',         'LOCKS',       120, 12000, '01936a00-0000-7000-8000-000000000003'),
                                                                                        ('01936a00-0000-7000-9000-000000000303', 'Soin profond cheveux crépus','HAIR_CARE',    60,  8000, '01936a00-0000-7000-8000-000000000003'),
                                                                                        ('01936a00-0000-7000-9000-000000000304', 'Twists naturels',            'BRAIDS',      150, 10000, '01936a00-0000-7000-8000-000000000003'),

                                                                                        -- Maison Glamour Zone 4
                                                                                        ('01936a00-0000-7000-9000-000000000401', 'Pose de perruque lace',      'WIGS_WEAVES',  90, 25000, '01936a00-0000-7000-8000-000000000004'),
                                                                                        ('01936a00-0000-7000-9000-000000000402', 'Tissage complet',            'WIGS_WEAVES', 150, 20000, '01936a00-0000-7000-8000-000000000004'),
                                                                                        ('01936a00-0000-7000-9000-000000000403', 'Brushing',                   'HAIR_CARE',    45,  7000, '01936a00-0000-7000-8000-000000000004'),
                                                                                        ('01936a00-0000-7000-9000-000000000404', 'Soin kératine',              'HAIR_CARE',   120, 30000, '01936a00-0000-7000-8000-000000000004'),

                                                                                        -- Studio Coiffure Abobo-Gare
                                                                                        ('01936a00-0000-7000-9000-000000000501', 'Coupe homme',                'BARBER',       25,  1500, '01936a00-0000-7000-8000-000000000005'),
                                                                                        ('01936a00-0000-7000-9000-000000000502', 'Tresses enfant',             'BRAIDS',       90,  4000, '01936a00-0000-7000-8000-000000000005'),
                                                                                        ('01936a00-0000-7000-9000-000000000503', 'Défrisage + mise en plis',   'HAIR_CARE',    75,  6000, '01936a00-0000-7000-8000-000000000005');


-- Generated salons: 24 neighborhoods x 4 salons = 96, to try search and pagination.
-- Everything is computed from the lists below, so each run gives the same data.
-- 1 salon out of 12 is DRAFT and 1 offering out of 8 is inactive: search must hide them.

CREATE TEMPORARY TABLE seed_location ON COMMIT DROP AS
SELECT * FROM (VALUES
    ( 0, 'Abidjan',      'Cocody',       'Angré'),
    ( 1, 'Abidjan',      'Cocody',       'Deux Plateaux'),
    ( 2, 'Abidjan',      'Cocody',       'Riviera Palmeraie'),
    ( 3, 'Abidjan',      'Cocody',       'Blockhauss'),
    ( 4, 'Abidjan',      'Yopougon',     'Maroc'),
    ( 5, 'Abidjan',      'Yopougon',     'Niangon'),
    ( 6, 'Abidjan',      'Yopougon',     'Selmer'),
    ( 7, 'Abidjan',      'Marcory',      'Zone 4'),
    ( 8, 'Abidjan',      'Marcory',      'Biétry'),
    ( 9, 'Abidjan',      'Treichville',  'Arras'),
    (10, 'Abidjan',      'Koumassi',     'Remblais'),
    (11, 'Abidjan',      'Port-Bouët',   'Gonzagueville'),
    (12, 'Abidjan',      'Adjamé',       '220 Logements'),
    (13, 'Abidjan',      'Attécoubé',    'Santé'),
    (14, 'Abidjan',      'Plateau',      'Indénié'),
    (15, 'Abidjan',      'Abobo',        'Baoulé'),
    (16, 'Abidjan',      'Bingerville',  'Akandjé'),
    (17, 'Bouaké',       'Bouaké',       'Air France'),
    (18, 'Bouaké',       'Bouaké',       'Nimbo'),
    (19, 'Yamoussoukro', 'Yamoussoukro', 'Habitat'),
    (20, 'San-Pédro',    'San-Pédro',    'Bardot'),
    (21, 'Korhogo',      'Korhogo',      'Soba'),
    (22, 'Daloa',        'Daloa',        'Tazibouo'),
    (23, 'Grand-Bassam', 'Grand-Bassam', 'Quartier France')
) AS t (idx, city, municipality, neighborhood);

-- The specialty of a brand is idx % 5, in the order of seed_specialty.
CREATE TEMPORARY TABLE seed_brand ON COMMIT DROP AS
SELECT * FROM (VALUES
    ( 0, 'Tresses d''Or'),        ( 1, 'Barber King'),         ( 2, 'Racines Locks'),      ( 3, 'Douceur Capillaire'), ( 4, 'Perruques de Reine'),
    ( 5, 'Chez Awa Tresses'),     ( 6, 'Le Fauteuil Noir'),    ( 7, 'Locks Attitude'),     ( 8, 'Institut Karité'),    ( 9, 'Glam Tissage'),
    (10, 'Les Doigts de Fatou'),  (11, 'Gentleman Barbier'),   (12, 'Nature et Locks'),    (13, 'Beauté Naturelle'),   (14, 'Diva Hair'),
    (15, 'Adjoua Coiffure'),      (16, 'Fresh Cut'),           (17, 'Dread Studio'),       (18, 'L''Atelier du Cheveu'),(19, 'Élégance Lace')
) AS t (idx, name);

CREATE TEMPORARY TABLE seed_specialty ON COMMIT DROP AS
SELECT * FROM (VALUES
    (0, 'Tresses africaines pour femmes et enfants, pose rapide et finitions soignées.'),
    (1, 'Barbershop de quartier : coupes homme, dégradés et entretien de la barbe.'),
    (2, 'Création, reprise et entretien de locks sur cheveux naturels.'),
    (3, 'Soins des cheveux crépus et frisés : hydratation, défrisage et mise en plis.'),
    (4, 'Perruques, tissages et poses lace pour toutes les occasions.')
) AS t (idx, description);

CREATE TEMPORARY TABLE seed_offering ON COMMIT DROP AS
SELECT * FROM (VALUES
    (0, 0, 'Box braids',               'BRAIDS',      270, 20000),
    (0, 1, 'Knotless braids',          'BRAIDS',      330, 28000),
    (0, 2, 'Nattes collées',           'BRAIDS',       90,  6000),
    (0, 3, 'Vanilles',                 'BRAIDS',      180, 12000),
    (1, 0, 'Coupe homme',              'BARBER',       30,  3000),
    (1, 1, 'Dégradé américain',        'BARBER',       45,  4500),
    (1, 2, 'Taille de barbe',          'BARBER',       20,  2000),
    (1, 3, 'Coupe enfant',             'BARBER',       25,  2000),
    (2, 0, 'Départ de locks',          'LOCKS',       240, 30000),
    (2, 1, 'Resserrage de locks',      'LOCKS',       120, 12000),
    (2, 2, 'Coiffure sur locks',       'LOCKS',        60,  8000),
    (2, 3, 'Réparation de locks',      'LOCKS',        90, 10000),
    (3, 0, 'Soin hydratant',           'HAIR_CARE',    60,  8000),
    (3, 1, 'Défrisage',                'HAIR_CARE',    75,  7000),
    (3, 2, 'Brushing',                 'HAIR_CARE',    45,  6000),
    (3, 3, 'Soin à la kératine',       'HAIR_CARE',   120, 28000),
    (4, 0, 'Pose de perruque lace',    'WIGS_WEAVES',  90, 22000),
    (4, 1, 'Tissage ouvert',           'WIGS_WEAVES', 120, 15000),
    (4, 2, 'Tissage fermé',            'WIGS_WEAVES', 150, 18000),
    (4, 3, 'Entretien de perruque',    'WIGS_WEAVES',  60,  7000)
) AS t (specialty_idx, idx, name, category, duration_in_minutes, price_xof);

-- n goes from 0 to 95. The 4 salons of a neighborhood have different brands and specialties.
CREATE TEMPORARY TABLE seed_salon ON COMMIT DROP AS
SELECT n,
       ('01936a00-0000-7000-8000-' || lpad((1000 + n)::text, 12, '0'))::uuid AS id,
       b.name || ' ' || l.neighborhood AS name,
       b.idx % 5 AS specialty_idx,
       l.city, l.municipality, l.neighborhood
FROM generate_series(0, 95) AS n
JOIN seed_location l ON l.idx = n / 4
JOIN seed_brand b ON b.idx = ((n / 4) * 3 + (n % 4) * 7) % 20;

INSERT INTO salon (id, name, description, city, municipality, neighborhood, location_marker, phone, slug, status)
SELECT s.id, s.name, sp.description, s.city, s.municipality, s.neighborhood,
       (ARRAY['Près du marché', 'En face de la pharmacie', 'À côté de la station-service', 'Derrière l''école primaire'])[s.n % 4 + 1],
       '+225070000' || lpad((1000 + s.n)::text, 4, '0'),
       trim(BOTH '-' FROM regexp_replace(lower(unaccent(s.name)), '[^a-z0-9]+', '-', 'g')),
       CASE WHEN s.n % 12 = 11 THEN 'DRAFT' ELSE 'ACTIVE' END
FROM seed_salon s
JOIN seed_specialty sp ON sp.idx = s.specialty_idx;

-- Each salon gets the 4 offerings of its specialty and 2 of the next one.
-- Prices vary from one salon to another, rounded to 500 FCFA.
INSERT INTO offering (id, name, category, duration_in_minutes, price_xof, salon_id, active)
SELECT ('01936a00-0000-7000-9000-' || lpad((100000 + s.n * 100 + o.specialty_idx * 10 + o.idx)::text, 12, '0'))::uuid,
       o.name, o.category, o.duration_in_minutes,
       (round(o.price_xof * (90 + s.n * 7 % 41) / 100.0 / 500) * 500)::int,
       s.id,
       (s.n + o.specialty_idx * 4 + o.idx) % 8 <> 0
FROM seed_salon s
JOIN seed_offering o
  ON o.specialty_idx = s.specialty_idx
  OR (o.specialty_idx = (s.specialty_idx + 1) % 5 AND o.idx < 2);
