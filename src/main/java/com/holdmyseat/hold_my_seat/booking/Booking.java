package com.holdmyseat.hold_my_seat.booking;

import com.holdmyseat.hold_my_seat.user.User;
import com.holdmyseat.hold_my_seat.event.Event;
import com.holdmyseat.hold_my_seat.seat.Seat;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table (name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id")
    private Event event;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(name = "total_paise", nullable = false)
    private long totalPaise;

    @Column(name = "expires_at")
    private Instant expiresAt;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<BookingSeat> bookingSeats = new HashSet<>();

    public void addSeat(Seat seat, long pricePaise) {
        bookingSeats.add(new BookingSeat(this, seat, pricePaise));
    }

    protected Booking() {

    }

    public Booking(User user, Event event, long totalPaise) {
        this.user = user;
        this.event = event;
        this.totalPaise = totalPaise;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Event getEvent() {
        return event;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public long getTotalPaise() {
        return totalPaise;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Set<BookingSeat> getBookingSeats() {
        return Collections.unmodifiableSet(bookingSeats);
    }
}
