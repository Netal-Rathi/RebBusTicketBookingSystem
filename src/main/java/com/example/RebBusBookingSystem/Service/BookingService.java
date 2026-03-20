package com.example.RebBusBookingSystem.Service;

import com.example.RebBusBookingSystem.Entity.Booking;
import com.example.RebBusBookingSystem.Entity.Bus;
import com.example.RebBusBookingSystem.Entity.Passanger;
import com.example.RebBusBookingSystem.GlobalExceptionHandler.SeatNotAvailable;
import com.example.RebBusBookingSystem.Repository.BookingRepository;
import com.example.RebBusBookingSystem.Repository.BusRepository;
import com.example.RebBusBookingSystem.Repository.PassangerRepository;
import com.example.RebBusBookingSystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepo;
    private final BusRepository busRepo;
    private final UserRepository userRepo ;
    private  final PassangerRepository passangerRepo ;

    public int BookSeat(Booking booking) {
        int ans = -1;


        if (booking.getBus() == null || booking.getNoOfSeats() == null
                || booking.getPassangerList() == null) {
            return -1;
        }


        Bus bus = busRepo.findById(booking.getBus().getBusId())
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        int seats = booking.getNoOfSeats();

        double fair = 0.0;
        int available = bus.getRemaningSeats();
        int x= Math.min(available , seats) ;
        Set<Integer> set = bus.getBookedSeats();
        List<Passanger> list = booking.getPassangerList();

        if (seats == 0) {
            return 0;
        }

        if (available >= seats) {
            int t = booking.getNoOfSeats();

            while (t-- > 0) {
                set.add(seats);
                Passanger p = list.get(seats - 1);
                p.setBusSeatNo(seats);
                p.setBooking(booking);
                p.setBus(bus);
                p.setBusSeatNo(seats);
                p.setUser(booking.getUser());
                seats--;
                fair += bus.getFair();
            }
            ans = 1;

        } else {
            booking.setNoOfSeats(available);
            while (available-- > 0) {
                set.add(seats);
                Passanger p = list.get(seats - 1);
                p.setBusSeatNo(seats);
                p.setBooking(booking);
                p.setBus(bus);
                seats--;
                fair += bus.getFair();
            }
            while (seats-- > 0) {
                list.remove(list.size() - 1);
            }
            ans = 2;
        }

        booking.setPassangerList(list);
        bus.setBookedSeats(set);
        booking.setTotalFair(fair);
        bus.setRemaningSeats(bus.getRemaningSeats() - x);
        booking.setBus(bus);

        busRepo.save(bus);
        bookingRepo.save(booking);

        return ans;
    }
    public List<Booking> ViewBookingHistory(Integer userId){
        return   bookingRepo.findByUserUserId(userId);

    }

    public Booking cancelBooking(Integer bookingId , Integer userId){
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(()-> new RuntimeException("Booking bot found ")) ;
        Bus bus = booking.getBus() ;
        Set<Integer> set = bus.getBookedSeats();
        List<Passanger> list = booking.getPassangerList() ;
        Integer seatsRemaining = bus.getRemaningSeats();
        for(Passanger p : list) {
            Integer seatNo = p.getBusSeatNo();
            if(!set.isEmpty() && set.contains(seatNo)) {
                set.remove(seatNo);
                seatsRemaining++ ;
            }

        }
        list.clear();
        booking.setPassangerList(list);
        bus.setBookedSeats(set);
        bus.setRemaningSeats(seatsRemaining);
        busRepo.save(bus);
        bookingRepo.save(booking) ;
        return booking ;
    }

    public Booking changeSeat(Integer bookingId ,Integer passangerId,  Integer newSeatNo){
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(()-> new RuntimeException("booking not found"));
        Passanger passanger = passangerRepo.findById(passangerId).orElseThrow(()-> new RuntimeException("passanger not found"));
        Integer previousSeat = passanger.getBusSeatNo();
        Bus bus = booking.getBus();
        Set<Integer> set = bus.getBookedSeats() ;
        if(bus.getRemaningSeats()==0){
            throw new SeatNotAvailable("seats are full , visit next Time ");
        }else if(set.contains(newSeatNo)){
            throw new SeatNotAvailable("Seat already booked , ask for another seat ") ;
        }else{
            set.remove(previousSeat);
            set.add(newSeatNo);
            passanger.setBusSeatNo(newSeatNo);
            bus.setBookedSeats(set);
            List<Passanger> list = booking.getPassangerList() ;
            int n = list.size();
            for(int i =0;i<n;i++){
                if(list.get(i).getPassengerId()==passangerId){
                    list.set(i , passanger);
                    break ;
                }
            }
            bookingRepo.save(booking);
        }
        return booking;
    }
}


