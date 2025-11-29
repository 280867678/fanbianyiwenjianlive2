package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import kotlinx.coroutines.Debug;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iz */
/* loaded from: classes.dex */
public final class C3727iz {
    @VisibleForTesting

    /* renamed from: a */
    private long f21270a;
    @VisibleForTesting

    /* renamed from: b */
    private long f21271b;

    /* renamed from: c */
    private final AbstractC3647g f21272c;

    /* renamed from: d */
    private final /* synthetic */ C3721it f21273d;

    public C3727iz(C3721it itVar) {
        this.f21273d = itVar;
        this.f21272c = new C3731jc(this, this.f21273d.f21034x);
        this.f21270a = itVar.mo15663l().mo18445b();
        this.f21271b = this.f21270a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16041a(long j) {
        this.f21273d.mo15665j();
        this.f21272c.m16210c();
        this.f21270a = j;
        this.f21271b = this.f21270a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m16037b(long j) {
        this.f21272c.m16210c();
        if (this.f21270a != 0) {
            this.f21273d.mo15691C_().f20845r.m16397a(this.f21273d.mo15691C_().f20845r.m16398a() + (j - this.f21270a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m16042a() {
        this.f21272c.m16210c();
        this.f21270a = 0L;
        this.f21271b = this.f21270a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: c */
    public final void m16036c() {
        this.f21273d.mo15665j();
        m16039a(false, false);
        this.f21273d.mo15685a().m15684a(this.f21273d.mo15663l().mo18445b());
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m16039a(boolean z, boolean z2) {
        this.f21273d.mo15665j();
        this.f21273d.m16486w();
        long b = this.f21273d.mo15663l().mo18445b();
        this.f21273d.mo15691C_().f20844q.m16397a(this.f21273d.mo15663l().mo18446a());
        long j = b - this.f21270a;
        if (z || j >= 1000) {
            this.f21273d.mo15691C_().f20845r.m16397a(j);
            this.f21273d.mo15690D_().m16431x().m16428a("Recording user engagement, ms", Long.valueOf(j));
            Bundle bundle = new Bundle();
            bundle.putLong("_et", j);
            C3687hm.m16124a(this.f21273d.mo15670e().m16131B(), bundle, true);
            if (this.f21273d.mo15692B_().m15806p(this.f21273d.mo15674c().m16468B())) {
                if (this.f21273d.mo15692B_().m15818e(this.f21273d.mo15674c().m16468B(), C3769o.f21449af)) {
                    if (!z2) {
                        m16038b();
                    }
                } else if (z2) {
                    bundle.putLong("_fr", 1L);
                } else {
                    m16038b();
                }
            }
            if (!this.f21273d.mo15692B_().m15818e(this.f21273d.mo15674c().m16468B(), C3769o.f21449af) || !z2) {
                this.f21273d.mo15678b().m16178a(Debug.f31904c, "_e", bundle);
            }
            this.f21270a = b;
            this.f21272c.m16210c();
            this.f21272c.m16213a(Math.max(0L, 3600000 - this.f21273d.mo15691C_().f20845r.m16398a()));
            return true;
        }
        this.f21273d.mo15690D_().m16431x().m16428a("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: b */
    public final long m16038b() {
        long b = this.f21273d.mo15663l().mo18445b();
        long j = b - this.f21271b;
        this.f21271b = b;
        return j;
    }
}
