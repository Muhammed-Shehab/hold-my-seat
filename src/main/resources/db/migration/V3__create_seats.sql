CREATE TABLE seats (
    id              BIGSERIAL PRIMARY KEY,
    event_id        BIGINT NOT NULL REFERENCES events(id) ,
    section         VARCHAR(50) NOT NULL,
    row_label       VARCHAR(50) NOT NULL,
    seat_number     INT NOT NULL,
    price_paise     BIGINT NOT NULL CHECK (price_paise >= 0),
    status          VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE'
                        CHECK (status IN ('AVAILABLE', 'HELD', 'BOOKED')),
    hold_expires_at TIMESTAMPTZ,
    version         BIGINT NOT NULL DEFAULT 0,
    UNIQUE (event_id, section, row_label, seat_number)
);

CREATE INDEX idx_seats_event_status ON seats (event_id, status);