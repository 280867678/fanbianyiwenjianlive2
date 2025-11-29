package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
public final class v1 {
    @JvmName(name = "from")
    @NotNull
    public static final s1 a(@NotNull ExecutorService asCoroutineDispatcher) {
        Intrinsics.checkParameterIsNotNull(asCoroutineDispatcher, "$this$asCoroutineDispatcher");
        return new u1(asCoroutineDispatcher);
    }

    @JvmName(name = "from")
    @NotNull
    public static final k0 a(@NotNull Executor asCoroutineDispatcher) {
        k0 k0Var;
        Intrinsics.checkParameterIsNotNull(asCoroutineDispatcher, "$this$asCoroutineDispatcher");
        e1 e1Var = (e1) (!(asCoroutineDispatcher instanceof e1) ? null : asCoroutineDispatcher);
        return (e1Var == null || (k0Var = e1Var.o0) == null) ? new u1(asCoroutineDispatcher) : k0Var;
    }

    @NotNull
    public static final Executor a(@NotNull k0 asExecutor) {
        Executor b0;
        Intrinsics.checkParameterIsNotNull(asExecutor, "$this$asExecutor");
        s1 s1Var = (s1) (!(asExecutor instanceof s1) ? null : asExecutor);
        return (s1Var == null || (b0 = s1Var.b0()) == null) ? new e1(asExecutor) : b0;
    }
}
