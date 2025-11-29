package com.seven.movie.commonservice.operation.aspect;

import com.seven.movie.commonservice.operation.OperationRecordUtils;
import com.seven.movie.commonservice.operation.RecordOnceOperation;
import com.seven.movie.commonservice.operation.RecordOperation;
import org.aspectj.lang.NoAspectBoundException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Aspect
public class OperationAspect {
    private static /* synthetic */ Throwable ajc$initFailureCause;
    public static final /* synthetic */ OperationAspect ajc$perSingletonInstance = null;

    static {
        try {
            ajc$perSingletonInstance = new OperationAspect();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    public static OperationAspect aspectOf() {
        OperationAspect operationAspect = ajc$perSingletonInstance;
        if (operationAspect != null) {
            return operationAspect;
        }
        throw new NoAspectBoundException("com.seven.movie.commonservice.operation.aspect.OperationAspect", ajc$initFailureCause);
    }

    public static boolean hasAspect() {
        return ajc$perSingletonInstance != null;
    }

    @Pointcut("@annotation(record)")
    public void annotatedWithRecord(RecordOperation recordOperation) {
    }

    @Pointcut("@annotation(record)")
    public void annotatedWithRecordOnce(RecordOnceOperation recordOnceOperation) {
    }

    @Around("execution(* *(..)) && annotatedWithRecord(record)")
    public void record(ProceedingJoinPoint proceedingJoinPoint, RecordOperation recordOperation) throws Throwable {
        Tree tag = Timber.tag("RECORD");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("record:");
        stringBuilder.append(recordOperation.value());
        tag.i(stringBuilder.toString(), new Object[0]);
        OperationRecordUtils.getInstance().record(recordOperation.value());
        proceedingJoinPoint.proceed();
    }

    @Around("execution(* *(..)) && annotatedWithRecordOnce(record)")
    public void recordOnce(ProceedingJoinPoint proceedingJoinPoint, RecordOnceOperation recordOnceOperation) throws Throwable {
        Tree tag = Timber.tag("RECORD");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("record once :");
        stringBuilder.append(recordOnceOperation.value());
        tag.i(stringBuilder.toString(), new Object[0]);
        OperationRecordUtils.getInstance().recordOnce(recordOnceOperation.value());
        proceedingJoinPoint.proceed();
    }
}
