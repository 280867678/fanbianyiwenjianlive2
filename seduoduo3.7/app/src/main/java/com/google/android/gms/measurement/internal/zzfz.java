package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzm;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfz<V> extends FutureTask<V> implements Comparable<zzfz<V>> {

    /* renamed from: a */
    public final long f21510a;

    /* renamed from: b */
    public final boolean f21511b;

    /* renamed from: c */
    public final String f21512c;

    /* renamed from: d */
    public final /* synthetic */ zzfu f21513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfz(zzfu zzfuVar, Callable<V> callable, boolean z, String str) {
        super(zzm.m23014a().mo22924a(callable));
        AtomicLong atomicLong;
        this.f21513d = zzfuVar;
        Preconditions.m24858a(str);
        atomicLong = zzfu.f21486c;
        this.f21510a = atomicLong.getAndIncrement();
        this.f21512c = str;
        this.f21511b = z;
        if (this.f21510a == Long.MAX_VALUE) {
            zzfuVar.mo22086h().m22576s().m22567a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(@NonNull Object obj) {
        zzfz zzfzVar = (zzfz) obj;
        boolean z = this.f21511b;
        if (z != zzfzVar.f21511b) {
            return z ? -1 : 1;
        }
        long j = this.f21510a;
        long j2 = zzfzVar.f21510a;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.f21513d.mo22086h().m22575t().m22566a("Two tasks share the same index. index", Long.valueOf(this.f21510a));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.f21513d.mo22086h().m22576s().m22566a(this.f21512c, th);
        if (th instanceof zzfx) {
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfz(zzfu zzfuVar, Runnable runnable, boolean z, String str) {
        super(zzm.m23014a().mo22925a(runnable), null);
        AtomicLong atomicLong;
        this.f21513d = zzfuVar;
        Preconditions.m24858a(str);
        atomicLong = zzfu.f21486c;
        this.f21510a = atomicLong.getAndIncrement();
        this.f21512c = str;
        this.f21511b = z;
        if (this.f21510a == Long.MAX_VALUE) {
            zzfuVar.mo22086h().m22576s().m22567a("Tasks index overflow");
        }
    }
}
