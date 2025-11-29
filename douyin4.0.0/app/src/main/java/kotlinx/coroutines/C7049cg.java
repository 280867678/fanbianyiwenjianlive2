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

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"kotlinx/coroutines/JobKt__FutureKt", "kotlinx/coroutines/JobKt__JobKt"}, m3939k = 4, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.cg */
/* loaded from: classes2.dex */
public final class C7049cg {
    @Nullable
    /* renamed from: a */
    public static final Object m3663a(@NotNull Job cdVar, @NotNull Continuation<? super Unit> continuation) {
        return C7138ci.m3090a(cdVar, continuation);
    }

    @NotNull
    /* renamed from: a */
    public static final CompletableJob m3672a(@Nullable Job cdVar) {
        return C7138ci.m3098a(cdVar);
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3673a(@NotNull Functions<Unit> function0) {
        return C7138ci.m3099a(function0);
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3664a(@NotNull Job cdVar, @NotNull Future<?> future) {
        return Future.m3649a(cdVar, future);
    }

    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3662a(@NotNull Job cdVar, @NotNull DisposableHandle biVar) {
        return C7138ci.m3089a(cdVar, biVar);
    }

    /* renamed from: a */
    public static final void m3675a(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        C7138ci.m3101a(coroutineContext, cancellationException);
    }

    /* renamed from: a */
    public static final void m3670a(@NotNull Job cdVar, @NotNull String str, @Nullable Throwable th) {
        C7138ci.m3096a(cdVar, str, th);
    }

    /* renamed from: a */
    public static final void m3666a(@NotNull Job cdVar, @Nullable CancellationException cancellationException) {
        C7138ci.m3092a(cdVar, cancellationException);
    }

    /* renamed from: a */
    public static final void m3661a(@NotNull CancellableContinuation<?> nVar, @NotNull Future<?> future) {
        Future.m3648a(nVar, future);
    }

    /* renamed from: a */
    public static final boolean m3678a(@NotNull CoroutineContext coroutineContext) {
        return C7138ci.m3104a(coroutineContext);
    }

    /* renamed from: b */
    public static final void m3657b(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        C7138ci.m3085b(coroutineContext, cancellationException);
    }

    /* renamed from: d */
    public static final void m3651d(@NotNull CoroutineContext coroutineContext) {
        C7138ci.m3081c(coroutineContext);
    }

    /* renamed from: d */
    public static final void m3650d(@NotNull Job cdVar) {
        C7138ci.m3078d(cdVar);
    }
}
