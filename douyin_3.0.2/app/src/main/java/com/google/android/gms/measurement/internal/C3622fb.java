package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.internal.C2699h;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.C2961k;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3113bm;
import com.google.android.gms.internal.measurement.C3327iz;
import com.google.android.gms.internal.measurement.C3340jl;
import com.google.android.gms.internal.measurement.zzv;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.Debug;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fb */
/* loaded from: classes.dex */
public class C3622fb implements AbstractC3646fz {

    /* renamed from: a */
    private static volatile C3622fb f20912a;

    /* renamed from: A */
    private long f20913A;

    /* renamed from: B */
    private volatile Boolean f20914B;
    @VisibleForTesting

    /* renamed from: C */
    private Boolean f20915C;
    @VisibleForTesting

    /* renamed from: D */
    private Boolean f20916D;

    /* renamed from: E */
    private int f20917E;

    /* renamed from: G */
    private final long f20919G;

    /* renamed from: b */
    private final Context f20920b;

    /* renamed from: c */
    private final String f20921c;

    /* renamed from: d */
    private final String f20922d;

    /* renamed from: e */
    private final String f20923e;

    /* renamed from: f */
    private final boolean f20924f;

    /* renamed from: g */
    private final C3762kf f20925g;

    /* renamed from: h */
    private final C3763kg f20926h;

    /* renamed from: i */
    private final C3604ek f20927i;

    /* renamed from: j */
    private final C3589dw f20928j;

    /* renamed from: k */
    private final C3618ey f20929k;

    /* renamed from: l */
    private final C3721it f20930l;

    /* renamed from: m */
    private final C3748js f20931m;

    /* renamed from: n */
    private final C3587du f20932n;

    /* renamed from: o */
    private final AbstractC2956f f20933o;

    /* renamed from: p */
    private final C3687hm f20934p;

    /* renamed from: q */
    private final C3656gi f20935q;

    /* renamed from: r */
    private final C3780z f20936r;

    /* renamed from: s */
    private final C3682hh f20937s;

    /* renamed from: t */
    private C3585ds f20938t;

    /* renamed from: u */
    private C3692hr f20939u;

    /* renamed from: v */
    private C3701i f20940v;

    /* renamed from: w */
    private C3586dt f20941w;

    /* renamed from: x */
    private C3610eq f20942x;

    /* renamed from: z */
    private Boolean f20944z;

    /* renamed from: y */
    private boolean f20943y = false;

    /* renamed from: F */
    private AtomicInteger f20918F = new AtomicInteger(0);

