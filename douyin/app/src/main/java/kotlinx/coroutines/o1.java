package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n1;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.kt */
/* loaded from: classes2.dex */
public abstract class o1 extends m1 {
    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(long j, @NotNull n1.c delayedTask) {
        Intrinsics.checkParameterIsNotNull(delayedTask, "delayedTask");
        if (s0.a()) {
            if (!(this != u0.A0)) {
                throw new AssertionError();
            }
        }
        u0.A0.b(j, delayedTask);
    }

    @NotNull
    protected abstract Thread i0();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void j0() {
        Thread i0 = i0();
        if (Thread.currentThread() != i0) {
            n3 b2 = o3.b();
            if (b2 != null) {
                b2.a(i0);
            } else {
                LockSupport.unpark(i0);
            }
        }
    }
}
