package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2956f;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.z */
/* loaded from: classes.dex */
public final class C3780z extends C3597ed {

    /* renamed from: c */
    private long f21506c;

    /* renamed from: b */
    private final Map<String, Integer> f21505b = new ArrayMap();

    /* renamed from: a */
    private final Map<String, Long> f21504a = new ArrayMap();

    public C3780z(C3622fb fbVar) {
        super(fbVar);
    }

    /* renamed from: a */
    public final void m15680a(String str, long j) {
        if (str == null || str.length() == 0) {
            mo15690D_().m16450J_().m16429a("Ad unit id must be a non-empty string");
        } else {
            mo15689E_().m16361a(new RunnableC3485a(this, str, j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: c */
    public final void m15673c(String str, long j) {
        mo15667h();
        mo15665j();
        C2793aa.m19048a(str);
        if (this.f21505b.isEmpty()) {
            this.f21506c = j;
        }
        Integer num = this.f21505b.get(str);
        if (num != null) {
            this.f21505b.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (this.f21505b.size() >= 100) {
            mo15690D_().m16436e().m16429a("Too many ads visible");
        } else {
            this.f21505b.put(str, 1);
            this.f21504a.put(str, Long.valueOf(j));
        }
    }

    /* renamed from: b */
    public final void m15675b(String str, long j) {
        if (str == null || str.length() == 0) {
            mo15690D_().m16450J_().m16429a("Ad unit id must be a non-empty string");
        } else {
            mo15689E_().m16361a(new RunnableC3541cb(this, str, j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: d */
    public final void m15671d(String str, long j) {
        mo15667h();
        mo15665j();
        C2793aa.m19048a(str);
        Integer num = this.f21505b.get(str);
        if (num != null) {
            C3688hn B = mo15670e().m16131B();
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f21505b.remove(str);
                Long l = this.f21504a.get(str);
                if (l == null) {
                    mo15690D_().m16450J_().m16429a("First ad unit exposure time was never set");
                } else {
                    this.f21504a.remove(str);
                    m15679a(str, j - l.longValue(), B);
                }
                if (this.f21505b.isEmpty()) {
                    long j2 = this.f21506c;
                    if (j2 == 0) {
                        mo15690D_().m16450J_().m16429a("First ad exposure time was never set");
                        return;
                    }
                    m15683a(j - j2, B);
                    this.f21506c = 0L;
                    return;
                }
                return;
            }
            this.f21505b.put(str, Integer.valueOf(intValue));
            return;
        }
        mo15690D_().m16450J_().m16428a("Call to endAdUnitExposure for unknown ad unit id", str);
    }

    @WorkerThread
    /* renamed from: a */
    private final void m15683a(long j, C3688hn hnVar) {
        if (hnVar == null) {
            mo15690D_().m16431x().m16429a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            mo15690D_().m16431x().m16428a("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            C3687hm.m16124a(hnVar, bundle, true);
            mo15678b().m16178a("am", "_xa", bundle);
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final void m15679a(String str, long j, C3688hn hnVar) {
        if (hnVar == null) {
            mo15690D_().m16431x().m16429a("Not logging ad unit exposure. No active activity");
        } else if (j < 1000) {
            mo15690D_().m16431x().m16428a("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            C3687hm.m16124a(hnVar, bundle, true);
            mo15678b().m16178a("am", "_xu", bundle);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m15684a(long j) {
        C3688hn B = mo15670e().m16131B();
        for (String str : this.f21504a.keySet()) {
            m15679a(str, j - this.f21504a.get(str).longValue(), B);
        }
        if (!this.f21504a.isEmpty()) {
            m15683a(j - this.f21506c, B);
        }
        m15677b(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: b */
    public final void m15677b(long j) {
        for (String str : this.f21504a.keySet()) {
            this.f21504a.put(str, Long.valueOf(j));
        }
        if (!this.f21504a.isEmpty()) {
            this.f21506c = j;
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ C3780z mo15685a() {
        return super.mo15685a();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ C3656gi mo15678b() {
        return super.mo15678b();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ C3586dt mo15674c() {
        return super.mo15674c();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C3692hr mo15672d() {
        return super.mo15672d();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C3687hm mo15670e() {
        return super.mo15670e();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C3585ds mo15669f() {
        return super.mo15669f();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: u */
    public final /* bridge */ /* synthetic */ C3721it mo15662u() {
        return super.mo15662u();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
