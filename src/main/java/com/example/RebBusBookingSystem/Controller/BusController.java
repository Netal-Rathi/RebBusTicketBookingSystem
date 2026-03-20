package com.example.RebBusBookingSystem.Controller;

import com.example.RebBusBookingSystem.Dto.ApiResponse;
import com.example.RebBusBookingSystem.Entity.Booking;
import com.example.RebBusBookingSystem.Entity.Bus;
import com.example.RebBusBookingSystem.GlobalExceptionHandler.BusNotFound;
import com.example.RebBusBookingSystem.Service.BookingService;
import com.example.RebBusBookingSystem.Service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/bus")
public class BusController {
    @Autowired
   private BusService bus_service ;
    @Autowired
    private BookingService bookingservice;
    @PostMapping("/admin/addBus")
    public ResponseEntity<Bus> AddBus(@RequestBody Bus bus ){
   Bus bu =  bus_service.addBus(bus) ;
   return ResponseEntity.ok(bu);

    }
    @GetMapping("any/view")
    public ResponseEntity <List<Bus>> viewBus() throws BusNotFound{
        List<Bus> busess = bus_service.viewBuses();
        if(busess.isEmpty()){
            throw  new BusNotFound("ni bus scheduled ") ;
        }
        return ResponseEntity.ok(busess) ;

    }
    @GetMapping("/any/view/{id}")
    public ResponseEntity <Bus> viewBusById(@PathVariable Integer id ) throws BusNotFound{
        Bus bus = bus_service.viewBusById(id) ;
        return ResponseEntity.ok(bus) ;

    }

    @GetMapping("/any/search/id")
    public Bus SearchBus(@PathVariable Integer id) throws BusNotFound{
        return  bus_service.searchBusById(id);
    }

    @GetMapping("/any/history/{id}")
    public List<Booking> showHistory(@PathVariable Integer id ){
return bookingservice.ViewBookingHistory(id);
    }


    @PostMapping("/any/exchange")
    public void exchangeSeat(){

    }

    @GetMapping("/any/searchBySourceDestination/{source}/{Destination}")
    public ResponseEntity<ApiResponse<List<Bus>>> SearchBySourceDestination(@PathVariable String source , @PathVariable String destination){
        List<Bus >bus = bus_service.searchBySourceDestination(source , destination );
        return ResponseEntity
                .accepted().body(ApiResponse.success("success" , bus));
    }
}
