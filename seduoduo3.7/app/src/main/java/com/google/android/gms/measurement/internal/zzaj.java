package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzq;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzaj {

    /* renamed from: a */
    public static volatile Handler f21083a;

    /* renamed from: b */
    public final zzgw f21084b;

    /* renamed from: c */
    public final Runnable f21085c;

    /* renamed from: d */
    public volatile long f21086d;

    public zzaj(zzgw zzgwVar) {
        Preconditions.m24858a(zzgwVar);
        this.f21084b = zzgwVar;
        this.f21085c = new zzai(this, zzgwVar);
    }

    /* renamed from: a */
    public abstract void mo22150a();

    /* renamed from: a */
    public final void m22754a(long j) {
        m22751c();
        if (j >= 0) {
            this.f21086d = this.f21084b.mo22132a().mo24756b();
            if (!m22750d().postDelayed(this.f21085c, j)) {
                this.f21084b.mo22086h().m22576s().m22566a("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }

    /* renamed from: b */
    public final boolean m22752b() {
        return this.f21086d != 0;
    }

    /* renamed from: c */
    public final void m22751c() {
        this.f21086d = 0L;
        m22750d().removeCallbacks(this.f21085c);
    }

    /* renamed from: d */
    public final Handler m22750d() {
        Handler handler;
        if (f21083a != null) {
            return f21083a;
        }
        synchronized (zzaj.class) {
            if (f21083a == null) {
                f21083a = new zzq(this.f21084b.mo22088f().getMainLooper());
            }
            handler = f21083a;
        }
        return handler;
    }
}