    private C3622fb(C3652ge geVar) {
        boolean z = false;
        C2793aa.m19050a(geVar);
        this.f20925g = new C3762kf(geVar.f21045a);
        C3769o.m15768a(this.f20925g);
        this.f20920b = geVar.f21045a;
        this.f20921c = geVar.f21046b;
        this.f20922d = geVar.f21047c;
        this.f20923e = geVar.f21048d;
        this.f20924f = geVar.f21052h;
        this.f20914B = geVar.f21049e;
        zzv zzvVar = geVar.f21051g;
        if (!(zzvVar == null || zzvVar.f20604g == null)) {
            Object obj = zzvVar.f20604g.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.f20915C = (Boolean) obj;
            }
            Object obj2 = zzvVar.f20604g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.f20916D = (Boolean) obj2;
            }
        }
        AbstractC3113bm.m18152a(this.f20920b);
        this.f20933o = C2961k.m18442e();
        this.f20919G = this.f20933o.mo18446a();
        this.f20926h = new C3763kg(this);
        C3604ek ekVar = new C3604ek(this);
        ekVar.m16218B();
        this.f20927i = ekVar;
        C3589dw dwVar = new C3589dw(this);
        dwVar.m16218B();
        this.f20928j = dwVar;
        C3748js jsVar = new C3748js(this);
        jsVar.m16218B();
        this.f20931m = jsVar;
        C3587du duVar = new C3587du(this);
        duVar.m16218B();
        this.f20932n = duVar;
        this.f20936r = new C3780z(this);
        C3687hm hmVar = new C3687hm(this);
        hmVar.m16485x();
        this.f20934p = hmVar;
        C3656gi giVar = new C3656gi(this);
        giVar.m16485x();
        this.f20935q = giVar;
        C3721it itVar = new C3721it(this);
        itVar.m16485x();
        this.f20930l = itVar;
        C3682hh hhVar = new C3682hh(this);
        hhVar.m16218B();
        this.f20937s = hhVar;
        C3618ey eyVar = new C3618ey(this);
        eyVar.m16218B();
        this.f20929k = eyVar;
        if (!(geVar.f21051g == null || geVar.f21051g.f20599b == 0)) {
            z = true;
        }
        boolean z2 = !z;
        C3762kf kfVar = this.f20925g;
        if (this.f20920b.getApplicationContext() instanceof Application) {
            C3656gi h = m16321h();
            if (h.mo15686H_().getApplicationContext() instanceof Application) {
                Application application = (Application) h.mo15686H_().getApplicationContext();
                if (h.f21058a == null) {
                    h.f21058a = new C3676hb(h, null);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(h.f21058a);
                    application.registerActivityLifecycleCallbacks(h.f21058a);
                    h.mo15690D_().m16431x().m16429a("Registered activity lifecycle callback");
                }
            }
        } else {
            mo15690D_().m16436e().m16429a("Application context is not an Application");
        }
        this.f20929k.m16361a(new RunnableC3624fd(this, geVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m16332a(C3652ge geVar) {
        String str;
        C3591dy dyVar;
        mo15689E_().mo15665j();
        C3763kg.m15835a();
        C3701i iVar = new C3701i(this);
        iVar.m16218B();
        this.f20940v = iVar;
        C3586dt dtVar = new C3586dt(this, geVar.f21050f);
        dtVar.m16485x();
        this.f20941w = dtVar;
        C3585ds dsVar = new C3585ds(this);
        dsVar.m16485x();
        this.f20938t = dsVar;
        C3692hr hrVar = new C3692hr(this);
        hrVar.m16485x();
        this.f20939u = hrVar;
        this.f20931m.m16217C();
        this.f20927i.m16217C();
        this.f20942x = new C3610eq(this);
        this.f20941w.m16484y();
        mo15690D_().m16433v().m16428a("App measurement is starting up, version", Long.valueOf(this.f20926h.m15829b()));
        C3762kf kfVar = this.f20925g;
        mo15690D_().m16433v().m16429a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        C3762kf kfVar2 = this.f20925g;
        String B = dtVar.m16468B();
        if (TextUtils.isEmpty(this.f20921c)) {
            if (m16320i().m15867f(B)) {
                str = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.";
                dyVar = mo15690D_().m16433v();
            } else {
                dyVar = mo15690D_().m16433v();
                String valueOf = String.valueOf(B);
                str = valueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(valueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ");
            }
            dyVar.m16429a(str);
        }
        mo15690D_().m16432w().m16429a("Debug-level message logging enabled");
        if (this.f20917E != this.f20918F.get()) {
            mo15690D_().m16450J_().m16427a("Not all components initialized", Integer.valueOf(this.f20917E), Integer.valueOf(this.f20918F.get()));
        }
        this.f20943y = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16339a() {
        mo15689E_().mo15665j();
        if (m16326c().f20830c.m16398a() == 0) {
            m16326c().f20830c.m16397a(this.f20933o.mo18446a());
        }
        if (Long.valueOf(m16326c().f20835h.m16398a()).longValue() == 0) {
            mo15690D_().m16431x().m16428a("Persisting first open", Long.valueOf(this.f20919G));
            m16326c().f20835h.m16397a(this.f20919G);
        }
        if (m16343G()) {
            C3762kf kfVar = this.f20925g;
            if (!TextUtils.isEmpty(m16309y().m16467C()) || !TextUtils.isEmpty(m16309y().m16466D())) {
                m16320i();
                if (C3748js.m15890a(m16309y().m16467C(), m16326c().m16411c(), m16309y().m16466D(), m16326c().m16408d())) {
                    mo15690D_().m16433v().m16429a("Rechecking which service to use due to a GMP App Id change");
                    m16326c().m16404f();
                    m16318k().m16480B();
                    this.f20939u.m16110H();
                    this.f20939u.m16112F();
                    m16326c().f20835h.m16397a(this.f20919G);
                    m16326c().f20837j.m16393a(null);
                }
                m16326c().m16410c(m16309y().m16467C());
                m16326c().m16407d(m16309y().m16466D());
            }
            m16321h().m16183a(m16326c().f20837j.m16394a());
            C3762kf kfVar2 = this.f20925g;
            if (C3327iz.m17425b() && this.f20926h.m15834a(C3769o.f21437aR) && !m16320i().m15863v() && !TextUtils.isEmpty(m16326c().f20850w.m16394a())) {
                mo15690D_().m16436e().m16429a("Remote config removed with active feature rollouts");
                m16326c().f20850w.m16393a(null);
            }
            if (!TextUtils.isEmpty(m16309y().m16467C()) || !TextUtils.isEmpty(m16309y().m16466D())) {
                boolean B = m16348B();
                if (!m16326c().m16400x() && !this.f20926h.m15823d()) {
                    m16326c().m16406d(!B);
                }
                if (B) {
                    m16321h().m16196I();
                }
                C3730jb jbVar = m16324e().f21259a;
                if (jbVar.f21277a.mo15692B_().m15808n(jbVar.f21277a.mo15674c().m16468B()) && C3340jl.m17412b() && jbVar.f21277a.mo15692B_().m15818e(jbVar.f21277a.mo15674c().m16468B(), C3769o.f21446ac)) {
                    jbVar.f21277a.mo15665j();
                    if (jbVar.f21277a.mo15691C_().m16417a(jbVar.f21277a.mo15663l().mo18446a())) {
                        jbVar.f21277a.mo15691C_().f20840m.m16395a(true);
                        if (Build.VERSION.SDK_INT >= 16) {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (runningAppProcessInfo.importance == 100) {
                                jbVar.f21277a.mo15690D_().m16431x().m16429a("Detected application was in foreground");
                                jbVar.m16033b(jbVar.f21277a.mo15663l().mo18446a(), false);
                            }
                        }
                    }
                }
                m16311w().m16090a(new AtomicReference<>());
            }
        } else if (m16348B()) {
            if (!m16320i().m15872d("android.permission.INTERNET")) {
                mo15690D_().m16450J_().m16429a("App is missing INTERNET permission");
            }
            if (!m16320i().m15872d("android.permission.ACCESS_NETWORK_STATE")) {
                mo15690D_().m16450J_().m16429a("App is missing ACCESS_NETWORK_STATE permission");
            }
            C3762kf kfVar3 = this.f20925g;
            if (!C2775c.m19172a(this.f20920b).m19181a() && !this.f20926h.m15800z()) {
                if (!C3611er.m16384a(this.f20920b)) {
                    mo15690D_().m16450J_().m16429a("AppMeasurementReceiver not registered/enabled");
                }
                if (!C3748js.m15918a(this.f20920b, false)) {
                    mo15690D_().m16450J_().m16429a("AppMeasurementService not registered/enabled");
                }
            }
            mo15690D_().m16450J_().m16429a("Uploading is not possible. App measurement disabled");
        }
        m16326c().f20842o.m16395a(this.f20926h.m15834a(C3769o.f21458ao));
        m16326c().f20843p.m16395a(this.f20926h.m15834a(C3769o.f21459ap));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final C3762kf mo15693A_() {
        return this.f20925g;
    }

    /* renamed from: b */
    public final C3763kg m16329b() {
        return this.f20926h;
    }

    /* renamed from: c */
    public final C3604ek m16326c() {
        m16333a((C3644fx) this.f20927i);
        return this.f20927i;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final C3589dw mo15690D_() {
        m16327b(this.f20928j);
        return this.f20928j;
    }

    /* renamed from: d */
    public final C3589dw m16325d() {
        C3589dw dwVar = this.f20928j;
        if (dwVar == null || !dwVar.m16216z()) {
            return null;
        }
        return this.f20928j;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final C3618ey mo15689E_() {
        m16327b(this.f20929k);
        return this.f20929k;
    }

    /* renamed from: e */
    public final C3721it m16324e() {
        m16328b(this.f20930l);
        return this.f20930l;
    }

    /* renamed from: f */
    public final C3610eq m16323f() {
        return this.f20942x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final C3618ey m16322g() {
        return this.f20929k;
    }

    /* renamed from: h */
    public final C3656gi m16321h() {
        m16328b(this.f20935q);
        return this.f20935q;
    }

    /* renamed from: i */
    public final C3748js m16320i() {
        m16333a((C3644fx) this.f20931m);
        return this.f20931m;
    }

    /* renamed from: j */
    public final C3587du m16319j() {
        m16333a((C3644fx) this.f20932n);
        return this.f20932n;
    }

    /* renamed from: k */
    public final C3585ds m16318k() {
        m16328b(this.f20938t);
        return this.f20938t;
    }

    /* renamed from: I */
    private final C3682hh m16341I() {
        m16327b(this.f20937s);
        return this.f20937s;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final Context mo15686H_() {
        return this.f20920b;
    }

    /* renamed from: n */
    public final boolean m16317n() {
        return TextUtils.isEmpty(this.f20921c);
    }

    /* renamed from: o */
    public final String m16316o() {
        return this.f20921c;
    }

    /* renamed from: r */
    public final String m16315r() {
        return this.f20922d;
    }

    /* renamed from: s */
    public final String m16314s() {
        return this.f20923e;
    }

    /* renamed from: u */
    public final boolean m16313u() {
        return this.f20924f;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final AbstractC2956f mo15663l() {
        return this.f20933o;
    }

    /* renamed from: v */
    public final C3687hm m16312v() {
        m16328b(this.f20934p);
        return this.f20934p;
    }

    /* renamed from: w */
    public final C3692hr m16311w() {
        m16328b(this.f20939u);
        return this.f20939u;
    }

    /* renamed from: x */
    public final C3701i m16310x() {
        m16327b(this.f20940v);
        return this.f20940v;
    }

    /* renamed from: y */
    public final C3586dt m16309y() {
        m16328b(this.f20941w);
        return this.f20941w;
    }

    /* renamed from: z */
    public final C3780z m16308z() {
        C3780z zVar = this.f20936r;
        if (zVar != null) {
            return zVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @VisibleForTesting
    /* renamed from: a */
    public static C3622fb m16337a(Context context, String str, String str2, Bundle bundle) {
        return m16338a(context, new zzv(0L, 0L, true, null, null, null, bundle));
    }

    /* renamed from: a */
    public static C3622fb m16338a(Context context, zzv zzvVar) {
        if (zzvVar != null && (zzvVar.f20602e == null || zzvVar.f20603f == null)) {
            zzvVar = new zzv(zzvVar.f20598a, zzvVar.f20599b, zzvVar.f20600c, zzvVar.f20601d, null, null, zzvVar.f20604g);
        }
        C2793aa.m19050a(context);
        C2793aa.m19050a(context.getApplicationContext());
        if (f20912a == null) {
            synchronized (C3622fb.class) {
                if (f20912a == null) {
                    f20912a = new C3622fb(new C3652ge(context, zzvVar));
                }
            }
        } else if (!(zzvVar == null || zzvVar.f20604g == null || !zzvVar.f20604g.containsKey("dataCollectionDefaultEnabled"))) {
            f20912a.m16330a(zzvVar.f20604g.getBoolean("dataCollectionDefaultEnabled"));
        }
        return f20912a;
    }

    /* renamed from: J */
    private final void m16340J() {
        if (!this.f20943y) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
    }

    /* renamed from: b */
    private static void m16327b(AbstractC3643fw fwVar) {
        if (fwVar == null) {
            throw new IllegalStateException("Component not created");
        } else if (!fwVar.m16216z()) {
            String valueOf = String.valueOf(fwVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* renamed from: b */
    private static void m16328b(AbstractC3569dc dcVar) {
        if (dcVar == null) {
            throw new IllegalStateException("Component not created");
        } else if (!dcVar.m16487v()) {
            String valueOf = String.valueOf(dcVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* renamed from: a */
    private static void m16333a(C3644fx fxVar) {
        if (fxVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16330a(boolean z) {
        this.f20914B = Boolean.valueOf(z);
    }

    @WorkerThread
    /* renamed from: A */
    public final boolean m16349A() {
        return this.f20914B != null && this.f20914B.booleanValue();
    }

    @WorkerThread
    /* renamed from: B */
    public final boolean m16348B() {
        boolean z;
        mo15689E_().mo15665j();
        m16340J();
        if (this.f20926h.m15834a(C3769o.f21452ai)) {
            if (this.f20926h.m15823d()) {
                return false;
            }
            Boolean bool = this.f20916D;
            if (bool != null && bool.booleanValue()) {
                return false;
            }
            Boolean u = m16326c().m16403u();
            if (u != null) {
                return u.booleanValue();
            }
            Boolean e = this.f20926h.m15820e();
            if (e != null) {
                return e.booleanValue();
            }
            Boolean bool2 = this.f20915C;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            if (C2699h.m19413c()) {
                return false;
            }
            if (!this.f20926h.m15834a(C3769o.f21447ad) || this.f20914B == null) {
                return true;
            }
            return this.f20914B.booleanValue();
        } else if (this.f20926h.m15823d()) {
            return false;
        } else {
            Boolean e2 = this.f20926h.m15820e();
            if (e2 != null) {
                z = e2.booleanValue();
            } else {
                z = !C2699h.m19413c();
                if (z && this.f20914B != null && C3769o.f21447ad.m16482a(null).booleanValue()) {
                    z = this.f20914B.booleanValue();
                }
            }
            return m16326c().m16409c(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public final long m16347C() {
        Long valueOf = Long.valueOf(m16326c().f20835h.m16398a());
        if (valueOf.longValue() == 0) {
            return this.f20919G;
        }
        return Math.min(this.f20919G, valueOf.longValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public final void m16346D() {
        C3762kf kfVar = this.f20925g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public final void m16345E() {
        C3762kf kfVar = this.f20925g;
        throw new IllegalStateException("Unexpected call on client side");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m16334a(AbstractC3643fw fwVar) {
        this.f20917E++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m16336a(AbstractC3569dc dcVar) {
        this.f20917E++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public final void m16344F() {
        this.f20918F.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: G */
    public final boolean m16343G() {
        m16340J();
        mo15689E_().mo15665j();
        Boolean bool = this.f20944z;
        if (bool == null || this.f20913A == 0 || (bool != null && !bool.booleanValue() && Math.abs(this.f20933o.mo18445b() - this.f20913A) > 1000)) {
            this.f20913A = this.f20933o.mo18445b();
            C3762kf kfVar = this.f20925g;
            boolean z = true;
            this.f20944z = Boolean.valueOf(m16320i().m15872d("android.permission.INTERNET") && m16320i().m15872d("android.permission.ACCESS_NETWORK_STATE") && (C2775c.m19172a(this.f20920b).m19181a() || this.f20926h.m15800z() || (C3611er.m16384a(this.f20920b) && C3748js.m15918a(this.f20920b, false))));
            if (this.f20944z.booleanValue()) {
                if (!m16320i().m15874c(m16309y().m16467C(), m16309y().m16466D()) && TextUtils.isEmpty(m16309y().m16466D())) {
                    z = false;
                }
                this.f20944z = Boolean.valueOf(z);
            }
        }
        return this.f20944z.booleanValue();
    }

    @WorkerThread
    /* renamed from: H */
    public final void m16342H() {
        mo15689E_().mo15665j();
        m16327b(m16341I());
        String B = m16309y().m16468B();
        Pair<String, Boolean> a = m16326c().m16415a(B);
        if (!this.f20926h.m15817f().booleanValue() || ((Boolean) a.second).booleanValue() || TextUtils.isEmpty((CharSequence) a.first)) {
            mo15690D_().m16432w().m16429a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
        } else if (!m16341I().m16138c()) {
            mo15690D_().m16436e().m16429a("Network is not available for Deferred Deep Link request. Skipping");
        } else {
            URL a2 = m16320i().m15920a(m16309y().mo15692B_().m15829b(), B, (String) a.first, m16326c().f20849v.m16398a() - 1);
            C3682hh I = m16341I();
            AbstractC3680hf ffVar = new AbstractC3680hf(this) { // from class: com.google.android.gms.measurement.internal.ff

                /* renamed from: a */
                private final C3622fb f20983a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20983a = this;
                }

                @Override // com.google.android.gms.measurement.internal.AbstractC3680hf
                /* renamed from: a */
                public final void mo16142a(String str, int i, Throwable th, byte[] bArr, Map map) {
                    this.f20983a.m16331a(str, i, th, bArr, map);
                }
            };
            I.mo15665j();
            I.m16219A();
            C2793aa.m19050a(a2);
            C2793aa.m19050a(ffVar);
            I.mo15689E_().m16356b(new RunnableC3684hj(I, B, a2, null, null, ffVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m16331a(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> queryIntentActivities;
        boolean z = true;
        if (!((i == 200 || i == 204 || i == 304) && th == null)) {
            mo15690D_().m16436e().m16427a("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
            return;
        }
        m16326c().f20848u.m16395a(true);
        if (bArr.length == 0) {
            mo15690D_().m16432w().m16429a("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String optString = jSONObject.optString("deeplink", "");
            String optString2 = jSONObject.optString("gclid", "");
            double optDouble = jSONObject.optDouble("timestamp", 0.0d);
            if (TextUtils.isEmpty(optString)) {
                mo15690D_().m16432w().m16429a("Deferred Deep Link is empty.");
                return;
            }
            C3748js i2 = m16320i();
            i2.mo15667h();
            if (TextUtils.isEmpty(optString) || (queryIntentActivities = i2.mo15686H_().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) == null || queryIntentActivities.isEmpty()) {
                z = false;
            }
            if (!z) {
                mo15690D_().m16436e().m16427a("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gclid", optString2);
            bundle.putString("_cis", "ddp");
            this.f20935q.m16178a(Debug.f31904c, "_cmp", bundle);
            C3748js i3 = m16320i();
            if (!TextUtils.isEmpty(optString) && i3.m15899a(optString, optDouble)) {
                i3.mo15686H_().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
            }
        } catch (JSONException e) {
            mo15690D_().m16450J_().m16428a("Failed to parse the Deferred Deep Link response. exception", e);
        }
    }
}
