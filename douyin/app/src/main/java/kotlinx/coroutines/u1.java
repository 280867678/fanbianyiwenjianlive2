package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
final class u1 extends t1 {
    @NotNull
    private final Executor p0;

    public u1(@NotNull Executor executor) {
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        this.p0 = executor;
        c0();
    }

    @Override // kotlinx.coroutines.s1
    @NotNull
    public Executor b0() {
        return this.p0;
    }
}
