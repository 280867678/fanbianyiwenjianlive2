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

@Aspect
/* loaded from: classes10.dex */
public class OperationAspect {
    private static /* synthetic */ Throwable ajc$initFailureCause;
    public static final /* synthetic */ OperationAspect ajc$perSingletonInstance = null;

    static {
        try {
            ajc$postClinit();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    private static /* synthetic */ void ajc$postClinit() {
        ajc$perSingletonInstance = new OperationAspect();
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
        Timber.Tree tag = Timber.tag("RECORD");
        tag.mo18i("record:" + recordOperation.value(), new Object[0]);
        OperationRecordUtils.getInstance().record(recordOperation.value());
        proceedingJoinPoint.proceed();
    }

    @Around("execution(* *(..)) && annotatedWithRecordOnce(record)")
    public void recordOnce(ProceedingJoinPoint proceedingJoinPoint, RecordOnceOperation recordOnceOperation) throws Throwable {
        Timber.Tree tag = Timber.tag("RECORD");
        tag.mo18i("record once :" + recordOnceOperation.value(), new Object[0]);
        OperationRecordUtils.getInstance().recordOnce(recordOnceOperation.value());
        proceedingJoinPoint.proceed();
    }
}
