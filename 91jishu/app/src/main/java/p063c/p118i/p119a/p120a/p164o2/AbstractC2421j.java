package p063c.p118i.p119a.p120a.p164o2;

import android.util.Pair;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.AbstractC2513s1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C2502r1;
import p063c.p118i.p119a.p120a.C2516t1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2488x;

/* renamed from: c.i.a.a.o2.j */
/* loaded from: classes.dex */
public abstract class AbstractC2421j extends AbstractC2428n {

    /* renamed from: c */
    private C2422a f10353c;

    /* renamed from: c.i.a.a.o2.j$a */
    /* loaded from: classes.dex */
    public static final class C2422a {

        /* renamed from: a */
        private final int f10354a;

        /* renamed from: b */
        private final String[] f10355b;

        /* renamed from: c */
        private final int[] f10356c;

        /* renamed from: d */
        private final C2265s0[] f10357d;

        /* renamed from: e */
        private final int[] f10358e;

        /* renamed from: f */
        private final int[][][] f10359f;

        /* renamed from: g */
        private final C2265s0 f10360g;

        C2422a(String[] strArr, int[] iArr, C2265s0[] c2265s0Arr, int[] iArr2, int[][][] iArr3, C2265s0 c2265s0) {
            this.f10355b = strArr;
            this.f10356c = iArr;
            this.f10357d = c2265s0Arr;
            this.f10359f = iArr3;
            this.f10358e = iArr2;
            this.f10360g = c2265s0;
            this.f10354a = iArr.length;
        }

        /* renamed from: a */
        public int m17676a(int i, int i2, boolean z) {
            int i3 = this.f10357d[i].m18258l(i2).f9628a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int m17671f = m17671f(i, i2, i5);
                if (m17671f == 4 || (z && m17671f == 3)) {
                    iArr[i4] = i5;
                    i4++;
                }
            }
            return m17675b(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: b */
        public int m17675b(int i, int i2, int[] iArr) {
            int i3 = 0;
            String str = null;
            boolean z = false;
            int i4 = 0;
            int i5 = 16;
            while (i3 < iArr.length) {
                String str2 = this.f10357d[i].m18258l(i2).m18264l(iArr[i3]).f10668l;
                int i6 = i4 + 1;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !C2476p0.m17401b(str, str2);
                }
                i5 = Math.min(i5, C2502r1.m17186c(this.f10359f[i][i2][i3]));
                i3++;
                i4 = i6;
            }
            return z ? Math.min(i5, this.f10358e[i]) : i5;
        }

        /* renamed from: c */
        public int m17674c() {
            return this.f10354a;
        }

        /* renamed from: d */
        public int m17673d(int i) {
            return this.f10356c[i];
        }

        /* renamed from: e */
        public C2265s0 m17672e(int i) {
            return this.f10357d[i];
        }

        /* renamed from: f */
        public int m17671f(int i, int i2, int i3) {
            return C2502r1.m17185d(this.f10359f[i][i2][i3]);
        }

        /* renamed from: g */
        public C2265s0 m17670g() {
            return this.f10360g;
        }
    }

    /* renamed from: f */
    private static int m17681f(AbstractC2513s1[] abstractC2513s1Arr, C2262r0 c2262r0, int[] iArr, boolean z) {
        int length = abstractC2513s1Arr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < abstractC2513s1Arr.length; i2++) {
            AbstractC2513s1 abstractC2513s1 = abstractC2513s1Arr[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < c2262r0.f9628a; i4++) {
                i3 = Math.max(i3, C2502r1.m17185d(abstractC2513s1.mo10939a(c2262r0.m18264l(i4))));
            }
            boolean z3 = iArr[i2] == 0;
            if (i3 > i || (i3 == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = i3;
            }
        }
        return length;
    }

