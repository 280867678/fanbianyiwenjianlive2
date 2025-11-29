package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.internal.measurement.HandlerC3297hw;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.it */
/* loaded from: classes.dex */
public final class C3721it extends AbstractC3569dc {

    /* renamed from: c */
    private Handler f21261c;

    /* renamed from: a */
    protected C3730jb f21259a = new C3730jb(this);

    /* renamed from: b */
    protected C3727iz f21260b = new C3727iz(this);

    /* renamed from: d */
    private C3726iy f21262d = new C3726iy(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3721it(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3569dc
    /* renamed from: z */
    protected final boolean mo16048z() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    /* renamed from: B */
    public final void m16057B() {
        mo15689E_().m16361a(new RunnableC3724iw(this, mo15663l().mo18445b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: C */
    public final void m16056C() {
        mo15665j();
        if (this.f21261c == null) {
            this.f21261c = new HandlerC3297hw(Looper.getMainLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m16055a(long j) {
        mo15665j();
        m16056C();
        mo15690D_().m16431x().m16428a("Activity resumed, time", Long.valueOf(j));
        this.f21262d.m16044a(j);
        this.f21260b.m16041a(j);
        this.f21259a.m16035a(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: b */
    public final void m16051b(long j) {
        mo15665j();
        m16056C();
        mo15690D_().m16431x().m16428a("Activity paused, time", Long.valueOf(j));
        this.f21262d.m16043b(j);
        this.f21260b.m16037b(j);
        C3730jb jbVar = this.f21259a;
        if (jbVar.f21277a.mo15692B_().m15818e(jbVar.f21277a.mo15674c().m16468B(), C3769o.f21417Y)) {
            jbVar.f21277a.mo15691C_().f20847t.m16395a(true);
        }
    }

    /* renamed from: a */
    public final boolean m16052a(boolean z, boolean z2) {
        return this.f21260b.m16039a(z, z2);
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
