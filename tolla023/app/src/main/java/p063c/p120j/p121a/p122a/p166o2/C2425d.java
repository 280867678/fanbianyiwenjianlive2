package p063c.p120j.p121a.p122a.p166o2;

import com.google.android.exoplayer2.upstream.AbstractC4598h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2318n;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2476h;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2689b0;
import p063c.p120j.p184b.p186b.AbstractC2709d0;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import p063c.p120j.p184b.p186b.C2775v;

/* renamed from: c.j.a.a.o2.d */
/* loaded from: classes.dex */
public class C2425d extends AbstractC2428e {

    /* renamed from: g */
    private final AbstractC4598h f10247g;

    /* renamed from: h */
    private final long f10248h;

    /* renamed from: i */
    private final long f10249i;

    /* renamed from: j */
    private final long f10250j;

    /* renamed from: k */
    private final float f10251k;

    /* renamed from: l */
    private final float f10252l;

    /* renamed from: m */
    private final AbstractC2758q<C2426a> f10253m;

    /* renamed from: n */
    private final AbstractC2476h f10254n;

    /* renamed from: p */
    private int f10256p;

    /* renamed from: s */
    private AbstractC2317m f10259s;

    /* renamed from: o */
    private float f10255o = 1.0f;

    /* renamed from: q */
    private int f10257q = 0;

    /* renamed from: r */
    private long f10258r = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c.j.a.a.o2.d$a */
    /* loaded from: classes.dex */
    public static final class C2426a {

        /* renamed from: a */
        public final long f10260a;

        /* renamed from: b */
        public final long f10261b;

