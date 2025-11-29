package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.app.c.b;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.api.internal.h;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import com.google.android.gms.internal.measurement.db;
import com.google.android.gms.internal.measurement.z8;
import com.google.android.gms.measurement.a.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.s0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class i6 extends c3 {
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    protected b7 f6518c;

    /* renamed from: d  reason: collision with root package name */
    private c6 f6519d;
    private boolean f;
    private final Set<g6> e = new CopyOnWriteArraySet();
    @VisibleForTesting
    protected boolean h = true;
    private final AtomicReference<String> g = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: protected */
    public i6(b5 b5Var) {
        super(b5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void M() {
        if (m().e(p().B(), o.l0)) {
            g();
            String a2 = k().s.a();
            if (a2 != null) {
                if ("unset".equals(a2)) {
                    a("app", "_npa", (Object) null, l().b());
                } else {
                    a("app", "_npa", Long.valueOf("true".equals(a2) ? 1L : 0L), l().b());
                }
            }
        }
        if (!this.f6673a.e() || !this.h) {
            b().B().a("Updating Scion state (FE)");
            r().C();
            return;
        }
        b().B().a("Recording app launch after enabling measurement for the first time (FE)");
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void d(boolean z) {
        g();
        d();
        x();
        b().B().a("Setting app measurement enabled (FE)", Boolean.valueOf(z));
        k().b(z);
        M();
    }

    @Nullable
    private final String e(long j) {
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            a().a(new o6(this, atomicReference));
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                b().x().a("Interrupted waiting for app instance id");
                return null;
            }
        }
        return (String) atomicReference.get();
    }

    @Override // com.google.android.gms.measurement.internal.c3
    protected final boolean A() {
        return false;
    }

    public final void B() {
        if (f().getApplicationContext() instanceof Application) {
            ((Application) f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f6518c);
        }
    }

    public final Boolean C() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) a().a(atomicReference, 15000L, "boolean test flag value", new k6(this, atomicReference));
    }

    public final String D() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) a().a(atomicReference, 15000L, "String test flag value", new u6(this, atomicReference));
    }

    public final Long E() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) a().a(atomicReference, 15000L, "long test flag value", new w6(this, atomicReference));
    }

    public final Integer F() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) a().a(atomicReference, 15000L, "int test flag value", new v6(this, atomicReference));
    }

    public final Double G() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) a().a(atomicReference, 15000L, "double test flag value", new y6(this, atomicReference));
    }

    @Nullable
    public final String H() {
        d();
        return this.g.get();
    }

    @WorkerThread
    public final void I() {
        g();
        d();
        x();
        if (this.f6673a.k()) {
            if (m().e(this.f6673a.G().B(), o.F0)) {
                ga m = m();
                m.q();
                Boolean b2 = m.b("google_analytics_deferred_deep_link_enabled");
                if (b2 != null && b2.booleanValue()) {
                    b().B().a("Deferred Deep Link feature enabled.");
                    a().a(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.h6
                        private final i6 o0;

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.o0 = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            i6 i6Var = this.o0;
                            i6Var.g();
                            if (i6Var.k().z.a()) {
                                i6Var.b().B().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long a2 = i6Var.k().A.a();
                            i6Var.k().A.a(1 + a2);
                            if (a2 >= 5) {
                                i6Var.b().x().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                i6Var.k().z.a(true);
                                return;
                            }
                            i6Var.f6673a.m();
                        }
                    });
                }
            }
            r().E();
            this.h = false;
            String z = k().z();
            if (!TextUtils.isEmpty(z)) {
                h().o();
                if (!z.equals(Build.VERSION.RELEASE)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", z);
                    a(s0.f10237c, "_ou", bundle);
                }
            }
        }
    }

    @Nullable
    public final String J() {
        n7 C = this.f6673a.D().C();
        if (C != null) {
            return C.f6584a;
        }
        return null;
    }

    @Nullable
    public final String K() {
        n7 C = this.f6673a.D().C();
        if (C != null) {
            return C.f6585b;
        }
        return null;
    }

    @Nullable
    public final String L() {
        if (this.f6673a.z() != null) {
            return this.f6673a.z();
        }
        try {
            return h.b();
        } catch (IllegalStateException e) {
            this.f6673a.b().u().a("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    public final void a(boolean z) {
        x();
        d();
        a().a(new x6(this, z));
    }

    public final void b(boolean z) {
        x();
        d();
        a().a(new a7(this, z));
    }

    public final List<zzkj> c(boolean z) {
        d();
        x();
        b().B().a("Fetching user attributes (FE)");
        if (a().u()) {
            b().u().a("Cannot get all user properties from analytics worker thread");
            return Collections.emptyList();
        } else if (fa.a()) {
            b().u().a("Cannot get all user properties from main thread");
            return Collections.emptyList();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f6673a.a().a(new l6(this, atomicReference, z));
                try {
                    atomicReference.wait(DefaultRenderersFactory.e);
                } catch (InterruptedException e) {
                    b().x().a("Interrupted waiting for get user properties", e);
                }
            }
            List<zzkj> list = (List) atomicReference.get();
            if (list != null) {
                return list;
            }
            b().x().a("Timed out waiting for get user properties");
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ i h() {
        return super.h();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ u3 i() {
        return super.i();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ s9 j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ k4 k() {
        return super.k();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ g l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ ga m() {
        return super.m();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ z n() {
        return super.n();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ i6 o() {
        return super.o();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ t3 p() {
        return super.p();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ fa q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ r7 r() {
        return super.r();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ m7 s() {
        return super.s();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ s3 t() {
        return super.t();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ t8 u() {
        return super.u();
    }

    public final void a(long j) {
        d();
        a().a(new z6(this, j));
    }

    public final void b(long j) {
        d();
        a().a(new c7(this, j));
    }

    public final void d(long j) {
        a((String) null);
        a().a(new n6(this, j));
    }

    public final void a(String str, String str2, Bundle bundle, boolean z) {
        a(str, str2, bundle, false, true, l().b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void b(String str, String str2, Bundle bundle) {
        d();
        g();
        a(str, str2, l().b(), bundle);
    }

    public final void a(String str, String str2, Bundle bundle) {
        a(str, str2, bundle, true, true, l().b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void d(Bundle bundle) {
        g();
        x();
        a0.a(bundle);
        a0.b(bundle.getString("name"));
        if (!this.f6673a.e()) {
            b().B().a("Conditional property not cleared since collection is disabled");
            return;
        }
        try {
            r().a(new zzv(bundle.getString(b.D0), bundle.getString("origin"), new zzkj(bundle.getString("name"), 0L, null, null), bundle.getLong(a.C0232a.m), bundle.getBoolean(a.C0232a.n), bundle.getString(a.C0232a.f6412d), null, bundle.getLong(a.C0232a.e), null, bundle.getLong(a.C0232a.j), j().a(bundle.getString(b.D0), bundle.getString(a.C0232a.k), bundle.getBundle(a.C0232a.l), bundle.getString("origin"), bundle.getLong(a.C0232a.m), true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(String str, String str2, long j, Bundle bundle) {
        d();
        g();
        a(str, str2, j, bundle, true, this.f6519d == null || s9.f(str2), false, null);
    }

    private final void b(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        a().a(new j6(this, str, str2, j, s9.b(bundle), z, z2, z3, str3));
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final void a(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        int i;
        boolean z4;
        Class<?> cls;
        List<String> G;
        a0.b(str);
        a0.a(bundle);
        g();
        x();
        if (!this.f6673a.e()) {
            b().B().a("Event not sent since app measurement is disabled");
        } else if (!m().e(p().B(), o.v0) || (G = p().G()) == null || G.contains(str2)) {
            int i2 = 0;
            if (!this.f) {
                this.f = true;
                try {
                    if (!this.f6673a.C()) {
                        cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, f().getClassLoader());
                    } else {
                        cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                    }
                    try {
                        cls.getDeclaredMethod("initialize", Context.class).invoke(null, f());
                    } catch (Exception e) {
                        b().x().a("Failed to invoke Tag Manager's initialize() method", e);
                    }
                } catch (ClassNotFoundException unused) {
                    b().A().a("Tag Manager is not found and thus will not be used");
                }
            }
            if (m().e(p().B(), o.H0) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
                a(s0.f10237c, "_lgclid", bundle.getString("gclid"), l().b());
            }
            if (z3) {
                q();
                if (!"_iap".equals(str2)) {
                    s9 v = this.f6673a.v();
                    int i3 = 2;
                    if (v.a(NotificationCompat.i0, str2)) {
                        if (!v.a(NotificationCompat.i0, b6.f6437a, str2)) {
                            i3 = 13;
                        } else if (v.a(NotificationCompat.i0, 40, str2)) {
                            i3 = 0;
                        }
                    }
                    if (i3 != 0) {
                        b().w().a("Invalid public event name. Event will not be logged (FE)", i().a(str2));
                        this.f6673a.v();
                        this.f6673a.v().a(i3, "_ev", s9.a(str2, 40, true), str2 != null ? str2.length() : 0);
                        return;
                    }
                }
            }
            q();
            n7 B = s().B();
            if (B != null && !bundle.containsKey("_sc")) {
                B.f6587d = true;
            }
            m7.a(B, bundle, z && z3);
            boolean equals = "am".equals(str);
            boolean f = s9.f(str2);
            if (z && this.f6519d != null && !f && !equals) {
                b().B().a("Passing event to registered event handler (FE)", i().a(str2), i().a(bundle));
                this.f6519d.a(str, str2, bundle, j);
            } else if (this.f6673a.k()) {
                int a2 = j().a(str2);
                if (a2 != 0) {
                    b().w().a("Invalid event name. Event will not be logged (FE)", i().a(str2));
                    j();
                    String a3 = s9.a(str2, 40, true);
                    if (str2 != null) {
                        i2 = str2.length();
                    }
                    this.f6673a.v().a(str3, a2, "_ev", a3, i2);
                    return;
                }
                List<String> a4 = com.google.android.gms.common.util.h.a((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
                Bundle a5 = j().a(str3, str2, bundle, a4, z3, true);
                n7 n7Var = (a5 == null || !a5.containsKey("_sc") || !a5.containsKey("_si")) ? null : new n7(a5.getString("_sn"), a5.getString("_sc"), Long.valueOf(a5.getLong("_si")).longValue());
                n7 n7Var2 = n7Var == null ? B : n7Var;
                String str8 = "_ae";
                if (m().p(str3)) {
                    q();
                    if (s().B() != null && str8.equals(str2)) {
                        long b2 = u().e.b();
                        if (b2 > 0) {
                            j().a(a5, b2);
                        }
                    }
                }
                if (z8.a() && m().a(o.X0)) {
                    if (!s0.f10237c.equals(str) && "_ssr".equals(str2)) {
                        s9 j2 = j();
                        String string = a5.getString("_ffr");
                        String trim = com.google.android.gms.common.util.a0.b(string) ? null : string.trim();
                        if (s9.d(trim, j2.k().B.a())) {
                            j2.b().B().a("Not logging duplicate session_start_with_rollout event");
                            z4 = false;
                        } else {
                            j2.k().B.a(trim);
                            z4 = true;
                        }
                        if (!z4) {
                            return;
                        }
                    } else if (str8.equals(str2)) {
                        String a6 = j().k().B.a();
                        if (!TextUtils.isEmpty(a6)) {
                            a5.putString("_ffr", a6);
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(a5);
                long nextLong = j().v().nextLong();
                if (!m().e(p().B(), o.c0) || k().v.a() <= 0 || !k().a(j) || !k().y.a()) {
                    str4 = "_o";
                } else {
                    b().C().a("Current session is expired, remove the session number, ID, and engagement time");
                    if (m().e(p().B(), o.Y)) {
                        str4 = "_o";
                        a(s0.f10237c, "_sid", (Object) null, l().b());
                    } else {
                        str4 = "_o";
                    }
                    if (m().e(p().B(), o.Z)) {
                        a(s0.f10237c, "_sno", (Object) null, l().b());
                    }
                    if (db.a() && m().e(p().B(), o.A0)) {
                        a(s0.f10237c, "_se", (Object) null, l().b());
                    }
                }
                if (!m().o(p().B()) || a5.getLong(FirebaseAnalytics.b.i, 0L) != 1) {
                    str5 = str2;
                } else {
                    b().C().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    str5 = str2;
                    this.f6673a.r().f6644d.a(j, true);
                }
                String[] strArr = (String[]) a5.keySet().toArray(new String[bundle.size()]);
                Arrays.sort(strArr);
                int length = strArr.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    String str9 = strArr[i4];
                    Object obj = a5.get(str9);
                    j();
                    Bundle[] a7 = s9.a(obj);
                    if (a7 != null) {
                        strArr = strArr;
                        a5.putInt(str9, a7.length);
                        int i6 = 0;
                        while (i6 < a7.length) {
                            Bundle bundle2 = a7[i6];
                            m7.a(n7Var2, bundle2, true);
                            Bundle a8 = j().a(str3, "_ep", bundle2, a4, z3, false);
                            a8.putString("_en", str5);
                            a8.putLong("_eid", nextLong);
                            a8.putString("_gn", str9);
                            a8.putInt("_ll", a7.length);
                            a8.putInt("_i", i6);
                            arrayList.add(a8);
                            i6++;
                            a5 = a5;
                            arrayList = arrayList;
                            nextLong = nextLong;
                            length = length;
                            n7Var2 = n7Var2;
                            i4 = i4;
                            str4 = str4;
                            str8 = str8;
                        }
                        n7Var2 = n7Var2;
                        str4 = str4;
                        i = i4;
                        length = length;
                        nextLong = nextLong;
                        arrayList = arrayList;
                        str8 = str8;
                        a5 = a5;
                        i5 += a7.length;
                    } else {
                        n7Var2 = n7Var2;
                        strArr = strArr;
                        str4 = str4;
                        i = i4;
                        length = length;
                        nextLong = nextLong;
                        arrayList = arrayList;
                        str8 = str8;
                        a5 = a5;
                    }
                    i4 = i + 1;
                }
                String str10 = str4;
                ArrayList arrayList2 = arrayList;
                if (i5 != 0) {
                    a5.putLong("_eid", nextLong);
                    a5.putInt("_epc", i5);
                }
                int i7 = 0;
                while (i7 < arrayList2.size()) {
                    Bundle bundle3 = (Bundle) arrayList2.get(i7);
                    if (i7 != 0) {
                        str7 = "_ep";
                        str6 = str;
                    } else {
                        str6 = str;
                        str7 = str5;
                    }
                    bundle3.putString(str10, str6);
                    if (z2) {
                        bundle3 = j().a(bundle3);
                    }
                    b().B().a("Logging event (FE)", i().a(str5), i().a(bundle3));
                    r().a(new zzan(str7, new zzam(bundle3), str, j), str3);
                    if (!equals) {
                        for (g6 g6Var : this.e) {
                            g6Var.a(str, str2, new Bundle(bundle3), j);
                        }
                    }
                    i7++;
                    str5 = str5;
                    arrayList2 = arrayList2;
                    str10 = str10;
                }
                q();
                if (s().B() != null && str8.equals(str5)) {
                    u().a(true, true);
                }
            }
        } else {
            b().B().a("Dropping non-safelisted event. event name, origin", str2, str);
        }
    }

    public final void b(g6 g6Var) {
        d();
        x();
        a0.a(g6Var);
        if (!this.e.remove(g6Var)) {
            b().x().a("OnEventListener had not been registered");
        }
    }

    public final void b(Bundle bundle) {
        a0.a(bundle);
        a0.b(bundle.getString(b.D0));
        c();
        b(new Bundle(bundle), l().b());
    }

    @Nullable
    public final String c(long j) {
        if (a().u()) {
            b().u().a("Cannot retrieve app instance id from analytics worker thread");
            return null;
        } else if (fa.a()) {
            b().u().a("Cannot retrieve app instance id from main thread");
            return null;
        } else {
            long a2 = l().a();
            String e = e(120000L);
            long a3 = l().a() - a2;
            return (e != null || a3 >= 120000) ? e : e(120000 - a3);
        }
    }

    private final void b(Bundle bundle, long j) {
        a0.a(bundle);
        y5.a(bundle, b.D0, String.class, null);
        y5.a(bundle, "origin", String.class, null);
        y5.a(bundle, "name", String.class, null);
        y5.a(bundle, "value", Object.class, null);
        y5.a(bundle, a.C0232a.f6412d, String.class, null);
        y5.a(bundle, a.C0232a.e, Long.class, 0L);
        y5.a(bundle, a.C0232a.f, String.class, null);
        y5.a(bundle, a.C0232a.g, Bundle.class, null);
        y5.a(bundle, a.C0232a.h, String.class, null);
        y5.a(bundle, a.C0232a.i, Bundle.class, null);
        y5.a(bundle, a.C0232a.j, Long.class, 0L);
        y5.a(bundle, a.C0232a.k, String.class, null);
        y5.a(bundle, a.C0232a.l, Bundle.class, null);
        a0.b(bundle.getString("name"));
        a0.b(bundle.getString("origin"));
        a0.a(bundle.get("value"));
        bundle.putLong(a.C0232a.m, j);
        String string = bundle.getString("name");
        Object obj = bundle.get("value");
        if (j().b(string) != 0) {
            b().u().a("Invalid conditional user property name", i().c(string));
        } else if (j().b(string, obj) != 0) {
            b().u().a("Invalid conditional user property value", i().c(string), obj);
        } else {
            Object c2 = j().c(string, obj);
            if (c2 == null) {
                b().u().a("Unable to normalize conditional user property value", i().c(string), obj);
                return;
            }
            y5.a(bundle, c2);
            long j2 = bundle.getLong(a.C0232a.e);
            if (TextUtils.isEmpty(bundle.getString(a.C0232a.f6412d)) || (j2 <= 15552000000L && j2 >= 1)) {
                long j3 = bundle.getLong(a.C0232a.j);
                if (j3 > 15552000000L || j3 < 1) {
                    b().u().a("Invalid conditional user property time to live", i().c(string), Long.valueOf(j3));
                } else {
                    a().a(new p6(this, bundle));
                }
            } else {
                b().u().a("Invalid conditional user property timeout", i().c(string), Long.valueOf(j2));
            }
        }
    }

    public final void c(String str, String str2, Bundle bundle) {
        d();
        b((String) null, str, str2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void c(Bundle bundle) {
        g();
        x();
        a0.a(bundle);
        a0.b(bundle.getString("name"));
        a0.b(bundle.getString("origin"));
        a0.a(bundle.get("value"));
        if (!this.f6673a.e()) {
            b().B().a("Conditional property not sent since collection is disabled");
            return;
        }
        zzkj zzkjVar = new zzkj(bundle.getString("name"), bundle.getLong(a.C0232a.o), bundle.get("value"), bundle.getString("origin"));
        try {
            zzan a2 = j().a(bundle.getString(b.D0), bundle.getString(a.C0232a.h), bundle.getBundle(a.C0232a.i), bundle.getString("origin"), 0L, true, false);
            r().a(new zzv(bundle.getString(b.D0), bundle.getString("origin"), zzkjVar, bundle.getLong(a.C0232a.m), false, bundle.getString(a.C0232a.f6412d), j().a(bundle.getString(b.D0), bundle.getString(a.C0232a.f), bundle.getBundle(a.C0232a.g), bundle.getString("origin"), 0L, true, false), bundle.getLong(a.C0232a.e), a2, bundle.getLong(a.C0232a.j), j().a(bundle.getString(b.D0), bundle.getString(a.C0232a.k), bundle.getBundle(a.C0232a.l), bundle.getString("origin"), 0L, true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    private final void b(String str, String str2, String str3, Bundle bundle) {
        long b2 = l().b();
        a0.b(str2);
        Bundle bundle2 = new Bundle();
        if (str != null) {
            bundle2.putString(b.D0, str);
        }
        bundle2.putString("name", str2);
        bundle2.putLong(a.C0232a.m, b2);
        if (str3 != null) {
            bundle2.putString(a.C0232a.k, str3);
            bundle2.putBundle(a.C0232a.l, bundle);
        }
        a().a(new s6(this, bundle2));
    }

    @VisibleForTesting
    private final ArrayList<Bundle> b(String str, String str2, String str3) {
        if (a().u()) {
            b().u().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        } else if (fa.a()) {
            b().u().a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f6673a.a().a(new r6(this, atomicReference, str, str2, str3));
                try {
                    atomicReference.wait(DefaultRenderersFactory.e);
                } catch (InterruptedException e) {
                    b().x().a("Interrupted waiting for get conditional user properties", str, e);
                }
            }
            List list = (List) atomicReference.get();
            if (list != null) {
                return s9.b(list);
            }
            b().x().a("Timed out waiting for get conditional user properties", str);
            return new ArrayList<>();
        }
    }

    @VisibleForTesting
    private final Map<String, Object> b(String str, String str2, String str3, boolean z) {
        if (a().u()) {
            b().u().a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        } else if (fa.a()) {
            b().u().a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f6673a.a().a(new t6(this, atomicReference, str, str2, str3, z));
                try {
                    atomicReference.wait(DefaultRenderersFactory.e);
                } catch (InterruptedException e) {
                    b().x().a("Interrupted waiting for get user properties", e);
                }
            }
            List<zzkj> list = (List) atomicReference.get();
            if (list == null) {
                b().x().a("Timed out waiting for handle get user properties");
                return Collections.emptyMap();
            }
            b.b.a aVar = new b.b.a(list.size());
            for (zzkj zzkjVar : list) {
                aVar.put(zzkjVar.p0, zzkjVar.zza());
            }
            return aVar;
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ w3 b() {
        return super.b();
    }

    public final void a(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        d();
        b(str == null ? "app" : str, str2, j, bundle == null ? new Bundle() : bundle, z2, !z2 || this.f6519d == null || s9.f(str2), !z, null);
    }

    public final void a(String str, String str2, Object obj, boolean z) {
        a(str, str2, obj, z, l().b());
    }

    public final void a(String str, String str2, Object obj, boolean z, long j) {
        if (str == null) {
            str = "app";
        }
        int i = 6;
        int i2 = 0;
        if (z) {
            i = j().b(str2);
        } else {
            s9 j2 = j();
            if (j2.a("user property", str2)) {
                if (!j2.a("user property", d6.f6458a, str2)) {
                    i = 15;
                } else if (j2.a("user property", 24, str2)) {
                    i = 0;
                }
            }
        }
        if (i != 0) {
            j();
            String a2 = s9.a(str2, 24, true);
            if (str2 != null) {
                i2 = str2.length();
            }
            this.f6673a.v().a(i, "_ev", a2, i2);
        } else if (obj != null) {
            int b2 = j().b(str2, obj);
            if (b2 != 0) {
                j();
                String a3 = s9.a(str2, 24, true);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    i2 = String.valueOf(obj).length();
                }
                this.f6673a.v().a(b2, "_ev", a3, i2);
                return;
            }
            Object c2 = j().c(str2, obj);
            if (c2 != null) {
                a(str, str2, j, c2);
            }
        } else {
            a(str, str2, j, (Object) null);
        }
    }

    private final void a(String str, String str2, long j, Object obj) {
        a().a(new m6(this, str, str2, obj, j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            com.google.android.gms.common.internal.a0.b(r9)
            com.google.android.gms.common.internal.a0.b(r10)
            r8.g()
            r8.d()
            r8.x()
            com.google.android.gms.measurement.internal.ga r0 = r8.m()
            com.google.android.gms.measurement.internal.t3 r1 = r8.p()
            java.lang.String r1 = r1.B()
            com.google.android.gms.measurement.internal.p3<java.lang.Boolean> r2 = com.google.android.gms.measurement.internal.o.l0
            boolean r0 = r0.e(r1, r2)
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L_0x0077
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0077
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto L_0x0067
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L_0x0067
            java.util.Locale r10 = java.util.Locale.ENGLISH
            java.lang.String r10 = r0.toLowerCase(r10)
            java.lang.String r11 = "false"
            boolean r10 = r11.equals(r10)
            r2 = 1
            if (r10 == 0) goto L_0x004c
            r4 = r2
            goto L_0x004e
        L_0x004c:
            r4 = 0
        L_0x004e:
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            com.google.android.gms.measurement.internal.k4 r0 = r8.k()
            com.google.android.gms.measurement.internal.n4 r0 = r0.s
            long r4 = r10.longValue()
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x0062
            java.lang.String r11 = "true"
        L_0x0062:
            r0.a(r11)
            r6 = r10
            goto L_0x0075
        L_0x0067:
            if (r11 != 0) goto L_0x0077
            com.google.android.gms.measurement.internal.k4 r10 = r8.k()
            com.google.android.gms.measurement.internal.n4 r10 = r10.s
            java.lang.String r0 = "unset"
            r10.a(r0)
            r6 = r11
        L_0x0075:
            r3 = r1
            goto L_0x0079
        L_0x0077:
            r3 = r10
            r6 = r11
        L_0x0079:
            com.google.android.gms.measurement.internal.b5 r10 = r8.f6673a
            boolean r10 = r10.e()
            if (r10 != 0) goto L_0x008f
            com.google.android.gms.measurement.internal.w3 r9 = r8.b()
            com.google.android.gms.measurement.internal.y3 r9 = r9.B()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.a(r10)
            return
        L_0x008f:
            com.google.android.gms.measurement.internal.b5 r10 = r8.f6673a
            boolean r10 = r10.k()
            if (r10 != 0) goto L_0x0098
            return
        L_0x0098:
            com.google.android.gms.measurement.internal.w3 r10 = r8.b()
            com.google.android.gms.measurement.internal.y3 r10 = r10.B()
            com.google.android.gms.measurement.internal.u3 r11 = r8.i()
            java.lang.String r11 = r11.a(r3)
            java.lang.String r0 = "Setting user property (FE)"
            r10.a(r0, r11, r6)
            com.google.android.gms.measurement.internal.zzkj r10 = new com.google.android.gms.measurement.internal.zzkj
            r2 = r10
            r4 = r12
            r7 = r9
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.r7 r9 = r8.r()
            r9.a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.i6.a(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(@Nullable String str) {
        this.g.set(str);
    }

    @WorkerThread
    public final void a(c6 c6Var) {
        c6 c6Var2;
        g();
        d();
        x();
        if (!(c6Var == null || c6Var == (c6Var2 = this.f6519d))) {
            a0.b(c6Var2 == null, "EventInterceptor already set.");
        }
        this.f6519d = c6Var;
    }

    public final void a(g6 g6Var) {
        d();
        x();
        a0.a(g6Var);
        if (!this.e.add(g6Var)) {
            b().x().a("OnEventListener already registered");
        }
    }

    public final void a(Bundle bundle) {
        a(bundle, l().b());
    }

    public final void a(Bundle bundle, long j) {
        a0.a(bundle);
        d();
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(b.D0))) {
            b().x().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(b.D0);
        b(bundle2, j);
    }

    public final void a(String str, String str2, String str3, Bundle bundle) {
        a0.b(str);
        c();
        b(str, str2, str3, bundle);
    }

    public final ArrayList<Bundle> a(String str, String str2) {
        d();
        return b((String) null, str, str2);
    }

    public final ArrayList<Bundle> a(String str, String str2, String str3) {
        a0.b(str);
        c();
        return b(str, str2, str3);
    }

    public final Map<String, Object> a(String str, String str2, boolean z) {
        d();
        return b((String) null, str, str2, z);
    }

    public final Map<String, Object> a(String str, String str2, String str3, boolean z) {
        a0.b(str);
        c();
        return b(str, str2, str3, z);
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ y4 a() {
        return super.a();
    }
}
