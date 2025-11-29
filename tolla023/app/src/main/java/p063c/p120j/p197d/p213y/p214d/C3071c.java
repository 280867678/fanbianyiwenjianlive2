package p063c.p120j.p197d.p213y.p214d;

import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.p201u.C2982b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.y.d.c */
/* loaded from: classes.dex */
public final class C3071c {

    /* renamed from: a */
    private final C2982b f12767a;

    /* renamed from: b */
    private final C2971q f12768b;

    /* renamed from: c */
    private final C2971q f12769c;

    /* renamed from: d */
    private final C2971q f12770d;

    /* renamed from: e */
    private final C2971q f12771e;

    /* renamed from: f */
    private final int f12772f;

    /* renamed from: g */
    private final int f12773g;

    /* renamed from: h */
    private final int f12774h;

    /* renamed from: i */
    private final int f12775i;

    public C3071c(C2982b c2982b, C2971q c2971q, C2971q c2971q2, C2971q c2971q3, C2971q c2971q4) {
        boolean z = false;
        boolean z2 = c2971q == null || c2971q2 == null;
        z = (c2971q3 == null || c2971q4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                c2971q = new C2971q(0.0f, c2971q3.m16741d());
                c2971q2 = new C2971q(0.0f, c2971q4.m16741d());
            } else if (z) {
                c2971q3 = new C2971q(c2982b.m16676j() - 1, c2971q.m16741d());
                c2971q4 = new C2971q(c2982b.m16676j() - 1, c2971q2.m16741d());
            }
            this.f12767a = c2982b;
            this.f12768b = c2971q;
            this.f12769c = c2971q2;
            this.f12770d = c2971q3;
            this.f12771e = c2971q4;
            this.f12772f = (int) Math.min(c2971q.m16742c(), c2971q2.m16742c());
            this.f12773g = (int) Math.max(c2971q3.m16742c(), c2971q4.m16742c());
            this.f12774h = (int) Math.min(c2971q.m16741d(), c2971q3.m16741d());
            this.f12775i = (int) Math.max(c2971q2.m16741d(), c2971q4.m16741d());
            return;
        }
        throw C2964j.m16756a();
    }

    public C3071c(C3071c c3071c) {
        this.f12767a = c3071c.f12767a;
        this.f12768b = c3071c.m16336h();
        this.f12769c = c3071c.m16342b();
        this.f12770d = c3071c.m16335i();
        this.f12771e = c3071c.m16341c();
        this.f12772f = c3071c.m16338f();
        this.f12773g = c3071c.m16340d();
        this.f12774h = c3071c.m16337g();
        this.f12775i = c3071c.m16339e();
    }

    /* renamed from: j */
    public static C3071c m16334j(C3071c c3071c, C3071c c3071c2) {
        return c3071c == null ? c3071c2 : c3071c2 == null ? c3071c : new C3071c(c3071c.f12767a, c3071c.f12768b, c3071c.f12769c, c3071c2.f12770d, c3071c2.f12771e);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3071c m16343a(int i, int i2, boolean z) {
        C2971q c2971q;
        C2971q c2971q2;
        C2971q c2971q3;
        C2971q c2971q4;
        C2971q c2971q5 = this.f12768b;
        C2971q c2971q6 = this.f12769c;
        C2971q c2971q7 = this.f12770d;
        C2971q c2971q8 = this.f12771e;
        if (i > 0) {
            C2971q c2971q9 = z ? c2971q5 : c2971q7;
            int m16741d = ((int) c2971q9.m16741d()) - i;
            if (m16741d < 0) {
                m16741d = 0;
            }
            C2971q c2971q10 = new C2971q(c2971q9.m16742c(), m16741d);
            if (!z) {
                c2971q2 = c2971q10;
                c2971q = c2971q5;
                if (i2 <= 0) {
                    C2971q c2971q11 = z ? this.f12769c : this.f12771e;
                    int m16741d2 = ((int) c2971q11.m16741d()) + i2;
                    if (m16741d2 >= this.f12767a.m16679g()) {
                        m16741d2 = this.f12767a.m16679g() - 1;
                    }
                    C2971q c2971q12 = new C2971q(c2971q11.m16742c(), m16741d2);
                    if (!z) {
                        c2971q4 = c2971q12;
                        c2971q3 = c2971q6;
                        return new C3071c(this.f12767a, c2971q, c2971q3, c2971q2, c2971q4);
                    }
                    c2971q3 = c2971q12;
                } else {
                    c2971q3 = c2971q6;
                }
                c2971q4 = c2971q8;
                return new C3071c(this.f12767a, c2971q, c2971q3, c2971q2, c2971q4);
            }
            c2971q = c2971q10;
        } else {
            c2971q = c2971q5;
        }
        c2971q2 = c2971q7;
        if (i2 <= 0) {
        }
        c2971q4 = c2971q8;
        return new C3071c(this.f12767a, c2971q, c2971q3, c2971q2, c2971q4);
    }

    /* renamed from: b */
    public C2971q m16342b() {
        return this.f12769c;
    }

    /* renamed from: c */
    public C2971q m16341c() {
        return this.f12771e;
    }

    /* renamed from: d */
    public int m16340d() {
        return this.f12773g;
    }

    /* renamed from: e */
    public int m16339e() {
        return this.f12775i;
    }

    /* renamed from: f */
    public int m16338f() {
        return this.f12772f;
    }

    /* renamed from: g */
    public int m16337g() {
        return this.f12774h;
    }

    /* renamed from: h */
    public C2971q m16336h() {
        return this.f12768b;
    }

    /* renamed from: i */
    public C2971q m16335i() {
        return this.f12770d;
    }
}