    /* renamed from: h */
    private static int[] m17679h(AbstractC2513s1 abstractC2513s1, C2262r0 c2262r0) {
        int[] iArr = new int[c2262r0.f9628a];
        for (int i = 0; i < c2262r0.f9628a; i++) {
            iArr[i] = abstractC2513s1.mo10939a(c2262r0.m18264l(i));
        }
        return iArr;
    }

    /* renamed from: i */
    private static int[] m17678i(AbstractC2513s1[] abstractC2513s1Arr) {
        int length = abstractC2513s1Arr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = abstractC2513s1Arr[i].mo17055n();
        }
        return iArr;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2428n
    /* renamed from: d */
    public final void mo17655d(Object obj) {
        this.f10353c = (C2422a) obj;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2428n
    /* renamed from: e */
    public final C2430o mo17654e(AbstractC2513s1[] abstractC2513s1Arr, C2265s0 c2265s0, AbstractC2216e0.C2217a c2217a, AbstractC2539y1 abstractC2539y1) {
        int[] iArr = new int[abstractC2513s1Arr.length + 1];
        int length = abstractC2513s1Arr.length + 1;
        C2262r0[][] c2262r0Arr = new C2262r0[length];
        int[][][] iArr2 = new int[abstractC2513s1Arr.length + 1][];
        for (int i = 0; i < length; i++) {
            int i2 = c2265s0.f9640b;
            c2262r0Arr[i] = new C2262r0[i2];
            iArr2[i] = new int[i2];
        }
        int[] m17678i = m17678i(abstractC2513s1Arr);
        for (int i3 = 0; i3 < c2265s0.f9640b; i3++) {
            C2262r0 m18258l = c2265s0.m18258l(i3);
            int m17681f = m17681f(abstractC2513s1Arr, m18258l, iArr, C2488x.m17276l(m18258l.m18264l(0).f10668l) == 5);
            int[] m17679h = m17681f == abstractC2513s1Arr.length ? new int[m18258l.f9628a] : m17679h(abstractC2513s1Arr[m17681f], m18258l);
            int i4 = iArr[m17681f];
            c2262r0Arr[m17681f][i4] = m18258l;
            iArr2[m17681f][i4] = m17679h;
            iArr[m17681f] = iArr[m17681f] + 1;
        }
        C2265s0[] c2265s0Arr = new C2265s0[abstractC2513s1Arr.length];
        String[] strArr = new String[abstractC2513s1Arr.length];
        int[] iArr3 = new int[abstractC2513s1Arr.length];
        for (int i5 = 0; i5 < abstractC2513s1Arr.length; i5++) {
            int i6 = iArr[i5];
            c2265s0Arr[i5] = new C2265s0((C2262r0[]) C2476p0.m17452B0(c2262r0Arr[i5], i6));
            iArr2[i5] = (int[][]) C2476p0.m17452B0(iArr2[i5], i6);
            strArr[i5] = abstractC2513s1Arr[i5].getName();
            iArr3[i5] = abstractC2513s1Arr[i5].getTrackType();
        }
        C2422a c2422a = new C2422a(strArr, iArr3, c2265s0Arr, m17678i, iArr2, new C2265s0((C2262r0[]) C2476p0.m17452B0(c2262r0Arr[abstractC2513s1Arr.length], iArr[abstractC2513s1Arr.length])));
        Pair<C2516t1[], AbstractC2417h[]> mo17677j = mo17677j(c2422a, iArr2, m17678i, c2217a, abstractC2539y1);
        return new C2430o((C2516t1[]) mo17677j.first, (AbstractC2417h[]) mo17677j.second, c2422a);
    }

    /* renamed from: g */
    public final C2422a m17680g() {
        return this.f10353c;
    }

    /* renamed from: j */
    protected abstract Pair<C2516t1[], AbstractC2417h[]> mo17677j(C2422a c2422a, int[][][] iArr, int[] iArr2, AbstractC2216e0.C2217a c2217a, AbstractC2539y1 abstractC2539y1);
}
