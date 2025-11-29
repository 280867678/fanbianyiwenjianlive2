package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
final class z2 implements Runnable {
    private final k0 o0;
    private final n<Unit> p0;

    /* JADX WARN: Multi-variable type inference failed */
    public z2(@NotNull k0 dispatcher, @NotNull n<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(dispatcher, "dispatcher");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        this.o0 = dispatcher;
        this.p0 = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.p0.a(this.o0, (k0) Unit.INSTANCE);
    }
}
