package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzne;
import com.google.android.gms.internal.measurement.zznf;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkh {
    @VisibleForTesting

    /* renamed from: a */
    public long f21890a;
    @VisibleForTesting

    /* renamed from: b */
    public long f21891b;

    /* renamed from: c */
    public final zzaj f21892c;

    /* renamed from: d */
    public final /* synthetic */ zzkb f21893d;

    public zzkh(zzkb zzkbVar) {
        this.f21893d = zzkbVar;
        this.f21892c = new zzkg(this, this.f21893d.f21601a);
        this.f21890a = zzkbVar.mo22132a().mo24757a();
        this.f21891b = this.f21890a;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22163a(long j) {
        this.f21893d.mo22342c();
        this.f21892c.m22751c();
        this.f21890a = j;
        this.f21891b = this.f21890a;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22159b(long j) {
        this.f21892c.m22751c();
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22158c() {
        this.f21893d.mo22342c();
        m22161a(false, false, this.f21893d.mo22132a().mo24757a());
        this.f21893d.m22633n().m22853a(this.f21893d.mo22132a().mo24757a());
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: b */
    public final long m22160b() {
        long a = this.f21893d.mo22132a().mo24757a();
        long j = a - this.f21891b;
        this.f21891b = a;
        return j;
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: c */
    public final long m22157c(long j) {
        long j2 = j - this.f21891b;
        this.f21891b = j;
        return j2;
    }

    /* renamed from: a */
    public final void m22164a() {
        this.f21892c.m22751c();
        this.f21890a = 0L;
        this.f21891b = this.f21890a;
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22161a(boolean z, boolean z2, long j) {
        this.f21893d.mo22342c();
        this.f21893d.m22412v();
        if (!zzne.m22957a() || !this.f21893d.m22337l().m21929a(zzat.f21206ta) || this.f21893d.f21601a.m22387c()) {
            this.f21893d.m22338k().f21449v.m22459a(this.f21893d.mo22132a().mo24756b());
        }
        long j2 = j - this.f21890a;
        if (z || j2 >= 1000) {
            if (this.f21893d.m22337l().m21929a(zzat.f21160V) && !z2) {
                j2 = (!zznf.m22955a() || !this.f21893d.m22337l().m21929a(zzat.f21164X)) ? m22160b() : m22157c(j);
            }
            this.f21893d.mo22086h().m22590A().m22566a("Recording user engagement, ms", Long.valueOf(j2));
            Bundle bundle = new Bundle();
            bundle.putLong("_et", j2);
            zzim.m22249a(this.f21893d.m22629r().m22244a(!this.f21893d.m22337l().m21905q().booleanValue()), bundle, true);
            if (this.f21893d.m22337l().m21929a(zzat.f21160V) && !this.f21893d.m22337l().m21929a(zzat.f21162W) && z2) {
                bundle.putLong("_fr", 1L);
            }
            if (!this.f21893d.m22337l().m21929a(zzat.f21162W) || !z2) {
                this.f21893d.m22632o().m22294a("auto", "_e", bundle);
            }
            this.f21890a = j;
            this.f21892c.m22751c();
            this.f21892c.m22754a(3600000L);
            return true;
        }
        this.f21893d.mo22086h().m22590A().m22566a("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
        return false;
    }
}
