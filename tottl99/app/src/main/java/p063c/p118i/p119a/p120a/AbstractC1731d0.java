package p063c.p118i.p119a.p120a;

import android.util.Pair;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2238p0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC1731d0 extends AbstractC2521y1 {

    /* renamed from: b */
    private final int f7667b;

    /* renamed from: c */
    private final AbstractC2238p0 f7668c;

    /* renamed from: d */
    private final boolean f7669d;

    public AbstractC1731d0(boolean z, AbstractC2238p0 abstractC2238p0) {
        this.f7669d = z;
        this.f7668c = abstractC2238p0;
        this.f7667b = abstractC2238p0.mo8443b();
    }

    /* renamed from: B */
    private int m8379B(int i, boolean z) {
        if (z) {
            return this.f7668c.mo8446e(i);
        }
        if (i >= this.f7667b - 1) {
            return -1;
        }
        return i + 1;
    }

    /* renamed from: C */
    private int m8380C(int i, boolean z) {
        if (z) {
            return this.f7668c.mo8445d(i);
        }
        if (i <= 0) {
            return -1;
        }
        return i - 1;
    }

    /* renamed from: v */
    public static Object m8381v(Object obj) {
        return ((Pair) obj).second;
    }

    /* renamed from: w */
    public static Object m8382w(Object obj) {
        return ((Pair) obj).first;
    }

    /* renamed from: y */
    public static Object m8383y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* renamed from: A */
    protected abstract int mo7332A(int i);

    /* renamed from: D */
    protected abstract AbstractC2521y1 mo7333D(int i);

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: a */
    public int mo7334a(boolean z) {
        if (this.f7667b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f7669d) {
            z = false;
        }
        if (z) {
            i = this.f7668c.mo8444c();
        }
        while (mo7333D(i).mo9122q()) {
            i = m8379B(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return mo7332A(i) + mo7333D(i).mo7334a(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: b */
    public final int mo7335b(Object obj) {
        int mo7335b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object m8382w = m8382w(obj);
        Object m8381v = m8381v(obj);
        int mo7343s = mo7343s(m8382w);
        if (mo7343s != -1 && (mo7335b = mo7333D(mo7343s).mo7335b(m8381v)) != -1) {
            return mo7347z(mo7343s) + mo7335b;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: c */
    public int mo7336c(boolean z) {
        int i = this.f7667b;
        if (i == 0) {
            return -1;
        }
        if (this.f7669d) {
            z = false;
        }
        int mo8448g = z ? this.f7668c.mo8448g() : i - 1;
        while (mo7333D(mo8448g).mo9122q()) {
            mo8448g = m8380C(mo8448g, z);
            if (mo8448g == -1) {
                return -1;
            }
        }
        return mo7332A(mo8448g) + mo7333D(mo8448g).mo7336c(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: e */
    public int mo7337e(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f7669d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int mo7345u = mo7345u(i);
        int mo7332A = mo7332A(mo7345u);
        AbstractC2521y1 mo7333D = mo7333D(mo7345u);
        int i4 = i - mo7332A;
        if (i2 != 2) {
            i3 = i2;
        }
        int mo7337e = mo7333D.mo7337e(i4, i3, z);
        if (mo7337e != -1) {
            return mo7332A + mo7337e;
        }
        int m8379B = m8379B(mo7345u, z);
        while (m8379B != -1 && mo7333D(m8379B).mo9122q()) {
            m8379B = m8379B(m8379B, z);
        }
        if (m8379B != -1) {
            return mo7332A(m8379B) + mo7333D(m8379B).mo7334a(z);
        }
        if (i2 != 2) {
            return -1;
        }
        return mo7334a(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: g */
    public final AbstractC2521y1.C2523b mo7338g(int i, AbstractC2521y1.C2523b c2523b, boolean z) {
        int mo7344t = mo7344t(i);
        int mo7332A = mo7332A(mo7344t);
        mo7333D(mo7344t).mo7338g(i - mo7347z(mo7344t), c2523b, z);
        c2523b.f10800c += mo7332A;
        if (z) {
            c2523b.f10799b = m8383y(mo7346x(mo7344t), C2427f.m11766e(c2523b.f10799b));
        }
        return c2523b;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: h */
    public final AbstractC2521y1.C2523b mo7339h(Object obj, AbstractC2521y1.C2523b c2523b) {
        Object m8382w = m8382w(obj);
        Object m8381v = m8381v(obj);
        int mo7343s = mo7343s(m8382w);
        int mo7332A = mo7332A(mo7343s);
        mo7333D(mo7343s).mo7339h(m8381v, c2523b);
        c2523b.f10800c += mo7332A;
        c2523b.f10799b = obj;
        return c2523b;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: l */
    public int mo7340l(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f7669d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int mo7345u = mo7345u(i);
        int mo7332A = mo7332A(mo7345u);
        AbstractC2521y1 mo7333D = mo7333D(mo7345u);
        int i4 = i - mo7332A;
        if (i2 != 2) {
            i3 = i2;
        }
        int mo7340l = mo7333D.mo7340l(i4, i3, z);
        if (mo7340l != -1) {
            return mo7332A + mo7340l;
        }
        int m8380C = m8380C(mo7345u, z);
        while (m8380C != -1 && mo7333D(m8380C).mo9122q()) {
            m8380C = m8380C(m8380C, z);
        }
        if (m8380C != -1) {
            return mo7332A(m8380C) + mo7333D(m8380C).mo7336c(z);
        }
        if (i2 != 2) {
            return -1;
        }
        return mo7336c(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: m */
    public final Object mo7341m(int i) {
        int mo7344t = mo7344t(i);
        return m8383y(mo7346x(mo7344t), mo7333D(mo7344t).mo7341m(i - mo7347z(mo7344t)));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: o */
    public final AbstractC2521y1.C2524c mo7342o(int i, AbstractC2521y1.C2524c c2524c, long j) {
        int mo7345u = mo7345u(i);
        int mo7332A = mo7332A(mo7345u);
        int mo7347z = mo7347z(mo7345u);
        mo7333D(mo7345u).mo7342o(i - mo7332A, c2524c, j);
        Object mo7346x = mo7346x(mo7345u);
        if (!AbstractC2521y1.C2524c.f10804a.equals(c2524c.f10806c)) {
            mo7346x = m8383y(mo7346x, c2524c.f10806c);
        }
        c2524c.f10806c = mo7346x;
        c2524c.f10818o += mo7347z;
        c2524c.f10819p += mo7347z;
        return c2524c;
    }

    /* renamed from: s */
    protected abstract int mo7343s(Object obj);

    /* renamed from: t */
    protected abstract int mo7344t(int i);

    /* renamed from: u */
    protected abstract int mo7345u(int i);

    /* renamed from: x */
    protected abstract Object mo7346x(int i);

    /* renamed from: z */
    protected abstract int mo7347z(int i);
}
