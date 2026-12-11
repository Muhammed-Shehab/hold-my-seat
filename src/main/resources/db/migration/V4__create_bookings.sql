CREATE TABLE bookings (
                            id          BIGSERIAL PRIMARY KEY,
                            user_id     BIGINT NOT NULL REFERENCES users(id),
                            event_id    BIGINT NOT NULL REFERENCES events(id),
                            status      VARCHAR(20) NOT NULL DEFAULT 'PENDING'
                                            CHECK (status IN ('PENDING', 'CONFIRMED', 'CANCELLED', 'EXPIRED')),
                            total_paise BIGINT NOT NULL CHECK (total_paise >= 0),
                            expires_at  TIMESTAMPTZ,
                            created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_bookings_user_id ON bookings(user_id);
CREATE INDEX idx_bookings_event_id ON bookings(event_id);

CREATE TABLE booking_seats (
                               booking_id BIGINT NOT NULL REFERENCES bookings(id),
                               seat_id BIGINT NOT NULL REFERENCES seats(id),

                               PRIMARY KEY (booking_id, seat_id)
);

CREATE INDEX idx_booking_seats_seat_id ON booking_seats(seat_id);