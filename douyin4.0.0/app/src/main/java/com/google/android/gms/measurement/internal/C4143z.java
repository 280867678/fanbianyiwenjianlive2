package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3319f;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.z */
/* loaded from: classes.dex */
public final class C4143z extends C3960ed {

    /* renamed from: c */
    private long f23532c;

    /* renamed from: b */
    private final Map<String, Integer> f23531b = new ArrayMap();

    /* renamed from: a */
    private final Map<String, Long> f23530a = new ArrayMap();

    public C4143z(C3985fb fbVar) {
        super(fbVar);
    }

    /* renamed from: a */
    public final void m18266a(String str, long j) {
        if (str == null || str.length() == 0) {
            mo18276C_().m19035I_().m19014a("Ad unit id must be a non-empty string");
        } else {
            mo18275D_().m18946a(new RunnableC3848a(this, str, j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: c */
    public final void m18259c(String str, long j) {
        mo18253h();
        mo18251j();
        C3156aa.m21633a(str);
        if (this.f23531b.isEmpty()) {
            this.f23532c = j;
        }
        Integer num = this.f23531b.get(str);
        if (num != null) {
            this.f23531b.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (this.f23531b.size() >= 100) {
            mo18276C_().m19021e().m19014a("Too many ads visible");
        } else {
            this.f23531b.put(str, 1);
            this.f23530a.put(str, Long.valueOf(j));
        }
    }

    /* renamed from: b */
    public final void m18261b(String str, long j) {
        if (str == null || str.length() == 0) {
            mo18276C_().m19035I_().m19014a("Ad unit id must be a non-empty string");
        } else {
            mo18275D_().m18946a(new RunnableC3904cb(this, str, j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: d */
    public final void m18257d(String str, long j) {
        mo18253h();
        mo18251j();
        C3156aa.m21633a(str);
        Integer num = this.f23531b.get(str);
        if (num != null) {
            C4051hn B = mo18256e().m18716B();
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f23531b.remove(str);
                Long l = this.f23530a.get(str);
                if (l == null) {
                    mo18276C_().m19035I_().m19014a("First ad unit exposure time was never set");
                } else {
                    this.f23530a.remove(str);
                    m18265a(str, j - l.longValue(), B);
                }
                if (this.f23531b.isEmpty()) {
                    long j2 = this.f23532c;
                    if (j2 == 0) {
                        mo18276C_().m19035I_().m19014a("First ad exposure time was never set");
                        return;
                    }
                    m18269a(j - j2, B);
                    this.f23532c = 0L;
                    return;
                }
                return;
            }
            this.f23531b.put(str, Integer.valueOf(intValue));
            return;
        }
        mo18276C_().m19035I_().m19013a("Call to endAdUnitExposure for unknown ad unit id", str);
    }

    @WorkerThread
    /* renamed from: a */
    private final void m18269a(long j, C4051hn hnVar) {
        if (hnVar == null) {
            mo18276C_().m19016x().m19014a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            mo18276C_().m19016x().m19013a("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            C4050hm.m18709a(hnVar, bundle, true);
            mo18264b().m18763a("am", "_xa", bundle);
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final void m18265a(String str, long j, C4051hn hnVar) {
        if (hnVar == null) {
            mo18276C_().m19016x().m19014a("Not logging ad unit exposure. No active activity");
        } else if (j < 1000) {
            mo18276C_().m19016x().m19013a("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            C4050hm.m18709a(hnVar, bundle, true);
            mo18264b().m18763a("am", "_xu", bundle);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18270a(long j) {
        C4051hn B = mo18256e().m18716B();
        for (String str : this.f23530a.keySet()) {
            m18265a(str, j - this.f23530a.get(str).longValue(), B);
        }
        if (!this.f23530a.isEmpty()) {
            m18269a(j - this.f23532c, B);
        }
        m18263b(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: b */
    public final void m18263b(long j) {
        for (String str : this.f23530a.keySet()) {
            this.f23530a.put(str, Long.valueOf(j));
        }
        if (!this.f23530a.isEmpty()) {
            this.f23532c = j;
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ C4143z mo18271a() {
        return super.mo18271a();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ C4019gi mo18264b() {
        return super.mo18264b();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ C3949dt mo18260c() {
        return super.mo18260c();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C4055hr mo18258d() {
        return super.mo18258d();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C4050hm mo18256e() {
        return super.mo18256e();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C3948ds mo18255f() {
        return super.mo18255f();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: u */
    public final /* bridge */ /* synthetic */ C4084it mo18248u() {
        return super.mo18248u();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}