        public C2426a(long j, long j2) {
            this.f10260a = j;
            this.f10261b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2426a)) {
                return false;
            }
            C2426a c2426a = (C2426a) obj;
            return this.f10260a == c2426a.f10260a && this.f10261b == c2426a.f10261b;
        }

        public int hashCode() {
            return (((int) this.f10260a) * 31) + ((int) this.f10261b);
        }
    }

    /* renamed from: c.j.a.a.o2.d$b */
    /* loaded from: classes.dex */
    public static class C2427b implements AbstractC2441h.AbstractC2443b {

        /* renamed from: a */
        private final int f10262a;

        /* renamed from: b */
        private final int f10263b;

        /* renamed from: c */
        private final int f10264c;

        /* renamed from: d */
        private final float f10265d;

        /* renamed from: e */
        private final float f10266e;

        /* renamed from: f */
        private final AbstractC2476h f10267f;

        public C2427b() {
            this(10000, 25000, 25000, 0.7f, 0.75f, AbstractC2476h.f10460a);
        }

        public C2427b(int i, int i2, int i3, float f, float f2, AbstractC2476h abstractC2476h) {
            this.f10262a = i;
            this.f10263b = i2;
            this.f10264c = i3;
            this.f10265d = f;
            this.f10266e = f2;
            this.f10267f = abstractC2476h;
        }

        @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h.AbstractC2443b
        /* renamed from: a */
        public final AbstractC2441h[] mo18689a(AbstractC2441h.C2442a[] c2442aArr, AbstractC4598h abstractC4598h, AbstractC2240e0.C2241a c2241a, AbstractC2563y1 abstractC2563y1) {
            AbstractC2758q m18775A = C2425d.m18775A(c2442aArr);
            AbstractC2441h[] abstractC2441hArr = new AbstractC2441h[c2442aArr.length];
            for (int i = 0; i < c2442aArr.length; i++) {
                AbstractC2441h.C2442a c2442a = c2442aArr[i];
                if (c2442a != null) {
                    int[] iArr = c2442a.f10376b;
                    if (iArr.length != 0) {
                        abstractC2441hArr[i] = iArr.length == 1 ? new C2444i(c2442a.f10375a, iArr[0], c2442a.f10377c, c2442a.f10378d) : m18764b(c2442a.f10375a, abstractC4598h, iArr, (AbstractC2758q) m18775A.get(i));
                    }
                }
            }
            return abstractC2441hArr;
        }

        /* renamed from: b */
        protected C2425d m18764b(C2286r0 c2286r0, AbstractC4598h abstractC4598h, int[] iArr, AbstractC2758q<C2426a> abstractC2758q) {
            return new C2425d(c2286r0, iArr, abstractC4598h, this.f10262a, this.f10263b, this.f10264c, this.f10265d, this.f10266e, abstractC2758q, this.f10267f);
        }
    }

    protected C2425d(C2286r0 c2286r0, int[] iArr, AbstractC4598h abstractC4598h, long j, long j2, long j3, float f, float f2, List<C2426a> list, AbstractC2476h abstractC2476h) {
        super(c2286r0, iArr);
        this.f10247g = abstractC4598h;
        this.f10248h = j * 1000;
        this.f10249i = j2 * 1000;
        this.f10250j = j3 * 1000;
        this.f10251k = f;
        this.f10252l = f2;
        this.f10253m = AbstractC2758q.m17209m(list);
        this.f10254n = abstractC2476h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static AbstractC2758q<AbstractC2758q<C2426a>> m18775A(AbstractC2441h.C2442a[] c2442aArr) {
        AbstractC2758q.C2759a c2759a;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c2442aArr.length; i++) {
            if (c2442aArr[i] == null || c2442aArr[i].f10376b.length <= 1) {
                c2759a = null;
            } else {
                c2759a = AbstractC2758q.m17211k();
                c2759a.m17200d(new C2426a(0L, 0L));
            }
            arrayList.add(c2759a);
        }
        long[][] m18772D = m18772D(c2442aArr);
        int[] iArr = new int[m18772D.length];
        long[] jArr = new long[m18772D.length];
        for (int i2 = 0; i2 < m18772D.length; i2++) {
            jArr[i2] = m18772D[i2].length == 0 ? 0L : m18772D[i2][0];
        }
        m18767x(arrayList, jArr);
        AbstractC2758q<Integer> m18771E = m18771E(m18772D);
        for (int i3 = 0; i3 < m18771E.size(); i3++) {
            int intValue = m18771E.get(i3).intValue();
            int i4 = iArr[intValue] + 1;
            iArr[intValue] = i4;
            jArr[intValue] = m18772D[intValue][i4];
            m18767x(arrayList, jArr);
        }
        for (int i5 = 0; i5 < c2442aArr.length; i5++) {
            if (arrayList.get(i5) != null) {
                jArr[i5] = jArr[i5] * 2;
            }
        }
        m18767x(arrayList, jArr);
        AbstractC2758q.C2759a m17211k = AbstractC2758q.m17211k();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            AbstractC2758q.C2759a c2759a2 = (AbstractC2758q.C2759a) arrayList.get(i6);
            m17211k.m17200d(c2759a2 == null ? AbstractC2758q.m17206p() : c2759a2.m17199e());
        }
        return m17211k.m17199e();
    }

    /* renamed from: B */
    private long m18774B() {
        long j;
        long mo11905e = ((float) this.f10247g.mo11905e()) * this.f10251k;
        if (this.f10253m.isEmpty()) {
            return mo11905e;
        }
        int i = 1;
        while (i < this.f10253m.size() - 1 && this.f10253m.get(i).f10260a < mo11905e) {
            i++;
        }
        C2426a c2426a = this.f10253m.get(i - 1);
        C2426a c2426a2 = this.f10253m.get(i);
        long j2 = c2426a.f10260a;
        float f = ((float) (mo11905e - j2)) / ((float) (c2426a2.f10260a - j2));
        return c2426a.f10261b + (f * ((float) (c2426a2.f10261b - j)));
    }

    /* renamed from: D */
    private static long[][] m18772D(AbstractC2441h.C2442a[] c2442aArr) {
        long[][] jArr = new long[c2442aArr.length];
        for (int i = 0; i < c2442aArr.length; i++) {
            AbstractC2441h.C2442a c2442a = c2442aArr[i];
            if (c2442a == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[c2442a.f10376b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = c2442a.f10376b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    jArr[i][i2] = c2442a.f10375a.m19271n(iArr[i2]).f10692h;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    /* renamed from: E */
    private static AbstractC2758q<Integer> m18771E(long[][] jArr) {
        AbstractC2689b0 mo17304c = AbstractC2709d0.m17310a().m17307a().mo17304c();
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
                    mo17304c.put(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i4]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i));
                }
            }
        }
        return AbstractC2758q.m17209m(mo17304c.values());
    }

    /* renamed from: F */
    private long m18770F(long j) {
        return (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1)) != 0 && (j > this.f10248h ? 1 : (j == this.f10248h ? 0 : -1)) <= 0 ? ((float) j) * this.f10252l : this.f10248h;
    }

    /* renamed from: x */
    private static void m18767x(List<AbstractC2758q.C2759a<C2426a>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            AbstractC2758q.C2759a<C2426a> c2759a = list.get(i);
            if (c2759a != null) {
                c2759a.m17200d(new C2426a(j, jArr[i]));
            }
        }
    }

    /* renamed from: z */
    private int m18765z(long j) {
        long m18774B = m18774B();
        int i = 0;
        for (int i2 = 0; i2 < this.f10269b; i2++) {
            if (j == Long.MIN_VALUE || !m18763u(i2, j)) {
                C2545v0 mo18675g = mo18675g(i2);
                if (m18766y(mo18675g, mo18675g.f10692h, this.f10255o, m18774B)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: C */
    protected long m18773C() {
        return this.f10250j;
    }

    /* renamed from: G */
    protected boolean m18769G(long j, List<? extends AbstractC2317m> list) {
        long j2 = this.f10258r;
        return j2 == -9223372036854775807L || j - j2 >= 1000 || (!list.isEmpty() && !((AbstractC2317m) C2775v.m17142b(list)).equals(this.f10259s));
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: b */
    public int mo12890b() {
        return this.f10256p;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2428e, p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: e */
    public void mo18698e() {
        this.f10259s = null;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2428e, p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: h */
    public void mo18696h() {
        this.f10258r = -9223372036854775807L;
        this.f10259s = null;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2428e, p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: j */
    public int mo18695j(long j, List<? extends AbstractC2317m> list) {
        int i;
        int i2;
        long mo18516c = this.f10254n.mo18516c();
        if (!m18769G(mo18516c, list)) {
            return list.size();
        }
        this.f10258r = mo18516c;
        this.f10259s = list.isEmpty() ? null : (AbstractC2317m) C2775v.m17142b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long m18407b0 = C2500p0.m18407b0(list.get(size - 1).f9724g - j, this.f10255o);
        long m18773C = m18773C();
        if (m18407b0 < m18773C) {
            return size;
        }
        C2545v0 mo18675g = mo18675g(m18765z(mo18516c));
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC2317m abstractC2317m = list.get(i3);
            C2545v0 c2545v0 = abstractC2317m.f9721d;
            if (C2500p0.m18407b0(abstractC2317m.f9724g - j, this.f10255o) >= m18773C && c2545v0.f10692h < mo18675g.f10692h && (i = c2545v0.f10702r) != -1 && i < 720 && (i2 = c2545v0.f10701q) != -1 && i2 < 1280 && i < mo18675g.f10702r) {
                return i3;
            }
        }
        return size;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: l */
    public void mo12889l(long j, long j2, long j3, List<? extends AbstractC2317m> list, AbstractC2318n[] abstractC2318nArr) {
        long mo18516c = this.f10254n.mo18516c();
        int i = this.f10257q;
        if (i == 0) {
            this.f10257q = 1;
            this.f10256p = m18765z(mo18516c);
            return;
        }
        int i2 = this.f10256p;
        int mo18673k = list.isEmpty() ? -1 : mo18673k(((AbstractC2317m) C2775v.m17142b(list)).f9721d);
        if (mo18673k != -1) {
            i = ((AbstractC2317m) C2775v.m17142b(list)).f9722e;
            i2 = mo18673k;
        }
        int m18765z = m18765z(mo18516c);
        if (!m18763u(i2, mo18516c)) {
            C2545v0 mo18675g = mo18675g(i2);
            C2545v0 mo18675g2 = mo18675g(m18765z);
            if ((mo18675g2.f10692h > mo18675g.f10692h && j2 < m18770F(j3)) || (mo18675g2.f10692h < mo18675g.f10692h && j2 >= this.f10249i)) {
                m18765z = i2;
            }
        }
        if (m18765z != i2) {
            i = 3;
        }
        this.f10257q = i;
        this.f10256p = m18765z;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: o */
    public int mo12888o() {
        return this.f10257q;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2428e, p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: p */
    public void mo18692p(float f) {
        this.f10255o = f;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: q */
    public Object mo12887q() {
        return null;
    }

    /* renamed from: y */
    protected boolean m18766y(C2545v0 c2545v0, int i, float f, long j) {
        return ((long) Math.round(((float) i) * f)) <= j;
    }
}
