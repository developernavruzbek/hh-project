package org.example.hhproject

import org.aspectj.lang.ProceedingJoinPoint
import org.aspectj.lang.annotation.Around
import org.aspectj.lang.annotation.Aspect
import org.springframework.stereotype.Component

@Aspect
@Component
class ExecutionTimeAspect {
    @Around("@annotation(MeasureTime)")
    fun measureExecutionTime(joinPoint: ProceedingJoinPoint): Any? {
        val start = System.currentTimeMillis()
        val result = joinPoint.proceed()
        val end = System.currentTimeMillis()
        println("Method ${joinPoint.signature.name} executed in ${end - start} ms")
        return result
    }
}






