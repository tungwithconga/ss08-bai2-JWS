package re.bai2_ss8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.bai2_ss8.entity.Ticket;

public interface TicketRepository
        extends JpaRepository<Ticket, Long> {
}
