package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatcher.kt */
@InternalCoroutinesApi
/* loaded from: classes2.dex */
public class c extends s1 {
    private CoroutineScheduler o0;
    private final int p0;
    private final int q0;
    private final long r0;
    private final String s0;

    public /* synthetic */ c(int i, int i2, long j, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, j, (i3 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    private final CoroutineScheduler e0() {
        return new CoroutineScheduler(this.p0, this.q0, this.r0, this.s0);
    }

    @Override // kotlinx.coroutines.k0
    public void a(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        try {
            CoroutineScheduler.a(this.o0, block, null, false, 6, null);
        } catch (RejectedExecutionException unused) {
            u0.A0.a(context, block);
        }
    }

    @Override // kotlinx.coroutines.k0
    public void b(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        try {
            CoroutineScheduler.a(this.o0, block, null, true, 2, null);
        } catch (RejectedExecutionException unused) {
            u0.A0.b(context, block);
        }
    }

    @Override // kotlinx.coroutines.s1
    @NotNull
    public Executor b0() {
        return this.o0;
    }

    public final void c0() {
        d0();
    }

    @Override // kotlinx.coroutines.s1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.o0.close();
    }

    public final synchronized void d0() {
        this.o0.m(1000L);
        this.o0 = e0();
    }

    @NotNull
    public final k0 h(int i) {
        if (i > 0) {
            return new e(this, i, TaskMode.PROBABLY_BLOCKING);
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but have " + i).toString());
    }

    @NotNull
    public final k0 i(int i) {
        boolean z = true;
        if (i > 0) {
            if (i > this.p0) {
                z = false;
            }
            if (z) {
                return new e(this, i, TaskMode.NON_BLOCKING);
            }
            throw new IllegalArgumentException(("Expected parallelism level lesser than core pool size (" + this.p0 + "), but have " + i).toString());
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but have " + i).toString());
    }

    public final synchronized void m(long j) {
        this.o0.m(j);
    }

    @Override // kotlinx.coroutines.k0
    @NotNull
    public String toString() {
        return super.toString() + "[scheduler = " + this.o0 + ']';
    }

    public c(int i, int i2, long j, @NotNull String schedulerName) {
        Intrinsics.checkParameterIsNotNull(schedulerName, "schedulerName");
        this.p0 = i;
        this.q0 = i2;
        this.r0 = j;
        this.s0 = schedulerName;
        this.o0 = e0();
    }

    public static /* synthetic */ k0 a(c cVar, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = k.f10248d;
            }
            return cVar.h(i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: blocking");
    }

    public /* synthetic */ c(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? k.e : i, (i3 & 2) != 0 ? k.f : i2, (i3 & 4) != 0 ? k.f10245a : str);
    }

    public final void a(@NotNull Runnable block, @NotNull i context, boolean z) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Intrinsics.checkParameterIsNotNull(context, "context");
        try {
            this.o0.a(block, context, z);
        } catch (RejectedExecutionException unused) {
            u0.A0.a(this.o0.a(block, context));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(int i, int i2, @NotNull String schedulerName) {
        this(i, i2, k.g, schedulerName);
        Intrinsics.checkParameterIsNotNull(schedulerName, "schedulerName");
    }

    public /* synthetic */ c(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? k.e : i, (i3 & 2) != 0 ? k.f : i2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility for Ktor 1.0-beta")
    public /* synthetic */ c(int i, int i2) {
        this(i, i2, k.g, null, 8, null);
    }
}
