package re.bai2_ss8.aspect;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import re.bai2_ss8.entity.Flight;
import re.bai2_ss8.entity.Ticket;
import re.bai2_ss8.repository.FlightRepository;
import re.bai2_ss8.repository.TicketRepository;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
public class CancellationAspect {

    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    public CancellationAspect(
            TicketRepository ticketRepository,
            FlightRepository flightRepository) {
        this.ticketRepository = ticketRepository;
        this.flightRepository = flightRepository;
    }

    @Before("""
        execution(* com.example.flight.service.TicketService.cancelTicket(..))
        && args(ticketId)
    """)
    public void checkCancelRule(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException("Ticket not found"));

        Flight flight = flightRepository
                .findById(ticket.getFlightId())
                .orElseThrow(() ->
                        new RuntimeException("Flight not found"));

        long hours = Duration.between(
                LocalDateTime.now(),
                flight.getDepartureTime()
        ).toHours();

        if(hours < 24) {

            throw new RuntimeException(
                    "Cannot cancel ticket within 24 hours before departure"
            );
        }
    }
}