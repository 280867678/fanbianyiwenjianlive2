package p063c.p118i.p119a.p120a.p164o2;

import com.google.android.exoplayer2.upstream.AbstractC4525h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2294n;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2452h;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2665b0;
import p063c.p118i.p182b.p184b.AbstractC2685d0;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import p063c.p118i.p182b.p184b.C2751v;

/* renamed from: c.i.a.a.o2.d */
/* loaded from: classes.dex */
public class C2401d extends AbstractC2404e {

    /* renamed from: g */
    private final AbstractC4525h f10219g;

    /* renamed from: h */
    private final long f10220h;

    /* renamed from: i */
    private final long f10221i;

    /* renamed from: j */
    private final long f10222j;

    /* renamed from: k */
    private final float f10223k;

    /* renamed from: l */
    private final float f10224l;

    /* renamed from: m */
    private final AbstractC2734q<C2402a> f10225m;

    /* renamed from: n */
    private final AbstractC2452h f10226n;

    /* renamed from: p */
    private int f10228p;

    /* renamed from: s */
    private AbstractC2293m f10231s;

    /* renamed from: o */
    private float f10227o = 1.0f;

    /* renamed from: q */
    private int f10229q = 0;

    /* renamed from: r */
    private long f10230r = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c.i.a.a.o2.d$a */
    /* loaded from: classes.dex */
    public static final class C2402a {

        /* renamed from: a */
        public final long f10232a;

        /* renamed from: b */
        public final long f10233b;

