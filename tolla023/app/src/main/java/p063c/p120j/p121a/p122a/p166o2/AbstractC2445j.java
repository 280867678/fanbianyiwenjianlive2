package p063c.p120j.p121a.p122a.p166o2;

import android.util.Pair;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.AbstractC2537s1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C2526r1;
import p063c.p120j.p121a.p122a.C2540t1;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2512x;

/* renamed from: c.j.a.a.o2.j */
/* loaded from: classes.dex */
public abstract class AbstractC2445j extends AbstractC2452n {

    /* renamed from: c */
    private C2446a f10381c;

    /* renamed from: c.j.a.a.o2.j$a */
    /* loaded from: classes.dex */
    public static final class C2446a {

        /* renamed from: a */
        private final int f10382a;

        /* renamed from: b */
        private final String[] f10383b;

        /* renamed from: c */
        private final int[] f10384c;

        /* renamed from: d */
        private final C2289s0[] f10385d;

        /* renamed from: e */
        private final int[] f10386e;

        /* renamed from: f */
        private final int[][][] f10387f;

        /* renamed from: g */
        private final C2289s0 f10388g;

        C2446a(String[] strArr, int[] iArr, C2289s0[] c2289s0Arr, int[] iArr2, int[][][] iArr3, C2289s0 c2289s0) {
            this.f10383b = strArr;
            this.f10384c = iArr;
            this.f10385d = c2289s0Arr;
            this.f10387f = iArr3;
            this.f10386e = iArr2;
            this.f10388g = c2289s0;
            this.f10382a = iArr.length;
        }

        /* renamed from: a */
        public int m18683a(int i, int i2, boolean z) {
            int i3 = this.f10385d[i].m19265n(i2).f9656a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int m18678f = m18678f(i, i2, i5);
                if (m18678f == 4 || (z && m18678f == 3)) {
                    iArr[i4] = i5;
                    i4++;
                }
            }
            return m18682b(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: b */
        public int m18682b(int i, int i2, int[] iArr) {
            int i3 = 0;
            String str = null;
            boolean z = false;
            int i4 = 0;
            int i5 = 16;
            while (i3 < iArr.length) {
                String str2 = this.f10385d[i].m19265n(i2).m19271n(iArr[i3]).f10696l;
                int i6 = i4 + 1;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !C2500p0.m18408b(str, str2);
                }
                i5 = Math.min(i5, C2526r1.m18193c(this.f10387f[i][i2][i3]));
                i3++;
                i4 = i6;
            }
            return z ? Math.min(i5, this.f10386e[i]) : i5;
        }

        /* renamed from: c */
        public int m18681c() {
            return this.f10382a;
        }

        /* renamed from: d */
        public int m18680d(int i) {
            return this.f10384c[i];
        }

        /* renamed from: e */
        public C2289s0 m18679e(int i) {
            return this.f10385d[i];
        }

        /* renamed from: f */
        public int m18678f(int i, int i2, int i3) {
            return C2526r1.m18192d(this.f10387f[i][i2][i3]);
        }

        /* renamed from: g */
        public C2289s0 m18677g() {
            return this.f10388g;
        }
    }

    /* renamed from: f */
    private static int m18688f(AbstractC2537s1[] abstractC2537s1Arr, C2286r0 c2286r0, int[] iArr, boolean z) {
        int length = abstractC2537s1Arr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < abstractC2537s1Arr.length; i2++) {
            AbstractC2537s1 abstractC2537s1 = abstractC2537s1Arr[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < c2286r0.f9656a; i4++) {
                i3 = Math.max(i3, C2526r1.m18192d(abstractC2537s1.mo11849a(c2286r0.m19271n(i4))));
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
    private static int[] m18686h(AbstractC2537s1 abstractC2537s1, C2286r0 c2286r0) {
        int[] iArr = new int[c2286r0.f9656a];
        for (int i = 0; i < c2286r0.f9656a; i++) {
            iArr[i] = abstractC2537s1.mo11849a(c2286r0.m19271n(i));
        }
        return iArr;
    }

    /* renamed from: i */
    private static int[] m18685i(AbstractC2537s1[] abstractC2537s1Arr) {
        int length = abstractC2537s1Arr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = abstractC2537s1Arr[i].mo18062n();
        }
        return iArr;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2452n
    /* renamed from: d */
    public final void mo18662d(Object obj) {
        this.f10381c = (C2446a) obj;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2452n
    /* renamed from: e */
    public final C2454o mo18661e(AbstractC2537s1[] abstractC2537s1Arr, C2289s0 c2289s0, AbstractC2240e0.C2241a c2241a, AbstractC2563y1 abstractC2563y1) {
        int[] iArr = new int[abstractC2537s1Arr.length + 1];
        int length = abstractC2537s1Arr.length + 1;
        C2286r0[][] c2286r0Arr = new C2286r0[length];
        int[][][] iArr2 = new int[abstractC2537s1Arr.length + 1][];
        for (int i = 0; i < length; i++) {
            int i2 = c2289s0.f9668b;
            c2286r0Arr[i] = new C2286r0[i2];
            iArr2[i] = new int[i2];
        }
        int[] m18685i = m18685i(abstractC2537s1Arr);
        for (int i3 = 0; i3 < c2289s0.f9668b; i3++) {
            C2286r0 m19265n = c2289s0.m19265n(i3);
            int m18688f = m18688f(abstractC2537s1Arr, m19265n, iArr, C2512x.m18283l(m19265n.m19271n(0).f10696l) == 5);
            int[] m18686h = m18688f == abstractC2537s1Arr.length ? new int[m19265n.f9656a] : m18686h(abstractC2537s1Arr[m18688f], m19265n);
            int i4 = iArr[m18688f];
            c2286r0Arr[m18688f][i4] = m19265n;
            iArr2[m18688f][i4] = m18686h;
            iArr[m18688f] = iArr[m18688f] + 1;
        }
        C2289s0[] c2289s0Arr = new C2289s0[abstractC2537s1Arr.length];
        String[] strArr = new String[abstractC2537s1Arr.length];
        int[] iArr3 = new int[abstractC2537s1Arr.length];
        for (int i5 = 0; i5 < abstractC2537s1Arr.length; i5++) {
            int i6 = iArr[i5];
            c2289s0Arr[i5] = new C2289s0((C2286r0[]) C2500p0.m18459B0(c2286r0Arr[i5], i6));
            iArr2[i5] = (int[][]) C2500p0.m18459B0(iArr2[i5], i6);
            strArr[i5] = abstractC2537s1Arr[i5].getName();
            iArr3[i5] = abstractC2537s1Arr[i5].getTrackType();
        }
        C2446a c2446a = new C2446a(strArr, iArr3, c2289s0Arr, m18685i, iArr2, new C2289s0((C2286r0[]) C2500p0.m18459B0(c2286r0Arr[abstractC2537s1Arr.length], iArr[abstractC2537s1Arr.length])));
        Pair<C2540t1[], AbstractC2441h[]> mo18684j = mo18684j(c2446a, iArr2, m18685i, c2241a, abstractC2563y1);
        return new C2454o((C2540t1[]) mo18684j.first, (AbstractC2441h[]) mo18684j.second, c2446a);
    }

    /* renamed from: g */
    public final C2446a m18687g() {
        return this.f10381c;
    }

    /* renamed from: j */
    protected abstract Pair<C2540t1[], AbstractC2441h[]> mo18684j(C2446a c2446a, int[][][] iArr, int[] iArr2, AbstractC2240e0.C2241a c2241a, AbstractC2563y1 abstractC2563y1);
}
