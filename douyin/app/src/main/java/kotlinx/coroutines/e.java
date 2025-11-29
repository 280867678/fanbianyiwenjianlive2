package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Builders.kt */
/* loaded from: classes2.dex */
public final class e<T> extends a<T> {
    private final Thread r0;
    private final m1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull CoroutineContext parentContext, @NotNull Thread blockedThread, @Nullable m1 m1Var) {
        super(parentContext, true);
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        Intrinsics.checkParameterIsNotNull(blockedThread, "blockedThread");
        this.r0 = blockedThread;
        this.s0 = m1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T A() {
        n3 b2 = o3.b();
        if (b2 != null) {
            b2.a();
        }
        try {
            m1 m1Var = this.s0;
            b0 b0Var = null;
            if (m1Var != null) {
                m1.b(m1Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                m1 m1Var2 = this.s0;
                long f0 = m1Var2 != null ? m1Var2.f0() : Long.MAX_VALUE;
                if (Q()) {
                    m1 m1Var3 = this.s0;
                    if (m1Var3 != null) {
                        m1.a(m1Var3, false, 1, null);
                    }
                    T t = (T) l2.b(q());
                    if (t instanceof b0) {
                        b0Var = t;
                    }
                    b0 b0Var2 = b0Var;
                    if (b0Var2 == null) {
                        return t;
                    }
                    throw b0Var2.f9837a;
                }
                n3 b3 = o3.b();
                if (b3 != null) {
                    b3.a(this, f0);
                } else {
                    LockSupport.parkNanos(this, f0);
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            e((Throwable) interruptedException);
            throw interruptedException;
        } finally {
            n3 b4 = o3.b();
            if (b4 != null) {
                b4.e();
            }
        }
    }

    @Override // kotlinx.coroutines.k2
    protected void a(@Nullable Object obj, int i) {
        if (!Intrinsics.areEqual(Thread.currentThread(), this.r0)) {
            LockSupport.unpark(this.r0);
        }
    }

    @Override // kotlinx.coroutines.k2
    protected boolean s() {
        return true;
    }
}
