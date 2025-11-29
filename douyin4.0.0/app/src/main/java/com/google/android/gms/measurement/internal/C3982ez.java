package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C3156aa;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ez */
/* loaded from: classes.dex */
public final class C3982ez<V> extends FutureTask<V> implements Comparable<C3982ez> {

    /* renamed from: a */
    final boolean f22932a;

    /* renamed from: b */
    private final long f22933b;

    /* renamed from: c */
    private final String f22934c;

    /* renamed from: d */
    private final /* synthetic */ C3981ey f22935d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3982ez(C3981ey eyVar, Callable<V> callable, boolean z, String str) {
        super(callable);
        AtomicLong atomicLong;
        this.f22935d = eyVar;
        C3156aa.m21635a(str);
        atomicLong = C3981ey.f22922j;
        this.f22933b = atomicLong.getAndIncrement();
        this.f22934c = str;
        this.f22932a = z;
        if (this.f22933b == Long.MAX_VALUE) {
            eyVar.mo18276C_().m19035I_().m19014a("Tasks index overflow");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3982ez(C3981ey eyVar, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        AtomicLong atomicLong;
        this.f22935d = eyVar;
        C3156aa.m21635a(str);
        atomicLong = C3981ey.f22922j;
        this.f22933b = atomicLong.getAndIncrement();
        this.f22934c = str;
        this.f22932a = false;
        if (this.f22933b == Long.MAX_VALUE) {
            eyVar.mo18276C_().m19035I_().m19014a("Tasks index overflow");
        }
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.f22935d.mo18276C_().m19035I_().m19013a(this.f22934c, th);
        if (th instanceof C3980ex) {
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(@NonNull C3982ez ezVar) {
        C3982ez ezVar2 = ezVar;
        boolean z = this.f22932a;
        if (z != ezVar2.f22932a) {
            return z ? -1 : 1;
        }
        long j = this.f22933b;
        long j2 = ezVar2.f22933b;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.f22935d.mo18276C_().m19023c().m19013a("Two tasks share the same index. index", Long.valueOf(this.f22933b));
        return 0;
    }
}
