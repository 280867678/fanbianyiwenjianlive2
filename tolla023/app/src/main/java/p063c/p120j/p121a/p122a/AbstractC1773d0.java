package p063c.p120j.p121a.p122a;

import android.util.Pair;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC1773d0 extends AbstractC2563y1 {

    /* renamed from: b */
    private final int f7701b;

    /* renamed from: c */
    private final AbstractC2280p0 f7702c;

    /* renamed from: d */
    private final boolean f7703d;

    public AbstractC1773d0(boolean z, AbstractC2280p0 abstractC2280p0) {
        this.f7703d = z;
        this.f7702c = abstractC2280p0;
        this.f7701b = abstractC2280p0.mo19280b();
    }

    /* renamed from: B */
    private int m20903B(int i, boolean z) {
        if (z) {
            return this.f7702c.mo19277e(i);
        }
        if (i >= this.f7701b - 1) {
            return -1;
        }
        return i + 1;
    }

    /* renamed from: C */
    private int m20902C(int i, boolean z) {
        if (z) {
            return this.f7702c.mo19278d(i);
        }
        if (i <= 0) {
            return -1;
        }
        return i - 1;
    }

    /* renamed from: v */
    public static Object m20901v(Object obj) {
        return ((Pair) obj).second;
    }

    /* renamed from: w */
    public static Object m20900w(Object obj) {
        return ((Pair) obj).first;
    }

    /* renamed from: y */
    public static Object m20899y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* renamed from: A */
    protected abstract int mo18783A(int i);

    /* renamed from: D */
    protected abstract AbstractC2563y1 mo18782D(int i);

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: a */
    public int mo17839a(boolean z) {
        if (this.f7701b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f7703d) {
            z = false;
        }
        if (z) {
            i = this.f7702c.mo19279c();
        }
        while (mo18782D(i).m17829q()) {
            i = m20903B(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return mo18783A(i) + mo18782D(i).mo17839a(z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: b */
    public final int mo13136b(Object obj) {
        int mo13136b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object m20900w = m20900w(obj);
        Object m20901v = m20901v(obj);
        int mo18780s = mo18780s(m20900w);
        if (mo18780s != -1 && (mo13136b = mo18782D(mo18780s).mo13136b(m20901v)) != -1) {
            return mo18776z(mo18780s) + mo13136b;
        }
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: c */
    public int mo17838c(boolean z) {
        int i = this.f7701b;
        if (i == 0) {
            return -1;
        }
        if (this.f7703d) {
            z = false;
        }
        int mo19275g = z ? this.f7702c.mo19275g() : i - 1;
        while (mo18782D(mo19275g).m17829q()) {
            mo19275g = m20902C(mo19275g, z);
            if (mo19275g == -1) {
                return -1;
            }
        }
        return mo18783A(mo19275g) + mo18782D(mo19275g).mo17838c(z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: e */
    public int mo17836e(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f7703d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int mo18778u = mo18778u(i);
        int mo18783A = mo18783A(mo18778u);
        AbstractC2563y1 mo18782D = mo18782D(mo18778u);
        int i4 = i - mo18783A;
        if (i2 != 2) {
            i3 = i2;
        }
        int mo17836e = mo18782D.mo17836e(i4, i3, z);
        if (mo17836e != -1) {
            return mo18783A + mo17836e;
        }
        int m20903B = m20903B(mo18778u, z);
        while (m20903B != -1 && mo18782D(m20903B).m17829q()) {
            m20903B = m20903B(m20903B, z);
        }
        if (m20903B != -1) {
            return mo18783A(m20903B) + mo18782D(m20903B).mo17839a(z);
        }
        if (i2 != 2) {
            return -1;
        }
        return mo17839a(z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: g */
    public final AbstractC2563y1.C2565b mo13135g(int i, AbstractC2563y1.C2565b c2565b, boolean z) {
        int mo18779t = mo18779t(i);
        int mo18783A = mo18783A(mo18779t);
        mo18782D(mo18779t).mo13135g(i - mo18776z(mo18779t), c2565b, z);
        c2565b.f10834c += mo18783A;
        if (z) {
            c2565b.f10833b = m20899y(mo18777x(mo18779t), C2469f.m18567e(c2565b.f10833b));
        }
        return c2565b;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: h */
    public final AbstractC2563y1.C2565b mo17834h(Object obj, AbstractC2563y1.C2565b c2565b) {
        Object m20900w = m20900w(obj);
        Object m20901v = m20901v(obj);
        int mo18780s = mo18780s(m20900w);
        int mo18783A = mo18783A(mo18780s);
        mo18782D(mo18780s).mo17834h(m20901v, c2565b);
        c2565b.f10834c += mo18783A;
        c2565b.f10833b = obj;
        return c2565b;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: l */
    public int mo17831l(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f7703d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int mo18778u = mo18778u(i);
        int mo18783A = mo18783A(mo18778u);
        AbstractC2563y1 mo18782D = mo18782D(mo18778u);
        int i4 = i - mo18783A;
        if (i2 != 2) {
            i3 = i2;
        }
        int mo17831l = mo18782D.mo17831l(i4, i3, z);
        if (mo17831l != -1) {
            return mo18783A + mo17831l;
        }
        int m20902C = m20902C(mo18778u, z);
        while (m20902C != -1 && mo18782D(m20902C).m17829q()) {
            m20902C = m20902C(m20902C, z);
        }
        if (m20902C != -1) {
            return mo18783A(m20902C) + mo18782D(m20902C).mo17838c(z);
        }
        if (i2 != 2) {
            return -1;
        }
        return mo17838c(z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: m */
    public final Object mo13133m(int i) {
        int mo18779t = mo18779t(i);
        return m20899y(mo18777x(mo18779t), mo18782D(mo18779t).mo13133m(i - mo18776z(mo18779t)));
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: o */
    public final AbstractC2563y1.C2566c mo13132o(int i, AbstractC2563y1.C2566c c2566c, long j) {
        int mo18778u = mo18778u(i);
        int mo18783A = mo18783A(mo18778u);
        int mo18776z = mo18776z(mo18778u);
        mo18782D(mo18778u).mo13132o(i - mo18783A, c2566c, j);
        Object mo18777x = mo18777x(mo18778u);
        if (!AbstractC2563y1.C2566c.f10838a.equals(c2566c.f10840c)) {
            mo18777x = m20899y(mo18777x, c2566c.f10840c);
        }
        c2566c.f10840c = mo18777x;
        c2566c.f10852o += mo18776z;
        c2566c.f10853p += mo18776z;
        return c2566c;
    }

    /* renamed from: s */
    protected abstract int mo18780s(Object obj);

    /* renamed from: t */
    protected abstract int mo18779t(int i);

    /* renamed from: u */
    protected abstract int mo18778u(int i);

    /* renamed from: x */
    protected abstract Object mo18777x(int i);

    /* renamed from: z */
    protected abstract int mo18776z(int i);
}
