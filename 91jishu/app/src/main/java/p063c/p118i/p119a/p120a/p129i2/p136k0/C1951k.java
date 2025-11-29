package p063c.p118i.p119a.p120a.p129i2.p136k0;

import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1711m;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2056u;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.C2063z;
import p063c.p118i.p119a.p120a.p129i2.p136k0.AbstractC1933e;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2167c;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* renamed from: c.i.a.a.i2.k0.k */
/* loaded from: classes.dex */
public final class C1951k implements AbstractC1917j, AbstractC2060y {

    /* renamed from: a */
    public static final AbstractC2038o f8429a = C1931c.f8335b;

    /* renamed from: b */
    private final int f8430b;

    /* renamed from: c */
    private final C2437b0 f8431c;

    /* renamed from: d */
    private final C2437b0 f8432d;

    /* renamed from: e */
    private final C2437b0 f8433e;

    /* renamed from: f */
    private final C2437b0 f8434f;

    /* renamed from: g */
    private final ArrayDeque<AbstractC1933e.C1934a> f8435g;

    /* renamed from: h */
    private final C1955m f8436h;

    /* renamed from: i */
    private final List<C2110a.AbstractC2112b> f8437i;

    /* renamed from: j */
    private int f8438j;

    /* renamed from: k */
    private int f8439k;

    /* renamed from: l */
    private long f8440l;

    /* renamed from: m */
    private int f8441m;

    /* renamed from: n */
    private C2437b0 f8442n;

    /* renamed from: o */
    private int f8443o;

    /* renamed from: p */
    private int f8444p;

    /* renamed from: q */
    private int f8445q;

    /* renamed from: r */
    private int f8446r;

    /* renamed from: s */
    private AbstractC1962l f8447s;

    /* renamed from: t */
    private C1952a[] f8448t;

    /* renamed from: u */
    private long[][] f8449u;

    /* renamed from: v */
    private int f8450v;

    /* renamed from: w */
    private long f8451w;

    /* renamed from: x */
    private int f8452x;

    /* renamed from: y */
    private C2167c f8453y;

    /* renamed from: c.i.a.a.i2.k0.k$a */
    /* loaded from: classes.dex */
    public static final class C1952a {

        /* renamed from: a */
        public final C1958o f8454a;

        /* renamed from: b */
        public final C1961r f8455b;

        /* renamed from: c */
        public final AbstractC1867b0 f8456c;

        /* renamed from: d */
        public int f8457d;

        public C1952a(C1958o c1958o, C1961r c1961r, AbstractC1867b0 abstractC1867b0) {
            this.f8454a = c1958o;
            this.f8455b = c1961r;
            this.f8456c = abstractC1867b0;
        }
    }

    public C1951k() {
        this(0);
    }

    public C1951k(int i) {
        this.f8430b = i;
        this.f8438j = (i & 4) != 0 ? 3 : 0;
        this.f8436h = new C1955m();
        this.f8437i = new ArrayList();
        this.f8434f = new C2437b0(16);
        this.f8435g = new ArrayDeque<>();
        this.f8431c = new C2437b0(C2492z.f10516a);
        this.f8432d = new C2437b0(4);
        this.f8433e = new C2437b0();
        this.f8443o = -1;
    }

    /* renamed from: A */
    private int m19242A(AbstractC1928k abstractC1928k, C2059x c2059x) {
        int m19209c = this.f8436h.m19209c(abstractC1928k, c2059x, this.f8437i);
        if (m19209c == 1 && c2059x.f9027a == 0) {
            m19236l();
        }
        return m19209c;
    }

