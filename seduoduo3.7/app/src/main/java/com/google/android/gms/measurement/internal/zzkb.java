package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzq;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkb extends zzg {

    /* renamed from: c */
    public Handler f21877c;

    /* renamed from: d */
    public final zzkj f21878d = new zzkj(this);

    /* renamed from: e */
    public final zzkh f21879e = new zzkh(this);

    /* renamed from: f */
    public final zzkc f21880f = new zzkc(this);

    public zzkb(zzgb zzgbVar) {
        super(zzgbVar);
    }

    @WorkerThread
    /* renamed from: A */
    public final void m22176A() {
        mo22342c();
        if (this.f21877c == null) {
            this.f21877c = new zzq(Looper.getMainLooper());
        }
    }

    /* renamed from: a */
    public final boolean m22172a(boolean z, boolean z2, long j) {
        return this.f21879e.m22161a(z, z2, j);
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22171b(long j) {
        mo22342c();
        m22176A();
        mo22086h().m22590A().m22566a("Activity resumed, time", Long.valueOf(j));
        if (m22337l().m21929a(zzat.f21216ya)) {
            if (m22337l().m21905q().booleanValue() || m22338k().f21451x.m22466a()) {
                this.f21879e.m22163a(j);
            }
            this.f21880f.m22166a();
        } else {
            this.f21880f.m22166a();
            if (m22337l().m21905q().booleanValue()) {
                this.f21879e.m22163a(j);
            }
        }
        zzkj zzkjVar = this.f21878d;
        zzkjVar.f21896a.mo22342c();
        if (zzkjVar.f21896a.f21601a.m22387c()) {
            if (!zzkjVar.f21896a.m22337l().m21929a(zzat.f21216ya)) {
                zzkjVar.f21896a.m22338k().f21451x.m22465a(false);
            }
            zzkjVar.m22152a(zzkjVar.f21896a.mo22132a().mo24756b(), false);
        }
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22168c(long j) {
        mo22342c();
        m22176A();
        mo22086h().m22590A().m22566a("Activity paused, time", Long.valueOf(j));
        this.f21880f.m22165a(j);
        if (m22337l().m21905q().booleanValue()) {
            this.f21879e.m22159b(j);
        }
        zzkj zzkjVar = this.f21878d;
        if (!zzkjVar.f21896a.m22337l().m21929a(zzat.f21216ya)) {
            zzkjVar.f21896a.m22338k().f21451x.m22465a(true);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* renamed from: y */
    public final boolean mo22167y() {
        return false;
    }

    /* renamed from: a */
    public final long m22175a(long j) {
        return this.f21879e.m22157c(j);
    }
}
