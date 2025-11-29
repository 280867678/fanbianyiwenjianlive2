package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Functions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"kotlinx/coroutines/JobKt__FutureKt", "kotlinx/coroutines/JobKt__JobKt"}, m3935k = 4, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.cg */
/* loaded from: classes2.dex */
public final class C5981cg {
    @Nullable
    /* renamed from: a */
    public static final Object m3664a(@NotNull Job cdVar, @NotNull Continuation<? super Unit> continuation) {
        return C6070ci.m3091a(cdVar, continuation);
    }

    @NotNull
    /* renamed from: a */
    public static final CompletableJob m3673a(@Nullable Job cdVar) {
        return C6070ci.m3099a(cdVar);
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3674a(@NotNull Functions<Unit> function0) {
        return C6070ci.m3100a(function0);
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3665a(@NotNull Job cdVar, @NotNull Future<?> future) {
        return Future.m3650a(cdVar, future);
    }

    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3663a(@NotNull Job cdVar, @NotNull DisposableHandle biVar) {
        return C6070ci.m3090a(cdVar, biVar);
    }

    /* renamed from: a */
    public static final void m3676a(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        C6070ci.m3102a(coroutineContext, cancellationException);
    }

    /* renamed from: a */
    public static final void m3671a(@NotNull Job cdVar, @NotNull String str, @Nullable Throwable th) {
        C6070ci.m3097a(cdVar, str, th);
    }

    /* renamed from: a */
    public static final void m3667a(@NotNull Job cdVar, @Nullable CancellationException cancellationException) {
        C6070ci.m3093a(cdVar, cancellationException);
    }

    /* renamed from: a */
    public static final void m3662a(@NotNull CancellableContinuation<?> nVar, @NotNull Future<?> future) {
        Future.m3649a(nVar, future);
    }

    /* renamed from: a */
    public static final boolean m3679a(@NotNull CoroutineContext coroutineContext) {
        return C6070ci.m3105a(coroutineContext);
    }

    /* renamed from: b */
    public static final void m3658b(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        C6070ci.m3086b(coroutineContext, cancellationException);
    }

    /* renamed from: d */
    public static final void m3652d(@NotNull CoroutineContext coroutineContext) {
        C6070ci.m3082c(coroutineContext);
    }

    /* renamed from: d */
    public static final void m3651d(@NotNull Job cdVar) {
        C6070ci.m3079d(cdVar);
    }
}
