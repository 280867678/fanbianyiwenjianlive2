package p063c.p118i.p195d.p199u.p200m;

import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.p199u.C2940b;

/* renamed from: c.i.d.u.m.b */
/* loaded from: classes.dex */
public final class C2952b {

    /* renamed from: a */
    private final C2940b f12538a;

    /* renamed from: b */
    private final int f12539b;

    /* renamed from: c */
    private final int f12540c;

    /* renamed from: d */
    private final int f12541d;

    /* renamed from: e */
    private final int f12542e;

    /* renamed from: f */
    private final int f12543f;

    /* renamed from: g */
    private final int f12544g;

    public C2952b(C2940b c2940b) {
        this(c2940b, 10, c2940b.mo10197j() / 2, c2940b.mo10193g() / 2);
    }

    public C2952b(C2940b c2940b, int i, int i2, int i3) {
        this.f12538a = c2940b;
        int mo10193g = c2940b.mo10193g();
        this.f12539b = mo10193g;
        int mo10197j = c2940b.mo10197j();
        this.f12540c = mo10197j;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.f12541d = i5;
        int i6 = i2 + i4;
        this.f12542e = i6;
        int i7 = i3 - i4;
        this.f12544g = i7;
        int i8 = i3 + i4;
        this.f12543f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= mo10193g || i6 >= mo10197j) {
            throw C2922j.m13963a();
        }
    }

    /* renamed from: a */
    private C2929q[] m14100a(C2929q c2929q, C2929q c2929q2, C2929q c2929q3, C2929q c2929q4) {
        float mo10150c = c2929q.mo10150c();
        float mo10151d = c2929q.mo10151d();
        float mo10150c2 = c2929q2.mo10150c();
        float mo10151d2 = c2929q2.mo10151d();
        float mo10150c3 = c2929q3.mo10150c();
        float mo10151d3 = c2929q3.mo10151d();
        float mo10150c4 = c2929q4.mo10150c();
        float mo10151d4 = c2929q4.mo10151d();
        return mo10150c < ((float) this.f12540c) / 2.0f ? new C2929q[]{new C2929q(mo10150c4 - 1.0f, mo10151d4 + 1.0f), new C2929q(mo10150c2 + 1.0f, mo10151d2 + 1.0f), new C2929q(mo10150c3 - 1.0f, mo10151d3 - 1.0f), new C2929q(mo10150c + 1.0f, mo10151d - 1.0f)} : new C2929q[]{new C2929q(mo10150c4 + 1.0f, mo10151d4 + 1.0f), new C2929q(mo10150c2 + 1.0f, mo10151d2 - 1.0f), new C2929q(mo10150c3 - 1.0f, mo10151d3 + 1.0f), new C2929q(mo10150c - 1.0f, mo10151d - 1.0f)};
    }

    /* renamed from: b */
    private boolean m14101b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f12538a.mo10189d(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f12538a.mo10189d(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    /* renamed from: d */
    private C2929q m14102d(float f, float f2, float f3, float f4) {
        int m14098c = C2951a.m14098c(C2951a.m14096a(f, f2, f3, f4));
        float f5 = m14098c;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < m14098c; i++) {
            float f8 = i;
            int m14098c2 = C2951a.m14098c((f8 * f6) + f);
            int m14098c3 = C2951a.m14098c((f8 * f7) + f2);
            if (this.f12538a.mo10189d(m14098c2, m14098c3)) {
                return new C2929q(m14098c2, m14098c3);
            }
        }
        return null;
    }

    /* renamed from: c */
    public C2929q[] mo10229c() {
        int i = this.f12541d;
        int i2 = this.f12542e;
        int i3 = this.f12544g;
        int i4 = this.f12543f;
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
                if ((z8 || !z3) && i2 < this.f12540c) {
                    z8 = m14101b(i3, i4, i2, false);
                    if (z8) {
                        i2++;
                        z3 = true;
                        z9 = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 < this.f12540c) {
                boolean z10 = true;
                while (true) {
                    if ((z10 || !z4) && i4 < this.f12539b) {
                        z10 = m14101b(i, i2, i4, true);
                        if (z10) {
                            i4++;
                            z4 = true;
                            z9 = true;
                        } else if (!z4) {
                            i4++;
                        }
                    }
                }
                if (i4 < this.f12539b) {
                    boolean z11 = true;
                    while (true) {
                        if ((z11 || !z5) && i >= 0) {
                            z11 = m14101b(i3, i4, i, false);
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
                                z12 = m14101b(i, i2, i3, true);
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
            throw C2922j.m13963a();
        }
        int i5 = i2 - i;
        C2929q c2929q = null;
        C2929q c2929q2 = null;
        for (int i6 = 1; c2929q2 == null && i6 < i5; i6++) {
            c2929q2 = m14102d(i, i4 - i6, i + i6, i4);
        }
        if (c2929q2 == null) {
            throw C2922j.m13963a();
        }
        C2929q c2929q3 = null;
        for (int i7 = 1; c2929q3 == null && i7 < i5; i7++) {
            c2929q3 = m14102d(i, i3 + i7, i + i7, i3);
        }
        if (c2929q3 == null) {
            throw C2922j.m13963a();
        }
        C2929q c2929q4 = null;
        for (int i8 = 1; c2929q4 == null && i8 < i5; i8++) {
            c2929q4 = m14102d(i2, i3 + i8, i2 - i8, i3);
        }
        if (c2929q4 == null) {
            throw C2922j.m13963a();
        }
        for (int i9 = 1; c2929q == null && i9 < i5; i9++) {
            c2929q = m14102d(i2, i4 - i9, i2 - i9, i4);
        }
        if (c2929q == null) {
            throw C2922j.m13963a();
        }
        return m14100a(c2929q, c2929q2, c2929q4, c2929q3);
    }
}
