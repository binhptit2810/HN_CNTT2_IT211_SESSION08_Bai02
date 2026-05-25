package com.attraction.session08_bai02.aspect;

import com.attraction.session08_bai02.entity.ErrorLog;
import com.attraction.session08_bai02.repository.ErrorLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class FailureLoggingAspect {
    private final ErrorLogRepository errorLogRepository;

    public FailureLoggingAspect(ErrorLogRepository errorLogRepository) {
        this.errorLogRepository = errorLogRepository;
    }


    @AfterThrowing(pointcut = "execution(* com.attraction.session08_bai02.service.TicketService.*(..))", throwing = "exception")
    public void logFailure(JoinPoint joinPoint, Exception exception) {
        // Create error log entry
        ErrorLog errorLog = new ErrorLog();
        errorLog.setTimestamp(LocalDateTime.now());
        errorLog.setMethodName(joinPoint.getSignature().getName());
        errorLog.setExceptionMessage(exception.getMessage());

        errorLogRepository.save(errorLog);

        System.err.println(String.format("[ERROR LOG] Method: %s, Exception: %s, Time: %s",
                joinPoint.getSignature().getName(),
                exception.getMessage(),
                LocalDateTime.now()
        ));
    }
}

