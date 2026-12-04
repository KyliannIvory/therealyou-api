ALTER TABLE salon ADD COLUMN slug VARCHAR(100);
ALTER TABLE salon ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'DRAFT';

UPDATE salon SET slug = 'salon-' || id WHERE slug IS NULL;

ALTER TABLE salon ALTER COLUMN slug SET NOT NULL;
ALTER TABLE salon ADD CONSTRAINT uk_salon_slug UNIQUE (slug);
ALTER TABLE salon ADD CONSTRAINT chk_salon_slug_format CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$');
ALTER TABLE salon ADD CONSTRAINT chk_salon_status CHECK (status IN ('DRAFT', 'ACTIVE'));

ALTER TABLE offering ADD COLUMN active BOOLEAN NOT NULL DEFAULT TRUE;
