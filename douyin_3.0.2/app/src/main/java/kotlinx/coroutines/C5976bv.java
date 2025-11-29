package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u0004*\u00020\u0005H\u0007¢\u0006\u0002\b\u0003\u001a\n\u0010\u0006\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0007"}, m3936d2 = {"asCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Ljava/util/concurrent/Executor;", "from", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Ljava/util/concurrent/ExecutorService;", "asExecutor", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bv */
/* loaded from: classes2.dex */
public final class C5976bv {
    @JvmName(name = "from")
    @NotNull
    /* renamed from: a */
    public static final ExecutorCoroutineDispatcher m3700a(@NotNull ExecutorService asCoroutineDispatcher) {
        Intrinsics.checkParameterIsNotNull(asCoroutineDispatcher, "$this$asCoroutineDispatcher");
        return new ExecutorCoroutineDispatcherImpl(asCoroutineDispatcher);
    }

    @JvmName(name = "from")
    @NotNull
    /* renamed from: a */
    public static final CoroutineDispatcher m3701a(@NotNull Executor asCoroutineDispatcher) {
        CoroutineDispatcher akVar;
        Intrinsics.checkParameterIsNotNull(asCoroutineDispatcher, "$this$asCoroutineDispatcher");
        DispatcherExecutor beVar = (DispatcherExecutor) (!(asCoroutineDispatcher instanceof DispatcherExecutor) ? null : asCoroutineDispatcher);
        return (beVar == null || (akVar = beVar.f31947a) == null) ? new ExecutorCoroutineDispatcherImpl(asCoroutineDispatcher) : akVar;
    }

    @NotNull
    /* renamed from: a */
    public static final Executor m3699a(@NotNull CoroutineDispatcher asExecutor) {
        Executor a;
        Intrinsics.checkParameterIsNotNull(asExecutor, "$this$asExecutor");
        ExecutorCoroutineDispatcher bsVar = (ExecutorCoroutineDispatcher) (!(asExecutor instanceof ExecutorCoroutineDispatcher) ? null : asExecutor);
        return (bsVar == null || (a = bsVar.mo1974a()) == null) ? new DispatcherExecutor(asExecutor) : a;
    }
}
