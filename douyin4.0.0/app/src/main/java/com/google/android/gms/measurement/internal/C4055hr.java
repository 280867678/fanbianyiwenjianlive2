package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.C3140g;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.C3296a;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3771lz;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.hr */
/* loaded from: classes.dex */
public final class C4055hr extends AbstractC3932dc {

    /* renamed from: b */
    private AbstractC3944do f23184b;

    /* renamed from: c */
    private volatile Boolean f23185c;

    /* renamed from: d */
    private final AbstractC4010g f23186d;

    /* renamed from: e */
    private final C4095jd f23187e;

    /* renamed from: g */
    private final AbstractC4010g f23189g;

    /* renamed from: f */
    private final List<Runnable> f23188f = new ArrayList();

    /* renamed from: a */
    private final ServiceConnectionC4075ik f23183a = new ServiceConnectionC4075ik(this);

    /* JADX INFO: Access modifiers changed from: protected */
    public C4055hr(C3985fb fbVar) {
        super(fbVar);
        this.f23187e = new C4095jd(fbVar.mo18249l());
        this.f23186d = new C4054hq(this, fbVar);
        this.f23189g = new C4066ib(this, fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3932dc
    /* renamed from: z */
    protected final boolean mo18633z() {
        return false;
    }

    @WorkerThread
    /* renamed from: B */
    public final boolean m18701B() {
        mo18251j();
        m19071w();
        return this.f23184b != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: C */
    public final void m18700C() {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4065ia(this, m18671a(true)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m18684a(AbstractC3944do doVar, AbstractSafeParcelable abstractSafeParcelable, zzm zzmVar) {
        int i;
        List<AbstractSafeParcelable> a;
        mo18251j();
        mo18253h();
        m19071w();
        boolean I = m18694I();
        int i2 = 0;
        int i3 = 100;
        while (i2 < 1001 && i3 == 100) {
            ArrayList arrayList = new ArrayList();
            if (!I || (a = mo18255f().m19060a(100)) == null) {
                i = 0;
            } else {
                arrayList.addAll(a);
                i = a.size();
            }
            if (abstractSafeParcelable != null && i < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) obj;
                if (abstractSafeParcelable2 instanceof zzan) {
                    try {
                        doVar.mo18823a((zzan) abstractSafeParcelable2, zzmVar);
                    } catch (RemoteException e) {
                        mo18276C_().m19035I_().m19013a("Failed to send event to the service", e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzkj) {
                    try {
                        doVar.mo18820a((zzkj) abstractSafeParcelable2, zzmVar);
                    } catch (RemoteException e2) {
                        mo18276C_().m19035I_().m19013a("Failed to send attribute to the service", e2);
                    }
                } else if (abstractSafeParcelable2 instanceof zzv) {
                    try {
                        doVar.mo18816a((zzv) abstractSafeParcelable2, zzmVar);
                    } catch (RemoteException e3) {
                        mo18276C_().m19035I_().m19013a("Failed to send conditional property to the service", e3);
                    }
                } else {
                    mo18276C_().m19035I_().m19014a("Discarding data. Unrecognized parcel type.");
                }
            }
            i2++;
            i3 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18679a(zzan zzanVar, String str) {
        C3156aa.m21635a(zzanVar);
        mo18251j();
        m19071w();
        boolean I = m18694I();
        m18676a(new RunnableC4068id(this, I, I && mo18255f().m19057a(zzanVar), zzanVar, m18671a(true), str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18677a(zzv zzvVar) {
        C3156aa.m21635a(zzvVar);
        mo18251j();
        m19071w();
        mo18247z_();
        m18676a(new RunnableC4067ic(this, true, mo18255f().m19055a(zzvVar), new zzv(zzvVar), m18671a(true), zzvVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18674a(AtomicReference<List<zzv>> atomicReference, String str, String str2, String str3) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4070if(this, atomicReference, str, str2, str3, m18671a(false)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18687a(AbstractC3771lz lzVar, String str, String str2) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4069ie(this, str, str2, m18671a(false), lzVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18673a(AtomicReference<List<zzkj>> atomicReference, String str, String str2, String str3, boolean z) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4073ii(this, atomicReference, str, str2, str3, z, m18671a(false)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18686a(AbstractC3771lz lzVar, String str, String str2, boolean z) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4071ig(this, str, str2, z, m18671a(false), lzVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18678a(zzkj zzkjVar) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4057ht(this, m18694I() && mo18255f().m19056a(zzkjVar), zzkjVar, m18671a(true)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18672a(AtomicReference<List<zzkj>> atomicReference, boolean z) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4056hs(this, atomicReference, m18671a(false), z));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: D */
    public final void m18699D() {
        mo18251j();
        mo18253h();
        m19071w();
        zzm a = m18671a(false);
        if (m18694I()) {
            mo18255f().m19065B();
        }
        m18676a(new RunnableC4059hv(this, a));
    }

    /* renamed from: I */
    private final boolean m18694I() {
        mo18247z_();
        return true;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18675a(AtomicReference<String> atomicReference) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4058hu(this, atomicReference, m18671a(false)));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18689a(AbstractC3771lz lzVar) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4061hx(this, m18671a(false), lzVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: E */
    public final void m18698E() {
        mo18251j();
        m19071w();
        zzm a = m18671a(true);
        boolean a2 = mo18278A_().m18419a(C4132o.f23447aB);
        if (a2) {
            mo18255f().m19064C();
        }
        m18676a(new RunnableC4060hw(this, a, a2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18683a(C4051hn hnVar) {
        mo18251j();
        m19071w();
        m18676a(new RunnableC4063hz(this, hnVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: J */
    public final void m18693J() {
        mo18251j();
        this.f23187e.m18617a();
        this.f23186d.m18798a(C4132o.f23428J.m19067a(null).longValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: F */
    public final void m18697F() {
        boolean z;
        boolean z2;
        mo18251j();
        m19071w();
        if (!m18701B()) {
            boolean z3 = false;
            if (this.f23185c == null) {
                mo18251j();
                m19071w();
                Boolean e = mo18277B_().m18990e();
                if (e == null || !e.booleanValue()) {
                    mo18247z_();
                    if (mo18260c().m19049F() == 1) {
                        z = true;
                        z2 = true;
                    } else {
                        mo18276C_().m19016x().m19014a("Checking service availability");
                        int a = mo18274E_().m18509a(C3140g.f21362e);
                        if (a == 9) {
                            mo18276C_().m19021e().m19014a("Service invalid");
                            z = false;
                            z2 = false;
                        } else if (a != 18) {
                            switch (a) {
                                case 0:
                                    mo18276C_().m19016x().m19014a("Service available");
                                    z = true;
                                    z2 = true;
                                    break;
                                case 1:
                                    mo18276C_().m19016x().m19014a("Service missing");
                                    z = false;
                                    z2 = true;
                                    break;
                                case 2:
                                    mo18276C_().m19017w().m19014a("Service container out of date");
                                    if (mo18274E_().m18453f() >= 17443) {
                                        Boolean e2 = mo18277B_().m18990e();
                                        z = e2 == null || e2.booleanValue();
                                        z2 = false;
                                        break;
                                    } else {
                                        z = false;
                                        z2 = true;
                                        break;
                                    }
                                    break;
                                case 3:
                                    mo18276C_().m19021e().m19014a("Service disabled");
                                    z = false;
                                    z2 = false;
                                    break;
                                default:
                                    mo18276C_().m19021e().m19013a("Unexpected service status", Integer.valueOf(a));
                                    z = false;
                                    z2 = false;
                                    break;
                            }
                        } else {
                            mo18276C_().m19021e().m19014a("Service updating");
                            z = true;
                            z2 = true;
                        }
                    }
                    if (!z && mo18278A_().m18385z()) {
                        mo18276C_().m19035I_().m19014a("No way to upload. Consider using the full version of Analytics");
                        z2 = false;
                    }
                    if (z2) {
                        mo18277B_().m18999a(z);
                    }
                } else {
                    z = true;
                }
                this.f23185c = Boolean.valueOf(z);
            }
            if (this.f23185c.booleanValue()) {
                this.f23183a.m18654b();
            } else if (!mo18278A_().m18385z()) {
                mo18247z_();
                List<ResolveInfo> queryIntentServices = mo18272G_().getPackageManager().queryIntentServices(new Intent().setClassName(mo18272G_(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                if (queryIntentServices != null && queryIntentServices.size() > 0) {
                    z3 = true;
                }
                if (z3) {
                    Intent intent = new Intent("com.google.android.gms.measurement.START");
                    Context G_ = mo18272G_();
                    mo18247z_();
                    intent.setComponent(new ComponentName(G_, "com.google.android.gms.measurement.AppMeasurementService"));
                    this.f23183a.m18658a(intent);
                    return;
                }
                mo18276C_().m19035I_().m19014a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public final Boolean m18696G() {
        return this.f23185c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m18685a(AbstractC3944do doVar) {
        mo18251j();
        C3156aa.m21635a(doVar);
        this.f23184b = doVar;
        m18693J();
        m18691L();
    }

    @WorkerThread
    /* renamed from: H */
    public final void m18695H() {
        mo18251j();
        m19071w();
        this.f23183a.m18660a();
        try {
            C3296a.m21121a().m21119a(mo18272G_(), this.f23183a);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f23184b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m18690a(ComponentName componentName) {
        mo18251j();
        if (this.f23184b != null) {
            this.f23184b = null;
            mo18276C_().m19016x().m19013a("Disconnected from device MeasurementService", componentName);
            mo18251j();
            m18697F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: K */
    public final void m18692K() {
        mo18251j();
        if (m18701B()) {
            mo18276C_().m19016x().m19014a("Inactivity, disconnecting from the service");
            m18695H();
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final void m18676a(Runnable runnable) throws IllegalStateException {
        mo18251j();
        if (m18701B()) {
            runnable.run();
        } else if (this.f23188f.size() >= 1000) {
            mo18276C_().m19035I_().m19014a("Discarding data. Max runnable queue size reached");
        } else {
            this.f23188f.add(runnable);
            this.f23189g.m18798a(60000L);
            m18697F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: L */
    public final void m18691L() {
        mo18251j();
        mo18276C_().m19016x().m19013a("Processing queued up service tasks", Integer.valueOf(this.f23188f.size()));
        for (Runnable runnable : this.f23188f) {
            try {
                runnable.run();
            } catch (Exception e) {
                mo18276C_().m19035I_().m19013a("Task exception while flushing queue", e);
            }
        }
        this.f23188f.clear();
        this.f23189g.m18795c();
    }

    @Nullable
    @WorkerThread
    /* renamed from: a */
    private final zzm m18671a(boolean z) {
        mo18247z_();
        return mo18260c().m19046a(z ? mo18276C_().m19015y() : null);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18688a(AbstractC3771lz lzVar, zzan zzanVar, String str) {
        mo18251j();
        m19071w();
        if (mo18274E_().m18509a(C3140g.f21362e) != 0) {
            mo18276C_().m19021e().m19014a("Not bundling data. Service unavailable or out of date");
            mo18274E_().m18488a(lzVar, new byte[0]);
            return;
        }
        m18676a(new RunnableC4062hy(this, zzanVar, str, lzVar));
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
