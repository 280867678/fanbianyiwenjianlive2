package p063c.p120j.p121a.p122a.p131i2.p138k0;

import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1735m;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2080u;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.C2087z;
import p063c.p120j.p121a.p122a.p131i2.p138k0.AbstractC1957e;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p150n.C2191c;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* renamed from: c.j.a.a.i2.k0.k */
/* loaded from: classes.dex */
public final class C1975k implements AbstractC1941j, AbstractC2084y {

    /* renamed from: a */
    public static final AbstractC2062o f8457a = C1955c.f8363b;

    /* renamed from: b */
    private final int f8458b;

    /* renamed from: c */
    private final C2461b0 f8459c;

    /* renamed from: d */
    private final C2461b0 f8460d;

    /* renamed from: e */
    private final C2461b0 f8461e;

    /* renamed from: f */
    private final C2461b0 f8462f;

    /* renamed from: g */
    private final ArrayDeque<AbstractC1957e.C1958a> f8463g;

    /* renamed from: h */
    private final C1979m f8464h;

    /* renamed from: i */
    private final List<C2134a.AbstractC2136b> f8465i;

    /* renamed from: j */
    private int f8466j;

    /* renamed from: k */
    private int f8467k;

    /* renamed from: l */
    private long f8468l;

    /* renamed from: m */
    private int f8469m;

    /* renamed from: n */
    private C2461b0 f8470n;

    /* renamed from: o */
    private int f8471o;

    /* renamed from: p */
    private int f8472p;

    /* renamed from: q */
    private int f8473q;

    /* renamed from: r */
    private int f8474r;

    /* renamed from: s */
    private AbstractC1986l f8475s;

    /* renamed from: t */
    private C1976a[] f8476t;

    /* renamed from: u */
    private long[][] f8477u;

    /* renamed from: v */
    private int f8478v;

    /* renamed from: w */
    private long f8479w;

    /* renamed from: x */
    private int f8480x;

    /* renamed from: y */
    private C2191c f8481y;

    /* renamed from: c.j.a.a.i2.k0.k$a */
    /* loaded from: classes.dex */
    public static final class C1976a {

        /* renamed from: a */
        public final C1982o f8482a;

        /* renamed from: b */
        public final C1985r f8483b;

        /* renamed from: c */
        public final AbstractC1891b0 f8484c;

        /* renamed from: d */
        public int f8485d;

        public C1976a(C1982o c1982o, C1985r c1985r, AbstractC1891b0 abstractC1891b0) {
            this.f8482a = c1982o;
            this.f8483b = c1985r;
            this.f8484c = abstractC1891b0;
        }
    }

    public C1975k() {
        this(0);
    }

    public C1975k(int i) {
        this.f8458b = i;
        this.f8466j = (i & 4) != 0 ? 3 : 0;
        this.f8464h = new C1979m();
        this.f8465i = new ArrayList();
        this.f8462f = new C2461b0(16);
        this.f8463g = new ArrayDeque<>();
        this.f8459c = new C2461b0(C2516z.f10544a);
        this.f8460d = new C2461b0(4);
        this.f8461e = new C2461b0();
        this.f8471o = -1;
    }

    /* renamed from: A */
    private int m20249A(AbstractC1952k abstractC1952k, C2083x c2083x) {
        int m20216c = this.f8464h.m20216c(abstractC1952k, c2083x, this.f8465i);
        if (m20216c == 1 && c2083x.f9055a == 0) {
            m20243l();
        }
        return m20216c;
    }

