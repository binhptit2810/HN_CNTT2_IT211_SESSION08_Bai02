package com.attraction.session08_bai02.aspect;

import com.attraction.session08_bai02.dto.BookTicketRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DataSanitizationAspect {
    @Around("execution(* com.attraction.session08_bai02.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();

        if (args.length > 0 && args[0] instanceof BookTicketRequest) {
            BookTicketRequest request = (BookTicketRequest) args[0];

            if (request.getPassengerName() != null) {
                String sanitizedName = request.getPassengerName().trim().toUpperCase();
                request.setPassengerName(sanitizedName);
                args[0] = request;
            }
        }
        return joinPoint.proceed(args);
    }
}

