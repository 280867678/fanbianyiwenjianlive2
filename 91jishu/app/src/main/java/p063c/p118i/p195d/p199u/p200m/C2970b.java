package p063c.p118i.p195d.p199u.p200m;

import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.p199u.C2958b;

/* renamed from: c.i.d.u.m.b */
/* loaded from: classes.dex */
public final class C2970b {

    /* renamed from: a */
    private final C2958b f12544a;

    /* renamed from: b */
    private final int f12545b;

    /* renamed from: c */
    private final int f12546c;

    /* renamed from: d */
    private final int f12547d;

    /* renamed from: e */
    private final int f12548e;

    /* renamed from: f */
    private final int f12549f;

    /* renamed from: g */
    private final int f12550g;

    public C2970b(C2958b c2958b) {
        this(c2958b, 10, c2958b.m15669j() / 2, c2958b.m15672g() / 2);
    }

    public C2970b(C2958b c2958b, int i, int i2, int i3) {
        this.f12544a = c2958b;
        int m15672g = c2958b.m15672g();
        this.f12545b = m15672g;
        int m15669j = c2958b.m15669j();
        this.f12546c = m15669j;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.f12547d = i5;
        int i6 = i2 + i4;
        this.f12548e = i6;
        int i7 = i3 - i4;
        this.f12550g = i7;
        int i8 = i3 + i4;
        this.f12549f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= m15672g || i6 >= m15669j) {
            throw C2940j.m15749a();
        }
    }

    /* renamed from: a */
    private C2947q[] m15620a(C2947q c2947q, C2947q c2947q2, C2947q c2947q3, C2947q c2947q4) {
        float m15735c = c2947q.m15735c();
        float m15734d = c2947q.m15734d();
        float m15735c2 = c2947q2.m15735c();
        float m15734d2 = c2947q2.m15734d();
        float m15735c3 = c2947q3.m15735c();
        float m15734d3 = c2947q3.m15734d();
        float m15735c4 = c2947q4.m15735c();
        float m15734d4 = c2947q4.m15734d();
        return m15735c < ((float) this.f12546c) / 2.0f ? new C2947q[]{new C2947q(m15735c4 - 1.0f, m15734d4 + 1.0f), new C2947q(m15735c2 + 1.0f, m15734d2 + 1.0f), new C2947q(m15735c3 - 1.0f, m15734d3 - 1.0f), new C2947q(m15735c + 1.0f, m15734d - 1.0f)} : new C2947q[]{new C2947q(m15735c4 + 1.0f, m15734d4 + 1.0f), new C2947q(m15735c2 + 1.0f, m15734d2 - 1.0f), new C2947q(m15735c3 - 1.0f, m15734d3 + 1.0f), new C2947q(m15735c - 1.0f, m15734d - 1.0f)};
    }

    /* renamed from: b */
    private boolean m15619b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f12544a.m15675d(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f12544a.m15675d(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    /* renamed from: d */
    private C2947q m15617d(float f, float f2, float f3, float f4) {
        int m15622c = C2969a.m15622c(C2969a.m15624a(f, f2, f3, f4));
        float f5 = m15622c;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < m15622c; i++) {
            float f8 = i;
            int m15622c2 = C2969a.m15622c((f8 * f6) + f);
            int m15622c3 = C2969a.m15622c((f8 * f7) + f2);
            if (this.f12544a.m15675d(m15622c2, m15622c3)) {
                return new C2947q(m15622c2, m15622c3);
            }
        }
        return null;
    }

    /* renamed from: c */
    public C2947q[] m15618c() {
        int i = this.f12547d;
        int i2 = this.f12548e;
        int i3 = this.f12550g;
        int i4 = this.f12549f;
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
                if ((z8 || !z3) && i2 < this.f12546c) {
                    z8 = m15619b(i3, i4, i2, false);
                    if (z8) {
                        i2++;
                        z3 = true;
                        z9 = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 < this.f12546c) {
                boolean z10 = true;
                while (true) {
                    if ((z10 || !z4) && i4 < this.f12545b) {
                        z10 = m15619b(i, i2, i4, true);
                        if (z10) {
                            i4++;
                            z4 = true;
                            z9 = true;
                        } else if (!z4) {
                            i4++;
                        }
                    }
                }
                if (i4 < this.f12545b) {
                    boolean z11 = true;
                    while (true) {
                        if ((z11 || !z5) && i >= 0) {
                            z11 = m15619b(i3, i4, i, false);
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
                                z12 = m15619b(i, i2, i3, true);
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
            throw C2940j.m15749a();
        }
        int i5 = i2 - i;
        C2947q c2947q = null;
        C2947q c2947q2 = null;
        for (int i6 = 1; c2947q2 == null && i6 < i5; i6++) {
            c2947q2 = m15617d(i, i4 - i6, i + i6, i4);
        }
        if (c2947q2 == null) {
            throw C2940j.m15749a();
        }
        C2947q c2947q3 = null;
        for (int i7 = 1; c2947q3 == null && i7 < i5; i7++) {
            c2947q3 = m15617d(i, i3 + i7, i + i7, i3);
        }
        if (c2947q3 == null) {
            throw C2940j.m15749a();
        }
        C2947q c2947q4 = null;
        for (int i8 = 1; c2947q4 == null && i8 < i5; i8++) {
            c2947q4 = m15617d(i2, i3 + i8, i2 - i8, i3);
        }
        if (c2947q4 == null) {
            throw C2940j.m15749a();
        }
        for (int i9 = 1; c2947q == null && i9 < i5; i9++) {
            c2947q = m15617d(i2, i4 - i9, i2 - i9, i4);
        }
        if (c2947q == null) {
            throw C2940j.m15749a();
        }
        return m15620a(c2947q, c2947q2, c2947q4, c2947q3);
    }
}
