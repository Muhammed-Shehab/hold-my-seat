ALTER TABLE booking_seats
ADD COLUMN active BOOLEAN NOT NULL DEFAULT TRUE;

ALTER TABLE booking_seats
ADD COLUMN price_paise BIGINT NOT NULL
        CHECK (price_paise >= 0);

CREATE UNIQUE INDEX idx_booking_seats_active_seat ON booking_seats (seat_id) WHERE active = TRUE;