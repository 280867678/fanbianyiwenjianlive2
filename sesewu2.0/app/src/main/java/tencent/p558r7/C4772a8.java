package tencent.p558r7;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.a8 */
/* loaded from: classes.dex */
public final class C4772a8 extends AbstractC4781b4 {

    /* renamed from: c */
    public volatile C4988s7 f18658c;

    /* renamed from: d */
    public volatile C4988s7 f18659d;

    /* renamed from: e */
    public C4988s7 f18660e;

    /* renamed from: g */
    public Activity f18662g;

    /* renamed from: h */
    public volatile boolean f18663h;

    /* renamed from: i */
    public volatile C4988s7 f18664i;

    /* renamed from: j */
    public C4988s7 f18665j;

    /* renamed from: k */
    public boolean f18666k;

    /* renamed from: m */
    public String f18668m;

    /* renamed from: l */
    public final Object f18667l = new Object();

    /* renamed from: f */
    public final Map f18661f = new ConcurrentHashMap();

    public C4772a8(C4866i5 i5Var) {
        super(i5Var);
    }

    @Override // tencent.p558r7.AbstractC4781b4
    /* renamed from: k */
    public final boolean mo3936k() {
        return false;
    }

    /* renamed from: l */
    public final void m4361l(Activity activity, C4988s7 s7Var, boolean z) {
        C4988s7 s7Var2;
        C4988s7 s7Var3;
        if (this.f18658c == null) {
            s7Var2 = this.f18659d;
        } else {
            s7Var2 = this.f18658c;
        }
        C4988s7 s7Var4 = s7Var2;
        if (s7Var.f19391b == null) {
            s7Var3 = new C4988s7(s7Var.f19390a, activity != null ? m4357p(activity.getClass(), "Activity") : null, s7Var.f19392c, s7Var.f19394e, s7Var.f19395f);
        } else {
            s7Var3 = s7Var;
        }
        this.f18659d = this.f18658c;
        this.f18658c = s7Var3;
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        this.f18755a.mo4177a().m4262r(new RunnableC5012u7(this, s7Var3, s7Var4, SystemClock.elapsedRealtime(), z));
    }

    /* renamed from: m */
    public final void m4360m(C4988s7 s7Var, C4988s7 s7Var2, long j, boolean z, Bundle bundle) {
        Bundle bundle2;
        long j2;
        mo4266h();
        boolean z2 = false;
        boolean z3 = s7Var2 == null || s7Var2.f19392c != s7Var.f19392c || !C4943oa.m4013Z(s7Var2.f19391b, s7Var.f19391b) || !C4943oa.m4013Z(s7Var2.f19390a, s7Var.f19390a);
        if (z && this.f18660e != null) {
            z2 = true;
        }
        if (z3) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            Bundle bundle3 = bundle2;
            C4943oa.m3982x(s7Var, bundle3, true);
            if (s7Var2 != null) {
                String str = s7Var2.f19390a;
                if (str != null) {
                    bundle3.putString("_pn", str);
                }
                String str2 = s7Var2.f19391b;
                if (str2 != null) {
                    bundle3.putString("_pc", str2);
                }
                bundle3.putLong("_pi", s7Var2.f19392c);
            }
            if (z2) {
                C4942o9 o9Var = this.f18755a.m4152z().f19324e;
                long j3 = j - o9Var.f19272b;
                o9Var.f19272b = j;
                if (j3 > 0) {
                    this.f18755a.m4178A().m3984v(bundle3, j3);
                }
            }
            if (!this.f18755a.f18955g.m4239x()) {
                bundle3.putLong("_mst", 1L);
            }
            String str3 = true != s7Var.f19394e ? "auto" : "app";
            Objects.requireNonNull((C2384c) this.f18755a.f18962n);
            long currentTimeMillis = System.currentTimeMillis();
            if (s7Var.f19394e) {
                long j4 = s7Var.f19395f;
                if (j4 != 0) {
                    j2 = j4;
                    this.f18755a.m4156v().m4100q(str3, "_vs", j2, bundle3);
                }
            }
            j2 = currentTimeMillis;
            this.f18755a.m4156v().m4100q(str3, "_vs", j2, bundle3);
        }
        if (z2) {
            m4359n(this.f18660e, true, j);
        }
        this.f18660e = s7Var;
        if (s7Var.f19394e) {
            this.f18665j = s7Var;
        }
        C4773a9 y = this.f18755a.m4153y();
        y.mo4266h();
        y.m4334i();
        y.m4345t(new RunnableC4857h8(y, s7Var));
    }

    /* renamed from: n */
    public final void m4359n(C4988s7 s7Var, boolean z, long j) {
        C4791c2 n = this.f18755a.m4164n();
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        n.m4283k(SystemClock.elapsedRealtime());
        if (this.f18755a.m4152z().f19324e.m4039a(s7Var != null && s7Var.f19393d, z, j) && s7Var != null) {
            s7Var.f19393d = false;
        }
    }

    /* renamed from: o */
    public final C4988s7 m4358o(boolean z) {
        m4334i();
        mo4266h();
        if (!z) {
            return this.f18660e;
        }
        C4988s7 s7Var = this.f18660e;
        return s7Var != null ? s7Var : this.f18665j;
    }

    /* renamed from: p */
    public final String m4357p(Class cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] split = canonicalName.split("\\.");
        int length = split.length;
        String str2 = length > 0 ? split[length - 1] : "";
        int length2 = str2.length();
        C4836g gVar = this.f18755a.f18955g;
        return length2 > 100 ? str2.substring(0, 100) : str2;
    }

    /* renamed from: q */
    public final void m4356q(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (this.f18755a.f18955g.m4239x() && bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
            this.f18661f.put(activity, new C4988s7(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
        }
    }

    /* renamed from: r */
    public final void m4355r(String str, C4988s7 s7Var) {
        mo4266h();
        synchronized (this) {
            String str2 = this.f18668m;
            if (str2 == null || str2.equals(str)) {
                this.f18668m = str;
            }
        }
    }

    /* renamed from: s */
    public final C4988s7 m4354s(Activity activity) {
        Objects.requireNonNull(activity, "null reference");
        C4988s7 s7Var = (C4988s7) this.f18661f.get(activity);
        if (s7Var == null) {
            C4988s7 s7Var2 = new C4988s7(null, m4357p(activity.getClass(), "Activity"), this.f18755a.m4178A().m3996o0());
            this.f18661f.put(activity, s7Var2);
            s7Var = s7Var2;
        }
        return this.f18664i != null ? this.f18664i : s7Var;
    }
}
