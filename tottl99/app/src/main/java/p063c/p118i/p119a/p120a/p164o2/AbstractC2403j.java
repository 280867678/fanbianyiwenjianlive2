package p063c.p118i.p119a.p120a.p164o2;

import android.util.Pair;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.AbstractC2495s1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C2484r1;
import p063c.p118i.p119a.p120a.C2498t1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2470x;

/* renamed from: c.i.a.a.o2.j */
/* loaded from: classes.dex */
public abstract class AbstractC2403j extends AbstractC2410n {

    /* renamed from: c */
    private C2404a f10347c;

    /* renamed from: c.i.a.a.o2.j$a */
    /* loaded from: classes.dex */
    public static final class C2404a {

        /* renamed from: a */
        private final int f10348a;

        /* renamed from: b */
        private final String[] f10349b;

        /* renamed from: c */
        private final int[] f10350c;

        /* renamed from: d */
        private final C2247s0[] f10351d;

        /* renamed from: e */
        private final int[] f10352e;

        /* renamed from: f */
        private final int[][][] f10353f;

        /* renamed from: g */
        private final C2247s0 f10354g;

        C2404a(String[] strArr, int[] iArr, C2247s0[] c2247s0Arr, int[] iArr2, int[][][] iArr3, C2247s0 c2247s0) {
            this.f10349b = strArr;
            this.f10350c = iArr;
            this.f10351d = c2247s0Arr;
            this.f10353f = iArr3;
            this.f10352e = iArr2;
            this.f10354g = c2247s0;
            this.f10348a = iArr.length;
        }

        /* renamed from: a */
        public int mo8808a(int i, int i2, boolean z) {
            int i3 = this.f10351d[i].mo8468l(i2).f9622a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int mo8813f = mo8813f(i, i2, i5);
                if (mo8813f == 4 || (z && mo8813f == 3)) {
                    iArr[i4] = i5;
                    i4++;
                }
            }
            return mo8809b(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: b */
        public int mo8809b(int i, int i2, int[] iArr) {
            int i3 = 0;
            String str = null;
            boolean z = false;
            int i4 = 0;
            int i5 = 16;
            while (i3 < iArr.length) {
                String str2 = this.f10351d[i].mo8468l(i2).mo8457l(iArr[i3]).f10662l;
                int i6 = i4 + 1;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !C2458p0.m11948b(str, str2);
                }
                i5 = Math.min(i5, C2484r1.m12206c(this.f10353f[i][i2][i3]));
                i3++;
                i4 = i6;
            }
            return z ? Math.min(i5, this.f10352e[i]) : i5;
        }

        /* renamed from: c */
        public int mo8810c() {
            return this.f10348a;
        }

        /* renamed from: d */
        public int mo8811d(int i) {
            return this.f10350c[i];
        }

        /* renamed from: e */
        public C2247s0 mo8812e(int i) {
            return this.f10351d[i];
        }

        /* renamed from: f */
        public int mo8813f(int i, int i2, int i3) {
            return C2484r1.m12207d(this.f10353f[i][i2][i3]);
        }

        /* renamed from: g */
        public C2247s0 mo8814g() {
            return this.f10354g;
        }
    }

    /* renamed from: f */
    private static int m11641f(AbstractC2495s1[] abstractC2495s1Arr, C2244r0 c2244r0, int[] iArr, boolean z) {
        int length = abstractC2495s1Arr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < abstractC2495s1Arr.length; i2++) {
            AbstractC2495s1 abstractC2495s1 = abstractC2495s1Arr[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < c2244r0.f9622a; i4++) {
                i3 = Math.max(i3, C2484r1.m12207d(abstractC2495s1.mo7937a(c2244r0.mo8457l(i4))));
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
    private static int[] m11642h(AbstractC2495s1 abstractC2495s1, C2244r0 c2244r0) {
        int[] iArr = new int[c2244r0.f9622a];
        for (int i = 0; i < c2244r0.f9622a; i++) {
            iArr[i] = abstractC2495s1.mo7937a(c2244r0.mo8457l(i));
        }
        return iArr;
    }

    /* renamed from: i */
    private static int[] m11643i(AbstractC2495s1[] abstractC2495s1Arr) {
        int length = abstractC2495s1Arr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = abstractC2495s1Arr[i].mo7575n();
        }
        return iArr;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2410n
    /* renamed from: d */
    public final void mo8805d(Object obj) {
        this.f10347c = (C2404a) obj;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2410n
    /* renamed from: e */
    public final C2412o mo8806e(AbstractC2495s1[] abstractC2495s1Arr, C2247s0 c2247s0, AbstractC2198e0.C2199a c2199a, AbstractC2521y1 abstractC2521y1) {
        int[] iArr = new int[abstractC2495s1Arr.length + 1];
        int length = abstractC2495s1Arr.length + 1;
        C2244r0[][] c2244r0Arr = new C2244r0[length];
        int[][][] iArr2 = new int[abstractC2495s1Arr.length + 1][];
        for (int i = 0; i < length; i++) {
            int i2 = c2247s0.f9634b;
            c2244r0Arr[i] = new C2244r0[i2];
            iArr2[i] = new int[i2];
        }
        int[] m11643i = m11643i(abstractC2495s1Arr);
        for (int i3 = 0; i3 < c2247s0.f9634b; i3++) {
            C2244r0 mo8468l = c2247s0.mo8468l(i3);
            int m11641f = m11641f(abstractC2495s1Arr, mo8468l, iArr, C2470x.m12074l(mo8468l.mo8457l(0).f10662l) == 5);
            int[] m11642h = m11641f == abstractC2495s1Arr.length ? new int[mo8468l.f9622a] : m11642h(abstractC2495s1Arr[m11641f], mo8468l);
            int i4 = iArr[m11641f];
            c2244r0Arr[m11641f][i4] = mo8468l;
            iArr2[m11641f][i4] = m11642h;
            iArr[m11641f] = iArr[m11641f] + 1;
        }
        C2247s0[] c2247s0Arr = new C2247s0[abstractC2495s1Arr.length];
        String[] strArr = new String[abstractC2495s1Arr.length];
        int[] iArr3 = new int[abstractC2495s1Arr.length];
        for (int i5 = 0; i5 < abstractC2495s1Arr.length; i5++) {
            int i6 = iArr[i5];
            c2247s0Arr[i5] = new C2247s0((C2244r0[]) C2458p0.m11897B0(c2244r0Arr[i5], i6));
            iArr2[i5] = (int[][]) C2458p0.m11897B0(iArr2[i5], i6);
            strArr[i5] = abstractC2495s1Arr[i5].getName();
            iArr3[i5] = abstractC2495s1Arr[i5].getTrackType();
        }
        C2404a c2404a = new C2404a(strArr, iArr3, c2247s0Arr, m11643i, iArr2, new C2247s0((C2244r0[]) C2458p0.m11897B0(c2244r0Arr[abstractC2495s1Arr.length], iArr[abstractC2495s1Arr.length])));
        Pair<C2498t1[], AbstractC2399h[]> mo8765j = mo8765j(c2404a, iArr2, m11643i, c2199a, abstractC2521y1);
        return new C2412o((C2498t1[]) mo8765j.first, (AbstractC2399h[]) mo8765j.second, c2404a);
    }

    /* renamed from: g */
    public final C2404a mo8807g() {
        return this.f10347c;
    }

    /* renamed from: j */
    protected abstract Pair<C2498t1[], AbstractC2399h[]> mo8765j(C2404a c2404a, int[][][] iArr, int[] iArr2, AbstractC2198e0.C2199a c2199a, AbstractC2521y1 abstractC2521y1);
}
