package p063c.p120j.p197d.p217z.p219d;

import java.util.Map;
import p063c.p120j.p197d.AbstractC2972r;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.AbstractC2989i;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2987g;
import p063c.p120j.p197d.p201u.C2991k;
import p063c.p120j.p197d.p201u.p202m.C2993a;
import p063c.p120j.p197d.p217z.p218c.C3106j;

/* renamed from: c.j.d.z.d.c */
/* loaded from: classes.dex */
public class C3111c {

    /* renamed from: a */
    private final C2982b f12848a;

    /* renamed from: b */
    private AbstractC2972r f12849b;

    public C3111c(C2982b c2982b) {
        this.f12848a = c2982b;
    }

    /* renamed from: b */
    private float m16169b(C2971q c2971q, C2971q c2971q2) {
        float m16161j = m16161j((int) c2971q.m16742c(), (int) c2971q.m16741d(), (int) c2971q2.m16742c(), (int) c2971q2.m16741d());
        float m16161j2 = m16161j((int) c2971q2.m16742c(), (int) c2971q2.m16741d(), (int) c2971q.m16742c(), (int) c2971q.m16741d());
        return Float.isNaN(m16161j) ? m16161j2 / 7.0f : Float.isNaN(m16161j2) ? m16161j / 7.0f : (m16161j + m16161j2) / 14.0f;
    }

    /* renamed from: c */
    private static int m16168c(C2971q c2971q, C2971q c2971q2, C2971q c2971q3, float f) {
        int m16629c = ((C2993a.m16629c(C2971q.m16743b(c2971q, c2971q2) / f) + C2993a.m16629c(C2971q.m16743b(c2971q, c2971q3) / f)) / 2) + 7;
        int i = m16629c & 3;
        if (i != 0) {
            if (i == 2) {
                return m16629c - 1;
            }
            if (i == 3) {
                throw C2964j.m16756a();
            }
            return m16629c;
        }
        return m16629c + 1;
    }

    /* renamed from: d */
    private static C2991k m16167d(C2971q c2971q, C2971q c2971q2, C2971q c2971q3, C2971q c2971q4, int i) {
        float m16742c;
        float m16741d;
        float f;
        float f2 = i - 3.5f;
        if (c2971q4 != null) {
            m16742c = c2971q4.m16742c();
            m16741d = c2971q4.m16741d();
            f = f2 - 3.0f;
        } else {
            m16742c = (c2971q2.m16742c() - c2971q.m16742c()) + c2971q3.m16742c();
            m16741d = (c2971q2.m16741d() - c2971q.m16741d()) + c2971q3.m16741d();
            f = f2;
        }
        return C2991k.m16637b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, c2971q.m16742c(), c2971q.m16741d(), c2971q2.m16742c(), c2971q2.m16741d(), m16742c, m16741d, c2971q3.m16742c(), c2971q3.m16741d());
    }

    /* renamed from: h */
    private static C2982b m16163h(C2982b c2982b, C2991k c2991k, int i) {
        return AbstractC2989i.m16647b().mo16645d(c2982b, i, i, c2991k);
    }

    /* renamed from: i */
    private float m16162i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        C3111c c3111c;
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
                c3111c = this;
                z = z3;
                i9 = i14;
                z2 = true;
            } else {
                c3111c = this;
                z = z3;
                i9 = i14;
                z2 = false;
            }
            if (z2 == c3111c.f12848a.m16682d(i18, i19)) {
                if (i17 == 2) {
                    return C2993a.m16630b(i15, i16, i5, i6);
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
            return C2993a.m16630b(i9, i8, i5, i6);
        }
        return Float.NaN;
    }

    /* renamed from: j */
    private float m16161j(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float m16162i = m16162i(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else if (i5 >= this.f12848a.m16676j()) {
            f = ((this.f12848a.m16676j() - 1) - i) / (i5 - i);
            i5 = this.f12848a.m16676j() - 1;
        } else {
            f = 1.0f;
        }
        float f3 = i2;
        int i7 = (int) (f3 - ((i4 - i2) * f));
        if (i7 < 0) {
            f2 = f3 / (i2 - i7);
        } else if (i7 >= this.f12848a.m16679g()) {
            f2 = ((this.f12848a.m16679g() - 1) - i2) / (i7 - i2);
            i6 = this.f12848a.m16679g() - 1;
        } else {
            i6 = i7;
            f2 = 1.0f;
        }
        return (m16162i + m16162i(i, i2, (int) (i + ((i5 - i) * f2)), i6)) - 1.0f;
    }

    /* renamed from: a */
    protected final float m16170a(C2971q c2971q, C2971q c2971q2, C2971q c2971q3) {
        return (m16169b(c2971q, c2971q2) + m16169b(c2971q, c2971q3)) / 2.0f;
    }

    /* renamed from: e */
    public final C2987g m16166e(Map<EnumC2959e, ?> map) {
        AbstractC2972r abstractC2972r = map == null ? null : (AbstractC2972r) map.get(EnumC2959e.NEED_RESULT_POINT_CALLBACK);
        this.f12849b = abstractC2972r;
        return m16164g(new C3113e(this.f12848a, abstractC2972r).m16151f(map));
    }

    /* renamed from: f */
    protected final C3109a m16165f(float f, int i, int i2, float f2) {
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        int min = Math.min(this.f12848a.m16676j() - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i3);
            int min2 = Math.min(this.f12848a.m16679g() - 1, i2 + i3) - max2;
            if (min2 < f3) {
                throw C2964j.m16756a();
            }
            return new C3110b(this.f12848a, max, max2, min, min2, f, this.f12849b).m16173c();
        }
        throw C2964j.m16756a();
    }

    /* renamed from: g */
    protected final C2987g m16164g(C3117f c3117f) {
        C3112d m16139b = c3117f.m16139b();
        C3112d m16138c = c3117f.m16138c();
        C3112d m16140a = c3117f.m16140a();
        float m16170a = m16170a(m16139b, m16138c, m16140a);
        if (m16170a >= 1.0f) {
            int m16168c = m16168c(m16139b, m16138c, m16140a, m16170a);
            C3106j m16187g = C3106j.m16187g(m16168c);
            int m16189e = m16187g.m16189e() - 7;
            C3109a c3109a = null;
            if (m16187g.m16190d().length > 0) {
                float m16742c = (m16138c.m16742c() - m16139b.m16742c()) + m16140a.m16742c();
                float m16741d = (m16138c.m16741d() - m16139b.m16741d()) + m16140a.m16741d();
                float f = 1.0f - (3.0f / m16189e);
                int m16742c2 = (int) (m16139b.m16742c() + ((m16742c - m16139b.m16742c()) * f));
                int m16741d2 = (int) (m16139b.m16741d() + (f * (m16741d - m16139b.m16741d())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        c3109a = m16165f(m16170a, m16742c2, m16741d2, i);
                        break;
                    } catch (C2964j unused) {
                    }
                }
            }
            return new C2987g(m16163h(this.f12848a, m16167d(m16139b, m16138c, m16140a, c3109a, m16168c), m16168c), c3109a == null ? new C2971q[]{m16140a, m16139b, m16138c} : new C2971q[]{m16140a, m16139b, m16138c, c3109a});
        }
        throw C2964j.m16756a();
    }
}
