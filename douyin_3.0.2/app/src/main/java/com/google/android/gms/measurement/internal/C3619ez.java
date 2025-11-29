package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C2793aa;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ez */
/* loaded from: classes.dex */
public final class C3619ez<V> extends FutureTask<V> implements Comparable<C3619ez> {

    /* renamed from: a */
    final boolean f20906a;

    /* renamed from: b */
    private final long f20907b;

    /* renamed from: c */
    private final String f20908c;

    /* renamed from: d */
    private final /* synthetic */ C3618ey f20909d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3619ez(C3618ey eyVar, Callable<V> callable, boolean z, String str) {
        super(callable);
        AtomicLong atomicLong;
        this.f20909d = eyVar;
        C2793aa.m19050a(str);
        atomicLong = C3618ey.f20896j;
        this.f20907b = atomicLong.getAndIncrement();
        this.f20908c = str;
        this.f20906a = z;
        if (this.f20907b == Long.MAX_VALUE) {
            eyVar.mo15690D_().m16450J_().m16429a("Tasks index overflow");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3619ez(C3618ey eyVar, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        AtomicLong atomicLong;
        this.f20909d = eyVar;
        C2793aa.m19050a(str);
        atomicLong = C3618ey.f20896j;
        this.f20907b = atomicLong.getAndIncrement();
        this.f20908c = str;
        this.f20906a = false;
        if (this.f20907b == Long.MAX_VALUE) {
            eyVar.mo15690D_().m16450J_().m16429a("Tasks index overflow");
        }
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.f20909d.mo15690D_().m16450J_().m16428a(this.f20908c, th);
        if (th instanceof C3617ex) {
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(@NonNull C3619ez ezVar) {
        C3619ez ezVar2 = ezVar;
        boolean z = this.f20906a;
        if (z != ezVar2.f20906a) {
            return z ? -1 : 1;
        }
        long j = this.f20907b;
        long j2 = ezVar2.f20907b;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.f20909d.mo15690D_().m16438c().m16428a("Two tasks share the same index. index", Long.valueOf(this.f20907b));
        return 0;
    }
}
