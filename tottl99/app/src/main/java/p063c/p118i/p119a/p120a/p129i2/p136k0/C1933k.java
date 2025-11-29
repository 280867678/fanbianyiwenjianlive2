package p063c.p118i.p119a.p120a.p129i2.p136k0;

import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1693m;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2038u;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.C2045z;
import p063c.p118i.p119a.p120a.p129i2.p136k0.AbstractC1915e;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2149c;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* renamed from: c.i.a.a.i2.k0.k */
/* loaded from: classes.dex */
public final class C1933k implements AbstractC1899j, AbstractC2042y {

    /* renamed from: a */
    public static final AbstractC2020o f8423a = C1913c.f8329b;

    /* renamed from: b */
    private final int f8424b;

    /* renamed from: c */
    private final C2419b0 f8425c;

    /* renamed from: d */
    private final C2419b0 f8426d;

    /* renamed from: e */
    private final C2419b0 f8427e;

    /* renamed from: f */
    private final C2419b0 f8428f;

    /* renamed from: g */
    private final ArrayDeque<AbstractC1915e.C1916a> f8429g;

    /* renamed from: h */
    private final C1937m f8430h;

    /* renamed from: i */
    private final List<C2092a.AbstractC2094b> f8431i;

    /* renamed from: j */
    private int f8432j;

    /* renamed from: k */
    private int f8433k;

    /* renamed from: l */
    private long f8434l;

    /* renamed from: m */
    private int f8435m;

    /* renamed from: n */
    private C2419b0 f8436n;

    /* renamed from: o */
    private int f8437o;

    /* renamed from: p */
    private int f8438p;

    /* renamed from: q */
    private int f8439q;

    /* renamed from: r */
    private int f8440r;

    /* renamed from: s */
    private AbstractC1944l f8441s;

    /* renamed from: t */
    private C1934a[] f8442t;

    /* renamed from: u */
    private long[][] f8443u;

    /* renamed from: v */
    private int f8444v;

    /* renamed from: w */
    private long f8445w;

    /* renamed from: x */
    private int f8446x;

    /* renamed from: y */
    private C2149c f8447y;

    /* renamed from: c.i.a.a.i2.k0.k$a */
    /* loaded from: classes.dex */
    public static final class C1934a {

        /* renamed from: a */
        public final C1940o f8448a;

        /* renamed from: b */
        public final C1943r f8449b;

        /* renamed from: c */
        public final AbstractC1849b0 f8450c;

        /* renamed from: d */
        public int f8451d;

        public C1934a(C1940o c1940o, C1943r c1943r, AbstractC1849b0 abstractC1849b0) {
            this.f8448a = c1940o;
            this.f8449b = c1943r;
            this.f8450c = abstractC1849b0;
        }
    }

    public C1933k() {
        this(0);
    }

    public C1933k(int i) {
        this.f8424b = i;
        this.f8432j = (i & 4) != 0 ? 3 : 0;
        this.f8430h = new C1937m();
        this.f8431i = new ArrayList();
        this.f8428f = new C2419b0(16);
        this.f8429g = new ArrayDeque<>();
        this.f8425c = new C2419b0(C2474z.f10510a);
        this.f8426d = new C2419b0(4);
        this.f8427e = new C2419b0();
        this.f8437o = -1;
    }

    /* renamed from: A */
    private int m9328A(AbstractC1910k abstractC1910k, C2041x c2041x) {
        int mo7728c = this.f8430h.mo7728c(abstractC1910k, c2041x, this.f8431i);
        if (mo7728c == 1 && c2041x.f9021a == 0) {
            m9334l();
        }
        return mo7728c;
    }

