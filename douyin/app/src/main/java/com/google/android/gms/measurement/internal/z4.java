package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.a0;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z4<V> extends FutureTask<V> implements Comparable<z4> {
    private final long o0;
    final boolean p0;
    private final String q0;
    private final /* synthetic */ y4 r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(y4 y4Var, Callable<V> callable, boolean z, String str) {
        super(callable);
        AtomicLong atomicLong;
        this.r0 = y4Var;
        a0.a(str);
        atomicLong = y4.l;
        this.o0 = atomicLong.getAndIncrement();
        this.q0 = str;
        this.p0 = z;
        if (this.o0 == Long.MAX_VALUE) {
            y4Var.b().u().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(@NonNull z4 z4Var) {
        z4 z4Var2 = z4Var;
        boolean z = this.p0;
        if (z != z4Var2.p0) {
            return z ? -1 : 1;
        }
        long j = this.o0;
        long j2 = z4Var2.o0;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.r0.b().v().a("Two tasks share the same index. index", Long.valueOf(this.o0));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.r0.b().u().a(this.q0, th);
        if (th instanceof x4) {
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(y4 y4Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        AtomicLong atomicLong;
        this.r0 = y4Var;
        a0.a(str);
        atomicLong = y4.l;
        this.o0 = atomicLong.getAndIncrement();
        this.q0 = str;
        this.p0 = false;
        if (this.o0 == Long.MAX_VALUE) {
            y4Var.b().u().a("Tasks index overflow");
        }
    }
}
