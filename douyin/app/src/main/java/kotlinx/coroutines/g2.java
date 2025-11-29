package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public final class g2 {
    @InternalCoroutinesApi
    @NotNull
    public static final i1 a(@NotNull Function0<Unit> function0) {
        return i2.a(function0);
    }

    public static final void c(@NotNull CoroutineContext coroutineContext) {
        i2.c(coroutineContext);
    }

    public static final boolean d(@NotNull CoroutineContext coroutineContext) {
        return i2.d(coroutineContext);
    }

    @NotNull
    public static final a0 a(@Nullable d2 d2Var) {
        return i2.a(d2Var);
    }

    public static final void c(@NotNull d2 d2Var) {
        i2.c(d2Var);
    }

    public static final void b(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        i2.b(coroutineContext, cancellationException);
    }

    public static final void a(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        i2.a(coroutineContext, cancellationException);
    }

    public static final void a(@NotNull d2 d2Var, @NotNull String str, @Nullable Throwable th) {
        i2.a(d2Var, str, th);
    }

    @Nullable
    public static final Object a(@NotNull d2 d2Var, @NotNull Continuation<? super Unit> continuation) {
        return i2.a(d2Var, continuation);
    }

    public static final void a(@NotNull d2 d2Var, @Nullable CancellationException cancellationException) {
        i2.a(d2Var, cancellationException);
    }

    public static final void a(@NotNull n<?> nVar, @NotNull Future<?> future) {
        h2.a(nVar, future);
    }

    @InternalCoroutinesApi
    @NotNull
    public static final i1 a(@NotNull d2 d2Var, @NotNull Future<?> future) {
        return h2.a(d2Var, future);
    }

    @NotNull
    public static final i1 a(@NotNull d2 d2Var, @NotNull i1 i1Var) {
        return i2.a(d2Var, i1Var);
    }
}
