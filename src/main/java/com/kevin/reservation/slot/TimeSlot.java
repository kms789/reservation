package com.kevin.reservation.slot;

import com.kevin.reservation.restaurant.Restaurant;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "time_slot")
public class TimeSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @Column(nullable = false)
    private LocalDateTime slotAt;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false)
    private int reservedCount;

    @Column(nullable = false)
    private LocalDateTime openAt;

    protected TimeSlot(){
    }

    public TimeSlot(Restaurant restaurant, LocalDateTime slotAt, int capacity, LocalDateTime openAt){
        this.restaurant = restaurant;
        this.slotAt = slotAt;
        this.capacity = capacity;
        this.reservedCount = 0;
        this.openAt = openAt;
    }

    public int getRemainingSeats(){
        return capacity - reservedCount;
    }

    public Long getId(){
        return id;
    }

    public Restaurant getRestaurant(){
        return restaurant;
    }

    public LocalDateTime getSlotAt(){
        return slotAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getReservedCount() {
        return reservedCount;
    }

    public LocalDateTime getOpenAt() {
        return openAt;
    }

    public void reserveOneTeam(){
        if(getRemainingSeats() <= 0){
            throw new IllegalStateException("예약 가능한 자리가 없습니다.");
        }
        reservedCount++;
    }
}
