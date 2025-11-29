package p063c.p118i.p195d.p215z.p217d;

import java.util.Map;
import p063c.p118i.p195d.AbstractC2948r;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.AbstractC2965i;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2963g;
import p063c.p118i.p195d.p199u.C2967k;
import p063c.p118i.p195d.p199u.p200m.C2969a;
import p063c.p118i.p195d.p215z.p216c.C3082j;

/* renamed from: c.i.d.z.d.c */
/* loaded from: classes.dex */
public class C3087c {

    /* renamed from: a */
    private final C2958b f12820a;

    /* renamed from: b */
    private AbstractC2948r f12821b;

    public C3087c(C2958b c2958b) {
        this.f12820a = c2958b;
    }

    /* renamed from: b */
    private float m15162b(C2947q c2947q, C2947q c2947q2) {
        float m15154j = m15154j((int) c2947q.m15735c(), (int) c2947q.m15734d(), (int) c2947q2.m15735c(), (int) c2947q2.m15734d());
        float m15154j2 = m15154j((int) c2947q2.m15735c(), (int) c2947q2.m15734d(), (int) c2947q.m15735c(), (int) c2947q.m15734d());
        return Float.isNaN(m15154j) ? m15154j2 / 7.0f : Float.isNaN(m15154j2) ? m15154j / 7.0f : (m15154j + m15154j2) / 14.0f;
    }

    /* renamed from: c */
    private static int m15161c(C2947q c2947q, C2947q c2947q2, C2947q c2947q3, float f) {
        int m15622c = ((C2969a.m15622c(C2947q.m15736b(c2947q, c2947q2) / f) + C2969a.m15622c(C2947q.m15736b(c2947q, c2947q3) / f)) / 2) + 7;
        int i = m15622c & 3;
        if (i != 0) {
            if (i == 2) {
                return m15622c - 1;
            }
            if (i == 3) {
                throw C2940j.m15749a();
            }
            return m15622c;
        }
        return m15622c + 1;
    }

    /* renamed from: d */
    private static C2967k m15160d(C2947q c2947q, C2947q c2947q2, C2947q c2947q3, C2947q c2947q4, int i) {
        float m15735c;
        float m15734d;
        float f;
        float f2 = i - 3.5f;
        if (c2947q4 != null) {
            m15735c = c2947q4.m15735c();
            m15734d = c2947q4.m15734d();
            f = f2 - 3.0f;
        } else {
            m15735c = (c2947q2.m15735c() - c2947q.m15735c()) + c2947q3.m15735c();
            m15734d = (c2947q2.m15734d() - c2947q.m15734d()) + c2947q3.m15734d();
            f = f2;
        }
        return C2967k.m15630b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, c2947q.m15735c(), c2947q.m15734d(), c2947q2.m15735c(), c2947q2.m15734d(), m15735c, m15734d, c2947q3.m15735c(), c2947q3.m15734d());
    }

    /* renamed from: h */
    private static C2958b m15156h(C2958b c2958b, C2967k c2967k, int i) {
        return AbstractC2965i.m15640b().mo15638d(c2958b, i, i, c2967k);
    }

    /* renamed from: i */
    private float m15155i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        C3087c c3087c;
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
                c3087c = this;
                z = z3;
                i9 = i14;
                z2 = true;
            } else {
                c3087c = this;
                z = z3;
                i9 = i14;
                z2 = false;
            }
            if (z2 == c3087c.f12820a.m15675d(i18, i19)) {
                if (i17 == 2) {
                    return C2969a.m15623b(i15, i16, i5, i6);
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
            return C2969a.m15623b(i9, i8, i5, i6);
        }
        return Float.NaN;
    }

    /* renamed from: j */
    private float m15154j(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float m15155i = m15155i(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else if (i5 >= this.f12820a.m15669j()) {
            f = ((this.f12820a.m15669j() - 1) - i) / (i5 - i);
            i5 = this.f12820a.m15669j() - 1;
        } else {
            f = 1.0f;
        }
        float f3 = i2;
        int i7 = (int) (f3 - ((i4 - i2) * f));
        if (i7 < 0) {
            f2 = f3 / (i2 - i7);
        } else if (i7 >= this.f12820a.m15672g()) {
            f2 = ((this.f12820a.m15672g() - 1) - i2) / (i7 - i2);
            i6 = this.f12820a.m15672g() - 1;
        } else {
            i6 = i7;
            f2 = 1.0f;
        }
        return (m15155i + m15155i(i, i2, (int) (i + ((i5 - i) * f2)), i6)) - 1.0f;
    }

    /* renamed from: a */
    protected final float m15163a(C2947q c2947q, C2947q c2947q2, C2947q c2947q3) {
        return (m15162b(c2947q, c2947q2) + m15162b(c2947q, c2947q3)) / 2.0f;
    }

    /* renamed from: e */
    public final C2963g m15159e(Map<EnumC2935e, ?> map) {
        AbstractC2948r abstractC2948r = map == null ? null : (AbstractC2948r) map.get(EnumC2935e.NEED_RESULT_POINT_CALLBACK);
        this.f12821b = abstractC2948r;
        return m15157g(new C3089e(this.f12820a, abstractC2948r).m15144f(map));
    }

    /* renamed from: f */
    protected final C3085a m15158f(float f, int i, int i2, float f2) {
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        int min = Math.min(this.f12820a.m15669j() - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i3);
            int min2 = Math.min(this.f12820a.m15672g() - 1, i2 + i3) - max2;
            if (min2 < f3) {
                throw C2940j.m15749a();
            }
            return new C3086b(this.f12820a, max, max2, min, min2, f, this.f12821b).m15166c();
        }
        throw C2940j.m15749a();
    }

    /* renamed from: g */
    protected final C2963g m15157g(C3093f c3093f) {
        C3088d m15132b = c3093f.m15132b();
        C3088d m15131c = c3093f.m15131c();
        C3088d m15133a = c3093f.m15133a();
        float m15163a = m15163a(m15132b, m15131c, m15133a);
        if (m15163a >= 1.0f) {
            int m15161c = m15161c(m15132b, m15131c, m15133a, m15163a);
            C3082j m15180g = C3082j.m15180g(m15161c);
            int m15182e = m15180g.m15182e() - 7;
            C3085a c3085a = null;
            if (m15180g.m15183d().length > 0) {
                float m15735c = (m15131c.m15735c() - m15132b.m15735c()) + m15133a.m15735c();
                float m15734d = (m15131c.m15734d() - m15132b.m15734d()) + m15133a.m15734d();
                float f = 1.0f - (3.0f / m15182e);
                int m15735c2 = (int) (m15132b.m15735c() + ((m15735c - m15132b.m15735c()) * f));
                int m15734d2 = (int) (m15132b.m15734d() + (f * (m15734d - m15132b.m15734d())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        c3085a = m15158f(m15163a, m15735c2, m15734d2, i);
                        break;
                    } catch (C2940j unused) {
                    }
                }
            }
            return new C2963g(m15156h(this.f12820a, m15160d(m15132b, m15131c, m15133a, c3085a, m15161c), m15161c), c3085a == null ? new C2947q[]{m15133a, m15132b, m15131c} : new C2947q[]{m15133a, m15132b, m15131c, c3085a});
        }
        throw C2940j.m15749a();
    }
}
