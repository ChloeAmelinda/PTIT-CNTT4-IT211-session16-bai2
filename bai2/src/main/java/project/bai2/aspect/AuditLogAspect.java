package project.bai2.aspect;

import org.springframework.security.core.Authentication;import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditLogAspect {
    @After("execution(* project.bai2.controller.EmployeeController.getEmployees(..))")
    public void logAfterGetEmployees(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();
        System.out.println("User '" + username + "' accessed method: " + methodName);


    }
}
