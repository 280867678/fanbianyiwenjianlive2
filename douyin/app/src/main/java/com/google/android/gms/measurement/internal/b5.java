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
import com.google.android.gms.common.api.internal.h;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.p.c;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import com.google.android.gms.common.util.k;
import com.google.android.gms.internal.measurement.l9;
import com.google.android.gms.internal.measurement.m1;
import com.google.android.gms.internal.measurement.z8;
import com.google.android.gms.internal.measurement.zzv;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.s0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public class b5 implements z5 {
    private static volatile b5 G;
    private volatile Boolean A;
    @VisibleForTesting
    private Boolean B;
    @VisibleForTesting
    private Boolean C;
    private int D;
    private final long F;

    /* renamed from: a  reason: collision with root package name */
    private final Context f6433a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6434b;

    /* renamed from: c  reason: collision with root package name */
    private final String f6435c;

    /* renamed from: d  reason: collision with root package name */
    private final String f6436d;
    private final boolean e;
    private final fa f;
    private final ga g;
    private final k4 h;
    private final w3 i;
    private final y4 j;
    private final t8 k;
    private final s9 l;
    private final u3 m;
    private final g n;
    private final m7 o;
    private final i6 p;
    private final z q;
    private final h7 r;
    private s3 s;
    private r7 t;
    private i u;
    private t3 v;
    private q4 w;
    private Boolean y;
    private long z;
    private boolean x = false;
    private AtomicInteger E = new AtomicInteger(0);

    private b5(e6 e6Var) {
        Bundle bundle;
        boolean z = false;
        a0.a(e6Var);
        this.f = new fa(e6Var.f6471a);
        o.a(this.f);
        this.f6433a = e6Var.f6471a;
        this.f6434b = e6Var.f6472b;
        this.f6435c = e6Var.f6473c;
        this.f6436d = e6Var.f6474d;
        this.e = e6Var.h;
        this.A = e6Var.e;
        zzv zzvVar = e6Var.g;
        if (!(zzvVar == null || (bundle = zzvVar.u0) == null)) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzvVar.u0.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        m1.a(this.f6433a);
        this.n = k.e();
        this.F = this.n.b();
        this.g = new ga(this);
        k4 k4Var = new k4(this);
        k4Var.p();
        this.h = k4Var;
        w3 w3Var = new w3(this);
        w3Var.p();
        this.i = w3Var;
        s9 s9Var = new s9(this);
        s9Var.p();
        this.l = s9Var;
        u3 u3Var = new u3(this);
        u3Var.p();
        this.m = u3Var;
        this.q = new z(this);
        m7 m7Var = new m7(this);
        m7Var.y();
        this.o = m7Var;
        i6 i6Var = new i6(this);
        i6Var.y();
        this.p = i6Var;
        t8 t8Var = new t8(this);
        t8Var.y();
        this.k = t8Var;
        h7 h7Var = new h7(this);
        h7Var.p();
        this.r = h7Var;
        y4 y4Var = new y4(this);
        y4Var.p();
        this.j = y4Var;
        zzv zzvVar2 = e6Var.g;
        if (!(zzvVar2 == null || zzvVar2.p0 == 0)) {
            z = true;
        }
        boolean z2 = !z;
        if (this.f6433a.getApplicationContext() instanceof Application) {
            i6 u = u();
            if (u.f().getApplicationContext() instanceof Application) {
                Application application = (Application) u.f().getApplicationContext();
                if (u.f6518c == null) {
                    u.f6518c = new b7(u, null);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(u.f6518c);
                    application.registerActivityLifecycleCallbacks(u.f6518c);
                    u.b().C().a("Registered activity lifecycle callback");
                }
            }
        } else {
            b().x().a("Application context is not an Application");
        }
        this.j.a(new d5(this, e6Var));
    }

    private final h7 I() {
        b(this.r);
        return this.r;
    }

    private final void J() {
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void a(e6 e6Var) {
        String str;
        y3 y3Var;
        a().g();
        ga.x();
        i iVar = new i(this);
        iVar.p();
        this.u = iVar;
        t3 t3Var = new t3(this, e6Var.f);
        t3Var.y();
        this.v = t3Var;
        s3 s3Var = new s3(this);
        s3Var.y();
        this.s = s3Var;
        r7 r7Var = new r7(this);
        r7Var.y();
        this.t = r7Var;
        this.l.r();
        this.h.r();
        this.w = new q4(this);
        this.v.z();
        b().A().a("App measurement is starting up, version", Long.valueOf(this.g.n()));
        b().A().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String B = t3Var.B();
        if (TextUtils.isEmpty(this.f6434b)) {
            if (v().d(B)) {
                str = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.";
                y3Var = b().A();
            } else {
                y3Var = b().A();
                String valueOf = String.valueOf(B);
                str = valueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(valueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ");
            }
            y3Var.a(str);
        }
        b().B().a("Debug-level message logging enabled");
        if (this.D != this.E.get()) {
            b().u().a("Not all components initialized", Integer.valueOf(this.D), Integer.valueOf(this.E.get()));
        }
        this.x = true;
    }

    public final String A() {
        return this.f6435c;
    }

    public final String B() {
        return this.f6436d;
    }

    public final boolean C() {
        return this.e;
    }

    public final m7 D() {
        b(this.o);
        return this.o;
    }

    public final r7 E() {
        b(this.t);
        return this.t;
    }

    public final i F() {
        b(this.u);
        return this.u;
    }

    public final t3 G() {
        b(this.v);
        return this.v;
    }

    public final z H() {
        z zVar = this.q;
        if (zVar != null) {
            return zVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final w3 b() {
        b(this.i);
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final void c() {
        a().g();
        if (o().e.a() == 0) {
            o().e.a(this.n.b());
        }
        if (Long.valueOf(o().j.a()).longValue() == 0) {
            b().C().a("Persisting first open", Long.valueOf(this.F));
            o().j.a(this.F);
        }
        if (k()) {
            if (!TextUtils.isEmpty(G().C()) || !TextUtils.isEmpty(G().D())) {
                v();
                if (s9.a(G().C(), o().u(), G().D(), o().v())) {
                    b().A().a("Rechecking which service to use due to a GMP App Id change");
                    o().x();
                    x().B();
                    this.t.H();
                    this.t.F();
                    o().j.a(this.F);
                    o().l.a(null);
                }
                o().c(G().C());
                o().d(G().D());
            }
            u().a(o().l.a());
            if (z8.a() && this.g.a(o.X0) && !v().y() && !TextUtils.isEmpty(o().B.a())) {
                b().x().a("Remote config removed with active feature rollouts");
                o().B.a(null);
            }
            if (!TextUtils.isEmpty(G().C()) || !TextUtils.isEmpty(G().D())) {
                boolean e = e();
                if (!o().B() && !this.g.p()) {
                    o().d(!e);
                }
                if (e) {
                    u().I();
                }
                b9 b9Var = r().f6644d;
                if (b9Var.f6440b.m().n(b9Var.f6440b.p().B()) && l9.a() && b9Var.f6440b.m().e(b9Var.f6440b.p().B(), o.g0)) {
                    b9Var.f6440b.g();
                    if (b9Var.f6440b.k().a(b9Var.f6440b.l().b())) {
                        b9Var.f6440b.k().r.a(true);
                        if (Build.VERSION.SDK_INT >= 16) {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (runningAppProcessInfo.importance == 100) {
                                b9Var.f6440b.b().C().a("Detected application was in foreground");
                                b9Var.b(b9Var.f6440b.l().b(), false);
                            }
                        }
                    }
                }
                E().a(new AtomicReference<>());
            }
        } else if (e()) {
            if (!v().c("android.permission.INTERNET")) {
                b().u().a("App is missing INTERNET permission");
            }
            if (!v().c("android.permission.ACCESS_NETWORK_STATE")) {
                b().u().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!c.a(this.f6433a).a() && !this.g.v()) {
                if (!r4.a(this.f6433a)) {
                    b().u().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!s9.a(this.f6433a, false)) {
                    b().u().a("AppMeasurementService not registered/enabled");
                }
            }
            b().u().a("Uploading is not possible. App measurement disabled");
        }
        o().t.a(this.g.a(o.s0));
        o().u.a(this.g.a(o.t0));
    }

    @WorkerThread
    public final boolean d() {
        return this.A != null && this.A.booleanValue();
    }

    @WorkerThread
    public final boolean e() {
        boolean z;
        a().g();
        J();
        if (this.g.a(o.m0)) {
            if (this.g.p()) {
                return false;
            }
            Boolean bool = this.C;
            if (bool != null && bool.booleanValue()) {
                return false;
            }
            Boolean y = o().y();
            if (y != null) {
                return y.booleanValue();
            }
            Boolean r = this.g.r();
            if (r != null) {
                return r.booleanValue();
            }
            Boolean bool2 = this.B;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            if (h.d()) {
                return false;
            }
            if (!this.g.a(o.h0) || this.A == null) {
                return true;
            }
            return this.A.booleanValue();
        } else if (this.g.p()) {
            return false;
        } else {
            Boolean r2 = this.g.r();
            if (r2 != null) {
                z = r2.booleanValue();
            } else {
                z = !h.d();
                if (z && this.A != null && o.h0.a(null).booleanValue()) {
                    z = this.A.booleanValue();
                }
            }
            return o().c(z);
        }
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final Context f() {
        return this.f6433a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long g() {
        Long valueOf = Long.valueOf(o().j.a());
        if (valueOf.longValue() == 0) {
            return this.F;
        }
        return Math.min(this.F, valueOf.longValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void h() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j() {
        this.E.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final boolean k() {
        J();
        a().g();
        Boolean bool = this.y;
        if (bool == null || this.z == 0 || (bool != null && !bool.booleanValue() && Math.abs(this.n.a() - this.z) > 1000)) {
            this.z = this.n.a();
            boolean z = true;
            this.y = Boolean.valueOf(v().c("android.permission.INTERNET") && v().c("android.permission.ACCESS_NETWORK_STATE") && (c.a(this.f6433a).a() || this.g.v() || (r4.a(this.f6433a) && s9.a(this.f6433a, false))));
            if (this.y.booleanValue()) {
                if (!v().c(G().C(), G().D()) && TextUtils.isEmpty(G().D())) {
                    z = false;
                }
                this.y = Boolean.valueOf(z);
            }
        }
        return this.y.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final g l() {
        return this.n;
    }

    @WorkerThread
    public final void m() {
        a().g();
        b(I());
        String B = G().B();
        Pair<String, Boolean> a2 = o().a(B);
        if (!this.g.s().booleanValue() || ((Boolean) a2.second).booleanValue() || TextUtils.isEmpty((CharSequence) a2.first)) {
            b().B().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
        } else if (!I().u()) {
            b().x().a("Network is not available for Deferred Deep Link request. Skipping");
        } else {
            URL a3 = v().a(G().m().n(), B, (String) a2.first, o().A.a() - 1);
            h7 I = I();
            f7 f5Var = new f7(this) { // from class: com.google.android.gms.measurement.internal.f5

                /* renamed from: a  reason: collision with root package name */
                private final b5 f6483a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6483a = this;
                }

                @Override // com.google.android.gms.measurement.internal.f7
                public final void a(String str, int i, Throwable th, byte[] bArr, Map map) {
                    this.f6483a.a(str, i, th, bArr, map);
                }
            };
            I.g();
            I.o();
            a0.a(a3);
            a0.a(f5Var);
            I.a().b(new j7(I, B, a3, null, null, f5Var));
        }
    }

    public final ga n() {
        return this.g;
    }

    public final k4 o() {
        a((x5) this.h);
        return this.h;
    }

    public final w3 p() {
        w3 w3Var = this.i;
        if (w3Var == null || !w3Var.t()) {
            return null;
        }
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final fa q() {
        return this.f;
    }

    public final t8 r() {
        b(this.k);
        return this.k;
    }

    public final q4 s() {
        return this.w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final y4 t() {
        return this.j;
    }

    public final i6 u() {
        b(this.p);
        return this.p;
    }

    public final s9 v() {
        a((x5) this.l);
        return this.l;
    }

    public final u3 w() {
        a((x5) this.m);
        return this.m;
    }

    public final s3 x() {
        b(this.s);
        return this.s;
    }

    public final boolean y() {
        return TextUtils.isEmpty(this.f6434b);
    }

    public final String z() {
        return this.f6434b;
    }

    private static void b(w5 w5Var) {
        if (w5Var == null) {
            throw new IllegalStateException("Component not created");
        } else if (!w5Var.t()) {
            String valueOf = String.valueOf(w5Var.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    private static void b(c3 c3Var) {
        if (c3Var == null) {
            throw new IllegalStateException("Component not created");
        } else if (!c3Var.w()) {
            String valueOf = String.valueOf(c3Var.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final y4 a() {
        b(this.j);
        return this.j;
    }

    @VisibleForTesting
    public static b5 a(Context context, String str, String str2, Bundle bundle) {
        return a(context, new zzv(0L, 0L, true, null, null, null, bundle));
    }

    public static b5 a(Context context, zzv zzvVar) {
        Bundle bundle;
        if (zzvVar != null && (zzvVar.s0 == null || zzvVar.t0 == null)) {
            zzvVar = new zzv(zzvVar.o0, zzvVar.p0, zzvVar.q0, zzvVar.r0, null, null, zzvVar.u0);
        }
        a0.a(context);
        a0.a(context.getApplicationContext());
        if (G == null) {
            synchronized (b5.class) {
                if (G == null) {
                    G = new b5(new e6(context, zzvVar));
                }
            }
        } else if (!(zzvVar == null || (bundle = zzvVar.u0) == null || !bundle.containsKey("dataCollectionDefaultEnabled"))) {
            G.a(zzvVar.u0.getBoolean("dataCollectionDefaultEnabled"));
        }
        return G;
    }

    private static void a(x5 x5Var) {
        if (x5Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(boolean z) {
        this.A = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(w5 w5Var) {
        this.D++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(c3 c3Var) {
        this.D++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> queryIntentActivities;
        boolean z = true;
        if (!((i == 200 || i == 204 || i == 304) && th == null)) {
            b().x().a("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
            return;
        }
        o().z.a(true);
        if (bArr.length == 0) {
            b().B().a("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String optString = jSONObject.optString("deeplink", "");
            String optString2 = jSONObject.optString("gclid", "");
            double optDouble = jSONObject.optDouble("timestamp", 0.0d);
            if (TextUtils.isEmpty(optString)) {
                b().B().a("Deferred Deep Link is empty.");
                return;
            }
            s9 v = v();
            v.d();
            if (TextUtils.isEmpty(optString) || (queryIntentActivities = v.f().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) == null || queryIntentActivities.isEmpty()) {
                z = false;
            }
            if (!z) {
                b().x().a("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gclid", optString2);
            bundle.putString("_cis", "ddp");
            this.p.a(s0.f10237c, "_cmp", bundle);
            s9 v2 = v();
            if (!TextUtils.isEmpty(optString) && v2.a(optString, optDouble)) {
                v2.f().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
            }
        } catch (JSONException e) {
            b().u().a("Failed to parse the Deferred Deep Link response. exception", e);
        }
    }
}
