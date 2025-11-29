package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.kt */
/* loaded from: classes2.dex */
public final class f extends n1 {
    @NotNull
    private final Thread t0;

    public f(@NotNull Thread thread) {
        Intrinsics.checkParameterIsNotNull(thread, "thread");
        this.t0 = thread;
    }

    @Override // kotlinx.coroutines.o1
    @NotNull
    protected Thread i0() {
        return this.t0;
    }
}
