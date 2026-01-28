package com.todoapispring.ToDoApiSpring;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TimeMonitorAspect {

    @Around("@annotation(TimeMonitor)")
    public void LoggingTime(ProceedingJoinPoint joinPoint){
        //ProceedingJoinPoint is used to execute the method means when to start a jointpoint in around advice

        long start = System.currentTimeMillis();

        try{
            //execute method ie. jointpoint
            joinPoint.proceed();
        }
        catch (Throwable e){
            System.out.println("something went wrong");
        }
        finally {
            long end= System.currentTimeMillis();
            long totalExecutionTime = end - start;
            System.out.println("Total execution time: " + totalExecutionTime + " ms");

        }
    }

}
