package p063c.p120j.p197d.p213y.p214d;

import p063c.p120j.p197d.C2971q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.y.d.h */
/* loaded from: classes.dex */
public final class C3078h extends C3077g {

    /* renamed from: c */
    private final boolean f12791c;

    public C3078h(C3071c c3071c, boolean z) {
        super(c3071c);
        this.f12791c = z;
    }

    /* renamed from: h */
    private void m16292h(C3069a c3069a) {
        C3071c m16299a = m16299a();
        C2971q m16336h = this.f12791c ? m16299a.m16336h() : m16299a.m16335i();
        C2971q m16342b = this.f12791c ? m16299a.m16342b() : m16299a.m16341c();
        int m16295e = m16295e((int) m16342b.m16741d());
        C3072d[] m16296d = m16296d();
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        for (int m16295e2 = m16295e((int) m16336h.m16741d()); m16295e2 < m16295e; m16295e2++) {
            if (m16296d[m16295e2] != null) {
                C3072d c3072d = m16296d[m16295e2];
                c3072d.m16324j();
                int m16331c = c3072d.m16331c() - i;
                if (m16331c == 0) {
                    i2++;
                } else {
                    if (m16331c == 1) {
                        i3 = Math.max(i3, i2);
                    } else if (c3072d.m16331c() >= c3069a.m16348c()) {
                        m16296d[m16295e2] = null;
                    }
                    i = c3072d.m16331c();
                    i2 = 1;
                }
            }
        }
    }

    /* renamed from: l */
    private void m16288l(C3072d[] c3072dArr, C3069a c3069a) {
        for (int i = 0; i < c3072dArr.length; i++) {
            C3072d c3072d = c3072dArr[i];
            if (c3072dArr[i] != null) {
                int m16329e = c3072d.m16329e() % 30;
                int m16331c = c3072d.m16331c();
                if (m16331c > c3069a.m16348c()) {
                    c3072dArr[i] = null;
                } else {
                    if (!this.f12791c) {
                        m16331c += 2;
                    }
                    int i2 = m16331c % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && m16329e + 1 != c3069a.m16350a()) {
                                c3072dArr[i] = null;
                            }
                        } else if (m16329e / 3 != c3069a.m16349b() || m16329e % 3 != c3069a.m16347d()) {
                            c3072dArr[i] = null;
                        }
                    } else if ((m16329e * 3) + 1 != c3069a.m16346e()) {
                        c3072dArr[i] = null;
                    }
                }
            }
        }
    }

    /* renamed from: m */
    private void m16287m() {
        C3072d[] m16296d;
        for (C3072d c3072d : m16296d()) {
            if (c3072d != null) {
                c3072d.m16324j();
            }
        }
    }

    /* renamed from: g */
    public void m16293g(C3069a c3069a) {
        C3072d[] m16296d = m16296d();
        m16287m();
        m16288l(m16296d, c3069a);
        C3071c m16299a = m16299a();
        C2971q m16336h = this.f12791c ? m16299a.m16336h() : m16299a.m16335i();
        C2971q m16342b = this.f12791c ? m16299a.m16342b() : m16299a.m16341c();
        int m16295e = m16295e((int) m16336h.m16741d());
        int m16295e2 = m16295e((int) m16342b.m16741d());
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        while (m16295e < m16295e2) {
            if (m16296d[m16295e] != null) {
                C3072d c3072d = m16296d[m16295e];
                int m16331c = c3072d.m16331c() - i;
                if (m16331c == 0) {
                    i2++;
                } else {
                    if (m16331c == 1) {
                        i3 = Math.max(i3, i2);
                    } else if (m16331c < 0 || c3072d.m16331c() >= c3069a.m16348c() || m16331c > m16295e) {
                        m16296d[m16295e] = null;
                    } else {
                        if (i3 > 2) {
                            m16331c *= i3 - 2;
                        }
                        boolean z = m16331c >= m16295e;
                        for (int i4 = 1; i4 <= m16331c && !z; i4++) {
                            z = m16296d[m16295e - i4] != null;
                        }
                        if (z) {
                            m16296d[m16295e] = null;
                        }
                    }
                    i = c3072d.m16331c();
                    i2 = 1;
                }
            }
            m16295e++;
        }
    }

    /* renamed from: i */
    public C3069a m16291i() {
        C3072d[] m16296d = m16296d();
        C3070b c3070b = new C3070b();
        C3070b c3070b2 = new C3070b();
        C3070b c3070b3 = new C3070b();
        C3070b c3070b4 = new C3070b();
        for (C3072d c3072d : m16296d) {
            if (c3072d != null) {
                c3072d.m16324j();
                int m16329e = c3072d.m16329e() % 30;
                int m16331c = c3072d.m16331c();
                if (!this.f12791c) {
                    m16331c += 2;
                }
                int i = m16331c % 3;
                if (i == 0) {
                    c3070b2.m16344b((m16329e * 3) + 1);
                } else if (i == 1) {
                    c3070b4.m16344b(m16329e / 3);
                    c3070b3.m16344b(m16329e % 3);
                } else if (i == 2) {
                    c3070b.m16344b(m16329e + 1);
                }
            }
        }
        if (c3070b.m16345a().length == 0 || c3070b2.m16345a().length == 0 || c3070b3.m16345a().length == 0 || c3070b4.m16345a().length == 0 || c3070b.m16345a()[0] <= 0 || c3070b2.m16345a()[0] + c3070b3.m16345a()[0] < 3 || c3070b2.m16345a()[0] + c3070b3.m16345a()[0] > 90) {
            return null;
        }
        C3069a c3069a = new C3069a(c3070b.m16345a()[0], c3070b2.m16345a()[0], c3070b3.m16345a()[0], c3070b4.m16345a()[0]);
        m16288l(m16296d, c3069a);
        return c3069a;
    }

    /* renamed from: j */
    public int[] m16290j() {
        C3072d[] m16296d;
        int m16331c;
        C3069a m16291i = m16291i();
        if (m16291i == null) {
            return null;
        }
        m16292h(m16291i);
        int m16348c = m16291i.m16348c();
        int[] iArr = new int[m16348c];
        for (C3072d c3072d : m16296d()) {
            if (c3072d != null && (m16331c = c3072d.m16331c()) < m16348c) {
                iArr[m16331c] = iArr[m16331c] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: k */
    public boolean m16289k() {
        return this.f12791c;
    }

    @Override // p063c.p120j.p197d.p213y.p214d.C3077g
    public String toString() {
        return "IsLeft: " + this.f12791c + '\n' + super.toString();
    }
}
