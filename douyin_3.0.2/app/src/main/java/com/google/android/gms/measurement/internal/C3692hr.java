package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.C2933a;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3408lz;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.hr */
/* loaded from: classes.dex */
public final class C3692hr extends AbstractC3569dc {

    /* renamed from: b */
    private AbstractC3581do f21158b;

    /* renamed from: c */
    private volatile Boolean f21159c;

    /* renamed from: d */
    private final AbstractC3647g f21160d;

    /* renamed from: e */
    private final C3732jd f21161e;

    /* renamed from: g */
    private final AbstractC3647g f21163g;

    /* renamed from: f */
    private final List<Runnable> f21162f = new ArrayList();

    /* renamed from: a */
    private final ServiceConnectionC3712ik f21157a = new ServiceConnectionC3712ik(this);

    /* JADX INFO: Access modifiers changed from: protected */
    public C3692hr(C3622fb fbVar) {
        super(fbVar);
        this.f21161e = new C3732jd(fbVar.mo15663l());
        this.f21160d = new C3691hq(this, fbVar);
        this.f21163g = new C3703ib(this, fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3569dc
    /* renamed from: z */
    protected final boolean mo16048z() {
        return false;
    }

    @WorkerThread
    /* renamed from: B */
    public final boolean m16116B() {
        mo15665j();
        m16486w();
        return this.f21158b != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: C */
    public final void m16115C() {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3702ia(this, m16086a(true)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m16099a(AbstractC3581do doVar, AbstractSafeParcelable abstractSafeParcelable, zzm zzmVar) {
        int i;
        List<AbstractSafeParcelable> a;
        mo15665j();
        mo15667h();
        m16486w();
        boolean I = m16109I();
        int i2 = 0;
        int i3 = 100;
        while (i2 < 1001 && i3 == 100) {
            ArrayList arrayList = new ArrayList();
            if (!I || (a = mo15669f().m16475a(100)) == null) {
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
                        doVar.mo16238a((zzan) abstractSafeParcelable2, zzmVar);
                    } catch (RemoteException e) {
                        mo15690D_().m16450J_().m16428a("Failed to send event to the service", e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzkj) {
                    try {
                        doVar.mo16235a((zzkj) abstractSafeParcelable2, zzmVar);
                    } catch (RemoteException e2) {
                        mo15690D_().m16450J_().m16428a("Failed to send attribute to the service", e2);
                    }
                } else if (abstractSafeParcelable2 instanceof zzv) {
                    try {
                        doVar.mo16231a((zzv) abstractSafeParcelable2, zzmVar);
                    } catch (RemoteException e3) {
                        mo15690D_().m16450J_().m16428a("Failed to send conditional property to the service", e3);
                    }
                } else {
                    mo15690D_().m16450J_().m16429a("Discarding data. Unrecognized parcel type.");
                }
            }
            i2++;
            i3 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16094a(zzan zzanVar, String str) {
        C2793aa.m19050a(zzanVar);
        mo15665j();
        m16486w();
        boolean I = m16109I();
        m16091a(new RunnableC3705id(this, I, I && mo15669f().m16472a(zzanVar), zzanVar, m16086a(true), str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16092a(zzv zzvVar) {
        C2793aa.m19050a(zzvVar);
        mo15665j();
        m16486w();
        mo15693A_();
        m16091a(new RunnableC3704ic(this, true, mo15669f().m16470a(zzvVar), new zzv(zzvVar), m16086a(true), zzvVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16089a(AtomicReference<List<zzv>> atomicReference, String str, String str2, String str3) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3707if(this, atomicReference, str, str2, str3, m16086a(false)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16102a(AbstractC3408lz lzVar, String str, String str2) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3706ie(this, str, str2, m16086a(false), lzVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16088a(AtomicReference<List<zzkj>> atomicReference, String str, String str2, String str3, boolean z) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3710ii(this, atomicReference, str, str2, str3, z, m16086a(false)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16101a(AbstractC3408lz lzVar, String str, String str2, boolean z) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3708ig(this, str, str2, z, m16086a(false), lzVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16093a(zzkj zzkjVar) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3694ht(this, m16109I() && mo15669f().m16471a(zzkjVar), zzkjVar, m16086a(true)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16087a(AtomicReference<List<zzkj>> atomicReference, boolean z) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3693hs(this, atomicReference, m16086a(false), z));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: D */
    public final void m16114D() {
        mo15665j();
        mo15667h();
        m16486w();
        zzm a = m16086a(false);
        if (m16109I()) {
            mo15669f().m16480B();
        }
        m16091a(new RunnableC3696hv(this, a));
    }

    /* renamed from: I */
    private final boolean m16109I() {
        mo15693A_();
        return true;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16090a(AtomicReference<String> atomicReference) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3695hu(this, atomicReference, m16086a(false)));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16104a(AbstractC3408lz lzVar) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3698hx(this, m16086a(false), lzVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: E */
    public final void m16113E() {
        mo15665j();
        m16486w();
        zzm a = m16086a(true);
        boolean a2 = mo15692B_().m15834a(C3769o.f21421aB);
        if (a2) {
            mo15669f().m16479C();
        }
        m16091a(new RunnableC3697hw(this, a, a2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16098a(C3688hn hnVar) {
        mo15665j();
        m16486w();
        m16091a(new RunnableC3700hz(this, hnVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: J */
    public final void m16108J() {
        mo15665j();
        this.f21161e.m16032a();
        this.f21160d.m16213a(C3769o.f21402J.m16482a(null).longValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: F */
    public final void m16112F() {
        boolean z;
        boolean z2;
        mo15665j();
        m16486w();
        if (!m16116B()) {
            boolean z3 = false;
            if (this.f21159c == null) {
                mo15665j();
                m16486w();
                Boolean e = mo15691C_().m16405e();
                if (e == null || !e.booleanValue()) {
                    mo15693A_();
                    if (mo15674c().m16464F() == 1) {
                        z = true;
                        z2 = true;
                    } else {
                        mo15690D_().m16431x().m16429a("Checking service availability");
                        int a = mo15688F_().m15924a(C2777g.f19336e);
                        if (a == 9) {
                            mo15690D_().m16436e().m16429a("Service invalid");
                            z = false;
                            z2 = false;
                        } else if (a != 18) {
                            switch (a) {
                                case 0:
                                    mo15690D_().m16431x().m16429a("Service available");
                                    z = true;
                                    z2 = true;
                                    break;
                                case 1:
                                    mo15690D_().m16431x().m16429a("Service missing");
                                    z = false;
                                    z2 = true;
                                    break;
                                case 2:
                                    mo15690D_().m16432w().m16429a("Service container out of date");
                                    if (mo15688F_().m15868f() >= 17443) {
                                        Boolean e2 = mo15691C_().m16405e();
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
                                    mo15690D_().m16436e().m16429a("Service disabled");
                                    z = false;
                                    z2 = false;
                                    break;
                                default:
                                    mo15690D_().m16436e().m16428a("Unexpected service status", Integer.valueOf(a));
                                    z = false;
                                    z2 = false;
                                    break;
                            }
                        } else {
                            mo15690D_().m16436e().m16429a("Service updating");
                            z = true;
                            z2 = true;
                        }
                    }
                    if (!z && mo15692B_().m15800z()) {
                        mo15690D_().m16450J_().m16429a("No way to upload. Consider using the full version of Analytics");
                        z2 = false;
                    }
                    if (z2) {
                        mo15691C_().m16414a(z);
                    }
                } else {
                    z = true;
                }
                this.f21159c = Boolean.valueOf(z);
            }
            if (this.f21159c.booleanValue()) {
                this.f21157a.m16069b();
            } else if (!mo15692B_().m15800z()) {
                mo15693A_();
                List<ResolveInfo> queryIntentServices = mo15686H_().getPackageManager().queryIntentServices(new Intent().setClassName(mo15686H_(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                if (queryIntentServices != null && queryIntentServices.size() > 0) {
                    z3 = true;
                }
                if (z3) {
                    Intent intent = new Intent("com.google.android.gms.measurement.START");
                    Context H_ = mo15686H_();
                    mo15693A_();
                    intent.setComponent(new ComponentName(H_, "com.google.android.gms.measurement.AppMeasurementService"));
                    this.f21157a.m16073a(intent);
                    return;
                }
                mo15690D_().m16450J_().m16429a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public final Boolean m16111G() {
        return this.f21159c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m16100a(AbstractC3581do doVar) {
        mo15665j();
        C2793aa.m19050a(doVar);
        this.f21158b = doVar;
        m16108J();
        m16106L();
    }

    @WorkerThread
    /* renamed from: H */
    public final void m16110H() {
        mo15665j();
        m16486w();
        this.f21157a.m16075a();
        try {
            C2933a.m18536a().m18534a(mo15686H_(), this.f21157a);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f21158b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m16105a(ComponentName componentName) {
        mo15665j();
        if (this.f21158b != null) {
            this.f21158b = null;
            mo15690D_().m16431x().m16428a("Disconnected from device MeasurementService", componentName);
            mo15665j();
            m16112F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: K */
    public final void m16107K() {
        mo15665j();
        if (m16116B()) {
            mo15690D_().m16431x().m16429a("Inactivity, disconnecting from the service");
            m16110H();
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final void m16091a(Runnable runnable) throws IllegalStateException {
        mo15665j();
        if (m16116B()) {
            runnable.run();
        } else if (this.f21162f.size() >= 1000) {
            mo15690D_().m16450J_().m16429a("Discarding data. Max runnable queue size reached");
        } else {
            this.f21162f.add(runnable);
            this.f21163g.m16213a(60000L);
            m16112F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: L */
    public final void m16106L() {
        mo15665j();
        mo15690D_().m16431x().m16428a("Processing queued up service tasks", Integer.valueOf(this.f21162f.size()));
        for (Runnable runnable : this.f21162f) {
            try {
                runnable.run();
            } catch (Exception e) {
                mo15690D_().m16450J_().m16428a("Task exception while flushing queue", e);
            }
        }
        this.f21162f.clear();
        this.f21163g.m16210c();
    }

    @Nullable
    @WorkerThread
    /* renamed from: a */
    private final zzm m16086a(boolean z) {
        mo15693A_();
        return mo15674c().m16461a(z ? mo15690D_().m16430y() : null);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16103a(AbstractC3408lz lzVar, zzan zzanVar, String str) {
        mo15665j();
        m16486w();
        if (mo15688F_().m15924a(C2777g.f19336e) != 0) {
            mo15690D_().m16436e().m16429a("Not bundling data. Service unavailable or out of date");
            mo15688F_().m15903a(lzVar, new byte[0]);
            return;
        }
        m16091a(new RunnableC3699hy(this, zzanVar, str, lzVar));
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
