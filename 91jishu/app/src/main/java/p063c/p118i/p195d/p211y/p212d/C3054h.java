package p063c.p118i.p195d.p211y.p212d;

import p063c.p118i.p195d.C2947q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.y.d.h */
/* loaded from: classes.dex */
public final class C3054h extends C3053g {

    /* renamed from: c */
    private final boolean f12763c;

    public C3054h(C3047c c3047c, boolean z) {
        super(c3047c);
        this.f12763c = z;
    }

    /* renamed from: h */
    private void m15285h(C3045a c3045a) {
        C3047c m15292a = m15292a();
        C2947q m15329h = this.f12763c ? m15292a.m15329h() : m15292a.m15328i();
        C2947q m15335b = this.f12763c ? m15292a.m15335b() : m15292a.m15334c();
        int m15288e = m15288e((int) m15335b.m15734d());
        C3048d[] m15289d = m15289d();
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        for (int m15288e2 = m15288e((int) m15329h.m15734d()); m15288e2 < m15288e; m15288e2++) {
            if (m15289d[m15288e2] != null) {
                C3048d c3048d = m15289d[m15288e2];
                c3048d.m15317j();
                int m15324c = c3048d.m15324c() - i;
                if (m15324c == 0) {
                    i2++;
                } else {
                    if (m15324c == 1) {
                        i3 = Math.max(i3, i2);
                    } else if (c3048d.m15324c() >= c3045a.m15341c()) {
                        m15289d[m15288e2] = null;
                    }
                    i = c3048d.m15324c();
                    i2 = 1;
                }
            }
        }
    }

    /* renamed from: l */
    private void m15281l(C3048d[] c3048dArr, C3045a c3045a) {
        for (int i = 0; i < c3048dArr.length; i++) {
            C3048d c3048d = c3048dArr[i];
            if (c3048dArr[i] != null) {
                int m15322e = c3048d.m15322e() % 30;
                int m15324c = c3048d.m15324c();
                if (m15324c > c3045a.m15341c()) {
                    c3048dArr[i] = null;
                } else {
                    if (!this.f12763c) {
                        m15324c += 2;
                    }
                    int i2 = m15324c % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && m15322e + 1 != c3045a.m15343a()) {
                                c3048dArr[i] = null;
                            }
                        } else if (m15322e / 3 != c3045a.m15342b() || m15322e % 3 != c3045a.m15340d()) {
                            c3048dArr[i] = null;
                        }
                    } else if ((m15322e * 3) + 1 != c3045a.m15339e()) {
                        c3048dArr[i] = null;
                    }
                }
            }
        }
    }

    /* renamed from: m */
    private void m15280m() {
        C3048d[] m15289d;
        for (C3048d c3048d : m15289d()) {
            if (c3048d != null) {
                c3048d.m15317j();
            }
        }
    }

    /* renamed from: g */
    public void m15286g(C3045a c3045a) {
        C3048d[] m15289d = m15289d();
        m15280m();
        m15281l(m15289d, c3045a);
        C3047c m15292a = m15292a();
        C2947q m15329h = this.f12763c ? m15292a.m15329h() : m15292a.m15328i();
        C2947q m15335b = this.f12763c ? m15292a.m15335b() : m15292a.m15334c();
        int m15288e = m15288e((int) m15329h.m15734d());
        int m15288e2 = m15288e((int) m15335b.m15734d());
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        while (m15288e < m15288e2) {
            if (m15289d[m15288e] != null) {
                C3048d c3048d = m15289d[m15288e];
                int m15324c = c3048d.m15324c() - i;
                if (m15324c == 0) {
                    i2++;
                } else {
                    if (m15324c == 1) {
                        i3 = Math.max(i3, i2);
                    } else if (m15324c < 0 || c3048d.m15324c() >= c3045a.m15341c() || m15324c > m15288e) {
                        m15289d[m15288e] = null;
                    } else {
                        if (i3 > 2) {
                            m15324c *= i3 - 2;
                        }
                        boolean z = m15324c >= m15288e;
                        for (int i4 = 1; i4 <= m15324c && !z; i4++) {
                            z = m15289d[m15288e - i4] != null;
                        }
                        if (z) {
                            m15289d[m15288e] = null;
                        }
                    }
                    i = c3048d.m15324c();
                    i2 = 1;
                }
            }
            m15288e++;
        }
    }

    /* renamed from: i */
    public C3045a m15284i() {
        C3048d[] m15289d = m15289d();
        C3046b c3046b = new C3046b();
        C3046b c3046b2 = new C3046b();
        C3046b c3046b3 = new C3046b();
        C3046b c3046b4 = new C3046b();
        for (C3048d c3048d : m15289d) {
            if (c3048d != null) {
                c3048d.m15317j();
                int m15322e = c3048d.m15322e() % 30;
                int m15324c = c3048d.m15324c();
                if (!this.f12763c) {
                    m15324c += 2;
                }
                int i = m15324c % 3;
                if (i == 0) {
                    c3046b2.m15337b((m15322e * 3) + 1);
                } else if (i == 1) {
                    c3046b4.m15337b(m15322e / 3);
                    c3046b3.m15337b(m15322e % 3);
                } else if (i == 2) {
                    c3046b.m15337b(m15322e + 1);
                }
            }
        }
        if (c3046b.m15338a().length == 0 || c3046b2.m15338a().length == 0 || c3046b3.m15338a().length == 0 || c3046b4.m15338a().length == 0 || c3046b.m15338a()[0] <= 0 || c3046b2.m15338a()[0] + c3046b3.m15338a()[0] < 3 || c3046b2.m15338a()[0] + c3046b3.m15338a()[0] > 90) {
            return null;
        }
        C3045a c3045a = new C3045a(c3046b.m15338a()[0], c3046b2.m15338a()[0], c3046b3.m15338a()[0], c3046b4.m15338a()[0]);
        m15281l(m15289d, c3045a);
        return c3045a;
    }

    /* renamed from: j */
    public int[] m15283j() {
        C3048d[] m15289d;
        int m15324c;
        C3045a m15284i = m15284i();
        if (m15284i == null) {
            return null;
        }
        m15285h(m15284i);
        int m15341c = m15284i.m15341c();
        int[] iArr = new int[m15341c];
        for (C3048d c3048d : m15289d()) {
            if (c3048d != null && (m15324c = c3048d.m15324c()) < m15341c) {
                iArr[m15324c] = iArr[m15324c] + 1;
            }
        }
        return iArr;
    }

    /* renamed from: k */
    public boolean m15282k() {
        return this.f12763c;
    }

    @Override // p063c.p118i.p195d.p211y.p212d.C3053g
    public String toString() {
        return "IsLeft: " + this.f12763c + '\n' + super.toString();
    }
}
