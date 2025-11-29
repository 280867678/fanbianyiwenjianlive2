package com.seven.movie.commonservice.permission;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.seven.movie.commonsdk.core.RouterHub.PermissionComponent;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.aspectj.lang.NoAspectBoundException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001a\u0010\u001a\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\fH\u0002J\b\u0010\u001c\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/seven/movie/commonservice/permission/PermissionAspect;", "", "()V", "permissionCheck", "Lcom/seven/movie/commonservice/permission/PermissionCheckService;", "userPermission", "Lcom/seven/movie/commonservice/permission/Permission;", "aroundJoinPointPermissionCheck", "", "jointPointcut", "Lorg/aspectj/lang/ProceedingJoinPoint;", "checkAnnotationParams", "", "method", "Ljava/lang/reflect/Method;", "checkMethodParams", "Landroid/app/Activity;", "args", "", "([Ljava/lang/Object;)Landroid/app/Activity;", "checkPermission", "", "context", "Landroid/content/Context;", "permission", "", "executePermissionCheck", "permissionArray", "methodAnnotated", "Companion", "CommonService_release"}, k = 1, mv = {1, 4, 0})
@Aspect
public final class PermissionAspect {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String POINT_ON_CREATE = "execution(* android.app.Activity.onCreate(..))";
    @NotNull
    public static final String POINT_PERMISSION_CHECK = "execution(@com.seven.movie.commonservice.permission.PermissionCheck * *(..))";
    @NotNull
    public static final String TAG = "PermissionAspect";
    private static /* synthetic */ Throwable ajc$initFailureCause;
    public static final /* synthetic */ PermissionAspect ajc$perSingletonInstance = null;
    private PermissionCheckService permissionCheck;
    private Permission userPermission = new Permission();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/commonservice/permission/PermissionAspect$Companion;", "", "()V", "POINT_ON_CREATE", "", "POINT_PERMISSION_CHECK", "TAG", "CommonService_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    static {
        try {
            ajc$perSingletonInstance = new PermissionAspect();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    public static PermissionAspect aspectOf() {
        PermissionAspect permissionAspect = ajc$perSingletonInstance;
        if (permissionAspect != null) {
            return permissionAspect;
        }
        throw new NoAspectBoundException("com.seven.movie.commonservice.permission.PermissionAspect", ajc$initFailureCause);
    }

    public static boolean hasAspect() {
        return ajc$perSingletonInstance != null;
    }

    @Pointcut("execution(@com.seven.movie.commonservice.permission.PermissionCheck * *(..))")
    public final void methodAnnotated() {
    }

    public PermissionAspect() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(PermissionComponent.PERMISSION_CHECK);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.PERMISSION_CHECK)");
        this.permissionCheck = (PermissionCheckService) convertServiceForUri;
    }

    @Around("methodAnnotated()")
    public final void aroundJoinPointPermissionCheck(@NotNull ProceedingJoinPoint proceedingJoinPoint) {
        Intrinsics.checkNotNullParameter(proceedingJoinPoint, "jointPointcut");
        Signature signature = proceedingJoinPoint.getSignature();
        if (signature != null) {
            Method method = ((MethodSignature) signature).getMethod();
            Intrinsics.checkNotNullExpressionValue(method, "methodSignature.method");
            int[] obtainPermission = this.userPermission.obtainPermission(checkAnnotationParams(method));
            Context ajc$inlineAccessMethod$com_seven_movie_commonservice_permission_PermissionAspect$com_seven_movie_commonservice_permission_PermissionAspect$checkMethodParams = checkMethodParams(proceedingJoinPoint.getArgs());
            if (((obtainPermission.length == 0 ? 1 : 0) ^ 1) != 0 && executePermissionCheck(ajc$inlineAccessMethod$com_seven_movie_commonservice_permission_PermissionAspect$com_seven_movie_commonservice_permission_PermissionAspect$checkMethodParams, obtainPermission)) {
                proceedingJoinPoint.proceed();
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.aspectj.lang.reflect.MethodSignature");
    }

    private final int[] checkAnnotationParams(Method method) {
        if (method.isAnnotationPresent(PermissionCheck.class)) {
            PermissionCheck permissionCheck = (PermissionCheck) method.getAnnotation(PermissionCheck.class);
            if (permissionCheck != null) {
                return permissionCheck.value();
            }
        }
        return new int[null];
    }

    private final Activity checkMethodParams(Object[] objArr) {
        if (objArr != null) {
            if (((objArr.length == 0 ? 1 : 0) ^ 1) != 0) {
                for (Object obj : objArr) {
                    if (obj instanceof Activity) {
                        return (Activity) obj;
                    }
                }
            }
        }
        return null;
    }

    private final boolean executePermissionCheck(Context context, int[] iArr) {
        int length = iArr.length;
        int i = 0;
        while (i < length) {
            int i2 = iArr[i];
            if (checkPermission(context, i2)) {
                i++;
            } else {
                context = new StringBuilder();
                context.append("permission ");
                context.append(i2);
                context.append(" is not allowed");
                Log.e(TAG, context.toString());
                return false;
            }
        }
        return true;
    }

    private final boolean checkPermission(Context context, int i) {
        return this.permissionCheck.checkPermission(context, i);
    }
}
