package com.kevin.reservation.reservation;

import com.kevin.reservation.member.Member;
import com.kevin.reservation.member.MemberRepository;
import com.kevin.reservation.slot.TimeSlot;
import com.kevin.reservation.slot.TimeSlotRepository;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

@Service
public class ReservationService {

    private final MemberRepository memberRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final ReservationRepository reservationRepository;

    public ReservationService(
            MemberRepository memberRepository,
            TimeSlotRepository timeSlotRepository,
            ReservationRepository reservationRepository) {
        this.memberRepository = memberRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.reservationRepository = reservationRepository;
    }

    @Transactional
    public Reservation hold(Long slotId, Long memberId, int partySize){
        Member member = memberRepository.findById(memberId).orElseThrow();
        TimeSlot slot = timeSlotRepository.findById(slotId).orElseThrow();

        if(LocalDateTime.now().isBefore(slot.getOpenAt())){
            throw new IllegalStateException("예약 오픈 전입니다.");
        }

        if(partySize <= 0){
            throw new IllegalArgumentException("인원수가 올바르지 않습니다.");
        }

        slot.reserveOneTeam();

        Reservation reservation = new Reservation(slot, member, partySize);

        return reservationRepository.save(reservation);
    }
}
