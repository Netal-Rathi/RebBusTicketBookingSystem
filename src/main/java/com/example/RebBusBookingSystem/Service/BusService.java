package com.example.RebBusBookingSystem.Service;

import com.example.RebBusBookingSystem.Entity.Bus;
import com.example.RebBusBookingSystem.GlobalExceptionHandler.BusNotFound;
import com.example.RebBusBookingSystem.GlobalExceptionHandler.SeatNotAvailable;
import com.example.RebBusBookingSystem.Repository.BusRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.beans.BulkBeanException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BusService {

    private final  BusRepository busRepo ;
    public Bus addBus(Bus bus) {

        return busRepo.save(bus);
    }

            public List<Bus> viewBuses(){
               return  busRepo.findAll() ;
            }


    public Bus viewBusById(Integer id) throws BusNotFound{
        return  busRepo.findById(id).orElseThrow(()-> new BusNotFound("Bus not found with id : " + id ));
    }
    public Boolean CancelBus(Integer seatNo , Bus bus ){
        Set<Integer> bookedSeats = bus.getBookedSeats();
                if(bookedSeats.contains(seatNo)) {
                    bookedSeats.remove(seatNo);
                    return true ;
                }else{
                    throw new SeatNotAvailable("the seat u wanna cancel is not booked") ;
                }

    }

    public Boolean exchangeSeat(Bus bus, Integer from, Integer to) {
        Set<Integer> bookedSeats = bus.getBookedSeats();

        if (bookedSeats.contains(from)) {
            bookedSeats.remove(from);
            bookedSeats.add(to);
            busRepo.save(bus);
            return true;
        } else {
            throw new SeatNotAvailable("The seat you are looking for is not booked");
        }
    }

    public Bus searchBusById(Integer id ) throws  BusNotFound{
                return busRepo.findById(id).orElseThrow(()-> new BusNotFound("bus not found with this is : " + id )  );

    }

    public List<Bus> searchBySourceDestination(String source , String destination){
        return busRepo.findBySourceIgnoreCaseAndDestinationIgnoreCase(source , destination);

    }


}
