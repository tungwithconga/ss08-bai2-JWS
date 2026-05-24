package re.bai2_ss8.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "error_logs")
public class ErrorLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp;

    private String methodName;

    @Column(columnDefinition = "TEXT")
    private String exceptionMessage;

    public ErrorLog() {
    }

    public ErrorLog(LocalDateTime timestamp,
                    String methodName,
                    String exceptionMessage) {
        this.timestamp = timestamp;
        this.methodName = methodName;
        this.exceptionMessage = exceptionMessage;
    }

    // getter setter
}
