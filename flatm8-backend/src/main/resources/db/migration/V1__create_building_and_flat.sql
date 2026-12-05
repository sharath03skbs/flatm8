CREATE TABLE building (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    address VARCHAR(200),

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE flat (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    building_id BIGINT NOT NULL,
    flat_number VARCHAR(10) NOT NULL,
    floor_number INTEGER NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    CONSTRAINT fk_flat_building
        FOREIGN KEY (building_id)
        REFERENCES building(id)
        ON DELETE RESTRICT,

    CONSTRAINT uk_flat_building_number
        UNIQUE (building_id, flat_number),

    CONSTRAINT ck_flat_floor_range
        CHECK (floor_number BETWEEN 0 AND 30),

    CONSTRAINT ck_flat_number_not_blank
        CHECK (LENGTH(TRIM(flat_number)) > 0)
);