package p063c.p118i.p119a.p120a.p164o2;

import com.google.android.exoplayer2.upstream.AbstractC4503h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2276n;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2434h;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2647b0;
import p063c.p118i.p182b.p184b.AbstractC2667d0;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p063c.p118i.p182b.p184b.C2733v;

/* renamed from: c.i.a.a.o2.d */
/* loaded from: classes.dex */
public class C2383d extends AbstractC2386e {

    /* renamed from: g */
    private final AbstractC4503h f10213g;

    /* renamed from: h */
    private final long f10214h;

    /* renamed from: i */
    private final long f10215i;

    /* renamed from: j */
    private final long f10216j;

    /* renamed from: k */
    private final float f10217k;

    /* renamed from: l */
    private final float f10218l;

    /* renamed from: m */
    private final AbstractC2716q<C2384a> f10219m;

    /* renamed from: n */
    private final AbstractC2434h f10220n;

    /* renamed from: p */
    private int f10222p;

    /* renamed from: s */
    private AbstractC2275m f10225s;

    /* renamed from: o */
    private float f10221o = 1.0f;

    /* renamed from: q */
    private int f10223q = 0;

    /* renamed from: r */
    private long f10224r = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c.i.a.a.o2.d$a */
    /* loaded from: classes.dex */
    public static final class C2384a {

        /* renamed from: a */
        public final long f10226a;

        /* renamed from: b */
        public final long f10227b;

