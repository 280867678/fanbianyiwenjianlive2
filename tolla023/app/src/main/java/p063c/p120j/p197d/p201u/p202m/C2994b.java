package p063c.p120j.p197d.p201u.p202m;

import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.p201u.C2982b;

/* renamed from: c.j.d.u.m.b */
/* loaded from: classes.dex */
public final class C2994b {

    /* renamed from: a */
    private final C2982b f12572a;

    /* renamed from: b */
    private final int f12573b;

    /* renamed from: c */
    private final int f12574c;

    /* renamed from: d */
    private final int f12575d;

    /* renamed from: e */
    private final int f12576e;

    /* renamed from: f */
    private final int f12577f;

    /* renamed from: g */
    private final int f12578g;

    public C2994b(C2982b c2982b) {
        this(c2982b, 10, c2982b.m16676j() / 2, c2982b.m16679g() / 2);
    }

    public C2994b(C2982b c2982b, int i, int i2, int i3) {
        this.f12572a = c2982b;
        int m16679g = c2982b.m16679g();
        this.f12573b = m16679g;
        int m16676j = c2982b.m16676j();
        this.f12574c = m16676j;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.f12575d = i5;
        int i6 = i2 + i4;
        this.f12576e = i6;
        int i7 = i3 - i4;
        this.f12578g = i7;
        int i8 = i3 + i4;
        this.f12577f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= m16679g || i6 >= m16676j) {
            throw C2964j.m16756a();
        }
    }

    /* renamed from: a */
    private C2971q[] m16627a(C2971q c2971q, C2971q c2971q2, C2971q c2971q3, C2971q c2971q4) {
        float m16742c = c2971q.m16742c();
        float m16741d = c2971q.m16741d();
        float m16742c2 = c2971q2.m16742c();
        float m16741d2 = c2971q2.m16741d();
        float m16742c3 = c2971q3.m16742c();
        float m16741d3 = c2971q3.m16741d();
        float m16742c4 = c2971q4.m16742c();
        float m16741d4 = c2971q4.m16741d();
        return m16742c < ((float) this.f12574c) / 2.0f ? new C2971q[]{new C2971q(m16742c4 - 1.0f, m16741d4 + 1.0f), new C2971q(m16742c2 + 1.0f, m16741d2 + 1.0f), new C2971q(m16742c3 - 1.0f, m16741d3 - 1.0f), new C2971q(m16742c + 1.0f, m16741d - 1.0f)} : new C2971q[]{new C2971q(m16742c4 + 1.0f, m16741d4 + 1.0f), new C2971q(m16742c2 + 1.0f, m16741d2 - 1.0f), new C2971q(m16742c3 - 1.0f, m16741d3 + 1.0f), new C2971q(m16742c - 1.0f, m16741d - 1.0f)};
    }

    /* renamed from: b */
    private boolean m16626b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f12572a.m16682d(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f12572a.m16682d(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    /* renamed from: d */
    private C2971q m16624d(float f, float f2, float f3, float f4) {
        int m16629c = C2993a.m16629c(C2993a.m16631a(f, f2, f3, f4));
        float f5 = m16629c;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < m16629c; i++) {
            float f8 = i;
            int m16629c2 = C2993a.m16629c((f8 * f6) + f);
            int m16629c3 = C2993a.m16629c((f8 * f7) + f2);
            if (this.f12572a.m16682d(m16629c2, m16629c3)) {
                return new C2971q(m16629c2, m16629c3);
            }
        }
        return null;
    }

    /* renamed from: c */
    public C2971q[] m16625c() {
        int i = this.f12575d;
        int i2 = this.f12576e;
        int i3 = this.f12578g;
        int i4 = this.f12577f;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (z2) {
            boolean z8 = true;
            boolean z9 = false;
            while (true) {
                if ((z8 || !z3) && i2 < this.f12574c) {
                    z8 = m16626b(i3, i4, i2, false);
                    if (z8) {
                        i2++;
                        z3 = true;
                        z9 = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 < this.f12574c) {
                boolean z10 = true;
                while (true) {
                    if ((z10 || !z4) && i4 < this.f12573b) {
                        z10 = m16626b(i, i2, i4, true);
                        if (z10) {
                            i4++;
                            z4 = true;
                            z9 = true;
                        } else if (!z4) {
                            i4++;
                        }
                    }
                }
                if (i4 < this.f12573b) {
                    boolean z11 = true;
                    while (true) {
                        if ((z11 || !z5) && i >= 0) {
                            z11 = m16626b(i3, i4, i, false);
                            if (z11) {
                                i--;
                                z5 = true;
                                z9 = true;
                            } else if (!z5) {
                                i--;
                            }
                        }
                    }
                    if (i >= 0) {
                        z2 = z9;
                        boolean z12 = true;
                        while (true) {
                            if ((z12 || !z7) && i3 >= 0) {
                                z12 = m16626b(i, i2, i3, true);
                                if (z12) {
                                    i3--;
                                    z2 = true;
                                    z7 = true;
                                } else if (!z7) {
                                    i3--;
                                }
                            }
                        }
                        if (i3 >= 0) {
                            if (z2) {
                                z6 = true;
                            }
                        }
                    }
                }
            }
            z = true;
            break;
        }
        if (z || !z6) {
            throw C2964j.m16756a();
        }
        int i5 = i2 - i;
        C2971q c2971q = null;
        C2971q c2971q2 = null;
        for (int i6 = 1; c2971q2 == null && i6 < i5; i6++) {
            c2971q2 = m16624d(i, i4 - i6, i + i6, i4);
        }
        if (c2971q2 == null) {
            throw C2964j.m16756a();
        }
        C2971q c2971q3 = null;
        for (int i7 = 1; c2971q3 == null && i7 < i5; i7++) {
            c2971q3 = m16624d(i, i3 + i7, i + i7, i3);
        }
        if (c2971q3 == null) {
            throw C2964j.m16756a();
        }
        C2971q c2971q4 = null;
        for (int i8 = 1; c2971q4 == null && i8 < i5; i8++) {
            c2971q4 = m16624d(i2, i3 + i8, i2 - i8, i3);
        }
        if (c2971q4 == null) {
            throw C2964j.m16756a();
        }
        for (int i9 = 1; c2971q == null && i9 < i5; i9++) {
            c2971q = m16624d(i2, i4 - i9, i2 - i9, i4);
        }
        if (c2971q == null) {
            throw C2964j.m16756a();
        }
        return m16627a(c2971q, c2971q2, c2971q4, c2971q3);
    }
}