    /* renamed from: B */
    private static boolean m19241B(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    /* renamed from: C */
    private static boolean m19240C(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    @RequiresNonNull({"tracks"})
    /* renamed from: D */
    private void m19239D(long j) {
        C1952a[] c1952aArr;
        for (C1952a c1952a : this.f8448t) {
            C1961r c1961r = c1952a.f8455b;
            int m19191a = c1961r.m19191a(j);
            if (m19191a == -1) {
                m19191a = c1961r.m19190b(j);
            }
            c1952a.f8457d = m19191a;
        }
    }

    /* renamed from: j */
    private static int m19238j(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: k */
    private static long[][] m19237k(C1952a[] c1952aArr) {
        long[][] jArr = new long[c1952aArr.length];
        int[] iArr = new int[c1952aArr.length];
        long[] jArr2 = new long[c1952aArr.length];
        boolean[] zArr = new boolean[c1952aArr.length];
        for (int i = 0; i < c1952aArr.length; i++) {
            jArr[i] = new long[c1952aArr[i].f8455b.f8506b];
            jArr2[i] = c1952aArr[i].f8455b.f8510f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < c1952aArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < c1952aArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += c1952aArr[i3].f8455b.f8508d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = c1952aArr[i3].f8455b.f8510f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    /* renamed from: l */
    private void m19236l() {
        this.f8438j = 0;
        this.f8441m = 0;
    }

    /* renamed from: m */
    private static int m19235m(C1961r c1961r, long j) {
        int m19191a = c1961r.m19191a(j);
        return m19191a == -1 ? c1961r.m19190b(j) : m19191a;
    }

    /* renamed from: n */
    private int m19234n(long j) {
        int i = -1;
        int i2 = -1;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < ((C1952a[]) C2476p0.m17387i(this.f8448t)).length; i3++) {
            C1952a c1952a = this.f8448t[i3];
            int i4 = c1952a.f8457d;
            C1961r c1961r = c1952a.f8455b;
            if (i4 != c1961r.f8506b) {
                long j5 = c1961r.f8507c[i4];
                long j6 = ((long[][]) C2476p0.m17387i(this.f8449u))[i3][i4];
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
    public static /* synthetic */ C1958o m19233o(C1958o c1958o) {
        return c1958o;
    }

    /* renamed from: p */
    public static /* synthetic */ AbstractC1917j[] m19232p() {
        return new AbstractC1917j[]{new C1951k()};
    }

    /* renamed from: q */
    private static long m19231q(C1961r c1961r, long j, long j2) {
        int m19235m = m19235m(c1961r, j);
        return m19235m == -1 ? j2 : Math.min(c1961r.f8507c[m19235m], j2);
    }

    /* renamed from: r */
    private void m19230r(AbstractC1928k abstractC1928k) {
        this.f8433e.m17613L(8);
        abstractC1928k.mo18889o(this.f8433e.m17604d(), 0, 8);
        C1936f.m19336d(this.f8433e);
        abstractC1928k.mo18891l(this.f8433e.m17603e());
        abstractC1928k.mo18892k();
    }

    /* renamed from: s */
    private void m19229s(long j) {
        while (!this.f8435g.isEmpty() && this.f8435g.peek().f8338b == j) {
            AbstractC1933e.C1934a pop = this.f8435g.pop();
            if (pop.f8337a == 1836019574) {
                m19226v(pop);
                this.f8435g.clear();
                this.f8438j = 2;
            } else if (!this.f8435g.isEmpty()) {
                this.f8435g.peek().m19346d(pop);
            }
        }
        if (this.f8438j != 2) {
            m19236l();
        }
    }

    /* renamed from: t */
    private void m19228t() {
        if (this.f8452x != 2 || (this.f8430b & 2) == 0) {
            return;
        }
        AbstractC1962l abstractC1962l = (AbstractC1962l) C2445f.m17560e(this.f8447s);
        abstractC1962l.mo11906f(0, 4).mo11880e(new C2521v0.C2523b().m17019X(this.f8453y == null ? null : new C2110a(this.f8453y)).m17038E());
        abstractC1962l.mo11894o();
        abstractC1962l.mo11902i(new AbstractC2060y.C2062b(-9223372036854775807L));
    }

    /* renamed from: u */
    private static int m19227u(C2437b0 c2437b0) {
        c2437b0.m17609P(8);
        int m19238j = m19238j(c2437b0.m17594n());
        if (m19238j != 0) {
            return m19238j;
        }
        c2437b0.m17608Q(4);
        while (c2437b0.m17607a() > 0) {
            int m19238j2 = m19238j(c2437b0.m17594n());
            if (m19238j2 != 0) {
                return m19238j2;
            }
        }
        return 0;
    }

    /* renamed from: v */
    private void m19226v(AbstractC1933e.C1934a c1934a) {
        C2110a c2110a;
        C2110a c2110a2;
        ArrayList arrayList;
        List<C1961r> list;
        int i;
        int i2;
        ArrayList arrayList2 = new ArrayList();
        boolean z = this.f8452x == 1;
        C2056u c2056u = new C2056u();
        AbstractC1933e.C1935b m19343g = c1934a.m19343g(1969517665);
        if (m19343g != null) {
            Pair<C2110a, C2110a> m19342A = C1936f.m19342A(m19343g);
            C2110a c2110a3 = (C2110a) m19342A.first;
            C2110a c2110a4 = (C2110a) m19342A.second;
            if (c2110a3 != null) {
                c2056u.m18886c(c2110a3);
            }
            c2110a = c2110a4;
            c2110a2 = c2110a3;
        } else {
            c2110a = null;
            c2110a2 = null;
        }
        AbstractC1933e.C1934a m19344f = c1934a.m19344f(1835365473);
        C2110a m19327m = m19344f != null ? C1936f.m19327m(m19344f) : null;
        List<C1961r> m19314z = C1936f.m19314z(c1934a, c2056u, -9223372036854775807L, null, (this.f8430b & 1) != 0, z, C1930b.f8334a);
        AbstractC1962l abstractC1962l = (AbstractC1962l) C2445f.m17560e(this.f8447s);
        int size = m19314z.size();
        int i3 = 0;
        int i4 = -1;
        long j = -9223372036854775807L;
        while (i3 < size) {
            C1961r c1961r = m19314z.get(i3);
            if (c1961r.f8506b == 0) {
                list = m19314z;
                i = size;
                arrayList = arrayList2;
            } else {
                C1958o c1958o = c1961r.f8505a;
                int i5 = i4;
                arrayList = arrayList2;
                long j2 = c1958o.f8474e;
                if (j2 == -9223372036854775807L) {
                    j2 = c1961r.f8512h;
                }
                long max = Math.max(j, j2);
                list = m19314z;
                i = size;
                C1952a c1952a = new C1952a(c1958o, c1961r, abstractC1962l.mo11906f(i3, c1958o.f8471b));
                C2521v0.C2523b m17045l = c1958o.f8475f.m17045l();
                m17045l.m17020W(c1961r.f8509e + 30);
                if (c1958o.f8471b == 2 && j2 > 0 && (i2 = c1961r.f8506b) > 1) {
                    m17045l.m17027P(i2 / (((float) j2) / 1000000.0f));
                }
                C1950j.m19244k(c1958o.f8471b, c2056u, m17045l);
                int i6 = c1958o.f8471b;
                C2110a[] c2110aArr = new C2110a[2];
                c2110aArr[0] = c2110a;
                c2110aArr[1] = this.f8437i.isEmpty() ? null : new C2110a(this.f8437i);
                C1950j.m19243l(i6, c2110a2, m19327m, m17045l, c2110aArr);
                c1952a.f8456c.mo11880e(m17045l.m17038E());
                if (c1958o.f8471b == 2 && i5 == -1) {
                    i4 = arrayList.size();
                    arrayList.add(c1952a);
                    j = max;
                }
                i4 = i5;
                arrayList.add(c1952a);
                j = max;
            }
            i3++;
            arrayList2 = arrayList;
            m19314z = list;
            size = i;
        }
        this.f8450v = i4;
        this.f8451w = j;
        C1952a[] c1952aArr = (C1952a[]) arrayList2.toArray(new C1952a[0]);
        this.f8448t = c1952aArr;
        this.f8449u = m19237k(c1952aArr);
        abstractC1962l.mo11894o();
        abstractC1962l.mo11902i(this);
    }

    /* renamed from: w */
    private void m19225w(long j) {
        if (this.f8439k == 1836086884) {
            int i = this.f8441m;
            this.f8453y = new C2167c(0L, j, -9223372036854775807L, j + i, this.f8440l - i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0108  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m19224x(AbstractC1928k abstractC1928k) {
        long position;
        AbstractC1933e.C1934a peek;
        C2437b0 c2437b0;
        if (this.f8441m == 0) {
            if (!abstractC1928k.mo18898c(this.f8434f.m17604d(), 0, 8, true)) {
                m19228t();
                return false;
            }
            this.f8441m = 8;
            this.f8434f.m17609P(0);
            this.f8440l = this.f8434f.m17619F();
            this.f8439k = this.f8434f.m17594n();
        }
        long j = this.f8440l;
        if (j != 1) {
            if (j == 0) {
                long mo18899b = abstractC1928k.mo18899b();
                if (mo18899b == -1 && (peek = this.f8435g.peek()) != null) {
                    mo18899b = peek.f8338b;
                }
                if (mo18899b != -1) {
                    position = (mo18899b - abstractC1928k.getPosition()) + this.f8441m;
                }
            }
            if (this.f8440l >= this.f8441m) {
                throw new C1852h1("Atom size less than header length (unsupported).");
            }
            if (m19241B(this.f8439k)) {
                long position2 = abstractC1928k.getPosition();
                long j2 = this.f8440l;
                int i = this.f8441m;
                long j3 = (position2 + j2) - i;
                if (j2 != i && this.f8439k == 1835365473) {
                    m19230r(abstractC1928k);
                }
                this.f8435g.push(new AbstractC1933e.C1934a(this.f8439k, j3));
                if (this.f8440l == this.f8441m) {
                    m19229s(j3);
                } else {
                    m19236l();
                }
            } else {
                if (m19240C(this.f8439k)) {
                    C2445f.m17559f(this.f8441m == 8);
                    C2445f.m17559f(this.f8440l <= 2147483647L);
                    c2437b0 = new C2437b0((int) this.f8440l);
                    System.arraycopy(this.f8434f.m17604d(), 0, c2437b0.m17604d(), 0, 8);
                } else {
                    m19225w(abstractC1928k.getPosition() - this.f8441m);
                    c2437b0 = null;
                }
                this.f8442n = c2437b0;
                this.f8438j = 1;
            }
            return true;
        }
        abstractC1928k.readFully(this.f8434f.m17604d(), 8, 8);
        this.f8441m += 8;
        position = this.f8434f.m17616I();
        this.f8440l = position;
        if (this.f8440l >= this.f8441m) {
        }
    }

    /* renamed from: y */
    private boolean m19223y(AbstractC1928k abstractC1928k, C2059x c2059x) {
        boolean z;
        long j = this.f8440l - this.f8441m;
        long position = abstractC1928k.getPosition() + j;
        C2437b0 c2437b0 = this.f8442n;
        if (c2437b0 != null) {
            abstractC1928k.readFully(c2437b0.m17604d(), this.f8441m, (int) j);
            if (this.f8439k == 1718909296) {
                this.f8452x = m19227u(c2437b0);
            } else if (!this.f8435g.isEmpty()) {
                this.f8435g.peek().m19345e(new AbstractC1933e.C1935b(this.f8439k, c2437b0));
            }
        } else if (j >= 262144) {
            c2059x.f9027a = abstractC1928k.getPosition() + j;
            z = true;
            m19229s(position);
            return !z && this.f8438j != 2;
        } else {
            abstractC1928k.mo18891l((int) j);
        }
        z = false;
        m19229s(position);
        if (!z) {
        }
    }

    /* renamed from: z */
    private int m19222z(AbstractC1928k abstractC1928k, C2059x c2059x) {
        long position = abstractC1928k.getPosition();
        if (this.f8443o == -1) {
            int m19234n = m19234n(position);
            this.f8443o = m19234n;
            if (m19234n == -1) {
                return -1;
            }
        }
        C1952a c1952a = ((C1952a[]) C2476p0.m17387i(this.f8448t))[this.f8443o];
        AbstractC1867b0 abstractC1867b0 = c1952a.f8456c;
        int i = c1952a.f8457d;
        C1961r c1961r = c1952a.f8455b;
        long j = c1961r.f8507c[i];
        int i2 = c1961r.f8508d[i];
        long j2 = (j - position) + this.f8444p;
        if (j2 < 0 || j2 >= 262144) {
            c2059x.f9027a = j;
            return 1;
        }
        if (c1952a.f8454a.f8476g == 1) {
            j2 += 8;
            i2 -= 8;
        }
        abstractC1928k.mo18891l((int) j2);
        C1958o c1958o = c1952a.f8454a;
        if (c1958o.f8479j == 0) {
            if ("audio/ac4".equals(c1958o.f8475f.f10668l)) {
                if (this.f8445q == 0) {
                    C1711m.m20094a(i2, this.f8433e);
                    abstractC1867b0.mo11881c(this.f8433e, 7);
                    this.f8445q += 7;
                }
                i2 += 7;
            }
            while (true) {
                int i3 = this.f8445q;
                if (i3 >= i2) {
                    break;
                }
                int mo11882b = abstractC1867b0.mo11882b(abstractC1928k, i2 - i3, false);
                this.f8444p += mo11882b;
                this.f8445q += mo11882b;
                this.f8446r -= mo11882b;
            }
        } else {
            byte[] m17604d = this.f8432d.m17604d();
            m17604d[0] = 0;
            m17604d[1] = 0;
            m17604d[2] = 0;
            int i4 = c1952a.f8454a.f8479j;
            int i5 = 4 - i4;
            while (this.f8445q < i2) {
                int i6 = this.f8446r;
                if (i6 == 0) {
                    abstractC1928k.readFully(m17604d, i5, i4);
                    this.f8444p += i4;
                    this.f8432d.m17609P(0);
                    int m17594n = this.f8432d.m17594n();
                    if (m17594n < 0) {
                        throw new C1852h1("Invalid NAL length");
                    }
                    this.f8446r = m17594n;
                    this.f8431c.m17609P(0);
                    abstractC1867b0.mo11881c(this.f8431c, 4);
                    this.f8445q += 4;
                    i2 += i5;
                } else {
                    int mo11882b2 = abstractC1867b0.mo11882b(abstractC1928k, i6, false);
                    this.f8444p += mo11882b2;
                    this.f8445q += mo11882b2;
                    this.f8446r -= mo11882b2;
                }
            }
        }
        C1961r c1961r2 = c1952a.f8455b;
        abstractC1867b0.mo11875d(c1961r2.f8510f[i], c1961r2.f8511g[i], i2, 0, null);
        c1952a.f8457d++;
        this.f8443o = -1;
        this.f8444p = 0;
        this.f8445q = 0;
        this.f8446r = 0;
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8447s = abstractC1962l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        this.f8435g.clear();
        this.f8441m = 0;
        this.f8443o = -1;
        this.f8444p = 0;
        this.f8445q = 0;
        this.f8446r = 0;
        if (j != 0) {
            if (this.f8448t == null) {
                return;
            }
            m19239D(j2);
        } else if (this.f8438j != 3) {
            m19236l();
        } else {
            this.f8436h.m19205g();
            this.f8437i.clear();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        return C1957n.m19201d(abstractC1928k, (this.f8430b & 2) != 0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        while (true) {
            int i = this.f8438j;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return m19222z(abstractC1928k, c2059x);
                    }
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    return m19242A(abstractC1928k, c2059x);
                } else if (m19223y(abstractC1928k, c2059x)) {
                    return 1;
                }
            } else if (!m19224x(abstractC1928k)) {
                return -1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int m19190b;
        if (((C1952a[]) C2445f.m17560e(this.f8448t)).length == 0) {
            return new AbstractC2060y.C2061a(C2063z.f9032a);
        }
        int i = this.f8450v;
        if (i != -1) {
            C1961r c1961r = this.f8448t[i].f8455b;
            int m19235m = m19235m(c1961r, j);
            if (m19235m == -1) {
                return new AbstractC2060y.C2061a(C2063z.f9032a);
            }
            long j6 = c1961r.f8510f[m19235m];
            j2 = c1961r.f8507c[m19235m];
            if (j6 >= j || m19235m >= c1961r.f8506b - 1 || (m19190b = c1961r.m19190b(j)) == -1 || m19190b == m19235m) {
                j5 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = c1961r.f8510f[m19190b];
                j5 = c1961r.f8507c[m19190b];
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
            C1952a[] c1952aArr = this.f8448t;
            if (i2 >= c1952aArr.length) {
                break;
            }
            if (i2 != this.f8450v) {
                C1961r c1961r2 = c1952aArr[i2].f8455b;
                long m19231q = m19231q(c1961r2, j, j2);
                if (j4 != -9223372036854775807L) {
                    j3 = m19231q(c1961r2, j4, j3);
                }
                j2 = m19231q;
            }
            i2++;
        }
        C2063z c2063z = new C2063z(j, j2);
        return j4 == -9223372036854775807L ? new AbstractC2060y.C2061a(c2063z) : new AbstractC2060y.C2061a(c2063z, new C2063z(j4, j3));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f8451w;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