        public C2384a(long j, long j2) {
            this.f10226a = j;
            this.f10227b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2384a)) {
                return false;
            }
            C2384a c2384a = (C2384a) obj;
            return this.f10226a == c2384a.f10226a && this.f10227b == c2384a.f10227b;
        }

        public int hashCode() {
            return (((int) this.f10226a) * 31) + ((int) this.f10227b);
        }
    }

    /* renamed from: c.i.a.a.o2.d$b */
    /* loaded from: classes.dex */
    public static class C2385b implements AbstractC2399h.AbstractC2401b {

        /* renamed from: a */
        private final int f10228a;

        /* renamed from: b */
        private final int f10229b;

        /* renamed from: c */
        private final int f10230c;

        /* renamed from: d */
        private final float f10231d;

        /* renamed from: e */
        private final float f10232e;

        /* renamed from: f */
        private final AbstractC2434h f10233f;

        public C2385b() {
            this(10000, 25000, 25000, 0.7f, 0.75f, AbstractC2434h.f10426a);
        }

        public C2385b(int i, int i2, int i3, float f, float f2, AbstractC2434h abstractC2434h) {
            this.f10228a = i;
            this.f10229b = i2;
            this.f10230c = i3;
            this.f10231d = f;
            this.f10232e = f2;
            this.f10233f = abstractC2434h;
        }

        @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h.AbstractC2401b
        /* renamed from: a */
        public final AbstractC2399h[] mo8740a(AbstractC2399h.C2400a[] c2400aArr, AbstractC4503h abstractC4503h, AbstractC2198e0.C2199a c2199a, AbstractC2521y1 abstractC2521y1) {
            AbstractC2716q m11518A = C2383d.m11518A(c2400aArr);
            AbstractC2399h[] abstractC2399hArr = new AbstractC2399h[c2400aArr.length];
            for (int i = 0; i < c2400aArr.length; i++) {
                AbstractC2399h.C2400a c2400a = c2400aArr[i];
                if (c2400a != null) {
                    int[] iArr = c2400a.f10342b;
                    if (iArr.length != 0) {
                        abstractC2399hArr[i] = iArr.length == 1 ? new C2402i(c2400a.f10341a, iArr[0], c2400a.f10343c, c2400a.f10344d) : mo8741b(c2400a.f10341a, abstractC4503h, iArr, (AbstractC2716q) m11518A.get(i));
                    }
                }
            }
            return abstractC2399hArr;
        }

        /* renamed from: b */
        protected C2383d mo8741b(C2244r0 c2244r0, AbstractC4503h abstractC4503h, int[] iArr, AbstractC2716q<C2384a> abstractC2716q) {
            return new C2383d(c2244r0, iArr, abstractC4503h, this.f10228a, this.f10229b, this.f10230c, this.f10231d, this.f10232e, abstractC2716q, this.f10233f);
        }
    }

    protected C2383d(C2244r0 c2244r0, int[] iArr, AbstractC4503h abstractC4503h, long j, long j2, long j3, float f, float f2, List<C2384a> list, AbstractC2434h abstractC2434h) {
        super(c2244r0, iArr);
        this.f10213g = abstractC4503h;
        this.f10214h = j * 1000;
        this.f10215i = j2 * 1000;
        this.f10216j = j3 * 1000;
        this.f10217k = f;
        this.f10218l = f2;
        this.f10219m = AbstractC2716q.m13327m(list);
        this.f10220n = abstractC2434h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static AbstractC2716q<AbstractC2716q<C2384a>> m11518A(AbstractC2399h.C2400a[] c2400aArr) {
        AbstractC2716q.C2717a c2717a;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c2400aArr.length; i++) {
            if (c2400aArr[i] == null || c2400aArr[i].f10342b.length <= 1) {
                c2717a = null;
            } else {
                c2717a = AbstractC2716q.m13325k();
                c2717a.mo9747d(new C2384a(0L, 0L));
            }
            arrayList.add(c2717a);
        }
        long[][] m11520D = m11520D(c2400aArr);
        int[] iArr = new int[m11520D.length];
        long[] jArr = new long[m11520D.length];
        for (int i2 = 0; i2 < m11520D.length; i2++) {
            jArr[i2] = m11520D[i2].length == 0 ? 0L : m11520D[i2][0];
        }
        m11524x(arrayList, jArr);
        AbstractC2716q<Integer> m11521E = m11521E(m11520D);
        for (int i3 = 0; i3 < m11521E.size(); i3++) {
            int intValue = m11521E.get(i3).intValue();
            int i4 = iArr[intValue] + 1;
            iArr[intValue] = i4;
            jArr[intValue] = m11520D[intValue][i4];
            m11524x(arrayList, jArr);
        }
        for (int i5 = 0; i5 < c2400aArr.length; i5++) {
            if (arrayList.get(i5) != null) {
                jArr[i5] = jArr[i5] * 2;
            }
        }
        m11524x(arrayList, jArr);
        AbstractC2716q.C2717a m13325k = AbstractC2716q.m13325k();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            AbstractC2716q.C2717a c2717a2 = (AbstractC2716q.C2717a) arrayList.get(i6);
            m13325k.mo9747d(c2717a2 == null ? AbstractC2716q.m13328p() : c2717a2.mo9748e());
        }
        return m13325k.mo9748e();
    }

    /* renamed from: B */
    private long m11519B() {
        long j;
        long mo15743e = ((float) this.f10213g.mo15743e()) * this.f10217k;
        if (this.f10219m.isEmpty()) {
            return mo15743e;
        }
        int i = 1;
        while (i < this.f10219m.size() - 1 && this.f10219m.get(i).f10226a < mo15743e) {
            i++;
        }
        C2384a c2384a = this.f10219m.get(i - 1);
        C2384a c2384a2 = this.f10219m.get(i);
        long j2 = c2384a.f10226a;
        float f = ((float) (mo15743e - j2)) / ((float) (c2384a2.f10226a - j2));
        return c2384a.f10227b + (f * ((float) (c2384a2.f10227b - j)));
    }

    /* renamed from: D */
    private static long[][] m11520D(AbstractC2399h.C2400a[] c2400aArr) {
        long[][] jArr = new long[c2400aArr.length];
        for (int i = 0; i < c2400aArr.length; i++) {
            AbstractC2399h.C2400a c2400a = c2400aArr[i];
            if (c2400a == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[c2400a.f10342b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = c2400a.f10342b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    jArr[i][i2] = c2400a.f10341a.mo8457l(iArr[i2]).f10658h;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    /* renamed from: E */
    private static AbstractC2716q<Integer> m11521E(long[][] jArr) {
        AbstractC2647b0 mo9610c = AbstractC2667d0.m13164a().mo9611a().mo9610c();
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
                    mo9610c.put(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i4]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i));
                }
            }
        }
        return AbstractC2716q.m13327m(mo9610c.values());
    }

    /* renamed from: F */
    private long m11522F(long j) {
        return (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1)) != 0 && (j > this.f10214h ? 1 : (j == this.f10214h ? 0 : -1)) <= 0 ? ((float) j) * this.f10218l : this.f10214h;
    }

    /* renamed from: x */
    private static void m11524x(List<AbstractC2716q.C2717a<C2384a>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            AbstractC2716q.C2717a<C2384a> c2717a = list.get(i);
            if (c2717a != null) {
                c2717a.mo9747d(new C2384a(j, jArr[i]));
            }
        }
    }

    /* renamed from: z */
    private int m11525z(long j) {
        long m11519B = m11519B();
        int i = 0;
        for (int i2 = 0; i2 < this.f10235b; i2++) {
            if (j == Long.MIN_VALUE || !mo8757u(i2, j)) {
                C2503v0 mo8747g = mo8747g(i2);
                if (mo8737y(mo8747g, mo8747g.f10658h, this.f10221o, m11519B)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: C */
    protected long mo8727C() {
        return this.f10216j;
    }

    /* renamed from: G */
    protected boolean mo8728G(long j, List<? extends AbstractC2275m> list) {
        long j2 = this.f10224r;
        return j2 == -9223372036854775807L || j - j2 >= 1000 || (!list.isEmpty() && !((AbstractC2275m) C2733v.m13405b(list)).equals(this.f10225s));
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: b */
    public int mo8729b() {
        return this.f10222p;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2386e, p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: e */
    public void mo8730e() {
        this.f10225s = null;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2386e, p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: h */
    public void mo8731h() {
        this.f10224r = -9223372036854775807L;
        this.f10225s = null;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2386e, p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: j */
    public int mo8732j(long j, List<? extends AbstractC2275m> list) {
        int i;
        int i2;
        long mo8925c = this.f10220n.mo8925c();
        if (!mo8728G(mo8925c, list)) {
            return list.size();
        }
        this.f10224r = mo8925c;
        this.f10225s = list.isEmpty() ? null : (AbstractC2275m) C2733v.m13405b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long m11949b0 = C2458p0.m11949b0(list.get(size - 1).f9690g - j, this.f10221o);
        long mo8727C = mo8727C();
        if (m11949b0 < mo8727C) {
            return size;
        }
        C2503v0 mo8747g = mo8747g(m11525z(mo8925c));
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC2275m abstractC2275m = list.get(i3);
            C2503v0 c2503v0 = abstractC2275m.f9687d;
            if (C2458p0.m11949b0(abstractC2275m.f9690g - j, this.f10221o) >= mo8727C && c2503v0.f10658h < mo8747g.f10658h && (i = c2503v0.f10668r) != -1 && i < 720 && (i2 = c2503v0.f10667q) != -1 && i2 < 1280 && i < mo8747g.f10668r) {
                return i3;
            }
        }
        return size;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: l */
    public void mo8733l(long j, long j2, long j3, List<? extends AbstractC2275m> list, AbstractC2276n[] abstractC2276nArr) {
        long mo8925c = this.f10220n.mo8925c();
        int i = this.f10223q;
        if (i == 0) {
            this.f10223q = 1;
            this.f10222p = m11525z(mo8925c);
            return;
        }
        int i2 = this.f10222p;
        int mo8750k = list.isEmpty() ? -1 : mo8750k(((AbstractC2275m) C2733v.m13405b(list)).f9687d);
        if (mo8750k != -1) {
            i = ((AbstractC2275m) C2733v.m13405b(list)).f9688e;
            i2 = mo8750k;
        }
        int m11525z = m11525z(mo8925c);
        if (!mo8757u(i2, mo8925c)) {
            C2503v0 mo8747g = mo8747g(i2);
            C2503v0 mo8747g2 = mo8747g(m11525z);
            if ((mo8747g2.f10658h > mo8747g.f10658h && j2 < m11522F(j3)) || (mo8747g2.f10658h < mo8747g.f10658h && j2 >= this.f10215i)) {
                m11525z = i2;
            }
        }
        if (m11525z != i2) {
            i = 3;
        }
        this.f10223q = i;
        this.f10222p = m11525z;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: o */
    public int mo8734o() {
        return this.f10223q;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2386e, p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: p */
    public void mo8735p(float f) {
        this.f10221o = f;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: q */
    public Object mo8736q() {
        return null;
    }

    /* renamed from: y */
    protected boolean mo8737y(C2503v0 c2503v0, int i, float f, long j) {
        return ((long) Math.round(((float) i) * f)) <= j;
    }
}
