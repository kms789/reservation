package com.kevin.reservation.reservation;

import com.kevin.reservation.member.Member;
import com.kevin.reservation.slot.TimeSlot;

import jakarta.persistence.*;

import java.time.Duration;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "reservation",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_reservation_slot_member",
                columnNames = {"time_slot_id", "member_id"}
        )
)
public class Reservation {

    private static final Duration HOLD_DURATION = Duration.ofMinutes(5);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "time_slot_id", nullable = false)
    private TimeSlot slot;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false)
    private int partySize;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ReservationStatus status;

    @Column(nullable = false)
    private LocalDateTime holdExpiresAt;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected Reservation(){
    }

    public Reservation(TimeSlot slot, Member member, int partySize){
        LocalDateTime now = LocalDateTime.now();

        this.slot = slot;
        this.member = member;
        this.partySize = partySize;
        this.status = ReservationStatus.HOLD;
        this.holdExpiresAt = now.plus(HOLD_DURATION);
        this.createdAt = now;
    }

    public Long getId() {
        return id;
    }

    public TimeSlot getSlot() {
        return slot;
    }

    public Member getMember() {
        return member;
    }

    public int getPartySize() {
        return partySize;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public LocalDateTime getHoldExpiresAt() {
        return holdExpiresAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

}
