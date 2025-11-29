package p063c.p118i.p119a.p120a;

import android.util.Pair;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC1749d0 extends AbstractC2539y1 {

    /* renamed from: b */
    private final int f7673b;

    /* renamed from: c */
    private final AbstractC2256p0 f7674c;

    /* renamed from: d */
    private final boolean f7675d;

    public AbstractC1749d0(boolean z, AbstractC2256p0 abstractC2256p0) {
        this.f7675d = z;
        this.f7674c = abstractC2256p0;
        this.f7673b = abstractC2256p0.mo18273b();
    }

    /* renamed from: B */
    private int m19896B(int i, boolean z) {
        if (z) {
            return this.f7674c.mo18270e(i);
        }
        if (i >= this.f7673b - 1) {
            return -1;
        }
        return i + 1;
    }

    /* renamed from: C */
    private int m19895C(int i, boolean z) {
        if (z) {
            return this.f7674c.mo18271d(i);
        }
        if (i <= 0) {
            return -1;
        }
        return i - 1;
    }

    /* renamed from: v */
    public static Object m19894v(Object obj) {
        return ((Pair) obj).second;
    }

    /* renamed from: w */
    public static Object m19893w(Object obj) {
        return ((Pair) obj).first;
    }

    /* renamed from: y */
    public static Object m19892y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* renamed from: A */
    protected abstract int mo17776A(int i);

    /* renamed from: D */
    protected abstract AbstractC2539y1 mo17775D(int i);

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: a */
    public int mo16832a(boolean z) {
        if (this.f7673b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f7675d) {
            z = false;
        }
        if (z) {
            i = this.f7674c.mo18272c();
        }
        while (mo17775D(i).m16822q()) {
            i = m19896B(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return mo17776A(i) + mo17775D(i).mo16832a(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: b */
    public final int mo12226b(Object obj) {
        int mo12226b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object m19893w = m19893w(obj);
        Object m19894v = m19894v(obj);
        int mo17773s = mo17773s(m19893w);
        if (mo17773s != -1 && (mo12226b = mo17775D(mo17773s).mo12226b(m19894v)) != -1) {
            return mo17769z(mo17773s) + mo12226b;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: c */
    public int mo16831c(boolean z) {
        int i = this.f7673b;
        if (i == 0) {
            return -1;
        }
        if (this.f7675d) {
            z = false;
        }
        int mo18268g = z ? this.f7674c.mo18268g() : i - 1;
        while (mo17775D(mo18268g).m16822q()) {
            mo18268g = m19895C(mo18268g, z);
            if (mo18268g == -1) {
                return -1;
            }
        }
        return mo17776A(mo18268g) + mo17775D(mo18268g).mo16831c(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: e */
    public int mo16829e(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f7675d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int mo17771u = mo17771u(i);
        int mo17776A = mo17776A(mo17771u);
        AbstractC2539y1 mo17775D = mo17775D(mo17771u);
        int i4 = i - mo17776A;
        if (i2 != 2) {
            i3 = i2;
        }
        int mo16829e = mo17775D.mo16829e(i4, i3, z);
        if (mo16829e != -1) {
            return mo17776A + mo16829e;
        }
        int m19896B = m19896B(mo17771u, z);
        while (m19896B != -1 && mo17775D(m19896B).m16822q()) {
            m19896B = m19896B(m19896B, z);
        }
        if (m19896B != -1) {
            return mo17776A(m19896B) + mo17775D(m19896B).mo16832a(z);
        }
        if (i2 != 2) {
            return -1;
        }
        return mo16832a(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: g */
    public final AbstractC2539y1.C2541b mo12225g(int i, AbstractC2539y1.C2541b c2541b, boolean z) {
        int mo17772t = mo17772t(i);
        int mo17776A = mo17776A(mo17772t);
        mo17775D(mo17772t).mo12225g(i - mo17769z(mo17772t), c2541b, z);
        c2541b.f10806c += mo17776A;
        if (z) {
            c2541b.f10805b = m19892y(mo17770x(mo17772t), C2445f.m17560e(c2541b.f10805b));
        }
        return c2541b;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: h */
    public final AbstractC2539y1.C2541b mo16827h(Object obj, AbstractC2539y1.C2541b c2541b) {
        Object m19893w = m19893w(obj);
        Object m19894v = m19894v(obj);
        int mo17773s = mo17773s(m19893w);
        int mo17776A = mo17776A(mo17773s);
        mo17775D(mo17773s).mo16827h(m19894v, c2541b);
        c2541b.f10806c += mo17776A;
        c2541b.f10805b = obj;
        return c2541b;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: l */
    public int mo16824l(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f7675d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int mo17771u = mo17771u(i);
        int mo17776A = mo17776A(mo17771u);
        AbstractC2539y1 mo17775D = mo17775D(mo17771u);
        int i4 = i - mo17776A;
        if (i2 != 2) {
            i3 = i2;
        }
        int mo16824l = mo17775D.mo16824l(i4, i3, z);
        if (mo16824l != -1) {
            return mo17776A + mo16824l;
        }
        int m19895C = m19895C(mo17771u, z);
        while (m19895C != -1 && mo17775D(m19895C).m16822q()) {
            m19895C = m19895C(m19895C, z);
        }
        if (m19895C != -1) {
            return mo17776A(m19895C) + mo17775D(m19895C).mo16831c(z);
        }
        if (i2 != 2) {
            return -1;
        }
        return mo16831c(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: m */
    public final Object mo12223m(int i) {
        int mo17772t = mo17772t(i);
        return m19892y(mo17770x(mo17772t), mo17775D(mo17772t).mo12223m(i - mo17769z(mo17772t)));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: o */
    public final AbstractC2539y1.C2542c mo12222o(int i, AbstractC2539y1.C2542c c2542c, long j) {
        int mo17771u = mo17771u(i);
        int mo17776A = mo17776A(mo17771u);
        int mo17769z = mo17769z(mo17771u);
        mo17775D(mo17771u).mo12222o(i - mo17776A, c2542c, j);
        Object mo17770x = mo17770x(mo17771u);
        if (!AbstractC2539y1.C2542c.f10810a.equals(c2542c.f10812c)) {
            mo17770x = m19892y(mo17770x, c2542c.f10812c);
        }
        c2542c.f10812c = mo17770x;
        c2542c.f10824o += mo17769z;
        c2542c.f10825p += mo17769z;
        return c2542c;
    }

    /* renamed from: s */
    protected abstract int mo17773s(Object obj);

    /* renamed from: t */
    protected abstract int mo17772t(int i);

    /* renamed from: u */
    protected abstract int mo17771u(int i);

    /* renamed from: x */
    protected abstract Object mo17770x(int i);

    /* renamed from: z */
    protected abstract int mo17769z(int i);
}
