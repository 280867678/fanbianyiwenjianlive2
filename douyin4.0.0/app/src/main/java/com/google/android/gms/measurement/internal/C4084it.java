package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.internal.measurement.HandlerC3660hw;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.it */
/* loaded from: classes.dex */
public final class C4084it extends AbstractC3932dc {

    /* renamed from: c */
    private Handler f23287c;

    /* renamed from: a */
    protected C4093jb f23285a = new C4093jb(this);

    /* renamed from: b */
    protected C4090iz f23286b = new C4090iz(this);

    /* renamed from: d */
    private C4089iy f23288d = new C4089iy(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4084it(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3932dc
    /* renamed from: z */
    protected final boolean mo18633z() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    /* renamed from: B */
    public final void m18642B() {
        mo18275D_().m18946a(new RunnableC4087iw(this, mo18249l().mo21030b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: C */
    public final void m18641C() {
        mo18251j();
        if (this.f23287c == null) {
            this.f23287c = new HandlerC3660hw(Looper.getMainLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m18640a(long j) {
        mo18251j();
        m18641C();
        mo18276C_().m19016x().m19013a("Activity resumed, time", Long.valueOf(j));
        this.f23288d.m18629a(j);
        this.f23286b.m18626a(j);
        this.f23285a.m18620a(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: b */
    public final void m18636b(long j) {
        mo18251j();
        m18641C();
        mo18276C_().m19016x().m19013a("Activity paused, time", Long.valueOf(j));
        this.f23288d.m18628b(j);
        this.f23286b.m18622b(j);
        C4093jb jbVar = this.f23285a;
        if (jbVar.f23303a.mo18278A_().m18403e(jbVar.f23303a.mo18260c().m19053B(), C4132o.f23443Y)) {
            jbVar.f23303a.mo18277B_().f22873t.m18980a(true);
        }
    }

    /* renamed from: a */
    public final boolean m18637a(boolean z, boolean z2) {
        return this.f23286b.m18624a(z, z2);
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
