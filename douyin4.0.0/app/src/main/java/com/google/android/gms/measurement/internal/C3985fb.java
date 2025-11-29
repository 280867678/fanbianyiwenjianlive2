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
import com.google.android.gms.common.api.internal.C3062h;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.C3324k;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3476bm;
import com.google.android.gms.internal.measurement.C3690iz;
import com.google.android.gms.internal.measurement.C3703jl;
import com.google.android.gms.internal.measurement.zzv;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.C7025as;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fb */
/* loaded from: classes.dex */
public class C3985fb implements AbstractC4009fz {

    /* renamed from: a */
    private static volatile C3985fb f22938a;

    /* renamed from: A */
    private long f22939A;

    /* renamed from: B */
    private volatile Boolean f22940B;
    @VisibleForTesting

    /* renamed from: C */
    private Boolean f22941C;
    @VisibleForTesting

    /* renamed from: D */
    private Boolean f22942D;

    /* renamed from: E */
    private int f22943E;

    /* renamed from: G */
    private final long f22945G;

    /* renamed from: b */
    private final Context f22946b;

    /* renamed from: c */
    private final String f22947c;

    /* renamed from: d */
    private final String f22948d;

    /* renamed from: e */
    private final String f22949e;

    /* renamed from: f */
    private final boolean f22950f;

    /* renamed from: g */
    private final C4125kf f22951g;

    /* renamed from: h */
    private final C4126kg f22952h;

    /* renamed from: i */
    private final C3967ek f22953i;

    /* renamed from: j */
    private final C3952dw f22954j;

    /* renamed from: k */
    private final C3981ey f22955k;

    /* renamed from: l */
    private final C4084it f22956l;

    /* renamed from: m */
    private final C4111js f22957m;

    /* renamed from: n */
    private final C3950du f22958n;

    /* renamed from: o */
    private final AbstractC3319f f22959o;

    /* renamed from: p */
    private final C4050hm f22960p;

    /* renamed from: q */
    private final C4019gi f22961q;

    /* renamed from: r */
    private final C4143z f22962r;

    /* renamed from: s */
    private final C4045hh f22963s;

    /* renamed from: t */
    private C3948ds f22964t;

    /* renamed from: u */
    private C4055hr f22965u;

    /* renamed from: v */
    private C4064i f22966v;

    /* renamed from: w */
    private C3949dt f22967w;

    /* renamed from: x */
    private C3973eq f22968x;

    /* renamed from: z */
    private Boolean f22970z;

    /* renamed from: y */
    private boolean f22969y = false;

    /* renamed from: F */
    private AtomicInteger f22944F = new AtomicInteger(0);

