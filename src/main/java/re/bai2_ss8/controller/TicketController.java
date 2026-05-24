package re.bai2_ss8.controller;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import re.bai2_ss8.dto.BookingRequestDTO;
import re.bai2_ss8.entity.Ticket;
import re.bai2_ss8.service.TicketService;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(
            TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/book")
    public Ticket bookTicket(
            @Valid @RequestBody BookingRequestDTO dto) {

        return ticketService.bookTicket(dto);
    }

    @PostMapping("/cancel/{ticketId}")
    public String cancelTicket(
            @PathVariable Long ticketId) {

        return ticketService.cancelTicket(ticketId);
    }
}