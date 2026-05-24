package re.bai2_ss8.service;

import org.springframework.stereotype.Service;
import re.bai2_ss8.dto.BookingRequestDTO;
import re.bai2_ss8.entity.Flight;
import re.bai2_ss8.entity.Ticket;
import re.bai2_ss8.repository.FlightRepository;
import re.bai2_ss8.repository.TicketRepository;

@Service
public class TicketService {

    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    public TicketService(
            FlightRepository flightRepository,
            TicketRepository ticketRepository) {
        this.flightRepository = flightRepository;
        this.ticketRepository = ticketRepository;
    }

    public Ticket bookTicket(BookingRequestDTO dto) {

        Flight flight = flightRepository
                .findByFlightNumber(dto.getFlightNumber())
                .orElseThrow(() ->
                        new RuntimeException("Flight not found"));

        int updated = flightRepository
                .decreaseSeat(dto.getFlightNumber());

        if(updated == 0) {
            throw new RuntimeException(
                    "No available seats"
            );
        }

        Ticket ticket = new Ticket(
                dto.getPassengerName(),
                flight.getId(),
                "BOOKED"
        );

        return ticketRepository.save(ticket);
    }

    public String cancelTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException("Ticket not found"));

        ticket.setStatus("CANCELED");

        ticketRepository.save(ticket);

        return "Ticket canceled";
    }
}
