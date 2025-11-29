package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.f0;
import kotlinx.coroutines.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Dispatched.kt */
/* loaded from: classes2.dex */
public final class a1<T> extends d1<T> implements CoroutineStackFrame, Continuation<T> {
    @JvmField
    @Nullable
    public Object r0 = c1.b();
    @Nullable
    private final CoroutineStackFrame s0;
    @JvmField
    @NotNull
    public final Object t0;
    @JvmField
    @NotNull
    public final k0 u0;
    @JvmField
    @NotNull
    public final Continuation<T> v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a1(@NotNull k0 dispatcher, @NotNull Continuation<? super T> continuation) {
        super(0);
        Intrinsics.checkParameterIsNotNull(dispatcher, "dispatcher");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        this.u0 = dispatcher;
        this.v0 = continuation;
        Continuation<T> continuation2 = this.v0;
        this.s0 = (CoroutineStackFrame) (!(continuation2 instanceof CoroutineStackFrame) ? null : continuation2);
        this.t0 = f0.a(getContext());
    }

    public static /* synthetic */ void f() {
    }

    @Override // kotlinx.coroutines.d1
    @NotNull
    public Continuation<T> c() {
        return this;
    }

    public final void c(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        CoroutineContext context = this.v0.getContext();
        boolean z = false;
        b0 b0Var = new b0(exception, false, 2, null);
        if (this.u0.b(context)) {
            this.r0 = new b0(exception, false, 2, null);
            this.q0 = 1;
            this.u0.a(context, this);
            return;
        }
        m1 b2 = k3.f10217b.b();
        if (b2.d0()) {
            this.r0 = b0Var;
            this.q0 = 1;
            b2.a(this);
            return;
        }
        b2.d(true);
        try {
            d2 d2Var = (d2) getContext().get(d2.y);
            if (d2Var != null && !d2Var.isActive()) {
                CancellationException T = d2Var.T();
                Result.Companion companion = Result.Companion;
                resumeWith(Result.m22constructorimpl(ResultKt.createFailure(T)));
                z = true;
            }
            if (!z) {
                CoroutineContext context2 = getContext();
                Object b3 = f0.b(context2, this.t0);
                Continuation<T> continuation = this.v0;
                Result.Companion companion2 = Result.Companion;
                continuation.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(exception, continuation))));
                Unit unit = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
                f0.a(context2, b3);
                InlineMarker.finallyEnd(1);
            }
            do {
            } while (b2.g0());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                a(th, (Throwable) null);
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
    }

    @Override // kotlinx.coroutines.d1
    @Nullable
    public Object d() {
        Object obj = this.r0;
        if (s0.a()) {
            if (!(obj != c1.b())) {
                throw new AssertionError();
            }
        }
        this.r0 = c1.b();
        return obj;
    }

    public final void e(T t) {
        boolean z;
        if (this.u0.b(getContext())) {
            this.r0 = t;
            this.q0 = 1;
            this.u0.a(getContext(), this);
            return;
        }
        m1 b2 = k3.f10217b.b();
        if (b2.d0()) {
            this.r0 = t;
            this.q0 = 1;
            b2.a(this);
            return;
        }
        b2.d(true);
        try {
            d2 d2Var = (d2) getContext().get(d2.y);
            if (d2Var == null || d2Var.isActive()) {
                z = false;
            } else {
                CancellationException T = d2Var.T();
                Result.Companion companion = Result.Companion;
                resumeWith(Result.m22constructorimpl(ResultKt.createFailure(T)));
                z = true;
            }
            if (!z) {
                CoroutineContext context = getContext();
                Object b3 = f0.b(context, this.t0);
                Continuation<T> continuation = this.v0;
                Result.Companion companion2 = Result.Companion;
                continuation.resumeWith(Result.m22constructorimpl(t));
                Unit unit = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
                f0.a(context, b3);
                InlineMarker.finallyEnd(1);
            }
            do {
            } while (b2.g0());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                a(th, (Throwable) null);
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
    }

    public final void f(T t) {
        CoroutineContext context = getContext();
        Object b2 = f0.b(context, this.t0);
        try {
            Continuation<T> continuation = this.v0;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m22constructorimpl(t));
            Unit unit = Unit.INSTANCE;
        } finally {
            InlineMarker.finallyStart(1);
            f0.a(context, b2);
            InlineMarker.finallyEnd(1);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        return this.s0;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        return this.v0.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object obj) {
        CoroutineContext context = this.v0.getContext();
        Object a2 = c0.a(obj);
        if (this.u0.b(context)) {
            this.r0 = a2;
            this.q0 = 0;
            this.u0.a(context, this);
            return;
        }
        m1 b2 = k3.f10217b.b();
        if (b2.d0()) {
            this.r0 = a2;
            this.q0 = 0;
            b2.a(this);
            return;
        }
        b2.d(true);
        try {
            CoroutineContext context2 = getContext();
            Object b3 = f0.b(context2, this.t0);
            this.v0.resumeWith(obj);
            Unit unit = Unit.INSTANCE;
            f0.a(context2, b3);
            do {
            } while (b2.g0());
        } finally {
            try {
            } finally {
            }
        }
    }

    @NotNull
    public String toString() {
        return "DispatchedContinuation[" + this.u0 + ", " + t0.a((Continuation<?>) this.v0) + ']';
    }

    public final void d(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        CoroutineContext context = getContext();
        Object b2 = f0.b(context, this.t0);
        try {
            Continuation<T> continuation = this.v0;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(exception, continuation))));
            Unit unit = Unit.INSTANCE;
        } finally {
            InlineMarker.finallyStart(1);
            f0.a(context, b2);
            InlineMarker.finallyEnd(1);
        }
    }

    public final void d(T t) {
        CoroutineContext context = this.v0.getContext();
        this.r0 = t;
        this.q0 = 1;
        this.u0.b(context, this);
    }

    public final boolean e() {
        d2 d2Var = (d2) getContext().get(d2.y);
        if (d2Var == null || d2Var.isActive()) {
            return false;
        }
        CancellationException T = d2Var.T();
        Result.Companion companion = Result.Companion;
        resumeWith(Result.m22constructorimpl(ResultKt.createFailure(T)));
        return true;
    }
}
