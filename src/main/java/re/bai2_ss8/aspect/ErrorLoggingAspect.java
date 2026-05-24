package re.bai2_ss8.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import re.bai2_ss8.entity.ErrorLog;
import re.bai2_ss8.repository.ErrorLogRepository;

import java.time.LocalDateTime;

@Aspect
@Component
public class ErrorLoggingAspect {

    private final ErrorLogRepository errorLogRepository;

    public ErrorLoggingAspect(
            ErrorLogRepository errorLogRepository) {
        this.errorLogRepository = errorLogRepository;
    }

    @AfterThrowing(
            pointcut = """
            execution(* com.example.flight.service.*.*(..))
            """,
            throwing = "ex"
    )
    public void logError(
            JoinPoint joinPoint,
            Exception ex) {

        ErrorLog log = new ErrorLog(
                LocalDateTime.now(),
                joinPoint.getSignature().getName(),
                ex.getMessage()
        );

        errorLogRepository.save(log);
    }
}