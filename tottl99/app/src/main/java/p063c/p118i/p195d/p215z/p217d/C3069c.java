package p063c.p118i.p195d.p215z.p217d;

import java.util.Map;
import p063c.p118i.p195d.AbstractC2930r;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.AbstractC2947i;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.C2945g;
import p063c.p118i.p195d.p199u.C2949k;
import p063c.p118i.p195d.p199u.p200m.C2951a;
import p063c.p118i.p195d.p215z.p216c.C3064j;

/* renamed from: c.i.d.z.d.c */
/* loaded from: classes.dex */
public class C3069c {

    /* renamed from: a */
    private final C2940b f12814a;

    /* renamed from: b */
    private AbstractC2930r f12815b;

    public C3069c(C2940b c2940b) {
        this.f12814a = c2940b;
    }

    /* renamed from: b */
    private float m14596b(C2929q c2929q, C2929q c2929q2) {
        float m14601j = m14601j((int) c2929q.mo10150c(), (int) c2929q.mo10151d(), (int) c2929q2.mo10150c(), (int) c2929q2.mo10151d());
        float m14601j2 = m14601j((int) c2929q2.mo10150c(), (int) c2929q2.mo10151d(), (int) c2929q.mo10150c(), (int) c2929q.mo10151d());
        return Float.isNaN(m14601j) ? m14601j2 / 7.0f : Float.isNaN(m14601j2) ? m14601j / 7.0f : (m14601j + m14601j2) / 14.0f;
    }

    /* renamed from: c */
    private static int m14597c(C2929q c2929q, C2929q c2929q2, C2929q c2929q3, float f) {
        int m14098c = ((C2951a.m14098c(C2929q.m13979b(c2929q, c2929q2) / f) + C2951a.m14098c(C2929q.m13979b(c2929q, c2929q3) / f)) / 2) + 7;
        int i = m14098c & 3;
        if (i != 0) {
            if (i == 2) {
                return m14098c - 1;
            }
            if (i == 3) {
                throw C2922j.m13963a();
            }
            return m14098c;
        }
        return m14098c + 1;
    }

