package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.a;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.i;

/* compiled from: EventLoop.common.kt */
/* loaded from: classes2.dex */
public abstract class m1 extends k0 {
    private long o0;
    private boolean p0;
    private a<d1<?>> q0;

    public static /* synthetic */ void b(m1 m1Var, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            m1Var.d(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    private final long e(boolean z) {
        if (z) {
            return i.h0;
        }
        return 1L;
    }

    public final void a(@NotNull d1<?> task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        a<d1<?>> aVar = this.q0;
        if (aVar == null) {
            aVar = new a<>();
            this.q0 = aVar;
        }
        aVar.a(task);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long b0() {
        a<d1<?>> aVar = this.q0;
        return (aVar == null || aVar.b()) ? Long.MAX_VALUE : 0L;
    }

    public final void c(boolean z) {
        this.o0 -= e(z);
        if (this.o0 <= 0) {
            if (s0.a()) {
                if (!(this.o0 == 0)) {
                    throw new AssertionError();
                }
            }
            if (this.p0) {
                shutdown();
            }
        }
    }

    protected boolean c0() {
        return e0();
    }

    public final void d(boolean z) {
        this.o0 += e(z);
        if (!z) {
            this.p0 = true;
        }
    }

    public final boolean d0() {
        return this.o0 >= e(true);
    }

    public final boolean e0() {
        a<d1<?>> aVar = this.q0;
        if (aVar != null) {
            return aVar.b();
        }
        return true;
    }

    public long f0() {
        if (!g0()) {
            return Long.MAX_VALUE;
        }
        return b0();
    }

    public final boolean g0() {
        d1<?> c2;
        a<d1<?>> aVar = this.q0;
        if (aVar == null || (c2 = aVar.c()) == null) {
            return false;
        }
        c2.run();
        return true;
    }

    public boolean h0() {
        return false;
    }

    public final boolean isActive() {
        return this.o0 > 0;
    }

    protected void shutdown() {
    }

    public static /* synthetic */ void a(m1 m1Var, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            m1Var.c(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
    }
}
