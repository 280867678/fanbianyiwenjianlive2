package p063c.p120j.p121a.p122a.p131i2.p141n0;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.taobao.sophix.PatchStatus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.n0.h0 */
/* loaded from: classes.dex */
public final class C2025h0 implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8691a = C2017e.f8655b;

    /* renamed from: b */
    private final int f8692b;

    /* renamed from: c */
    private final int f8693c;

    /* renamed from: d */
    private final List<C2491m0> f8694d;

    /* renamed from: e */
    private final C2461b0 f8695e;

    /* renamed from: f */
    private final SparseIntArray f8696f;

    /* renamed from: g */
    private final AbstractC2029i0.AbstractC2032c f8697g;

    /* renamed from: h */
    private final SparseArray<AbstractC2029i0> f8698h;

    /* renamed from: i */
    private final SparseBooleanArray f8699i;

    /* renamed from: j */
    private final SparseBooleanArray f8700j;

    /* renamed from: k */
    private final C2023g0 f8701k;

    /* renamed from: l */
    private C2020f0 f8702l;

    /* renamed from: m */
    private AbstractC1986l f8703m;

    /* renamed from: n */
    private int f8704n;

    /* renamed from: o */
    private boolean f8705o;

    /* renamed from: p */
    private boolean f8706p;

    /* renamed from: q */
    private boolean f8707q;

    /* renamed from: r */
    private AbstractC2029i0 f8708r;

    /* renamed from: s */
    private int f8709s;

    /* renamed from: t */
    private int f8710t;

    /* renamed from: c.j.a.a.i2.n0.h0$a */
    /* loaded from: classes.dex */
    public class C2026a implements AbstractC2014c0 {

        /* renamed from: a */
        private final C2459a0 f8711a = new C2459a0(new byte[4]);

        public C2026a() {
            C2025h0.this = r2;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2014c0
        /* renamed from: a */
        public void mo19972a(C2491m0 c2491m0, AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2014c0
        /* renamed from: b */
        public void mo19971b(C2461b0 c2461b0) {
            if (c2461b0.m18628D() == 0 && (c2461b0.m18628D() & 128) != 0) {
                c2461b0.m18615Q(6);
                int m18614a = c2461b0.m18614a() / 4;
                for (int i = 0; i < m18614a; i++) {
                    c2461b0.m18606i(this.f8711a, 4);
                    int m18643h = this.f8711a.m18643h(16);
                    this.f8711a.m18633r(3);
                    if (m18643h == 0) {
                        this.f8711a.m18633r(13);
                    } else {
                        int m18643h2 = this.f8711a.m18643h(13);
                        if (C2025h0.this.f8698h.get(m18643h2) == null) {
                            C2025h0.this.f8698h.put(m18643h2, new C2016d0(new C2027b(m18643h2)));
                            C2025h0.m20100j(C2025h0.this);
                        }
                    }
                }
                if (C2025h0.this.f8692b == 2) {
                    return;
                }
                C2025h0.this.f8698h.remove(0);
            }
        }
    }

    /* renamed from: c.j.a.a.i2.n0.h0$b */
    /* loaded from: classes.dex */
    private class C2027b implements AbstractC2014c0 {

        /* renamed from: a */
        private final C2459a0 f8713a = new C2459a0(new byte[5]);

        /* renamed from: b */
        private final SparseArray<AbstractC2029i0> f8714b = new SparseArray<>();

        /* renamed from: c */
        private final SparseIntArray f8715c = new SparseIntArray();

        /* renamed from: d */
        private final int f8716d;

        public C2027b(int i) {
            C2025h0.this = r2;
            this.f8716d = i;
        }

        /* renamed from: c */
        private AbstractC2029i0.C2031b m20084c(C2461b0 c2461b0, int i) {
            int m18610e = c2461b0.m18610e();
            int i2 = i + m18610e;
            String str = null;
            ArrayList arrayList = null;
            int i3 = -1;
            while (c2461b0.m18610e() < i2) {
                int m18628D = c2461b0.m18628D();
                int m18610e2 = c2461b0.m18610e() + c2461b0.m18628D();
                if (m18610e2 > i2) {
                    break;
                }
                if (m18628D == 5) {
                    long m18626F = c2461b0.m18626F();
                    if (m18626F != 1094921523) {
                        if (m18626F != 1161904947) {
                            if (m18626F != 1094921524) {
                                if (m18626F == 1212503619) {
                                    i3 = 36;
                                }
                            }
                            i3 = 172;
                        }
                        i3 = PatchStatus.CODE_LOAD_LIB_UNZIP;
                    }
                    i3 = 129;
                } else {
                    if (m18628D != 106) {
                        if (m18628D != 122) {
                            if (m18628D == 127) {
                                if (c2461b0.m18628D() != 21) {
                                }
                                i3 = 172;
                            } else if (m18628D == 123) {
                                i3 = 138;
                            } else if (m18628D == 10) {
                                str = c2461b0.m18631A(3).trim();
                            } else if (m18628D == 89) {
                                arrayList = new ArrayList();
                                while (c2461b0.m18610e() < m18610e2) {
                                    String trim = c2461b0.m18631A(3).trim();
                                    int m18628D2 = c2461b0.m18628D();
                                    byte[] bArr = new byte[4];
                                    c2461b0.m18605j(bArr, 0, 4);
                                    arrayList.add(new AbstractC2029i0.C2030a(trim, m18628D2, bArr));
                                }
                                i3 = 89;
                            } else if (m18628D == 111) {
                                i3 = 257;
                            }
                        }
                        i3 = PatchStatus.CODE_LOAD_LIB_UNZIP;
                    }
                    i3 = 129;
                }
                c2461b0.m18615Q(m18610e2 - c2461b0.m18610e());
            }
            c2461b0.m18616P(i2);
            return new AbstractC2029i0.C2031b(i3, str, arrayList, Arrays.copyOfRange(c2461b0.m18611d(), m18610e, i2));
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2014c0
        /* renamed from: a */
        public void mo19972a(C2491m0 c2491m0, AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2014c0
        /* renamed from: b */
        public void mo19971b(C2461b0 c2461b0) {
            C2491m0 c2491m0;
            if (c2461b0.m18628D() != 2) {
                return;
            }
            if (C2025h0.this.f8692b == 1 || C2025h0.this.f8692b == 2 || C2025h0.this.f8704n == 1) {
                c2491m0 = (C2491m0) C2025h0.this.f8694d.get(0);
            } else {
                c2491m0 = new C2491m0(((C2491m0) C2025h0.this.f8694d.get(0)).m18493c());
                C2025h0.this.f8694d.add(c2491m0);
            }
            if ((c2461b0.m18628D() & 128) == 0) {
                return;
            }
            c2461b0.m18615Q(1);
            int m18622J = c2461b0.m18622J();
            int i = 3;
            c2461b0.m18615Q(3);
            c2461b0.m18606i(this.f8713a, 2);
            this.f8713a.m18633r(3);
            int i2 = 13;
            C2025h0.this.f8710t = this.f8713a.m18643h(13);
            c2461b0.m18606i(this.f8713a, 2);
            int i3 = 4;
            this.f8713a.m18633r(4);
            c2461b0.m18615Q(this.f8713a.m18643h(12));
            if (C2025h0.this.f8692b == 2 && C2025h0.this.f8708r == null) {
                AbstractC2029i0.C2031b c2031b = new AbstractC2029i0.C2031b(21, null, null, C2500p0.f10505f);
                C2025h0 c2025h0 = C2025h0.this;
                c2025h0.f8708r = c2025h0.f8697g.mo20047a(21, c2031b);
                C2025h0.this.f8708r.mo19969a(c2491m0, C2025h0.this.f8703m, new AbstractC2029i0.C2033d(m18622J, 21, 8192));
            }
            this.f8714b.clear();
            this.f8715c.clear();
            int m18614a = c2461b0.m18614a();
            while (m18614a > 0) {
                c2461b0.m18606i(this.f8713a, 5);
                int m18643h = this.f8713a.m18643h(8);
                this.f8713a.m18633r(i);
                int m18643h2 = this.f8713a.m18643h(i2);
                this.f8713a.m18633r(i3);
                int m18643h3 = this.f8713a.m18643h(12);
                AbstractC2029i0.C2031b m20084c = m20084c(c2461b0, m18643h3);
                if (m18643h == 6 || m18643h == 5) {
                    m18643h = m20084c.f8734a;
                }
                m18614a -= m18643h3 + 5;
                int i4 = C2025h0.this.f8692b == 2 ? m18643h : m18643h2;
                if (!C2025h0.this.f8699i.get(i4)) {
                    AbstractC2029i0 mo20047a = (C2025h0.this.f8692b == 2 && m18643h == 21) ? C2025h0.this.f8708r : C2025h0.this.f8697g.mo20047a(m18643h, m20084c);
                    if (C2025h0.this.f8692b != 2 || m18643h2 < this.f8715c.get(i4, 8192)) {
                        this.f8715c.put(i4, m18643h2);
                        this.f8714b.put(i4, mo20047a);
                    }
                }
                i = 3;
                i3 = 4;
                i2 = 13;
            }
            int size = this.f8715c.size();
            for (int i5 = 0; i5 < size; i5++) {
                int keyAt = this.f8715c.keyAt(i5);
                int valueAt = this.f8715c.valueAt(i5);
                C2025h0.this.f8699i.put(keyAt, true);
                C2025h0.this.f8700j.put(valueAt, true);
                AbstractC2029i0 valueAt2 = this.f8714b.valueAt(i5);
                if (valueAt2 != null) {
                    if (valueAt2 != C2025h0.this.f8708r) {
                        valueAt2.mo19969a(c2491m0, C2025h0.this.f8703m, new AbstractC2029i0.C2033d(m18622J, keyAt, 8192));
                    }
                    C2025h0.this.f8698h.put(valueAt, valueAt2);
                }
            }
            if (C2025h0.this.f8692b != 2) {
                C2025h0.this.f8698h.remove(this.f8716d);
                C2025h0 c2025h02 = C2025h0.this;
                c2025h02.f8704n = c2025h02.f8692b == 1 ? 0 : C2025h0.this.f8704n - 1;
                if (C2025h0.this.f8704n != 0) {
                    return;
                }
                C2025h0.this.f8703m.mo12804o();
            } else if (C2025h0.this.f8705o) {
                return;
            } else {
                C2025h0.this.f8703m.mo12804o();
                C2025h0.this.f8704n = 0;
            }
            C2025h0.this.f8705o = true;
        }
    }

    public C2025h0() {
        this(0);
    }

    public C2025h0(int i) {
        this(1, i, 112800);
    }

    public C2025h0(int i, int i2, int i3) {
        this(i, new C2491m0(0L), new C2038l(i2), i3);
    }

    public C2025h0(int i, C2491m0 c2491m0, AbstractC2029i0.AbstractC2032c abstractC2032c) {
        this(i, c2491m0, abstractC2032c, 112800);
    }

    public C2025h0(int i, C2491m0 c2491m0, AbstractC2029i0.AbstractC2032c abstractC2032c, int i2) {
        this.f8697g = (AbstractC2029i0.AbstractC2032c) C2469f.m18567e(abstractC2032c);
        this.f8693c = i2;
        this.f8692b = i;
        if (i == 1 || i == 2) {
            this.f8694d = Collections.singletonList(c2491m0);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f8694d = arrayList;
            arrayList.add(c2491m0);
        }
        this.f8695e = new C2461b0(new byte[9400], 0);
        this.f8699i = new SparseBooleanArray();
        this.f8700j = new SparseBooleanArray();
        this.f8698h = new SparseArray<>();
        this.f8696f = new SparseIntArray();
        this.f8701k = new C2023g0(i2);
        this.f8710t = -1;
        m20086x();
    }

    /* renamed from: j */
    static /* synthetic */ int m20100j(C2025h0 c2025h0) {
        int i = c2025h0.f8704n;
        c2025h0.f8704n = i + 1;
        return i;
    }

    /* renamed from: t */
    private boolean m20090t(AbstractC1952k abstractC1952k) {
        byte[] m18611d = this.f8695e.m18611d();
        if (9400 - this.f8695e.m18610e() < 188) {
            int m18614a = this.f8695e.m18614a();
            if (m18614a > 0) {
                System.arraycopy(m18611d, this.f8695e.m18610e(), m18611d, 0, m18614a);
            }
            this.f8695e.m18618N(m18611d, m18614a);
        }
        while (this.f8695e.m18614a() < 188) {
            int m18609f = this.f8695e.m18609f();
            int read = abstractC1952k.read(m18611d, m18609f, 9400 - m18609f);
            if (read == -1) {
                return false;
            }
            this.f8695e.m18617O(m18609f + read);
        }
        return true;
    }

    /* renamed from: u */
    private int m20089u() {
        int m18610e = this.f8695e.m18610e();
        int m18609f = this.f8695e.m18609f();
        int m20070a = C2035j0.m20070a(this.f8695e.m18611d(), m18610e, m18609f);
        this.f8695e.m18616P(m20070a);
        int i = m20070a + 188;
        if (i > m18609f) {
            int i2 = this.f8709s + (m20070a - m18610e);
            this.f8709s = i2;
            if (this.f8692b == 2 && i2 > 376) {
                throw new C1876h1("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.f8709s = 0;
        }
        return i;
    }

    /* renamed from: v */
    public static /* synthetic */ AbstractC1941j[] m20088v() {
        return new AbstractC1941j[]{new C2025h0()};
    }

    /* renamed from: w */
    private void m20087w(long j) {
        AbstractC1986l abstractC1986l;
        AbstractC2084y c2086b;
        if (!this.f8706p) {
            this.f8706p = true;
            if (this.f8701k.m20114b() != -9223372036854775807L) {
                C2020f0 c2020f0 = new C2020f0(this.f8701k.m20113c(), this.f8701k.m20114b(), j, this.f8710t, this.f8693c);
                this.f8702l = c2020f0;
                abstractC1986l = this.f8703m;
                c2086b = c2020f0.m20589b();
            } else {
                abstractC1986l = this.f8703m;
                c2086b = new AbstractC2084y.C2086b(this.f8701k.m20114b());
            }
            abstractC1986l.mo12812i(c2086b);
        }
    }

    /* renamed from: x */
    private void m20086x() {
        this.f8699i.clear();
        this.f8698h.clear();
        SparseArray<AbstractC2029i0> mo20046b = this.f8697g.mo20046b();
        int size = mo20046b.size();
        for (int i = 0; i < size; i++) {
            this.f8698h.put(mo20046b.keyAt(i), mo20046b.valueAt(i));
        }
        this.f8698h.put(0, new C2016d0(new C2026a()));
        this.f8708r = null;
    }

    /* renamed from: y */
    private boolean m20085y(int i) {
        return this.f8692b == 2 || this.f8705o || !this.f8700j.get(i, false);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8703m = abstractC1986l;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        C2020f0 c2020f0;
        C2469f.m18566f(this.f8692b != 2);
        int size = this.f8694d.size();
        for (int i = 0; i < size; i++) {
            C2491m0 c2491m0 = this.f8694d.get(i);
            if ((c2491m0.m18491e() == -9223372036854775807L) || (c2491m0.m18491e() != 0 && c2491m0.m18493c() != j2)) {
                c2491m0.m18489g();
                c2491m0.m18488h(j2);
            }
        }
        if (j2 != 0 && (c2020f0 = this.f8702l) != null) {
            c2020f0.m20583h(j2);
        }
        this.f8695e.m18620L(0);
        this.f8696f.clear();
        for (int i2 = 0; i2 < this.f8698h.size(); i2++) {
            this.f8698h.valueAt(i2).mo19967c();
        }
        this.f8709s = 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        boolean z;
        byte[] m18611d = this.f8695e.m18611d();
        abstractC1952k.mo19896o(m18611d, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                } else if (m18611d[(i2 * 188) + i] != 71) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                abstractC1952k.mo19898l(i);
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        long mo19906b = abstractC1952k.mo19906b();
        if (this.f8705o) {
            if (((mo19906b == -1 || this.f8692b == 2) ? false : true) && !this.f8701k.m20112d()) {
                return this.f8701k.m20111e(abstractC1952k, c2083x, this.f8710t);
            }
            m20087w(mo19906b);
            if (this.f8707q) {
                this.f8707q = false;
                mo12770c(0L, 0L);
                if (abstractC1952k.getPosition() != 0) {
                    c2083x.f9055a = 0L;
                    return 1;
                }
            }
            C2020f0 c2020f0 = this.f8702l;
            if (c2020f0 != null && c2020f0.m20587d()) {
                return this.f8702l.m20588c(abstractC1952k, c2083x);
            }
        }
        if (!m20090t(abstractC1952k)) {
            return -1;
        }
        int m20089u = m20089u();
        int m18609f = this.f8695e.m18609f();
        if (m20089u > m18609f) {
            return 0;
        }
        int m18601n = this.f8695e.m18601n();
        if ((8388608 & m18601n) == 0) {
            int i = ((4194304 & m18601n) != 0 ? 1 : 0) | 0;
            int i2 = (2096896 & m18601n) >> 8;
            boolean z = (m18601n & 32) != 0;
            AbstractC2029i0 abstractC2029i0 = (m18601n & 16) != 0 ? this.f8698h.get(i2) : null;
            if (abstractC2029i0 != null) {
                if (this.f8692b != 2) {
                    int i3 = m18601n & 15;
                    int i4 = this.f8696f.get(i2, i3 - 1);
                    this.f8696f.put(i2, i3);
                    if (i4 != i3) {
                        if (i3 != ((i4 + 1) & 15)) {
                            abstractC2029i0.mo19967c();
                        }
                    }
                }
                if (z) {
                    int m18628D = this.f8695e.m18628D();
                    i |= (this.f8695e.m18628D() & 64) != 0 ? 2 : 0;
                    this.f8695e.m18615Q(m18628D - 1);
                }
                boolean z2 = this.f8705o;
                if (m20085y(i2)) {
                    this.f8695e.m18617O(m20089u);
                    abstractC2029i0.mo19968b(this.f8695e, i);
                    this.f8695e.m18617O(m18609f);
                }
                if (this.f8692b != 2 && !z2 && this.f8705o && mo19906b != -1) {
                    this.f8707q = true;
                }
            }
        }
        this.f8695e.m18616P(m20089u);
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
