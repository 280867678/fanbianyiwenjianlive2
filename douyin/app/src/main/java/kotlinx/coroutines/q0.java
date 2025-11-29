package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.g;
import kotlinx.coroutines.internal.v;
import kotlinx.coroutines.u3.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineScope.kt */
/* loaded from: classes2.dex */
public final class q0 {
    @NotNull
    public static final p0 a(@NotNull p0 plus, @NotNull CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(plus, "$this$plus");
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new g(plus.f().plus(context));
    }

    public static final boolean b(@NotNull p0 isActive) {
        Intrinsics.checkParameterIsNotNull(isActive, "$this$isActive");
        d2 d2Var = (d2) isActive.f().get(d2.y);
        if (d2Var != null) {
            return d2Var.isActive();
        }
        return true;
    }

    public static /* synthetic */ void c(p0 p0Var) {
    }

    @NotNull
    public static final p0 a() {
        return new g(h3.a((d2) null, 1, (Object) null).plus(f1.g()));
    }

    @Nullable
    public static final <R> Object a(@NotNull Function2<? super p0, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        Object coroutine_suspended;
        v vVar = new v(continuation.getContext(), continuation);
        Object a2 = b.a((a) vVar, vVar, (Function2<? super v, ? super Continuation<? super T>, ? extends Object>) function2);
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (a2 == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return a2;
    }

    @NotNull
    public static final p0 a(@NotNull CoroutineContext context) {
        a0 a2;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (context.get(d2.y) == null) {
            a2 = i2.a((d2) null, 1, (Object) null);
            context = context.plus(a2);
        }
        return new g(context);
    }

    public static /* synthetic */ void a(p0 p0Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        a(p0Var, cancellationException);
    }

    public static final void a(@NotNull p0 cancel, @Nullable CancellationException cancellationException) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        d2 d2Var = (d2) cancel.f().get(d2.y);
        if (d2Var != null) {
            d2Var.a(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + cancel).toString());
    }

    public static final void a(@NotNull p0 cancel, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        Intrinsics.checkParameterIsNotNull(message, "message");
        a(cancel, r1.a(message, th));
    }

    public static /* synthetic */ void a(p0 p0Var, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        a(p0Var, str, th);
    }

    public static final void a(@NotNull p0 ensureActive) {
        Intrinsics.checkParameterIsNotNull(ensureActive, "$this$ensureActive");
        g2.c(ensureActive.f());
    }
}
