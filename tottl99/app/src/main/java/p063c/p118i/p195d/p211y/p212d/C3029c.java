package p063c.p118i.p195d.p211y.p212d;

import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.p199u.C2940b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.y.d.c */
/* loaded from: classes.dex */
public final class C3029c {

    /* renamed from: a */
    private final C2940b f12733a;

    /* renamed from: b */
    private final C2929q f12734b;

    /* renamed from: c */
    private final C2929q f12735c;

    /* renamed from: d */
    private final C2929q f12736d;

    /* renamed from: e */
    private final C2929q f12737e;

    /* renamed from: f */
    private final int f12738f;

    /* renamed from: g */
    private final int f12739g;

    /* renamed from: h */
    private final int f12740h;

    /* renamed from: i */
    private final int f12741i;

    public C3029c(C2940b c2940b, C2929q c2929q, C2929q c2929q2, C2929q c2929q3, C2929q c2929q4) {
        boolean z = false;
        boolean z2 = c2929q == null || c2929q2 == null;
        z = (c2929q3 == null || c2929q4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                c2929q = new C2929q(0.0f, c2929q3.mo10151d());
                c2929q2 = new C2929q(0.0f, c2929q4.mo10151d());
            } else if (z) {
                c2929q3 = new C2929q(c2940b.mo10197j() - 1, c2929q.mo10151d());
                c2929q4 = new C2929q(c2940b.mo10197j() - 1, c2929q2.mo10151d());
            }
            this.f12733a = c2940b;
            this.f12734b = c2929q;
            this.f12735c = c2929q2;
            this.f12736d = c2929q3;
            this.f12737e = c2929q4;
            this.f12738f = (int) Math.min(c2929q.mo10150c(), c2929q2.mo10150c());
            this.f12739g = (int) Math.max(c2929q3.mo10150c(), c2929q4.mo10150c());
            this.f12740h = (int) Math.min(c2929q.mo10151d(), c2929q3.mo10151d());
            this.f12741i = (int) Math.max(c2929q2.mo10151d(), c2929q4.mo10151d());
            return;
        }
        throw C2922j.m13963a();
    }

    public C3029c(C3029c c3029c) {
        this.f12733a = c3029c.f12733a;
        this.f12734b = c3029c.mo10381h();
        this.f12735c = c3029c.mo10375b();
        this.f12736d = c3029c.mo10382i();
        this.f12737e = c3029c.mo10376c();
        this.f12738f = c3029c.mo10379f();
        this.f12739g = c3029c.mo10377d();
        this.f12740h = c3029c.mo10380g();
        this.f12741i = c3029c.mo10378e();
    }

    /* renamed from: j */
    public static C3029c m14423j(C3029c c3029c, C3029c c3029c2) {
        return c3029c == null ? c3029c2 : c3029c2 == null ? c3029c : new C3029c(c3029c.f12733a, c3029c.f12734b, c3029c.f12735c, c3029c2.f12736d, c3029c2.f12737e);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3029c mo10374a(int i, int i2, boolean z) {
        C2929q c2929q;
        C2929q c2929q2;
        C2929q c2929q3;
        C2929q c2929q4;
        C2929q c2929q5 = this.f12734b;
        C2929q c2929q6 = this.f12735c;
        C2929q c2929q7 = this.f12736d;
        C2929q c2929q8 = this.f12737e;
        if (i > 0) {
            C2929q c2929q9 = z ? c2929q5 : c2929q7;
            int mo10151d = ((int) c2929q9.mo10151d()) - i;
            if (mo10151d < 0) {
                mo10151d = 0;
            }
            C2929q c2929q10 = new C2929q(c2929q9.mo10150c(), mo10151d);
            if (!z) {
                c2929q2 = c2929q10;
                c2929q = c2929q5;
                if (i2 <= 0) {
                    C2929q c2929q11 = z ? this.f12735c : this.f12737e;
                    int mo10151d2 = ((int) c2929q11.mo10151d()) + i2;
                    if (mo10151d2 >= this.f12733a.mo10193g()) {
                        mo10151d2 = this.f12733a.mo10193g() - 1;
                    }
                    C2929q c2929q12 = new C2929q(c2929q11.mo10150c(), mo10151d2);
                    if (!z) {
                        c2929q4 = c2929q12;
                        c2929q3 = c2929q6;
                        return new C3029c(this.f12733a, c2929q, c2929q3, c2929q2, c2929q4);
                    }
                    c2929q3 = c2929q12;
                } else {
                    c2929q3 = c2929q6;
                }
                c2929q4 = c2929q8;
                return new C3029c(this.f12733a, c2929q, c2929q3, c2929q2, c2929q4);
            }
            c2929q = c2929q10;
        } else {
            c2929q = c2929q5;
        }
        c2929q2 = c2929q7;
        if (i2 <= 0) {
        }
        c2929q4 = c2929q8;
        return new C3029c(this.f12733a, c2929q, c2929q3, c2929q2, c2929q4);
    }

    /* renamed from: b */
    public C2929q mo10375b() {
        return this.f12735c;
    }

    /* renamed from: c */
    public C2929q mo10376c() {
        return this.f12737e;
    }

    /* renamed from: d */
    public int mo10377d() {
        return this.f12739g;
    }

    /* renamed from: e */
    public int mo10378e() {
        return this.f12741i;
    }

    /* renamed from: f */
    public int mo10379f() {
        return this.f12738f;
    }

    /* renamed from: g */
    public int mo10380g() {
        return this.f12740h;
    }

    /* renamed from: h */
    public C2929q mo10381h() {
        return this.f12734b;
    }

    /* renamed from: i */
    public C2929q mo10382i() {
        return this.f12736d;
    }
}
