package com.holdmyseat.hold_my_seat.booking;

import com.holdmyseat.hold_my_seat.seat.Seat;
import jakarta.persistence.*;

@Entity
@Table(name = "booking_seats")
public class BookingSeat {

    @EmbeddedId
    private BookingSeatId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("bookingId")
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("seatId")
    @JoinColumn(name = "seat_id")
    private Seat seat;

    @Column (nullable = false)
    private boolean active = true;

    @Column (name = "price_paise", nullable = false)
    private long pricePaise;

    protected BookingSeat() {
        this.id = new BookingSeatId();
    }

    public BookingSeat(Booking booking, Seat seat, long pricePaise) {
        this.id = new BookingSeatId();
        this.booking = booking;
        this.seat = seat;
        this.pricePaise = pricePaise;
        this.active = true;
    }

    public BookingSeatId getId() {
        return id;
    }

    public Booking getBooking() {
        return booking;
    }

    public Seat getSeat() {
        return seat;
    }

    public boolean isActive() {
        return active;
    }

    public long getPricePaise() {
        return pricePaise;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
