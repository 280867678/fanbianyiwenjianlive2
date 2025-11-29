package p063c.p118i.p195d.p211y.p212d;

import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.p199u.C2958b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.y.d.c */
/* loaded from: classes.dex */
public final class C3047c {

    /* renamed from: a */
    private final C2958b f12739a;

    /* renamed from: b */
    private final C2947q f12740b;

    /* renamed from: c */
    private final C2947q f12741c;

    /* renamed from: d */
    private final C2947q f12742d;

    /* renamed from: e */
    private final C2947q f12743e;

    /* renamed from: f */
    private final int f12744f;

    /* renamed from: g */
    private final int f12745g;

    /* renamed from: h */
    private final int f12746h;

    /* renamed from: i */
    private final int f12747i;

    public C3047c(C2958b c2958b, C2947q c2947q, C2947q c2947q2, C2947q c2947q3, C2947q c2947q4) {
        boolean z = false;
        boolean z2 = c2947q == null || c2947q2 == null;
        z = (c2947q3 == null || c2947q4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                c2947q = new C2947q(0.0f, c2947q3.m15734d());
                c2947q2 = new C2947q(0.0f, c2947q4.m15734d());
            } else if (z) {
                c2947q3 = new C2947q(c2958b.m15669j() - 1, c2947q.m15734d());
                c2947q4 = new C2947q(c2958b.m15669j() - 1, c2947q2.m15734d());
            }
            this.f12739a = c2958b;
            this.f12740b = c2947q;
            this.f12741c = c2947q2;
            this.f12742d = c2947q3;
            this.f12743e = c2947q4;
            this.f12744f = (int) Math.min(c2947q.m15735c(), c2947q2.m15735c());
            this.f12745g = (int) Math.max(c2947q3.m15735c(), c2947q4.m15735c());
            this.f12746h = (int) Math.min(c2947q.m15734d(), c2947q3.m15734d());
            this.f12747i = (int) Math.max(c2947q2.m15734d(), c2947q4.m15734d());
            return;
        }
        throw C2940j.m15749a();
    }

    public C3047c(C3047c c3047c) {
        this.f12739a = c3047c.f12739a;
        this.f12740b = c3047c.m15329h();
        this.f12741c = c3047c.m15335b();
        this.f12742d = c3047c.m15328i();
        this.f12743e = c3047c.m15334c();
        this.f12744f = c3047c.m15331f();
        this.f12745g = c3047c.m15333d();
        this.f12746h = c3047c.m15330g();
        this.f12747i = c3047c.m15332e();
    }

    /* renamed from: j */
    public static C3047c m15327j(C3047c c3047c, C3047c c3047c2) {
        return c3047c == null ? c3047c2 : c3047c2 == null ? c3047c : new C3047c(c3047c.f12739a, c3047c.f12740b, c3047c.f12741c, c3047c2.f12742d, c3047c2.f12743e);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3047c m15336a(int i, int i2, boolean z) {
        C2947q c2947q;
        C2947q c2947q2;
        C2947q c2947q3;
        C2947q c2947q4;
        C2947q c2947q5 = this.f12740b;
        C2947q c2947q6 = this.f12741c;
        C2947q c2947q7 = this.f12742d;
        C2947q c2947q8 = this.f12743e;
        if (i > 0) {
            C2947q c2947q9 = z ? c2947q5 : c2947q7;
            int m15734d = ((int) c2947q9.m15734d()) - i;
            if (m15734d < 0) {
                m15734d = 0;
            }
            C2947q c2947q10 = new C2947q(c2947q9.m15735c(), m15734d);
            if (!z) {
                c2947q2 = c2947q10;
                c2947q = c2947q5;
                if (i2 <= 0) {
                    C2947q c2947q11 = z ? this.f12741c : this.f12743e;
                    int m15734d2 = ((int) c2947q11.m15734d()) + i2;
                    if (m15734d2 >= this.f12739a.m15672g()) {
                        m15734d2 = this.f12739a.m15672g() - 1;
                    }
                    C2947q c2947q12 = new C2947q(c2947q11.m15735c(), m15734d2);
                    if (!z) {
                        c2947q4 = c2947q12;
                        c2947q3 = c2947q6;
                        return new C3047c(this.f12739a, c2947q, c2947q3, c2947q2, c2947q4);
                    }
                    c2947q3 = c2947q12;
                } else {
                    c2947q3 = c2947q6;
                }
                c2947q4 = c2947q8;
                return new C3047c(this.f12739a, c2947q, c2947q3, c2947q2, c2947q4);
            }
            c2947q = c2947q10;
        } else {
            c2947q = c2947q5;
        }
        c2947q2 = c2947q7;
        if (i2 <= 0) {
        }
        c2947q4 = c2947q8;
        return new C3047c(this.f12739a, c2947q, c2947q3, c2947q2, c2947q4);
    }

    /* renamed from: b */
    public C2947q m15335b() {
        return this.f12741c;
    }

    /* renamed from: c */
    public C2947q m15334c() {
        return this.f12743e;
    }

    /* renamed from: d */
    public int m15333d() {
        return this.f12745g;
    }

    /* renamed from: e */
    public int m15332e() {
        return this.f12747i;
    }

    /* renamed from: f */
    public int m15331f() {
        return this.f12744f;
    }

    /* renamed from: g */
    public int m15330g() {
        return this.f12746h;
    }

    /* renamed from: h */
    public C2947q m15329h() {
        return this.f12740b;
    }

    /* renamed from: i */
    public C2947q m15328i() {
        return this.f12742d;
    }
}