    private C3985fb(C4015ge geVar) {
        boolean z = false;
        C3156aa.m21635a(geVar);
        this.f22951g = new C4125kf(geVar.f23071a);
        C4132o.m18353a(this.f22951g);
        this.f22946b = geVar.f23071a;
        this.f22947c = geVar.f23072b;
        this.f22948d = geVar.f23073c;
        this.f22949e = geVar.f23074d;
        this.f22950f = geVar.f23078h;
        this.f22940B = geVar.f23075e;
        zzv zzvVar = geVar.f23077g;
        if (!(zzvVar == null || zzvVar.f22630g == null)) {
            Object obj = zzvVar.f22630g.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.f22941C = (Boolean) obj;
            }
            Object obj2 = zzvVar.f22630g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.f22942D = (Boolean) obj2;
            }
        }
        AbstractC3476bm.m20737a(this.f22946b);
        this.f22959o = C3324k.m21027e();
        this.f22945G = this.f22959o.mo21031a();
        this.f22952h = new C4126kg(this);
        C3967ek ekVar = new C3967ek(this);
        ekVar.m18803B();
        this.f22953i = ekVar;
        C3952dw dwVar = new C3952dw(this);
        dwVar.m18803B();
        this.f22954j = dwVar;
        C4111js jsVar = new C4111js(this);
        jsVar.m18803B();
        this.f22957m = jsVar;
        C3950du duVar = new C3950du(this);
        duVar.m18803B();
        this.f22958n = duVar;
        this.f22962r = new C4143z(this);
        C4050hm hmVar = new C4050hm(this);
        hmVar.m19070x();
        this.f22960p = hmVar;
        C4019gi giVar = new C4019gi(this);
        giVar.m19070x();
        this.f22961q = giVar;
        C4084it itVar = new C4084it(this);
        itVar.m19070x();
        this.f22956l = itVar;
        C4045hh hhVar = new C4045hh(this);
        hhVar.m18803B();
        this.f22963s = hhVar;
        C3981ey eyVar = new C3981ey(this);
        eyVar.m18803B();
        this.f22955k = eyVar;
        if (!(geVar.f23077g == null || geVar.f23077g.f22625b == 0)) {
            z = true;
        }
        boolean z2 = !z;
        C4125kf kfVar = this.f22951g;
        if (this.f22946b.getApplicationContext() instanceof Application) {
            C4019gi h = m18906h();
            if (h.mo18272G_().getApplicationContext() instanceof Application) {
                Application application = (Application) h.mo18272G_().getApplicationContext();
                if (h.f23084a == null) {
                    h.f23084a = new C4039hb(h, null);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(h.f23084a);
                    application.registerActivityLifecycleCallbacks(h.f23084a);
                    h.mo18276C_().m19016x().m19014a("Registered activity lifecycle callback");
                }
            }
        } else {
            mo18276C_().m19021e().m19014a("Application context is not an Application");
        }
        this.f22955k.m18946a(new RunnableC3987fd(this, geVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m18917a(C4015ge geVar) {
        String str;
        C3954dy dyVar;
        mo18275D_().mo18251j();
        C4126kg.m18420a();
        C4064i iVar = new C4064i(this);
        iVar.m18803B();
        this.f22966v = iVar;
        C3949dt dtVar = new C3949dt(this, geVar.f23076f);
        dtVar.m19070x();
        this.f22967w = dtVar;
        C3948ds dsVar = new C3948ds(this);
        dsVar.m19070x();
        this.f22964t = dsVar;
        C4055hr hrVar = new C4055hr(this);
        hrVar.m19070x();
        this.f22965u = hrVar;
        this.f22957m.m18802C();
        this.f22953i.m18802C();
        this.f22968x = new C3973eq(this);
        this.f22967w.m19069y();
        mo18276C_().m19018v().m19013a("App measurement is starting up, version", Long.valueOf(this.f22952h.m18414b()));
        C4125kf kfVar = this.f22951g;
        mo18276C_().m19018v().m19014a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        C4125kf kfVar2 = this.f22951g;
        String B = dtVar.m19053B();
        if (TextUtils.isEmpty(this.f22947c)) {
            if (m18905i().m18452f(B)) {
                str = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.";
                dyVar = mo18276C_().m19018v();
            } else {
                dyVar = mo18276C_().m19018v();
                String valueOf = String.valueOf(B);
                str = valueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(valueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ");
            }
            dyVar.m19014a(str);
        }
        mo18276C_().m19017w().m19014a("Debug-level message logging enabled");
        if (this.f22943E != this.f22944F.get()) {
            mo18276C_().m19035I_().m19012a("Not all components initialized", Integer.valueOf(this.f22943E), Integer.valueOf(this.f22944F.get()));
        }
        this.f22969y = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18924a() {
        mo18275D_().mo18251j();
        if (m18911c().f22856c.m18983a() == 0) {
            m18911c().f22856c.m18982a(this.f22959o.mo21031a());
        }
        if (Long.valueOf(m18911c().f22861h.m18983a()).longValue() == 0) {
            mo18276C_().m19016x().m19013a("Persisting first open", Long.valueOf(this.f22945G));
            m18911c().f22861h.m18982a(this.f22945G);
        }
        if (m18928G()) {
            C4125kf kfVar = this.f22951g;
            if (!TextUtils.isEmpty(m18894y().m19052C()) || !TextUtils.isEmpty(m18894y().m19051D())) {
                m18905i();
                if (C4111js.m18475a(m18894y().m19052C(), m18911c().m18996c(), m18894y().m19051D(), m18911c().m18993d())) {
                    mo18276C_().m19018v().m19014a("Rechecking which service to use due to a GMP App Id change");
                    m18911c().m18989f();
                    m18903k().m19065B();
                    this.f22965u.m18695H();
                    this.f22965u.m18697F();
                    m18911c().f22861h.m18982a(this.f22945G);
                    m18911c().f22863j.m18978a(null);
                }
                m18911c().m18995c(m18894y().m19052C());
                m18911c().m18992d(m18894y().m19051D());
            }
            m18906h().m18768a(m18911c().f22863j.m18979a());
            C4125kf kfVar2 = this.f22951g;
            if (C3690iz.m20010b() && this.f22952h.m18419a(C4132o.f23463aR) && !m18905i().m18448v() && !TextUtils.isEmpty(m18911c().f22876w.m18979a())) {
                mo18276C_().m19021e().m19014a("Remote config removed with active feature rollouts");
                m18911c().f22876w.m18978a(null);
            }
            if (!TextUtils.isEmpty(m18894y().m19052C()) || !TextUtils.isEmpty(m18894y().m19051D())) {
                boolean B = m18933B();
                if (!m18911c().m18985x() && !this.f22952h.m18408d()) {
                    m18911c().m18991d(!B);
                }
                if (B) {
                    m18906h().m18781I();
                }
                C4093jb jbVar = m18909e().f23285a;
                if (jbVar.f23303a.mo18278A_().m18393n(jbVar.f23303a.mo18260c().m19053B()) && C3703jl.m19997b() && jbVar.f23303a.mo18278A_().m18403e(jbVar.f23303a.mo18260c().m19053B(), C4132o.f23472ac)) {
                    jbVar.f23303a.mo18251j();
                    if (jbVar.f23303a.mo18277B_().m19002a(jbVar.f23303a.mo18249l().mo21031a())) {
                        jbVar.f23303a.mo18277B_().f22866m.m18980a(true);
                        if (Build.VERSION.SDK_INT >= 16) {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (runningAppProcessInfo.importance == 100) {
                                jbVar.f23303a.mo18276C_().m19016x().m19014a("Detected application was in foreground");
                                jbVar.m18618b(jbVar.f23303a.mo18249l().mo21031a(), false);
                            }
                        }
                    }
                }
                m18896w().m18675a(new AtomicReference<>());
            }
        } else if (m18933B()) {
            if (!m18905i().m18457d("android.permission.INTERNET")) {
                mo18276C_().m19035I_().m19014a("App is missing INTERNET permission");
            }
            if (!m18905i().m18457d("android.permission.ACCESS_NETWORK_STATE")) {
                mo18276C_().m19035I_().m19014a("App is missing ACCESS_NETWORK_STATE permission");
            }
            C4125kf kfVar3 = this.f22951g;
            if (!C3138c.m21757a(this.f22946b).m21766a() && !this.f22952h.m18385z()) {
                if (!C3974er.m18969a(this.f22946b)) {
                    mo18276C_().m19035I_().m19014a("AppMeasurementReceiver not registered/enabled");
                }
                if (!C4111js.m18503a(this.f22946b, false)) {
                    mo18276C_().m19035I_().m19014a("AppMeasurementService not registered/enabled");
                }
            }
            mo18276C_().m19035I_().m19014a("Uploading is not possible. App measurement disabled");
        }
        m18911c().f22868o.m18980a(this.f22952h.m18419a(C4132o.f23484ao));
        m18911c().f22869p.m18980a(this.f22952h.m18419a(C4132o.f23485ap));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final C4125kf mo18247z_() {
        return this.f22951g;
    }

    /* renamed from: b */
    public final C4126kg m18914b() {
        return this.f22952h;
    }

    /* renamed from: c */
    public final C3967ek m18911c() {
        m18918a((C4007fx) this.f22953i);
        return this.f22953i;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final C3952dw mo18276C_() {
        m18912b(this.f22954j);
        return this.f22954j;
    }

    /* renamed from: d */
    public final C3952dw m18910d() {
        C3952dw dwVar = this.f22954j;
        if (dwVar == null || !dwVar.m18801z()) {
            return null;
        }
        return this.f22954j;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final C3981ey mo18275D_() {
        m18912b(this.f22955k);
        return this.f22955k;
    }

    /* renamed from: e */
    public final C4084it m18909e() {
        m18913b(this.f22956l);
        return this.f22956l;
    }

    /* renamed from: f */
    public final C3973eq m18908f() {
        return this.f22968x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final C3981ey m18907g() {
        return this.f22955k;
    }

    /* renamed from: h */
    public final C4019gi m18906h() {
        m18913b(this.f22961q);
        return this.f22961q;
    }

    /* renamed from: i */
    public final C4111js m18905i() {
        m18918a((C4007fx) this.f22957m);
        return this.f22957m;
    }

    /* renamed from: j */
    public final C3950du m18904j() {
        m18918a((C4007fx) this.f22958n);
        return this.f22958n;
    }

    /* renamed from: k */
    public final C3948ds m18903k() {
        m18913b(this.f22964t);
        return this.f22964t;
    }

    /* renamed from: I */
    private final C4045hh m18926I() {
        m18912b(this.f22963s);
        return this.f22963s;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final Context mo18272G_() {
        return this.f22946b;
    }

    /* renamed from: n */
    public final boolean m18902n() {
        return TextUtils.isEmpty(this.f22947c);
    }

    /* renamed from: o */
    public final String m18901o() {
        return this.f22947c;
    }

    /* renamed from: r */
    public final String m18900r() {
        return this.f22948d;
    }

    /* renamed from: s */
    public final String m18899s() {
        return this.f22949e;
    }

    /* renamed from: u */
    public final boolean m18898u() {
        return this.f22950f;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final AbstractC3319f mo18249l() {
        return this.f22959o;
    }

    /* renamed from: v */
    public final C4050hm m18897v() {
        m18913b(this.f22960p);
        return this.f22960p;
    }

    /* renamed from: w */
    public final C4055hr m18896w() {
        m18913b(this.f22965u);
        return this.f22965u;
    }

    /* renamed from: x */
    public final C4064i m18895x() {
        m18912b(this.f22966v);
        return this.f22966v;
    }

    /* renamed from: y */
    public final C3949dt m18894y() {
        m18913b(this.f22967w);
        return this.f22967w;
    }

    /* renamed from: z */
    public final C4143z m18893z() {
        C4143z zVar = this.f22962r;
        if (zVar != null) {
            return zVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @VisibleForTesting
    /* renamed from: a */
    public static C3985fb m18922a(Context context, String str, String str2, Bundle bundle) {
        return m18923a(context, new zzv(0L, 0L, true, null, null, null, bundle));
    }

    /* renamed from: a */
    public static C3985fb m18923a(Context context, zzv zzvVar) {
        if (zzvVar != null && (zzvVar.f22628e == null || zzvVar.f22629f == null)) {
            zzvVar = new zzv(zzvVar.f22624a, zzvVar.f22625b, zzvVar.f22626c, zzvVar.f22627d, null, null, zzvVar.f22630g);
        }
        C3156aa.m21635a(context);
        C3156aa.m21635a(context.getApplicationContext());
        if (f22938a == null) {
            synchronized (C3985fb.class) {
                if (f22938a == null) {
                    f22938a = new C3985fb(new C4015ge(context, zzvVar));
                }
            }
        } else if (!(zzvVar == null || zzvVar.f22630g == null || !zzvVar.f22630g.containsKey("dataCollectionDefaultEnabled"))) {
            f22938a.m18915a(zzvVar.f22630g.getBoolean("dataCollectionDefaultEnabled"));
        }
        return f22938a;
    }

    /* renamed from: J */
    private final void m18925J() {
        if (!this.f22969y) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
    }

    /* renamed from: b */
    private static void m18912b(AbstractC4006fw fwVar) {
        if (fwVar == null) {
            throw new IllegalStateException("Component not created");
        } else if (!fwVar.m18801z()) {
            String valueOf = String.valueOf(fwVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* renamed from: b */
    private static void m18913b(AbstractC3932dc dcVar) {
        if (dcVar == null) {
            throw new IllegalStateException("Component not created");
        } else if (!dcVar.m19072v()) {
            String valueOf = String.valueOf(dcVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* renamed from: a */
    private static void m18918a(C4007fx fxVar) {
        if (fxVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18915a(boolean z) {
        this.f22940B = Boolean.valueOf(z);
    }

    @WorkerThread
    /* renamed from: A */
    public final boolean m18934A() {
        return this.f22940B != null && this.f22940B.booleanValue();
    }

    @WorkerThread
    /* renamed from: B */
    public final boolean m18933B() {
        boolean z;
        mo18275D_().mo18251j();
        m18925J();
        if (this.f22952h.m18419a(C4132o.f23478ai)) {
            if (this.f22952h.m18408d()) {
                return false;
            }
            Boolean bool = this.f22942D;
            if (bool != null && bool.booleanValue()) {
                return false;
            }
            Boolean u = m18911c().m18988u();
            if (u != null) {
                return u.booleanValue();
            }
            Boolean e = this.f22952h.m18405e();
            if (e != null) {
                return e.booleanValue();
            }
            Boolean bool2 = this.f22941C;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            if (C3062h.m21998c()) {
                return false;
            }
            if (!this.f22952h.m18419a(C4132o.f23473ad) || this.f22940B == null) {
                return true;
            }
            return this.f22940B.booleanValue();
        } else if (this.f22952h.m18408d()) {
            return false;
        } else {
            Boolean e2 = this.f22952h.m18405e();
            if (e2 != null) {
                z = e2.booleanValue();
            } else {
                z = !C3062h.m21998c();
                if (z && this.f22940B != null && C4132o.f23473ad.m19067a(null).booleanValue()) {
                    z = this.f22940B.booleanValue();
                }
            }
            return m18911c().m18994c(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public final long m18932C() {
        Long valueOf = Long.valueOf(m18911c().f22861h.m18983a());
        if (valueOf.longValue() == 0) {
            return this.f22945G;
        }
        return Math.min(this.f22945G, valueOf.longValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public final void m18931D() {
        C4125kf kfVar = this.f22951g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public final void m18930E() {
        C4125kf kfVar = this.f22951g;
        throw new IllegalStateException("Unexpected call on client side");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18919a(AbstractC4006fw fwVar) {
        this.f22943E++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18921a(AbstractC3932dc dcVar) {
        this.f22943E++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public final void m18929F() {
        this.f22944F.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: G */
    public final boolean m18928G() {
        m18925J();
        mo18275D_().mo18251j();
        Boolean bool = this.f22970z;
        if (bool == null || this.f22939A == 0 || (bool != null && !bool.booleanValue() && Math.abs(this.f22959o.mo21030b() - this.f22939A) > 1000)) {
            this.f22939A = this.f22959o.mo21030b();
            C4125kf kfVar = this.f22951g;
            boolean z = true;
            this.f22970z = Boolean.valueOf(m18905i().m18457d("android.permission.INTERNET") && m18905i().m18457d("android.permission.ACCESS_NETWORK_STATE") && (C3138c.m21757a(this.f22946b).m21766a() || this.f22952h.m18385z() || (C3974er.m18969a(this.f22946b) && C4111js.m18503a(this.f22946b, false))));
            if (this.f22970z.booleanValue()) {
                if (!m18905i().m18459c(m18894y().m19052C(), m18894y().m19051D()) && TextUtils.isEmpty(m18894y().m19051D())) {
                    z = false;
                }
                this.f22970z = Boolean.valueOf(z);
            }
        }
        return this.f22970z.booleanValue();
    }

    @WorkerThread
    /* renamed from: H */
    public final void m18927H() {
        mo18275D_().mo18251j();
        m18912b(m18926I());
        String B = m18894y().m19053B();
        Pair<String, Boolean> a = m18911c().m19000a(B);
        if (!this.f22952h.m18402f().booleanValue() || ((Boolean) a.second).booleanValue() || TextUtils.isEmpty((CharSequence) a.first)) {
            mo18276C_().m19017w().m19014a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
        } else if (!m18926I().m18723c()) {
            mo18276C_().m19021e().m19014a("Network is not available for Deferred Deep Link request. Skipping");
        } else {
            URL a2 = m18905i().m18505a(m18894y().mo18278A_().m18414b(), B, (String) a.first, m18911c().f22875v.m18983a() - 1);
            C4045hh I = m18926I();
            AbstractC4043hf ffVar = new AbstractC4043hf(this) { // from class: com.google.android.gms.measurement.internal.ff

                /* renamed from: a */
                private final C3985fb f23009a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23009a = this;
                }

                @Override // com.google.android.gms.measurement.internal.AbstractC4043hf
                /* renamed from: a */
                public final void mo18727a(String str, int i, Throwable th, byte[] bArr, Map map) {
                    this.f23009a.m18916a(str, i, th, bArr, map);
                }
            };
            I.mo18251j();
            I.m18804A();
            C3156aa.m21635a(a2);
            C3156aa.m21635a(ffVar);
            I.mo18275D_().m18941b(new RunnableC4047hj(I, B, a2, null, null, ffVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m18916a(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> queryIntentActivities;
        boolean z = true;
        if (!((i == 200 || i == 204 || i == 304) && th == null)) {
            mo18276C_().m19021e().m19012a("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
            return;
        }
        m18911c().f22874u.m18980a(true);
        if (bArr.length == 0) {
            mo18276C_().m19017w().m19014a("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String optString = jSONObject.optString("deeplink", "");
            String optString2 = jSONObject.optString("gclid", "");
            double optDouble = jSONObject.optDouble("timestamp", 0.0d);
            if (TextUtils.isEmpty(optString)) {
                mo18276C_().m19017w().m19014a("Deferred Deep Link is empty.");
                return;
            }
            C4111js i2 = m18905i();
            i2.mo18253h();
            if (TextUtils.isEmpty(optString) || (queryIntentActivities = i2.mo18272G_().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) == null || queryIntentActivities.isEmpty()) {
                z = false;
            }
            if (!z) {
                mo18276C_().m19021e().m19012a("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gclid", optString2);
            bundle.putString("_cis", "ddp");
            this.f22961q.m18763a(C7025as.f35422c, "_cmp", bundle);
            C4111js i3 = m18905i();
            if (!TextUtils.isEmpty(optString) && i3.m18484a(optString, optDouble)) {
                i3.mo18272G_().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
            }
        } catch (JSONException e) {
            mo18276C_().m19035I_().m19013a("Failed to parse the Deferred Deep Link response. exception", e);
        }
    }
}