        public C2402a(long j, long j2) {
            this.f10232a = j;
            this.f10233b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2402a)) {
                return false;
            }
            C2402a c2402a = (C2402a) obj;
            return this.f10232a == c2402a.f10232a && this.f10233b == c2402a.f10233b;
        }

        public int hashCode() {
            return (((int) this.f10232a) * 31) + ((int) this.f10233b);
        }
    }

    /* renamed from: c.i.a.a.o2.d$b */
    /* loaded from: classes.dex */
    public static class C2403b implements AbstractC2417h.AbstractC2419b {

        /* renamed from: a */
        private final int f10234a;

        /* renamed from: b */
        private final int f10235b;

        /* renamed from: c */
        private final int f10236c;

        /* renamed from: d */
        private final float f10237d;

        /* renamed from: e */
        private final float f10238e;

        /* renamed from: f */
        private final AbstractC2452h f10239f;

        public C2403b() {
            this(10000, 25000, 25000, 0.7f, 0.75f, AbstractC2452h.f10432a);
        }

        public C2403b(int i, int i2, int i3, float f, float f2, AbstractC2452h abstractC2452h) {
            this.f10234a = i;
            this.f10235b = i2;
            this.f10236c = i3;
            this.f10237d = f;
            this.f10238e = f2;
            this.f10239f = abstractC2452h;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h.AbstractC2419b
        /* renamed from: a */
        public final AbstractC2417h[] mo17682a(AbstractC2417h.C2418a[] c2418aArr, AbstractC4525h abstractC4525h, AbstractC2216e0.C2217a c2217a, AbstractC2539y1 abstractC2539y1) {
            AbstractC2734q m17768A = C2401d.m17768A(c2418aArr);
            AbstractC2417h[] abstractC2417hArr = new AbstractC2417h[c2418aArr.length];
            for (int i = 0; i < c2418aArr.length; i++) {
                AbstractC2417h.C2418a c2418a = c2418aArr[i];
                if (c2418a != null) {
                    int[] iArr = c2418a.f10348b;
                    if (iArr.length != 0) {
                        abstractC2417hArr[i] = iArr.length == 1 ? new C2420i(c2418a.f10347a, iArr[0], c2418a.f10349c, c2418a.f10350d) : m17757b(c2418a.f10347a, abstractC4525h, iArr, (AbstractC2734q) m17768A.get(i));
                    }
                }
            }
            return abstractC2417hArr;
        }

        /* renamed from: b */
        protected C2401d m17757b(C2262r0 c2262r0, AbstractC4525h abstractC4525h, int[] iArr, AbstractC2734q<C2402a> abstractC2734q) {
            return new C2401d(c2262r0, iArr, abstractC4525h, this.f10234a, this.f10235b, this.f10236c, this.f10237d, this.f10238e, abstractC2734q, this.f10239f);
        }
    }

    protected C2401d(C2262r0 c2262r0, int[] iArr, AbstractC4525h abstractC4525h, long j, long j2, long j3, float f, float f2, List<C2402a> list, AbstractC2452h abstractC2452h) {
        super(c2262r0, iArr);
        this.f10219g = abstractC4525h;
        this.f10220h = j * 1000;
        this.f10221i = j2 * 1000;
        this.f10222j = j3 * 1000;
        this.f10223k = f;
        this.f10224l = f2;
        this.f10225m = AbstractC2734q.m16202m(list);
        this.f10226n = abstractC2452h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static AbstractC2734q<AbstractC2734q<C2402a>> m17768A(AbstractC2417h.C2418a[] c2418aArr) {
        AbstractC2734q.C2735a c2735a;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c2418aArr.length; i++) {
            if (c2418aArr[i] == null || c2418aArr[i].f10348b.length <= 1) {
                c2735a = null;
            } else {
                c2735a = AbstractC2734q.m16204k();
                c2735a.m16193d(new C2402a(0L, 0L));
            }
            arrayList.add(c2735a);
        }
        long[][] m17765D = m17765D(c2418aArr);
        int[] iArr = new int[m17765D.length];
        long[] jArr = new long[m17765D.length];
        for (int i2 = 0; i2 < m17765D.length; i2++) {
            jArr[i2] = m17765D[i2].length == 0 ? 0L : m17765D[i2][0];
        }
        m17760x(arrayList, jArr);
        AbstractC2734q<Integer> m17764E = m17764E(m17765D);
        for (int i3 = 0; i3 < m17764E.size(); i3++) {
            int intValue = m17764E.get(i3).intValue();
            int i4 = iArr[intValue] + 1;
            iArr[intValue] = i4;
            jArr[intValue] = m17765D[intValue][i4];
            m17760x(arrayList, jArr);
        }
        for (int i5 = 0; i5 < c2418aArr.length; i5++) {
            if (arrayList.get(i5) != null) {
                jArr[i5] = jArr[i5] * 2;
            }
        }
        m17760x(arrayList, jArr);
        AbstractC2734q.C2735a m16204k = AbstractC2734q.m16204k();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            AbstractC2734q.C2735a c2735a2 = (AbstractC2734q.C2735a) arrayList.get(i6);
            m16204k.m16193d(c2735a2 == null ? AbstractC2734q.m16199p() : c2735a2.m16192e());
        }
        return m16204k.m16192e();
    }

    /* renamed from: B */
    private long m17767B() {
        long j;
        long mo10995e = ((float) this.f10219g.mo10995e()) * this.f10223k;
        if (this.f10225m.isEmpty()) {
            return mo10995e;
        }
        int i = 1;
        while (i < this.f10225m.size() - 1 && this.f10225m.get(i).f10232a < mo10995e) {
            i++;
        }
        C2402a c2402a = this.f10225m.get(i - 1);
        C2402a c2402a2 = this.f10225m.get(i);
        long j2 = c2402a.f10232a;
        float f = ((float) (mo10995e - j2)) / ((float) (c2402a2.f10232a - j2));
        return c2402a.f10233b + (f * ((float) (c2402a2.f10233b - j)));
    }

    /* renamed from: D */
    private static long[][] m17765D(AbstractC2417h.C2418a[] c2418aArr) {
        long[][] jArr = new long[c2418aArr.length];
        for (int i = 0; i < c2418aArr.length; i++) {
            AbstractC2417h.C2418a c2418a = c2418aArr[i];
            if (c2418a == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[c2418a.f10348b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = c2418a.f10348b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    jArr[i][i2] = c2418a.f10347a.m18264l(iArr[i2]).f10664h;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    /* renamed from: E */
    private static AbstractC2734q<Integer> m17764E(long[][] jArr) {
        AbstractC2665b0 mo16297c = AbstractC2685d0.m16303a().m16300a().mo16297c();
        for (int i = 0; i < jArr.length; i++) {
            if (jArr[i].length > 1) {
                int length = jArr[i].length;
                double[] dArr = new double[length];
                int i2 = 0;
                while (true) {
                    double d = 0.0d;
                    if (i2 >= jArr[i].length) {
                        break;
                    }
                    if (jArr[i][i2] != -1) {
                        d = Math.log(jArr[i][i2]);
                    }
                    dArr[i2] = d;
                    i2++;
                }
                int i3 = length - 1;
                double d2 = dArr[i3] - dArr[0];
                int i4 = 0;
                while (i4 < i3) {
                    double d3 = dArr[i4];
                    i4++;
                    mo16297c.put(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i4]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i));
                }
            }
        }
        return AbstractC2734q.m16202m(mo16297c.values());
    }

    /* renamed from: F */
    private long m17763F(long j) {
        return (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1)) != 0 && (j > this.f10220h ? 1 : (j == this.f10220h ? 0 : -1)) <= 0 ? ((float) j) * this.f10224l : this.f10220h;
    }

    /* renamed from: x */
    private static void m17760x(List<AbstractC2734q.C2735a<C2402a>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            AbstractC2734q.C2735a<C2402a> c2735a = list.get(i);
            if (c2735a != null) {
                c2735a.m16193d(new C2402a(j, jArr[i]));
            }
        }
    }

    /* renamed from: z */
    private int m17758z(long j) {
        long m17767B = m17767B();
        int i = 0;
        for (int i2 = 0; i2 < this.f10241b; i2++) {
            if (j == Long.MIN_VALUE || !m17756u(i2, j)) {
                C2521v0 mo17668g = mo17668g(i2);
                if (m17759y(mo17668g, mo17668g.f10664h, this.f10227o, m17767B)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: C */
    protected long m17766C() {
        return this.f10222j;
    }

    /* renamed from: G */
    protected boolean m17762G(long j, List<? extends AbstractC2293m> list) {
        long j2 = this.f10230r;
        return j2 == -9223372036854775807L || j - j2 >= 1000 || (!list.isEmpty() && !((AbstractC2293m) C2751v.m16135b(list)).equals(this.f10231s));
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: b */
    public int mo11980b() {
        return this.f10228p;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2404e, p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: e */
    public void mo17691e() {
        this.f10231s = null;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2404e, p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: h */
    public void mo17689h() {
        this.f10230r = -9223372036854775807L;
        this.f10231s = null;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2404e, p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: j */
    public int mo17688j(long j, List<? extends AbstractC2293m> list) {
        int i;
        int i2;
        long mo17509c = this.f10226n.mo17509c();
        if (!m17762G(mo17509c, list)) {
            return list.size();
        }
        this.f10230r = mo17509c;
        this.f10231s = list.isEmpty() ? null : (AbstractC2293m) C2751v.m16135b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long m17400b0 = C2476p0.m17400b0(list.get(size - 1).f9696g - j, this.f10227o);
        long m17766C = m17766C();
        if (m17400b0 < m17766C) {
            return size;
        }
        C2521v0 mo17668g = mo17668g(m17758z(mo17509c));
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC2293m abstractC2293m = list.get(i3);
            C2521v0 c2521v0 = abstractC2293m.f9693d;
            if (C2476p0.m17400b0(abstractC2293m.f9696g - j, this.f10227o) >= m17766C && c2521v0.f10664h < mo17668g.f10664h && (i = c2521v0.f10674r) != -1 && i < 720 && (i2 = c2521v0.f10673q) != -1 && i2 < 1280 && i < mo17668g.f10674r) {
                return i3;
            }
        }
        return size;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: l */
    public void mo11979l(long j, long j2, long j3, List<? extends AbstractC2293m> list, AbstractC2294n[] abstractC2294nArr) {
        long mo17509c = this.f10226n.mo17509c();
        int i = this.f10229q;
        if (i == 0) {
            this.f10229q = 1;
            this.f10228p = m17758z(mo17509c);
            return;
        }
        int i2 = this.f10228p;
        int mo17666k = list.isEmpty() ? -1 : mo17666k(((AbstractC2293m) C2751v.m16135b(list)).f9693d);
        if (mo17666k != -1) {
            i = ((AbstractC2293m) C2751v.m16135b(list)).f9694e;
            i2 = mo17666k;
        }
        int m17758z = m17758z(mo17509c);
        if (!m17756u(i2, mo17509c)) {
            C2521v0 mo17668g = mo17668g(i2);
            C2521v0 mo17668g2 = mo17668g(m17758z);
            if ((mo17668g2.f10664h > mo17668g.f10664h && j2 < m17763F(j3)) || (mo17668g2.f10664h < mo17668g.f10664h && j2 >= this.f10221i)) {
                m17758z = i2;
            }
        }
        if (m17758z != i2) {
            i = 3;
        }
        this.f10229q = i;
        this.f10228p = m17758z;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: o */
    public int mo11978o() {
        return this.f10229q;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2404e, p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: p */
    public void mo17685p(float f) {
        this.f10227o = f;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: q */
    public Object mo11977q() {
        return null;
    }

    /* renamed from: y */
    protected boolean m17759y(C2521v0 c2521v0, int i, float f, long j) {
        return ((long) Math.round(((float) i) * f)) <= j;
    }
}
