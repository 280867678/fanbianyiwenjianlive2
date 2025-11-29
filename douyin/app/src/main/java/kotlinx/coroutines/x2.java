package kotlinx.coroutines;

import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.f0;
import kotlinx.coroutines.internal.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResumeMode.kt */
/* loaded from: classes2.dex */
public final class x2 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f10276a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f10277b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f10278c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f10279d = 3;
    public static final int e = 4;

    @PublishedApi
    public static /* synthetic */ void a() {
    }

    public static final <T> void a(@NotNull Continuation<? super T> resumeMode, T t, int i) {
        Intrinsics.checkParameterIsNotNull(resumeMode, "$this$resumeMode");
        if (i == 0) {
            Result.Companion companion = Result.Companion;
            resumeMode.resumeWith(Result.m22constructorimpl(t));
        } else if (i == 1) {
            c1.a(resumeMode, t);
        } else if (i == 2) {
            c1.b(resumeMode, t);
        } else if (i == 3) {
            a1 a1Var = (a1) resumeMode;
            CoroutineContext context = a1Var.getContext();
            Object b2 = f0.b(context, a1Var.t0);
            try {
                Continuation<T> continuation = a1Var.v0;
                Result.Companion companion2 = Result.Companion;
                continuation.resumeWith(Result.m22constructorimpl(t));
                Unit unit = Unit.INSTANCE;
            } finally {
                f0.a(context, b2);
            }
        } else if (i != 4) {
            throw new IllegalStateException(("Invalid mode " + i).toString());
        }
    }

    public static final boolean a(int i) {
        return i == 1;
    }

    @PublishedApi
    public static /* synthetic */ void b() {
    }

    public static final <T> void b(@NotNull Continuation<? super T> resumeWithExceptionMode, @NotNull Throwable exception, int i) {
        Intrinsics.checkParameterIsNotNull(resumeWithExceptionMode, "$this$resumeWithExceptionMode");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (i == 0) {
            Result.Companion companion = Result.Companion;
            resumeWithExceptionMode.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(exception)));
        } else if (i == 1) {
            c1.a((Continuation) resumeWithExceptionMode, exception);
        } else if (i == 2) {
            c1.b((Continuation) resumeWithExceptionMode, exception);
        } else if (i == 3) {
            a1 a1Var = (a1) resumeWithExceptionMode;
            CoroutineContext context = a1Var.getContext();
            Object b2 = f0.b(context, a1Var.t0);
            try {
                Continuation<T> continuation = a1Var.v0;
                Result.Companion companion2 = Result.Companion;
                continuation.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(exception, continuation))));
                Unit unit = Unit.INSTANCE;
            } finally {
                f0.a(context, b2);
            }
        } else if (i != 4) {
            throw new IllegalStateException(("Invalid mode " + i).toString());
        }
    }

    public static final boolean b(int i) {
        return i == 0 || i == 1;
    }

    @PublishedApi
    public static /* synthetic */ void c() {
    }

    @PublishedApi
    public static /* synthetic */ void d() {
    }

    @PublishedApi
    public static /* synthetic */ void e() {
    }

    public static final <T> void a(@NotNull Continuation<? super T> resumeUninterceptedWithExceptionMode, @NotNull Throwable exception, int i) {
        Continuation intercepted;
        Continuation intercepted2;
        Intrinsics.checkParameterIsNotNull(resumeUninterceptedWithExceptionMode, "$this$resumeUninterceptedWithExceptionMode");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (i == 0) {
            intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(resumeUninterceptedWithExceptionMode);
            Result.Companion companion = Result.Companion;
            intercepted.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(exception)));
        } else if (i == 1) {
            intercepted2 = IntrinsicsKt__IntrinsicsJvmKt.intercepted(resumeUninterceptedWithExceptionMode);
            c1.a(intercepted2, exception);
        } else if (i == 2) {
            Result.Companion companion2 = Result.Companion;
            resumeUninterceptedWithExceptionMode.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(exception)));
        } else if (i == 3) {
            CoroutineContext context = resumeUninterceptedWithExceptionMode.getContext();
            Object b2 = f0.b(context, null);
            try {
                Result.Companion companion3 = Result.Companion;
                resumeUninterceptedWithExceptionMode.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(exception)));
                Unit unit = Unit.INSTANCE;
            } finally {
                f0.a(context, b2);
            }
        } else if (i != 4) {
            throw new IllegalStateException(("Invalid mode " + i).toString());
        }
    }

    public static final <T> void b(@NotNull Continuation<? super T> resumeUninterceptedMode, T t, int i) {
        Continuation intercepted;
        Continuation intercepted2;
        Intrinsics.checkParameterIsNotNull(resumeUninterceptedMode, "$this$resumeUninterceptedMode");
        if (i == 0) {
            intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(resumeUninterceptedMode);
            Result.Companion companion = Result.Companion;
            intercepted.resumeWith(Result.m22constructorimpl(t));
        } else if (i == 1) {
            intercepted2 = IntrinsicsKt__IntrinsicsJvmKt.intercepted(resumeUninterceptedMode);
            c1.a(intercepted2, t);
        } else if (i == 2) {
            Result.Companion companion2 = Result.Companion;
            resumeUninterceptedMode.resumeWith(Result.m22constructorimpl(t));
        } else if (i == 3) {
            CoroutineContext context = resumeUninterceptedMode.getContext();
            Object b2 = f0.b(context, null);
            try {
                Result.Companion companion3 = Result.Companion;
                resumeUninterceptedMode.resumeWith(Result.m22constructorimpl(t));
                Unit unit = Unit.INSTANCE;
            } finally {
                f0.a(context, b2);
            }
        } else if (i != 4) {
            throw new IllegalStateException(("Invalid mode " + i).toString());
        }
    }
}
