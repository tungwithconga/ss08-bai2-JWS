package re.bai2_ss8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.bai2_ss8.entity.ErrorLog;

public interface ErrorLogRepository
        extends JpaRepository<ErrorLog, Long> {
}
