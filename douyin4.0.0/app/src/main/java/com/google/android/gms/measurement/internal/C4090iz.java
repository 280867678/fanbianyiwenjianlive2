package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import kotlinx.coroutines.C7025as;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iz */
/* loaded from: classes.dex */
public final class C4090iz {
    @VisibleForTesting

    /* renamed from: a */
    private long f23296a;
    @VisibleForTesting

    /* renamed from: b */
    private long f23297b;

    /* renamed from: c */
    private final AbstractC4010g f23298c;

    /* renamed from: d */
    private final /* synthetic */ C4084it f23299d;

    public C4090iz(C4084it itVar) {
        this.f23299d = itVar;
        this.f23298c = new C4094jc(this, this.f23299d.f23060x);
        this.f23296a = itVar.mo18249l().mo21030b();
        this.f23297b = this.f23296a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18626a(long j) {
        this.f23299d.mo18251j();
        this.f23298c.m18795c();
        this.f23296a = j;
        this.f23297b = this.f23296a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m18622b(long j) {
        this.f23298c.m18795c();
        if (this.f23296a != 0) {
            this.f23299d.mo18277B_().f22871r.m18982a(this.f23299d.mo18277B_().f22871r.m18983a() + (j - this.f23296a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18627a() {
        this.f23298c.m18795c();
        this.f23296a = 0L;
        this.f23297b = this.f23296a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: c */
    public final void m18621c() {
        this.f23299d.mo18251j();
        m18624a(false, false);
        this.f23299d.mo18271a().m18270a(this.f23299d.mo18249l().mo21030b());
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m18624a(boolean z, boolean z2) {
        this.f23299d.mo18251j();
        this.f23299d.m19071w();
        long b = this.f23299d.mo18249l().mo21030b();
        this.f23299d.mo18277B_().f22870q.m18982a(this.f23299d.mo18249l().mo21031a());
        long j = b - this.f23296a;
        if (z || j >= 1000) {
            this.f23299d.mo18277B_().f22871r.m18982a(j);
            this.f23299d.mo18276C_().m19016x().m19013a("Recording user engagement, ms", Long.valueOf(j));
            Bundle bundle = new Bundle();
            bundle.putLong("_et", j);
            C4050hm.m18709a(this.f23299d.mo18256e().m18716B(), bundle, true);
            if (this.f23299d.mo18278A_().m18391p(this.f23299d.mo18260c().m19053B())) {
                if (this.f23299d.mo18278A_().m18403e(this.f23299d.mo18260c().m19053B(), C4132o.f23475af)) {
                    if (!z2) {
                        m18623b();
                    }
                } else if (z2) {
                    bundle.putLong("_fr", 1L);
                } else {
                    m18623b();
                }
            }
            if (!this.f23299d.mo18278A_().m18403e(this.f23299d.mo18260c().m19053B(), C4132o.f23475af) || !z2) {
                this.f23299d.mo18264b().m18763a(C7025as.f35422c, "_e", bundle);
            }
            this.f23296a = b;
            this.f23298c.m18795c();
            this.f23298c.m18798a(Math.max(0L, 3600000 - this.f23299d.mo18277B_().f22871r.m18983a()));
            return true;
        }
        this.f23299d.mo18276C_().m19016x().m19013a("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: b */
    public final long m18623b() {
        long b = this.f23299d.mo18249l().mo21030b();
        long j = b - this.f23297b;
        this.f23297b = b;
        return j;
    }
}