    /* renamed from: B */
    private static boolean m9329B(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    /* renamed from: C */
    private static boolean m9330C(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    @RequiresNonNull({"tracks"})
    /* renamed from: D */
    private void m9331D(long j) {
        C1934a[] c1934aArr;
        for (C1934a c1934a : this.f8442t) {
            C1943r c1943r = c1934a.f8449b;
            int mo7738a = c1943r.mo7738a(j);
            if (mo7738a == -1) {
                mo7738a = c1943r.mo7739b(j);
            }
            c1934a.f8451d = mo7738a;
        }
    }

    /* renamed from: j */
    private static int m9332j(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: k */
    private static long[][] m9333k(C1934a[] c1934aArr) {
        long[][] jArr = new long[c1934aArr.length];
        int[] iArr = new int[c1934aArr.length];
        long[] jArr2 = new long[c1934aArr.length];
        boolean[] zArr = new boolean[c1934aArr.length];
        for (int i = 0; i < c1934aArr.length; i++) {
            jArr[i] = new long[c1934aArr[i].f8449b.f8500b];
            jArr2[i] = c1934aArr[i].f8449b.f8504f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < c1934aArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < c1934aArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += c1934aArr[i3].f8449b.f8502d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = c1934aArr[i3].f8449b.f8504f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    /* renamed from: l */
    private void m9334l() {
        this.f8432j = 0;
        this.f8435m = 0;
    }

    /* renamed from: m */
    private static int m9335m(C1943r c1943r, long j) {
        int mo7738a = c1943r.mo7738a(j);
        return mo7738a == -1 ? c1943r.mo7739b(j) : mo7738a;
    }

    /* renamed from: n */
    private int m9336n(long j) {
        int i = -1;
        int i2 = -1;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < ((C1934a[]) C2458p0.m11962i(this.f8442t)).length; i3++) {
            C1934a c1934a = this.f8442t[i3];
            int i4 = c1934a.f8451d;
            C1943r c1943r = c1934a.f8449b;
            if (i4 != c1943r.f8500b) {
                long j5 = c1943r.f8501c[i4];
                long j6 = ((long[][]) C2458p0.m11962i(this.f8443u))[i3][i4];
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
    public static /* synthetic */ C1940o m9337o(C1940o c1940o) {
        return c1940o;
    }

    /* renamed from: p */
    public static /* synthetic */ AbstractC1899j[] m9338p() {
        return new AbstractC1899j[]{new C1933k()};
    }

    /* renamed from: q */
    private static long m9339q(C1943r c1943r, long j, long j2) {
        int m9335m = m9335m(c1943r, j);
        return m9335m == -1 ? j2 : Math.min(c1943r.f8501c[m9335m], j2);
    }

    /* renamed from: r */
    private void m9340r(AbstractC1910k abstractC1910k) {
        this.f8427e.mo8861L(8);
        abstractC1910k.mo7653o(this.f8427e.mo8870d(), 0, 8);
        C1918f.m9224d(this.f8427e);
        abstractC1910k.mo7651l(this.f8427e.mo8871e());
        abstractC1910k.mo7650k();
    }

    /* renamed from: s */
    private void m9341s(long j) {
        while (!this.f8429g.isEmpty() && this.f8429g.peek().f8332b == j) {
            AbstractC1915e.C1916a pop = this.f8429g.pop();
            if (pop.f8331a == 1836019574) {
                m9344v(pop);
                this.f8429g.clear();
                this.f8432j = 2;
            } else if (!this.f8429g.isEmpty()) {
                this.f8429g.peek().mo7707d(pop);
            }
        }
        if (this.f8432j != 2) {
            m9334l();
        }
    }

    /* renamed from: t */
    private void m9342t() {
        if (this.f8446x != 2 || (this.f8424b & 2) == 0) {
            return;
        }
        AbstractC1944l abstractC1944l = (AbstractC1944l) C2427f.m11766e(this.f8441s);
        abstractC1944l.mo7663f(0, 4).mo7626e(new C2503v0.C2505b().mo9069X(this.f8447y == null ? null : new C2092a(this.f8447y)).mo9050E());
        abstractC1944l.mo7665o();
        abstractC1944l.mo7664i(new AbstractC2042y.C2044b(-9223372036854775807L));
    }

    /* renamed from: u */
    private static int m9343u(C2419b0 c2419b0) {
        c2419b0.mo8865P(8);
        int m9332j = m9332j(c2419b0.mo8880n());
        if (m9332j != 0) {
            return m9332j;
        }
        c2419b0.mo8866Q(4);
        while (c2419b0.mo8867a() > 0) {
            int m9332j2 = m9332j(c2419b0.mo8880n());
            if (m9332j2 != 0) {
                return m9332j2;
            }
        }
        return 0;
    }

    /* renamed from: v */
    private void m9344v(AbstractC1915e.C1916a c1916a) {
        C2092a c2092a;
        C2092a c2092a2;
        ArrayList arrayList;
        List<C1943r> list;
        int i;
        int i2;
        ArrayList arrayList2 = new ArrayList();
        boolean z = this.f8446x == 1;
        C2038u c2038u = new C2038u();
        AbstractC1915e.C1917b mo7710g = c1916a.mo7710g(1969517665);
        if (mo7710g != null) {
            Pair<C2092a, C2092a> m9218A = C1918f.m9218A(mo7710g);
            C2092a c2092a3 = (C2092a) m9218A.first;
            C2092a c2092a4 = (C2092a) m9218A.second;
            if (c2092a3 != null) {
                c2038u.mo7837c(c2092a3);
            }
            c2092a = c2092a4;
            c2092a2 = c2092a3;
        } else {
            c2092a = null;
            c2092a2 = null;
        }
        AbstractC1915e.C1916a mo7709f = c1916a.mo7709f(1835365473);
        C2092a m9233m = mo7709f != null ? C1918f.m9233m(mo7709f) : null;
        List<C1943r> m9246z = C1918f.m9246z(c1916a, c2038u, -9223372036854775807L, null, (this.f8424b & 1) != 0, z, C1912b.f8328a);
        AbstractC1944l abstractC1944l = (AbstractC1944l) C2427f.m11766e(this.f8441s);
        int size = m9246z.size();
        int i3 = 0;
        int i4 = -1;
        long j = -9223372036854775807L;
        while (i3 < size) {
            C1943r c1943r = m9246z.get(i3);
            if (c1943r.f8500b == 0) {
                list = m9246z;
                i = size;
                arrayList = arrayList2;
            } else {
                C1940o c1940o = c1943r.f8499a;
                int i5 = i4;
                arrayList = arrayList2;
                long j2 = c1940o.f8468e;
                if (j2 == -9223372036854775807L) {
                    j2 = c1943r.f8506h;
                }
                long max = Math.max(j, j2);
                list = m9246z;
                i = size;
                C1934a c1934a = new C1934a(c1940o, c1943r, abstractC1944l.mo7663f(i3, c1940o.f8465b));
                C2503v0.C2505b mo9043l = c1940o.f8469f.mo9043l();
                mo9043l.mo9068W(c1943r.f8503e + 30);
                if (c1940o.f8465b == 2 && j2 > 0 && (i2 = c1943r.f8500b) > 1) {
                    mo9043l.mo9061P(i2 / (((float) j2) / 1000000.0f));
                }
                C1932j.m9326k(c1940o.f8465b, c2038u, mo9043l);
                int i6 = c1940o.f8465b;
                C2092a[] c2092aArr = new C2092a[2];
                c2092aArr[0] = c2092a;
                c2092aArr[1] = this.f8431i.isEmpty() ? null : new C2092a(this.f8431i);
                C1932j.m9327l(i6, c2092a2, m9233m, mo9043l, c2092aArr);
                c1934a.f8450c.mo7626e(mo9043l.mo9050E());
                if (c1940o.f8465b == 2 && i5 == -1) {
                    i4 = arrayList.size();
                    arrayList.add(c1934a);
                    j = max;
                }
                i4 = i5;
                arrayList.add(c1934a);
                j = max;
            }
            i3++;
            arrayList2 = arrayList;
            m9246z = list;
            size = i;
        }
        this.f8444v = i4;
        this.f8445w = j;
        C1934a[] c1934aArr = (C1934a[]) arrayList2.toArray(new C1934a[0]);
        this.f8442t = c1934aArr;
        this.f8443u = m9333k(c1934aArr);
        abstractC1944l.mo7665o();
        abstractC1944l.mo7664i(this);
    }

    /* renamed from: w */
    private void m9345w(long j) {
        if (this.f8433k == 1836086884) {
            int i = this.f8435m;
            this.f8447y = new C2149c(0L, j, -9223372036854775807L, j + i, this.f8434l - i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0108  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m9346x(AbstractC1910k abstractC1910k) {
        long position;
        AbstractC1915e.C1916a peek;
        C2419b0 c2419b0;
        if (this.f8435m == 0) {
            if (!abstractC1910k.mo7643c(this.f8428f.mo8870d(), 0, 8, true)) {
                m9342t();
                return false;
            }
            this.f8435m = 8;
            this.f8428f.mo8865P(0);
            this.f8434l = this.f8428f.mo8855F();
            this.f8433k = this.f8428f.mo8880n();
        }
        long j = this.f8434l;
        if (j != 1) {
            if (j == 0) {
                long mo7642b = abstractC1910k.mo7642b();
                if (mo7642b == -1 && (peek = this.f8429g.peek()) != null) {
                    mo7642b = peek.f8332b;
                }
                if (mo7642b != -1) {
                    position = (mo7642b - abstractC1910k.getPosition()) + this.f8435m;
                }
            }
            if (this.f8434l >= this.f8435m) {
                throw new C1834h1("Atom size less than header length (unsupported).");
            }
            if (m9329B(this.f8433k)) {
                long position2 = abstractC1910k.getPosition();
                long j2 = this.f8434l;
                int i = this.f8435m;
                long j3 = (position2 + j2) - i;
                if (j2 != i && this.f8433k == 1835365473) {
                    m9340r(abstractC1910k);
                }
                this.f8429g.push(new AbstractC1915e.C1916a(this.f8433k, j3));
                if (this.f8434l == this.f8435m) {
                    m9341s(j3);
                } else {
                    m9334l();
                }
            } else {
                if (m9330C(this.f8433k)) {
                    C2427f.m11767f(this.f8435m == 8);
                    C2427f.m11767f(this.f8434l <= 2147483647L);
                    c2419b0 = new C2419b0((int) this.f8434l);
                    System.arraycopy(this.f8428f.mo8870d(), 0, c2419b0.mo8870d(), 0, 8);
                } else {
                    m9345w(abstractC1910k.getPosition() - this.f8435m);
                    c2419b0 = null;
                }
                this.f8436n = c2419b0;
                this.f8432j = 1;
            }
            return true;
        }
        abstractC1910k.readFully(this.f8428f.mo8870d(), 8, 8);
        this.f8435m += 8;
        position = this.f8428f.mo8858I();
        this.f8434l = position;
        if (this.f8434l >= this.f8435m) {
        }
    }

    /* renamed from: y */
    private boolean m9347y(AbstractC1910k abstractC1910k, C2041x c2041x) {
        boolean z;
        long j = this.f8434l - this.f8435m;
        long position = abstractC1910k.getPosition() + j;
        C2419b0 c2419b0 = this.f8436n;
        if (c2419b0 != null) {
            abstractC1910k.readFully(c2419b0.mo8870d(), this.f8435m, (int) j);
            if (this.f8433k == 1718909296) {
                this.f8446x = m9343u(c2419b0);
            } else if (!this.f8429g.isEmpty()) {
                this.f8429g.peek().mo7708e(new AbstractC1915e.C1917b(this.f8433k, c2419b0));
            }
        } else if (j >= 262144) {
            c2041x.f9021a = abstractC1910k.getPosition() + j;
            z = true;
            m9341s(position);
            return !z && this.f8432j != 2;
        } else {
            abstractC1910k.mo7651l((int) j);
        }
        z = false;
        m9341s(position);
        if (!z) {
        }
    }

    /* renamed from: z */
    private int m9348z(AbstractC1910k abstractC1910k, C2041x c2041x) {
        long position = abstractC1910k.getPosition();
        if (this.f8437o == -1) {
            int m9336n = m9336n(position);
            this.f8437o = m9336n;
            if (m9336n == -1) {
                return -1;
            }
        }
        C1934a c1934a = ((C1934a[]) C2458p0.m11962i(this.f8442t))[this.f8437o];
        AbstractC1849b0 abstractC1849b0 = c1934a.f8450c;
        int i = c1934a.f8451d;
        C1943r c1943r = c1934a.f8449b;
        long j = c1943r.f8501c[i];
        int i2 = c1943r.f8502d[i];
        long j2 = (j - position) + this.f8438p;
        if (j2 < 0 || j2 >= 262144) {
            c2041x.f9021a = j;
            return 1;
        }
        if (c1934a.f8448a.f8470g == 1) {
            j2 += 8;
            i2 -= 8;
        }
        abstractC1910k.mo7651l((int) j2);
        C1940o c1940o = c1934a.f8448a;
        if (c1940o.f8473j == 0) {
            if ("audio/ac4".equals(c1940o.f8469f.f10662l)) {
                if (this.f8439q == 0) {
                    C1693m.m8140a(i2, this.f8427e);
                    abstractC1849b0.mo7624c(this.f8427e, 7);
                    this.f8439q += 7;
                }
                i2 += 7;
            }
            while (true) {
                int i3 = this.f8439q;
                if (i3 >= i2) {
                    break;
                }
                int mo7623b = abstractC1849b0.mo7623b(abstractC1910k, i2 - i3, false);
                this.f8438p += mo7623b;
                this.f8439q += mo7623b;
                this.f8440r -= mo7623b;
            }
        } else {
            byte[] mo8870d = this.f8426d.mo8870d();
            mo8870d[0] = 0;
            mo8870d[1] = 0;
            mo8870d[2] = 0;
            int i4 = c1934a.f8448a.f8473j;
            int i5 = 4 - i4;
            while (this.f8439q < i2) {
                int i6 = this.f8440r;
                if (i6 == 0) {
                    abstractC1910k.readFully(mo8870d, i5, i4);
                    this.f8438p += i4;
                    this.f8426d.mo8865P(0);
                    int mo8880n = this.f8426d.mo8880n();
                    if (mo8880n < 0) {
                        throw new C1834h1("Invalid NAL length");
                    }
                    this.f8440r = mo8880n;
                    this.f8425c.mo8865P(0);
                    abstractC1849b0.mo7624c(this.f8425c, 4);
                    this.f8439q += 4;
                    i2 += i5;
                } else {
                    int mo7623b2 = abstractC1849b0.mo7623b(abstractC1910k, i6, false);
                    this.f8438p += mo7623b2;
                    this.f8439q += mo7623b2;
                    this.f8440r -= mo7623b2;
                }
            }
        }
        C1943r c1943r2 = c1934a.f8449b;
        abstractC1849b0.mo7625d(c1943r2.f8504f[i], c1943r2.f8505g[i], i2, 0, null);
        c1934a.f8451d++;
        this.f8437o = -1;
        this.f8438p = 0;
        this.f8439q = 0;
        this.f8440r = 0;
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8441s = abstractC1944l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        this.f8429g.clear();
        this.f8435m = 0;
        this.f8437o = -1;
        this.f8438p = 0;
        this.f8439q = 0;
        this.f8440r = 0;
        if (j != 0) {
            if (this.f8442t == null) {
                return;
            }
            m9331D(j2);
        } else if (this.f8432j != 3) {
            m9334l();
        } else {
            this.f8430h.mo7729g();
            this.f8431i.clear();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        return C1939n.m9376d(abstractC1910k, (this.f8424b & 2) != 0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        while (true) {
            int i = this.f8432j;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return m9348z(abstractC1910k, c2041x);
                    }
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    return m9328A(abstractC1910k, c2041x);
                } else if (m9347y(abstractC1910k, c2041x)) {
                    return 1;
                }
            } else if (!m9346x(abstractC1910k)) {
                return -1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int mo7739b;
        if (((C1934a[]) C2427f.m11766e(this.f8442t)).length == 0) {
            return new AbstractC2042y.C2043a(C2045z.f9026a);
        }
        int i = this.f8444v;
        if (i != -1) {
            C1943r c1943r = this.f8442t[i].f8449b;
            int m9335m = m9335m(c1943r, j);
            if (m9335m == -1) {
                return new AbstractC2042y.C2043a(C2045z.f9026a);
            }
            long j6 = c1943r.f8504f[m9335m];
            j2 = c1943r.f8501c[m9335m];
            if (j6 >= j || m9335m >= c1943r.f8500b - 1 || (mo7739b = c1943r.mo7739b(j)) == -1 || mo7739b == m9335m) {
                j5 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = c1943r.f8504f[mo7739b];
                j5 = c1943r.f8501c[mo7739b];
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
            C1934a[] c1934aArr = this.f8442t;
            if (i2 >= c1934aArr.length) {
                break;
            }
            if (i2 != this.f8444v) {
                C1943r c1943r2 = c1934aArr[i2].f8449b;
                long m9339q = m9339q(c1943r2, j, j2);
                if (j4 != -9223372036854775807L) {
                    j3 = m9339q(c1943r2, j4, j3);
                }
                j2 = m9339q;
            }
            i2++;
        }
        C2045z c2045z = new C2045z(j, j2);
        return j4 == -9223372036854775807L ? new AbstractC2042y.C2043a(c2045z) : new AbstractC2042y.C2043a(c2045z, new C2045z(j4, j3));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8445w;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
