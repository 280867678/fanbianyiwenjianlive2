package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
final class h1 implements i1 {
    private final Future<?> o0;

    public h1(@NotNull Future<?> future) {
        Intrinsics.checkParameterIsNotNull(future, "future");
        this.o0 = future;
    }

    @Override // kotlinx.coroutines.i1
    public void b() {
        this.o0.cancel(false);
    }

    @NotNull
    public String toString() {
        return "DisposableFutureHandle[" + this.o0 + ']';
    }
}
