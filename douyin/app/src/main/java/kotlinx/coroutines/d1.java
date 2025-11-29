package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.f0;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.scheduling.h;
import kotlinx.coroutines.scheduling.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Dispatched.kt */
/* loaded from: classes2.dex */
public abstract class d1<T> extends h {
    @JvmField
    public int q0;

    public d1(int i) {
        this.q0 = i;
    }

    public void a(@Nullable Object obj, @NotNull Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
    }

    public final void a(@Nullable Throwable th, @Nullable Throwable th2) {
        if (th != null || th2 != null) {
            if (!(th == null || th2 == null)) {
                ExceptionsKt__ExceptionsKt.addSuppressed(th, th2);
            }
            if (th == null) {
                th = th2;
            }
            String str = "Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers";
            if (th == null) {
                Intrinsics.throwNpe();
            }
            m0.a(c().getContext(), new CoroutinesInternalError(str, th));
        }
    }

    @Nullable
    public final Throwable b(@Nullable Object obj) {
        if (!(obj instanceof b0)) {
            obj = null;
        }
        b0 b0Var = (b0) obj;
        if (b0Var != null) {
            return b0Var.f9837a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T c(@Nullable Object obj) {
        return obj;
    }

    @NotNull
    public abstract Continuation<T> c();

    @Nullable
    public abstract Object d();

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        i iVar = this.p0;
        try {
            Continuation<T> c2 = c();
            if (c2 != null) {
                a1 a1Var = (a1) c2;
                Continuation<T> continuation = a1Var.v0;
                CoroutineContext context = continuation.getContext();
                Object d2 = d();
                Object b2 = f0.b(context, a1Var.t0);
                Throwable b3 = b(d2);
                d2 d2Var = x2.a(this.q0) ? (d2) context.get(d2.y) : null;
                if (b3 == null && d2Var != null && !d2Var.isActive()) {
                    CancellationException T = d2Var.T();
                    a(d2, T);
                    Result.Companion companion = Result.Companion;
                    continuation.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(T, continuation))));
                } else if (b3 != null) {
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(z.c(b3, continuation))));
                } else {
                    T c3 = c(d2);
                    Result.Companion companion3 = Result.Companion;
                    continuation.resumeWith(Result.m22constructorimpl(c3));
                }
                Unit unit = Unit.INSTANCE;
                f0.a(context, b2);
                try {
                    Result.Companion companion4 = Result.Companion;
                    iVar.Z();
                    obj2 = Result.m22constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion5 = Result.Companion;
                    obj2 = Result.m22constructorimpl(ResultKt.createFailure(th));
                }
                a((Throwable) null, Result.m25exceptionOrNullimpl(obj2));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.DispatchedContinuation<T>");
        } catch (Throwable th2) {
            try {
                Result.Companion companion6 = Result.Companion;
                iVar.Z();
                obj = Result.m22constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion7 = Result.Companion;
                obj = Result.m22constructorimpl(ResultKt.createFailure(th3));
            }
            a(th2, Result.m25exceptionOrNullimpl(obj));
        }
    }
}
