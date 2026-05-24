package re.bai2_ss8.aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import re.bai2_ss8.dto.BookingRequestDTO;

@Aspect
@Component
public class BookingAspect {

    @Around("""
        execution(* com.example.flight.service.TicketService.bookTicket(..))
    """)
    public Object sanitizePassengerName(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        Object[] args = joinPoint.getArgs();

        BookingRequestDTO dto
                = (BookingRequestDTO) args[0];

        String sanitizedName = dto.getPassengerName()
                .trim()
                .toUpperCase();

        dto.setPassengerName(sanitizedName);

        args[0] = dto;

        return joinPoint.proceed(args);
    }
}