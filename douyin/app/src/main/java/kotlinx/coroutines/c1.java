package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.f0;
import kotlinx.coroutines.internal.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatched.kt */
/* loaded from: classes2.dex */
public final class c1 {

    /* renamed from: a */
    private static final a0 f9840a = new a0("UNDEFINED");

    private static /* synthetic */ void a() {
    }

    public static final /* synthetic */ a0 b() {
        return f9840a;
    }

    public static final void c(@NotNull Continuation<?> resumeWithStackTrace, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeWithStackTrace, "$this$resumeWithStackTrace");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        Result.Companion companion = Result.Companion;
        resumeWithStackTrace.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(exception, resumeWithStackTrace))));
    }

    private static final boolean a(@NotNull a1<?> a1Var, Object obj, int i, boolean z, Function0<Unit> function0) {
        m1 b2 = k3.f10217b.b();
        if (z && b2.e0()) {
            return false;
        }
        if (b2.d0()) {
            a1Var.r0 = obj;
            a1Var.q0 = i;
            b2.a(a1Var);
            return true;
        }
        b2.d(true);
        try {
            function0.invoke();
            do {
            } while (b2.g0());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                a1Var.a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                b2.c(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        b2.c(true);
        InlineMarker.finallyEnd(1);
        return false;
    }

    public static final void b(@NotNull d1<?> d1Var, m1 m1Var, Function0<Unit> function0) {
        m1Var.d(true);
        try {
            function0.invoke();
            do {
            } while (m1Var.g0());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                d1Var.a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                m1Var.c(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        m1Var.c(true);
        InlineMarker.finallyEnd(1);
    }

    public static final <T> void b(@NotNull Continuation<? super T> resumeDirect, T t) {
        Intrinsics.checkParameterIsNotNull(resumeDirect, "$this$resumeDirect");
        if (resumeDirect instanceof a1) {
            Continuation<T> continuation = ((a1) resumeDirect).v0;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m22constructorimpl(t));
            return;
        }
        Result.Companion companion2 = Result.Companion;
        resumeDirect.resumeWith(Result.m22constructorimpl(t));
    }

    public static final <T> void b(@NotNull Continuation<? super T> resumeDirectWithException, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeDirectWithException, "$this$resumeDirectWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (resumeDirectWithException instanceof a1) {
            Continuation<T> continuation = ((a1) resumeDirectWithException).v0;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(exception, continuation))));
            return;
        }
        Result.Companion companion2 = Result.Companion;
        resumeDirectWithException.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(exception, resumeDirectWithException))));
    }

    private static final void a(@NotNull d1<?> d1Var) {
        m1 b2 = k3.f10217b.b();
        if (b2.d0()) {
            b2.a(d1Var);
            return;
        }
        b2.d(true);
        try {
            a(d1Var, d1Var.c(), 3);
            do {
            } while (b2.g0());
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final <T> void a(@NotNull Continuation<? super T> resumeCancellable, T t) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(resumeCancellable, "$this$resumeCancellable");
        if (resumeCancellable instanceof a1) {
            a1 a1Var = (a1) resumeCancellable;
            if (a1Var.u0.b(a1Var.getContext())) {
                a1Var.r0 = t;
                a1Var.q0 = 1;
                a1Var.u0.a(a1Var.getContext(), a1Var);
                return;
            }
            m1 b2 = k3.f10217b.b();
            if (b2.d0()) {
                a1Var.r0 = t;
                a1Var.q0 = 1;
                b2.a(a1Var);
                return;
            }
            b2.d(true);
            try {
                d2 d2Var = (d2) a1Var.getContext().get(d2.y);
                if (d2Var == null || d2Var.isActive()) {
                    z = false;
                } else {
                    CancellationException T = d2Var.T();
                    Result.Companion companion = Result.Companion;
                    a1Var.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(T)));
                    z = true;
                }
                if (!z) {
                    CoroutineContext context = a1Var.getContext();
                    Object b3 = f0.b(context, a1Var.t0);
                    Continuation<T> continuation = a1Var.v0;
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m22constructorimpl(t));
                    Unit unit = Unit.INSTANCE;
                    f0.a(context, b3);
                }
                do {
                } while (b2.g0());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        Result.Companion companion3 = Result.Companion;
        resumeCancellable.resumeWith(Result.m22constructorimpl(t));
    }

    public static final <T> void a(@NotNull Continuation<? super T> resumeCancellableWithException, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeCancellableWithException, "$this$resumeCancellableWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (resumeCancellableWithException instanceof a1) {
            a1 a1Var = (a1) resumeCancellableWithException;
            CoroutineContext context = a1Var.v0.getContext();
            boolean z = false;
            b0 b0Var = new b0(exception, false, 2, null);
            if (a1Var.u0.b(context)) {
                a1Var.r0 = new b0(exception, false, 2, null);
                a1Var.q0 = 1;
                a1Var.u0.a(context, a1Var);
                return;
            }
            m1 b2 = k3.f10217b.b();
            if (b2.d0()) {
                a1Var.r0 = b0Var;
                a1Var.q0 = 1;
                b2.a(a1Var);
                return;
            }
            b2.d(true);
            try {
                d2 d2Var = (d2) a1Var.getContext().get(d2.y);
                if (d2Var != null && !d2Var.isActive()) {
                    CancellationException T = d2Var.T();
                    Result.Companion companion = Result.Companion;
                    a1Var.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(T)));
                    z = true;
                }
                if (!z) {
                    CoroutineContext context2 = a1Var.getContext();
                    Object b3 = f0.b(context2, a1Var.t0);
                    Continuation<T> continuation = a1Var.v0;
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(exception, continuation))));
                    Unit unit = Unit.INSTANCE;
                    f0.a(context2, b3);
                }
                do {
                } while (b2.g0());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        Result.Companion companion3 = Result.Companion;
        resumeCancellableWithException.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(exception, resumeCancellableWithException))));
    }

    public static final boolean a(@NotNull a1<? super Unit> yieldUndispatched) {
        Intrinsics.checkParameterIsNotNull(yieldUndispatched, "$this$yieldUndispatched");
        Unit unit = Unit.INSTANCE;
        m1 b2 = k3.f10217b.b();
        if (b2.e0()) {
            return false;
        }
        if (b2.d0()) {
            yieldUndispatched.r0 = unit;
            yieldUndispatched.q0 = 1;
            b2.a(yieldUndispatched);
            return true;
        }
        b2.d(true);
        try {
            yieldUndispatched.run();
            do {
            } while (b2.g0());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }

    public static /* synthetic */ void a(d1 d1Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        a(d1Var, i);
    }

    public static final <T> void a(@NotNull d1<? super T> dispatch, int i) {
        Intrinsics.checkParameterIsNotNull(dispatch, "$this$dispatch");
        Continuation<? super T> c2 = dispatch.c();
        if (!x2.b(i) || !(c2 instanceof a1) || x2.a(i) != x2.a(dispatch.q0)) {
            a(dispatch, c2, i);
            return;
        }
        k0 k0Var = ((a1) c2).u0;
        CoroutineContext context = c2.getContext();
        if (k0Var.b(context)) {
            k0Var.a(context, dispatch);
        } else {
            a(dispatch);
        }
    }

    public static final <T> void a(@NotNull d1<? super T> resume, @NotNull Continuation<? super T> delegate, int i) {
        Intrinsics.checkParameterIsNotNull(resume, "$this$resume");
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        Object d2 = resume.d();
        Throwable b2 = resume.b(d2);
        if (b2 != null) {
            if (!(delegate instanceof d1)) {
                b2 = z.c(b2, delegate);
            }
            x2.b((Continuation) delegate, b2, i);
            return;
        }
        x2.a(delegate, resume.c(d2), i);
    }

    static /* synthetic */ boolean a(a1 a1Var, Object obj, int i, boolean z, Function0 function0, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        m1 b2 = k3.f10217b.b();
        if (z && b2.e0()) {
            return false;
        }
        if (b2.d0()) {
            a1Var.r0 = obj;
            a1Var.q0 = i;
            b2.a(a1Var);
            return true;
        }
        b2.d(true);
        try {
            function0.invoke();
            do {
            } while (b2.g0());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                a1Var.a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                b2.c(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        b2.c(true);
        InlineMarker.finallyEnd(1);
        return false;
    }
}