    /* renamed from: B */
    private static boolean m20248B(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    /* renamed from: C */
    private static boolean m20247C(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    @RequiresNonNull({"tracks"})
    /* renamed from: D */
    private void m20246D(long j) {
        C1976a[] c1976aArr;
        for (C1976a c1976a : this.f8476t) {
            C1985r c1985r = c1976a.f8483b;
            int m20198a = c1985r.m20198a(j);
            if (m20198a == -1) {
                m20198a = c1985r.m20197b(j);
            }
            c1976a.f8485d = m20198a;
        }
    }

    /* renamed from: j */
    private static int m20245j(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: k */
    private static long[][] m20244k(C1976a[] c1976aArr) {
        long[][] jArr = new long[c1976aArr.length];
        int[] iArr = new int[c1976aArr.length];
        long[] jArr2 = new long[c1976aArr.length];
        boolean[] zArr = new boolean[c1976aArr.length];
        for (int i = 0; i < c1976aArr.length; i++) {
            jArr[i] = new long[c1976aArr[i].f8483b.f8534b];
            jArr2[i] = c1976aArr[i].f8483b.f8538f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < c1976aArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < c1976aArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += c1976aArr[i3].f8483b.f8536d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = c1976aArr[i3].f8483b.f8538f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    /* renamed from: l */
    private void m20243l() {
        this.f8466j = 0;
        this.f8469m = 0;
    }

    /* renamed from: m */
    private static int m20242m(C1985r c1985r, long j) {
        int m20198a = c1985r.m20198a(j);
        return m20198a == -1 ? c1985r.m20197b(j) : m20198a;
    }

    /* renamed from: n */
    private int m20241n(long j) {
        int i = -1;
        int i2 = -1;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < ((C1976a[]) C2500p0.m18394i(this.f8476t)).length; i3++) {
            C1976a c1976a = this.f8476t[i3];
            int i4 = c1976a.f8485d;
            C1985r c1985r = c1976a.f8483b;
            if (i4 != c1985r.f8534b) {
                long j5 = c1985r.f8535c[i4];
                long j6 = ((long[][]) C2500p0.m18394i(this.f8477u))[i3][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    j4 = j7;
                    i2 = i3;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z3;
                    i = i3;
                    j2 = j6;
                }
            }
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i2 : i;
    }

    /* renamed from: o */
    public static /* synthetic */ C1982o m20240o(C1982o c1982o) {
        return c1982o;
    }

    /* renamed from: p */
    public static /* synthetic */ AbstractC1941j[] m20239p() {
        return new AbstractC1941j[]{new C1975k()};
    }

    /* renamed from: q */
    private static long m20238q(C1985r c1985r, long j, long j2) {
        int m20242m = m20242m(c1985r, j);
        return m20242m == -1 ? j2 : Math.min(c1985r.f8535c[m20242m], j2);
    }

    /* renamed from: r */
    private void m20237r(AbstractC1952k abstractC1952k) {
        this.f8461e.m18620L(8);
        abstractC1952k.mo19896o(this.f8461e.m18611d(), 0, 8);
        C1960f.m20343d(this.f8461e);
        abstractC1952k.mo19898l(this.f8461e.m18610e());
        abstractC1952k.mo19899k();
    }

    /* renamed from: s */
    private void m20236s(long j) {
        while (!this.f8463g.isEmpty() && this.f8463g.peek().f8366b == j) {
            AbstractC1957e.C1958a pop = this.f8463g.pop();
            if (pop.f8365a == 1836019574) {
                m20233v(pop);
                this.f8463g.clear();
                this.f8466j = 2;
            } else if (!this.f8463g.isEmpty()) {
                this.f8463g.peek().m20353d(pop);
            }
        }
        if (this.f8466j != 2) {
            m20243l();
        }
    }

    /* renamed from: t */
    private void m20235t() {
        if (this.f8480x != 2 || (this.f8458b & 2) == 0) {
            return;
        }
        AbstractC1986l abstractC1986l = (AbstractC1986l) C2469f.m18567e(this.f8475s);
        abstractC1986l.mo12816f(0, 4).mo12790e(new C2545v0.C2547b().m18026X(this.f8481y == null ? null : new C2134a(this.f8481y)).m18045E());
        abstractC1986l.mo12804o();
        abstractC1986l.mo12812i(new AbstractC2084y.C2086b(-9223372036854775807L));
    }

    /* renamed from: u */
    private static int m20234u(C2461b0 c2461b0) {
        c2461b0.m18616P(8);
        int m20245j = m20245j(c2461b0.m18601n());
        if (m20245j != 0) {
            return m20245j;
        }
        c2461b0.m18615Q(4);
        while (c2461b0.m18614a() > 0) {
            int m20245j2 = m20245j(c2461b0.m18601n());
            if (m20245j2 != 0) {
                return m20245j2;
            }
        }
        return 0;
    }

    /* renamed from: v */
    private void m20233v(AbstractC1957e.C1958a c1958a) {
        C2134a c2134a;
        C2134a c2134a2;
        ArrayList arrayList;
        List<C1985r> list;
        int i;
        int i2;
        ArrayList arrayList2 = new ArrayList();
        boolean z = this.f8480x == 1;
        C2080u c2080u = new C2080u();
        AbstractC1957e.C1959b m20350g = c1958a.m20350g(1969517665);
        if (m20350g != null) {
            Pair<C2134a, C2134a> m20349A = C1960f.m20349A(m20350g);
            C2134a c2134a3 = (C2134a) m20349A.first;
            C2134a c2134a4 = (C2134a) m20349A.second;
            if (c2134a3 != null) {
                c2080u.m19893c(c2134a3);
            }
            c2134a = c2134a4;
            c2134a2 = c2134a3;
        } else {
            c2134a = null;
            c2134a2 = null;
        }
        AbstractC1957e.C1958a m20351f = c1958a.m20351f(1835365473);
        C2134a m20334m = m20351f != null ? C1960f.m20334m(m20351f) : null;
        List<C1985r> m20321z = C1960f.m20321z(c1958a, c2080u, -9223372036854775807L, null, (this.f8458b & 1) != 0, z, C1954b.f8362a);
        AbstractC1986l abstractC1986l = (AbstractC1986l) C2469f.m18567e(this.f8475s);
        int size = m20321z.size();
        int i3 = 0;
        int i4 = -1;
        long j = -9223372036854775807L;
        while (i3 < size) {
            C1985r c1985r = m20321z.get(i3);
            if (c1985r.f8534b == 0) {
                list = m20321z;
                i = size;
                arrayList = arrayList2;
            } else {
                C1982o c1982o = c1985r.f8533a;
                int i5 = i4;
                arrayList = arrayList2;
                long j2 = c1982o.f8502e;
                if (j2 == -9223372036854775807L) {
                    j2 = c1985r.f8540h;
                }
                long max = Math.max(j, j2);
                list = m20321z;
                i = size;
                C1976a c1976a = new C1976a(c1982o, c1985r, abstractC1986l.mo12816f(i3, c1982o.f8499b));
                C2545v0.C2547b m18052n = c1982o.f8503f.m18052n();
                m18052n.m18027W(c1985r.f8537e + 30);
                if (c1982o.f8499b == 2 && j2 > 0 && (i2 = c1985r.f8534b) > 1) {
                    m18052n.m18034P(i2 / (((float) j2) / 1000000.0f));
                }
                C1974j.m20251k(c1982o.f8499b, c2080u, m18052n);
                int i6 = c1982o.f8499b;
                C2134a[] c2134aArr = new C2134a[2];
                c2134aArr[0] = c2134a;
                c2134aArr[1] = this.f8465i.isEmpty() ? null : new C2134a(this.f8465i);
                C1974j.m20250l(i6, c2134a2, m20334m, m18052n, c2134aArr);
                c1976a.f8484c.mo12790e(m18052n.m18045E());
                if (c1982o.f8499b == 2 && i5 == -1) {
                    i4 = arrayList.size();
                    arrayList.add(c1976a);
                    j = max;
                }
                i4 = i5;
                arrayList.add(c1976a);
                j = max;
            }
            i3++;
            arrayList2 = arrayList;
            m20321z = list;
            size = i;
        }
        this.f8478v = i4;
        this.f8479w = j;
        C1976a[] c1976aArr = (C1976a[]) arrayList2.toArray(new C1976a[0]);
        this.f8476t = c1976aArr;
        this.f8477u = m20244k(c1976aArr);
        abstractC1986l.mo12804o();
        abstractC1986l.mo12812i(this);
    }

    /* renamed from: w */
    private void m20232w(long j) {
        if (this.f8467k == 1836086884) {
            int i = this.f8469m;
            this.f8481y = new C2191c(0L, j, -9223372036854775807L, j + i, this.f8468l - i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0108  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m20231x(AbstractC1952k abstractC1952k) {
        long position;
        AbstractC1957e.C1958a peek;
        C2461b0 c2461b0;
        if (this.f8469m == 0) {
            if (!abstractC1952k.mo19905c(this.f8462f.m18611d(), 0, 8, true)) {
                m20235t();
                return false;
            }
            this.f8469m = 8;
            this.f8462f.m18616P(0);
            this.f8468l = this.f8462f.m18626F();
            this.f8467k = this.f8462f.m18601n();
        }
        long j = this.f8468l;
        if (j != 1) {
            if (j == 0) {
                long mo19906b = abstractC1952k.mo19906b();
                if (mo19906b == -1 && (peek = this.f8463g.peek()) != null) {
                    mo19906b = peek.f8366b;
                }
                if (mo19906b != -1) {
                    position = (mo19906b - abstractC1952k.getPosition()) + this.f8469m;
                }
            }
            if (this.f8468l >= this.f8469m) {
                throw new C1876h1("Atom size less than header length (unsupported).");
            }
            if (m20248B(this.f8467k)) {
                long position2 = abstractC1952k.getPosition();
                long j2 = this.f8468l;
                int i = this.f8469m;
                long j3 = (position2 + j2) - i;
                if (j2 != i && this.f8467k == 1835365473) {
                    m20237r(abstractC1952k);
                }
                this.f8463g.push(new AbstractC1957e.C1958a(this.f8467k, j3));
                if (this.f8468l == this.f8469m) {
                    m20236s(j3);
                } else {
                    m20243l();
                }
            } else {
                if (m20247C(this.f8467k)) {
                    C2469f.m18566f(this.f8469m == 8);
                    C2469f.m18566f(this.f8468l <= 2147483647L);
                    c2461b0 = new C2461b0((int) this.f8468l);
                    System.arraycopy(this.f8462f.m18611d(), 0, c2461b0.m18611d(), 0, 8);
                } else {
                    m20232w(abstractC1952k.getPosition() - this.f8469m);
                    c2461b0 = null;
                }
                this.f8470n = c2461b0;
                this.f8466j = 1;
            }
            return true;
        }
        abstractC1952k.readFully(this.f8462f.m18611d(), 8, 8);
        this.f8469m += 8;
        position = this.f8462f.m18623I();
        this.f8468l = position;
        if (this.f8468l >= this.f8469m) {
        }
    }

    /* renamed from: y */
    private boolean m20230y(AbstractC1952k abstractC1952k, C2083x c2083x) {
        boolean z;
        long j = this.f8468l - this.f8469m;
        long position = abstractC1952k.getPosition() + j;
        C2461b0 c2461b0 = this.f8470n;
        if (c2461b0 != null) {
            abstractC1952k.readFully(c2461b0.m18611d(), this.f8469m, (int) j);
            if (this.f8467k == 1718909296) {
                this.f8480x = m20234u(c2461b0);
            } else if (!this.f8463g.isEmpty()) {
                this.f8463g.peek().m20352e(new AbstractC1957e.C1959b(this.f8467k, c2461b0));
            }
        } else if (j >= 262144) {
            c2083x.f9055a = abstractC1952k.getPosition() + j;
            z = true;
            m20236s(position);
            return !z && this.f8466j != 2;
        } else {
            abstractC1952k.mo19898l((int) j);
        }
        z = false;
        m20236s(position);
        if (!z) {
        }
    }

    /* renamed from: z */
    private int m20229z(AbstractC1952k abstractC1952k, C2083x c2083x) {
        long position = abstractC1952k.getPosition();
        if (this.f8471o == -1) {
            int m20241n = m20241n(position);
            this.f8471o = m20241n;
            if (m20241n == -1) {
                return -1;
            }
        }
        C1976a c1976a = ((C1976a[]) C2500p0.m18394i(this.f8476t))[this.f8471o];
        AbstractC1891b0 abstractC1891b0 = c1976a.f8484c;
        int i = c1976a.f8485d;
        C1985r c1985r = c1976a.f8483b;
        long j = c1985r.f8535c[i];
        int i2 = c1985r.f8536d[i];
        long j2 = (j - position) + this.f8472p;
        if (j2 < 0 || j2 >= 262144) {
            c2083x.f9055a = j;
            return 1;
        }
        if (c1976a.f8482a.f8504g == 1) {
            j2 += 8;
            i2 -= 8;
        }
        abstractC1952k.mo19898l((int) j2);
        C1982o c1982o = c1976a.f8482a;
        if (c1982o.f8507j == 0) {
            if ("audio/ac4".equals(c1982o.f8503f.f10696l)) {
                if (this.f8473q == 0) {
                    C1735m.m21101a(i2, this.f8461e);
                    abstractC1891b0.mo12791c(this.f8461e, 7);
                    this.f8473q += 7;
                }
                i2 += 7;
            }
            while (true) {
                int i3 = this.f8473q;
                if (i3 >= i2) {
                    break;
                }
                int mo12792b = abstractC1891b0.mo12792b(abstractC1952k, i2 - i3, false);
                this.f8472p += mo12792b;
                this.f8473q += mo12792b;
                this.f8474r -= mo12792b;
            }
        } else {
            byte[] m18611d = this.f8460d.m18611d();
            m18611d[0] = 0;
            m18611d[1] = 0;
            m18611d[2] = 0;
            int i4 = c1976a.f8482a.f8507j;
            int i5 = 4 - i4;
            while (this.f8473q < i2) {
                int i6 = this.f8474r;
                if (i6 == 0) {
                    abstractC1952k.readFully(m18611d, i5, i4);
                    this.f8472p += i4;
                    this.f8460d.m18616P(0);
                    int m18601n = this.f8460d.m18601n();
                    if (m18601n < 0) {
                        throw new C1876h1("Invalid NAL length");
                    }
                    this.f8474r = m18601n;
                    this.f8459c.m18616P(0);
                    abstractC1891b0.mo12791c(this.f8459c, 4);
                    this.f8473q += 4;
                    i2 += i5;
                } else {
                    int mo12792b2 = abstractC1891b0.mo12792b(abstractC1952k, i6, false);
                    this.f8472p += mo12792b2;
                    this.f8473q += mo12792b2;
                    this.f8474r -= mo12792b2;
                }
            }
        }
        C1985r c1985r2 = c1976a.f8483b;
        abstractC1891b0.mo12785d(c1985r2.f8538f[i], c1985r2.f8539g[i], i2, 0, null);
        c1976a.f8485d++;
        this.f8471o = -1;
        this.f8472p = 0;
        this.f8473q = 0;
        this.f8474r = 0;
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8475s = abstractC1986l;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        this.f8463g.clear();
        this.f8469m = 0;
        this.f8471o = -1;
        this.f8472p = 0;
        this.f8473q = 0;
        this.f8474r = 0;
        if (j != 0) {
            if (this.f8476t == null) {
                return;
            }
            m20246D(j2);
        } else if (this.f8466j != 3) {
            m20243l();
        } else {
            this.f8464h.m20212g();
            this.f8465i.clear();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        return C1981n.m20208d(abstractC1952k, (this.f8458b & 2) != 0);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        while (true) {
            int i = this.f8466j;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return m20229z(abstractC1952k, c2083x);
                    }
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    return m20249A(abstractC1952k, c2083x);
                } else if (m20230y(abstractC1952k, c2083x)) {
                    return 1;
                }
            } else if (!m20231x(abstractC1952k)) {
                return -1;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int m20197b;
        if (((C1976a[]) C2469f.m18567e(this.f8476t)).length == 0) {
            return new AbstractC2084y.C2085a(C2087z.f9060a);
        }
        int i = this.f8478v;
        if (i != -1) {
            C1985r c1985r = this.f8476t[i].f8483b;
            int m20242m = m20242m(c1985r, j);
            if (m20242m == -1) {
                return new AbstractC2084y.C2085a(C2087z.f9060a);
            }
            long j6 = c1985r.f8538f[m20242m];
            j2 = c1985r.f8535c[m20242m];
            if (j6 >= j || m20242m >= c1985r.f8534b - 1 || (m20197b = c1985r.m20197b(j)) == -1 || m20197b == m20242m) {
                j5 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = c1985r.f8538f[m20197b];
                j5 = c1985r.f8535c[m20197b];
            }
            j3 = j5;
            j = j6;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            C1976a[] c1976aArr = this.f8476t;
            if (i2 >= c1976aArr.length) {
                break;
            }
            if (i2 != this.f8478v) {
                C1985r c1985r2 = c1976aArr[i2].f8483b;
                long m20238q = m20238q(c1985r2, j, j2);
                if (j4 != -9223372036854775807L) {
                    j3 = m20238q(c1985r2, j4, j3);
                }
                j2 = m20238q;
            }
            i2++;
        }
        C2087z c2087z = new C2087z(j, j2);
        return j4 == -9223372036854775807L ? new AbstractC2084y.C2085a(c2087z) : new AbstractC2084y.C2085a(c2087z, new C2087z(j4, j3));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f8479w;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