    /* renamed from: d */
    private static C2949k m14598d(C2929q c2929q, C2929q c2929q2, C2929q c2929q3, C2929q c2929q4, int i) {
        float mo10150c;
        float mo10151d;
        float f;
        float f2 = i - 3.5f;
        if (c2929q4 != null) {
            mo10150c = c2929q4.mo10150c();
            mo10151d = c2929q4.mo10151d();
            f = f2 - 3.0f;
        } else {
            mo10150c = (c2929q2.mo10150c() - c2929q.mo10150c()) + c2929q3.mo10150c();
            mo10151d = (c2929q2.mo10151d() - c2929q.mo10151d()) + c2929q3.mo10151d();
            f = f2;
        }
        return C2949k.m14089b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, c2929q.mo10150c(), c2929q.mo10151d(), c2929q2.mo10150c(), c2929q2.mo10151d(), mo10150c, mo10151d, c2929q3.mo10150c(), c2929q3.mo10151d());
    }

    /* renamed from: h */
    private static C2940b m14599h(C2940b c2940b, C2949k c2949k, int i) {
        return AbstractC2947i.m14080b().mo10223d(c2940b, i, i, c2949k);
    }

    /* renamed from: i */
    private float m14600i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        C3069c c3069c;
        boolean z;
        boolean z2;
        int i10 = 1;
        boolean z3 = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z3) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i11 = (-abs) / 2;
        int i12 = -1;
        int i13 = i5 < i7 ? 1 : -1;
        if (i6 < i8) {
            i12 = 1;
        }
        int i14 = i7 + i13;
        int i15 = i5;
        int i16 = i6;
        int i17 = 0;
        while (true) {
            if (i15 == i14) {
                i9 = i14;
                break;
            }
            int i18 = z3 ? i16 : i15;
            int i19 = z3 ? i15 : i16;
            if (i17 == i10) {
                c3069c = this;
                z = z3;
                i9 = i14;
                z2 = true;
            } else {
                c3069c = this;
                z = z3;
                i9 = i14;
                z2 = false;
            }
            if (z2 == c3069c.f12814a.mo10189d(i18, i19)) {
                if (i17 == 2) {
                    return C2951a.m14097b(i15, i16, i5, i6);
                }
                i17++;
            }
            i11 += abs2;
            if (i11 > 0) {
                if (i16 == i8) {
                    break;
                }
                i16 += i12;
                i11 -= abs;
            }
            i15 += i13;
            i14 = i9;
            z3 = z;
            i10 = 1;
        }
        if (i17 == 2) {
            return C2951a.m14097b(i9, i8, i5, i6);
        }
        return Float.NaN;
    }

    /* renamed from: j */
    private float m14601j(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float m14600i = m14600i(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else if (i5 >= this.f12814a.mo10197j()) {
            f = ((this.f12814a.mo10197j() - 1) - i) / (i5 - i);
            i5 = this.f12814a.mo10197j() - 1;
        } else {
            f = 1.0f;
        }
        float f3 = i2;
        int i7 = (int) (f3 - ((i4 - i2) * f));
        if (i7 < 0) {
            f2 = f3 / (i2 - i7);
        } else if (i7 >= this.f12814a.mo10193g()) {
            f2 = ((this.f12814a.mo10193g() - 1) - i2) / (i7 - i2);
            i6 = this.f12814a.mo10193g() - 1;
        } else {
            i6 = i7;
            f2 = 1.0f;
        }
        return (m14600i + m14600i(i, i2, (int) (i + ((i5 - i) * f2)), i6)) - 1.0f;
    }

    /* renamed from: a */
    protected final float mo10474a(C2929q c2929q, C2929q c2929q2, C2929q c2929q3) {
        return (m14596b(c2929q, c2929q2) + m14596b(c2929q, c2929q3)) / 2.0f;
    }

    /* renamed from: e */
    public final C2945g mo10475e(Map<EnumC2917e, ?> map) {
        AbstractC2930r abstractC2930r = map == null ? null : (AbstractC2930r) map.get(EnumC2917e.NEED_RESULT_POINT_CALLBACK);
        this.f12815b = abstractC2930r;
        return mo10477g(new C3071e(this.f12814a, abstractC2930r).mo10483f(map));
    }

    /* renamed from: f */
    protected final C3067a mo10476f(float f, int i, int i2, float f2) {
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        int min = Math.min(this.f12814a.mo10197j() - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i3);
            int min2 = Math.min(this.f12814a.mo10193g() - 1, i2 + i3) - max2;
            if (min2 < f3) {
                throw C2922j.m13963a();
            }
            return new C3068b(this.f12814a, max, max2, min, min2, f, this.f12815b).mo10473c();
        }
        throw C2922j.m13963a();
    }

    /* renamed from: g */
    protected final C2945g mo10477g(C3075f c3075f) {
        C3070d mo10491b = c3075f.mo10491b();
        C3070d mo10492c = c3075f.mo10492c();
        C3070d mo10490a = c3075f.mo10490a();
        float mo10474a = mo10474a(mo10491b, mo10492c, mo10490a);
        if (mo10474a >= 1.0f) {
            int m14597c = m14597c(mo10491b, mo10492c, mo10490a, mo10474a);
            C3064j m14575g = C3064j.m14575g(m14597c);
            int mo10460e = m14575g.mo10460e() - 7;
            C3067a c3067a = null;
            if (m14575g.mo10459d().length > 0) {
                float mo10150c = (mo10492c.mo10150c() - mo10491b.mo10150c()) + mo10490a.mo10150c();
                float mo10151d = (mo10492c.mo10151d() - mo10491b.mo10151d()) + mo10490a.mo10151d();
                float f = 1.0f - (3.0f / mo10460e);
                int mo10150c2 = (int) (mo10491b.mo10150c() + ((mo10150c - mo10491b.mo10150c()) * f));
                int mo10151d2 = (int) (mo10491b.mo10151d() + (f * (mo10151d - mo10491b.mo10151d())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        c3067a = mo10476f(mo10474a, mo10150c2, mo10151d2, i);
                        break;
                    } catch (C2922j unused) {
                    }
                }
            }
            return new C2945g(m14599h(this.f12814a, m14598d(mo10491b, mo10492c, mo10490a, c3067a, m14597c), m14597c), c3067a == null ? new C2929q[]{mo10490a, mo10491b, mo10492c} : new C2929q[]{mo10490a, mo10491b, mo10492c, c3067a});
        }
        throw C2922j.m13963a();
    }
}
