package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.source.dash.AbstractC4243c;
import com.google.android.exoplayer2.source.dash.C4256k;
import com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i;
import com.google.android.exoplayer2.source.dash.p320l.C4260a;
import com.google.android.exoplayer2.source.dash.p320l.C4261b;
import com.google.android.exoplayer2.source.dash.p320l.C4264d;
import com.google.android.exoplayer2.source.dash.p320l.C4265e;
import com.google.android.exoplayer2.source.dash.p320l.C4266f;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4501g0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2241q;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.C2249t;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2268h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p186d.C2746c;

/* renamed from: com.google.android.exoplayer2.source.dash.e */
/* loaded from: classes.dex */
final class C4246e implements AbstractC2191b0, AbstractC2235o0.AbstractC2236a<C2268h<AbstractC4243c>>, C2268h.AbstractC2270b<AbstractC4243c> {

    /* renamed from: a */
    private static final Pattern f15954a = Pattern.compile("CC([1-4])=(.+)");

    /* renamed from: b */
    private static final Pattern f15955b = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: c */
    final int f15956c;

    /* renamed from: d */
    private final AbstractC4243c.AbstractC4244a f15957d;

    /* renamed from: e */
    private final AbstractC4517l0 f15958e;

    /* renamed from: f */
    private final AbstractC1829y f15959f;

    /* renamed from: g */
    private final AbstractC4487e0 f15960g;

    /* renamed from: h */
    private final long f15961h;

    /* renamed from: i */
    private final AbstractC4501g0 f15962i;

    /* renamed from: j */
    private final AbstractC4489f f15963j;

    /* renamed from: k */
    private final C2247s0 f15964k;

    /* renamed from: l */
    private final C4247a[] f15965l;

    /* renamed from: m */
    private final AbstractC2241q f15966m;

    /* renamed from: n */
    private final C4256k f15967n;

    /* renamed from: p */
    private final AbstractC2204g0.C2205a f15969p;

    /* renamed from: q */
    private final AbstractC1825w.C1826a f15970q;

    /* renamed from: r */
    private AbstractC2191b0.AbstractC2192a f15971r;

    /* renamed from: u */
    private AbstractC2235o0 f15974u;

    /* renamed from: v */
    private C4261b f15975v;

    /* renamed from: w */
    private int f15976w;

    /* renamed from: x */
    private List<C4265e> f15977x;

    /* renamed from: s */
    private C2268h<AbstractC4243c>[] f15972s = m18277E(0);

    /* renamed from: t */
    private C4255j[] f15973t = new C4255j[0];

    /* renamed from: o */
    private final IdentityHashMap<C2268h<AbstractC4243c>, C4256k.C4259c> f15968o = new IdentityHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.e$a */
    /* loaded from: classes.dex */
    public static final class C4247a {

        /* renamed from: a */
        public final int[] f15978a;

        /* renamed from: b */
        public final int f15979b;

        /* renamed from: c */
        public final int f15980c;

        /* renamed from: d */
        public final int f15981d;

        /* renamed from: e */
        public final int f15982e;

        /* renamed from: f */
        public final int f15983f;

        /* renamed from: g */
        public final int f15984g;

        private C4247a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f15979b = i;
            this.f15978a = iArr;
            this.f15980c = i2;
            this.f15982e = i3;
            this.f15983f = i4;
            this.f15984g = i5;
            this.f15981d = i6;
        }

        /* renamed from: a */
        public static C4247a m18309a(int[] iArr, int i) {
            return new C4247a(3, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: b */
        public static C4247a m18310b(int[] iArr, int i) {
            return new C4247a(5, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: c */
        public static C4247a m18311c(int i) {
            return new C4247a(5, 2, new int[0], -1, -1, -1, i);
        }

        /* renamed from: d */
        public static C4247a m18312d(int i, int[] iArr, int i2, int i3, int i4) {
            return new C4247a(i, 0, iArr, i2, i3, i4, -1);
        }
    }

    public C4246e(int i, C4261b c4261b, int i2, AbstractC4243c.AbstractC4244a abstractC4244a, AbstractC4517l0 abstractC4517l0, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a, AbstractC4487e0 abstractC4487e0, AbstractC2204g0.C2205a c2205a, long j, AbstractC4501g0 abstractC4501g0, AbstractC4489f abstractC4489f, AbstractC2241q abstractC2241q, C4256k.AbstractC4258b abstractC4258b) {
        this.f15956c = i;
        this.f15975v = c4261b;
        this.f15976w = i2;
        this.f15957d = abstractC4244a;
        this.f15958e = abstractC4517l0;
        this.f15959f = abstractC1829y;
        this.f15970q = c1826a;
        this.f15960g = abstractC4487e0;
        this.f15969p = c2205a;
        this.f15961h = j;
        this.f15962i = abstractC4501g0;
        this.f15963j = abstractC4489f;
        this.f15966m = abstractC2241q;
        this.f15967n = new C4256k(c4261b, abstractC4258b, abstractC4489f);
        this.f15974u = abstractC2241q.mo8450a(this.f15972s);
        C4266f mo15093d = c4261b.mo15093d(i2);
        List<C4265e> list = mo15093d.f16076d;
        this.f15977x = list;
        Pair<C2247s0, C4247a[]> m18285t = m18285t(abstractC1829y, mo15093d.f16075c, list);
        this.f15964k = (C2247s0) m18285t.first;
        this.f15965l = (C4247a[]) m18285t.second;
    }

    /* renamed from: A */
    private int m18273A(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f15965l[i2].f15982e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f15965l[i5].f15980c == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: B */
    private int[] m18274B(AbstractC2399h[] abstractC2399hArr) {
        int[] iArr = new int[abstractC2399hArr.length];
        for (int i = 0; i < abstractC2399hArr.length; i++) {
            if (abstractC2399hArr[i] != null) {
                iArr[i] = this.f15964k.mo8463C(abstractC2399hArr[i].mo8742a());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* renamed from: C */
    private static boolean m18275C(List<C4260a> list, int[] iArr) {
        for (int i : iArr) {
            List<AbstractC4269i> list2 = list.get(i).f16036c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f16091e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: D */
    private static int m18276D(int i, List<C4260a> list, int[][] iArr, boolean[] zArr, C2503v0[][] c2503v0Arr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m18275C(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            c2503v0Arr[i3] = m18289y(list, iArr[i3]);
            if (c2503v0Arr[i3].length != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: E */
    private static C2268h<AbstractC4243c>[] m18277E(int i) {
        return new C2268h[i];
    }

    /* renamed from: G */
    private static C2503v0[] m18278G(C4264d c4264d, Pattern pattern, C2503v0 c2503v0) {
        String str = c4264d.f16066b;
        if (str == null) {
            return new C2503v0[]{c2503v0};
        }
        String[] m11921N0 = C2458p0.m11921N0(str, ";");
        C2503v0[] c2503v0Arr = new C2503v0[m11921N0.length];
        for (int i = 0; i < m11921N0.length; i++) {
            Matcher matcher = pattern.matcher(m11921N0[i]);
            if (!matcher.matches()) {
                return new C2503v0[]{c2503v0};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            C2503v0.C2505b mo9043l = c2503v0.mo9043l();
            String str2 = c2503v0.f10651a;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 12);
            sb.append(str2);
            sb.append(":");
            sb.append(parseInt);
            c2503v0Arr[i] = mo9043l.mo9064S(sb.toString()).mo9051F(parseInt).mo9067V(matcher.group(2)).mo9050E();
        }
        return c2503v0Arr;
    }

    /* renamed from: I */
    private void m18279I(AbstractC2399h[] abstractC2399hArr, boolean[] zArr, AbstractC2231n0[] abstractC2231n0Arr) {
        for (int i = 0; i < abstractC2399hArr.length; i++) {
            if (abstractC2399hArr[i] == null || !zArr[i]) {
                if (abstractC2231n0Arr[i] instanceof C2268h) {
                    ((C2268h) abstractC2231n0Arr[i]).mo8510P(this);
                } else if (abstractC2231n0Arr[i] instanceof C2268h.C2269a) {
                    ((C2268h.C2269a) abstractC2231n0Arr[i]).mo8515c();
                }
                abstractC2231n0Arr[i] = null;
            }
        }
    }

    /* renamed from: J */
    private void m18280J(AbstractC2399h[] abstractC2399hArr, AbstractC2231n0[] abstractC2231n0Arr, int[] iArr) {
        for (int i = 0; i < abstractC2399hArr.length; i++) {
            if ((abstractC2231n0Arr[i] instanceof C2249t) || (abstractC2231n0Arr[i] instanceof C2268h.C2269a)) {
                int m18273A = m18273A(i, iArr);
                if (!(m18273A == -1 ? abstractC2231n0Arr[i] instanceof C2249t : (abstractC2231n0Arr[i] instanceof C2268h.C2269a) && ((C2268h.C2269a) abstractC2231n0Arr[i]).f9718a == abstractC2231n0Arr[m18273A])) {
                    if (abstractC2231n0Arr[i] instanceof C2268h.C2269a) {
                        ((C2268h.C2269a) abstractC2231n0Arr[i]).mo8515c();
                    }
                    abstractC2231n0Arr[i] = null;
                }
            }
        }
    }

    /* renamed from: K */
    private void m18281K(AbstractC2399h[] abstractC2399hArr, AbstractC2231n0[] abstractC2231n0Arr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < abstractC2399hArr.length; i++) {
            AbstractC2399h abstractC2399h = abstractC2399hArr[i];
            if (abstractC2399h != null) {
                if (abstractC2231n0Arr[i] == null) {
                    zArr[i] = true;
                    C4247a c4247a = this.f15965l[iArr[i]];
                    int i2 = c4247a.f15980c;
                    if (i2 == 0) {
                        abstractC2231n0Arr[i] = m18284o(c4247a, abstractC2399h, j);
                    } else if (i2 == 2) {
                        abstractC2231n0Arr[i] = new C4255j(this.f15977x.get(c4247a.f15981d), abstractC2399h.mo8742a().mo8457l(0), this.f15975v.f16043d);
                    }
                } else if (abstractC2231n0Arr[i] instanceof C2268h) {
                    ((AbstractC4243c) ((C2268h) abstractC2231n0Arr[i]).mo8504D()).mo15049b(abstractC2399h);
                }
            }
        }
        for (int i3 = 0; i3 < abstractC2399hArr.length; i3++) {
            if (abstractC2231n0Arr[i3] == null && abstractC2399hArr[i3] != null) {
                C4247a c4247a2 = this.f15965l[iArr[i3]];
                if (c4247a2.f15980c == 1) {
                    int m18273A = m18273A(i3, iArr);
                    if (m18273A == -1) {
                        abstractC2231n0Arr[i3] = new C2249t();
                    } else {
                        abstractC2231n0Arr[i3] = ((C2268h) abstractC2231n0Arr[m18273A]).mo8512S(j, c4247a2.f15979b);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    private static void m18282f(List<C4265e> list, C2244r0[] c2244r0Arr, C4247a[] c4247aArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            c2244r0Arr[i] = new C2244r0(new C2503v0.C2505b().mo9064S(list.get(i2).mo15144a()).mo9076e0("application/x-emsg").mo9050E());
            c4247aArr[i] = C4247a.m18311c(i2);
            i2++;
            i++;
        }
    }

    /* renamed from: l */
    private static int m18283l(AbstractC1829y abstractC1829y, List<C4260a> list, int[][] iArr, int i, boolean[] zArr, C2503v0[][] c2503v0Arr, C2244r0[] c2244r0Arr, C4247a[] c4247aArr) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(list.get(i6).f16036c);
            }
            int size = arrayList.size();
            C2503v0[] c2503v0Arr2 = new C2503v0[size];
            for (int i7 = 0; i7 < size; i7++) {
                C2503v0 c2503v0 = ((AbstractC4269i) arrayList.get(i7)).f16088b;
                c2503v0Arr2[i7] = c2503v0.mo9036C(abstractC1829y.mo7509b(c2503v0));
            }
            C4260a c4260a = list.get(iArr2[0]);
            int i8 = i5 + 1;
            if (zArr[i4]) {
                i2 = i8 + 1;
            } else {
                i2 = i8;
                i8 = -1;
            }
            if (c2503v0Arr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            c2244r0Arr[i5] = new C2244r0(c2503v0Arr2);
            c4247aArr[i5] = C4247a.m18312d(c4260a.f16035b, iArr2, i5, i8, i2);
            if (i8 != -1) {
                C2503v0.C2505b c2505b = new C2503v0.C2505b();
                int i9 = c4260a.f16034a;
                StringBuilder sb = new StringBuilder(16);
                sb.append(i9);
                sb.append(":emsg");
                c2244r0Arr[i8] = new C2244r0(c2505b.mo9064S(sb.toString()).mo9076e0("application/x-emsg").mo9050E());
                c4247aArr[i8] = C4247a.m18310b(iArr2, i5);
            }
            if (i2 != -1) {
                c2244r0Arr[i2] = new C2244r0(c2503v0Arr[i4]);
                c4247aArr[i2] = C4247a.m18309a(iArr2, i5);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    /* renamed from: o */
    private C2268h<AbstractC4243c> m18284o(C4247a c4247a, AbstractC2399h abstractC2399h, long j) {
        C2244r0 c2244r0;
        int i;
        C2244r0 c2244r02;
        int i2;
        int i3 = c4247a.f15983f;
        boolean z = i3 != -1;
        C4256k.C4259c c4259c = null;
        if (z) {
            c2244r0 = this.f15964k.mo8468l(i3);
            i = 1;
        } else {
            c2244r0 = null;
            i = 0;
        }
        int i4 = c4247a.f15984g;
        boolean z2 = i4 != -1;
        if (z2) {
            c2244r02 = this.f15964k.mo8468l(i4);
            i += c2244r02.f9622a;
        } else {
            c2244r02 = null;
        }
        C2503v0[] c2503v0Arr = new C2503v0[i];
        int[] iArr = new int[i];
        if (z) {
            c2503v0Arr[0] = c2244r0.mo8457l(0);
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z2) {
            for (int i5 = 0; i5 < c2244r02.f9622a; i5++) {
                c2503v0Arr[i2] = c2244r02.mo8457l(i5);
                iArr[i2] = 3;
                arrayList.add(c2503v0Arr[i2]);
                i2++;
            }
        }
        if (this.f15975v.f16043d && z) {
            c4259c = this.f15967n.mo15083k();
        }
        C4256k.C4259c c4259c2 = c4259c;
        C2268h<AbstractC4243c> c2268h = new C2268h<>(c4247a.f15979b, iArr, c2503v0Arr, this.f15957d.mo15051a(this.f15962i, this.f15975v, this.f15976w, c4247a.f15978a, abstractC2399h, c4247a.f15979b, this.f15961h, z, arrayList, c4259c2, this.f15958e), this, this.f15963j, j, this.f15959f, this.f15970q, this.f15960g, this.f15969p);
        synchronized (this) {
            this.f15968o.put(c2268h, c4259c2);
        }
        return c2268h;
    }

    /* renamed from: t */
    private static Pair<C2247s0, C4247a[]> m18285t(AbstractC1829y abstractC1829y, List<C4260a> list, List<C4265e> list2) {
        int[][] m18290z = m18290z(list);
        int length = m18290z.length;
        boolean[] zArr = new boolean[length];
        C2503v0[][] c2503v0Arr = new C2503v0[length];
        int m18276D = m18276D(length, list, m18290z, zArr, c2503v0Arr) + length + list2.size();
        C2244r0[] c2244r0Arr = new C2244r0[m18276D];
        C4247a[] c4247aArr = new C4247a[m18276D];
        m18282f(list2, c2244r0Arr, c4247aArr, m18283l(abstractC1829y, list, m18290z, length, zArr, c2503v0Arr, c2244r0Arr, c4247aArr));
        return Pair.create(new C2247s0(c2244r0Arr), c4247aArr);
    }

    /* renamed from: v */
    private static C4264d m18286v(List<C4264d> list) {
        return m18287w(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    /* renamed from: w */
    private static C4264d m18287w(List<C4264d> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            C4264d c4264d = list.get(i);
            if (str.equals(c4264d.f16065a)) {
                return c4264d;
            }
        }
        return null;
    }

    /* renamed from: x */
    private static C4264d m18288x(List<C4264d> list) {
        return m18287w(list, "http://dashif.org/guidelines/trickmode");
    }

    /* renamed from: y */
    private static C2503v0[] m18289y(List<C4260a> list, int[] iArr) {
        C2503v0 mo9050E;
        Pattern pattern;
        for (int i : iArr) {
            C4260a c4260a = list.get(i);
            List<C4264d> list2 = list.get(i).f16037d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                C4264d c4264d = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(c4264d.f16065a)) {
                    C2503v0.C2505b mo9076e0 = new C2503v0.C2505b().mo9076e0("application/cea-608");
                    int i3 = c4260a.f16034a;
                    StringBuilder sb = new StringBuilder(18);
                    sb.append(i3);
                    sb.append(":cea608");
                    mo9050E = mo9076e0.mo9064S(sb.toString()).mo9050E();
                    pattern = f15954a;
                } else if ("urn:scte:dash:cc:cea-708:2015".equals(c4264d.f16065a)) {
                    C2503v0.C2505b mo9076e02 = new C2503v0.C2505b().mo9076e0("application/cea-708");
                    int i4 = c4260a.f16034a;
                    StringBuilder sb2 = new StringBuilder(18);
                    sb2.append(i4);
                    sb2.append(":cea708");
                    mo9050E = mo9076e02.mo9064S(sb2.toString()).mo9050E();
                    pattern = f15955b;
                }
                return m18278G(c4264d, pattern, mo9050E);
            }
        }
        return new C2503v0[0];
    }

    /* renamed from: z */
    private static int[][] m18290z(List<C4260a> list) {
        int i;
        C4264d m18286v;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i2 = 0; i2 < size; i2++) {
            sparseIntArray.put(list.get(i2).f16034a, i2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i2));
            arrayList.add(arrayList2);
            sparseArray.put(i2, arrayList2);
        }
        for (int i3 = 0; i3 < size; i3++) {
            C4260a c4260a = list.get(i3);
            C4264d m18288x = m18288x(c4260a.f16038e);
            if (m18288x == null) {
                m18288x = m18288x(c4260a.f16039f);
            }
            if (m18288x == null || (i = sparseIntArray.get(Integer.parseInt(m18288x.f16066b), -1)) == -1) {
                i = i3;
            }
            if (i == i3 && (m18286v = m18286v(c4260a.f16039f)) != null) {
                for (String str : C2458p0.m11921N0(m18286v.f16066b, ",")) {
                    int i4 = sparseIntArray.get(Integer.parseInt(str), -1);
                    if (i4 != -1) {
                        i = Math.min(i, i4);
                    }
                }
            }
            if (i != i3) {
                List list2 = (List) sparseArray.get(i3);
                List list3 = (List) sparseArray.get(i);
                list3.addAll(list2);
                sparseArray.put(i3, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2];
        for (int i5 = 0; i5 < size2; i5++) {
            iArr[i5] = C2746c.m13439h((Collection) arrayList.get(i5));
            Arrays.sort(iArr[i5]);
        }
        return iArr;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0.AbstractC2236a
    /* renamed from: F */
    public void mo8433i(C2268h<AbstractC4243c> c2268h) {
        this.f15971r.mo8433i(this);
    }

    /* renamed from: H */
    public void mo15053H() {
        this.f15967n.mo15086o();
        for (C2268h<AbstractC4243c> c2268h : this.f15972s) {
            c2268h.mo8510P(this);
        }
        this.f15971r = null;
    }

    /* renamed from: L */
    public void mo15054L(C4261b c4261b, int i) {
        C4255j[] c4255jArr;
        this.f15975v = c4261b;
        this.f15976w = i;
        this.f15967n.mo15087q(c4261b);
        C2268h<AbstractC4243c>[] c2268hArr = this.f15972s;
        if (c2268hArr != null) {
            for (C2268h<AbstractC4243c> c2268h : c2268hArr) {
                c2268h.mo8504D().mo15050g(c4261b, i);
            }
            this.f15971r.mo8433i(this);
        }
        this.f15977x = c4261b.mo15093d(i).f16076d;
        for (C4255j c4255j : this.f15973t) {
            Iterator<C4265e> it = this.f15977x.iterator();
            while (true) {
                if (it.hasNext()) {
                    C4265e next = it.next();
                    if (next.mo15144a().equals(c4255j.mo15078b())) {
                        boolean z = true;
                        int mo15094e = c4261b.mo15094e() - 1;
                        if (!c4261b.f16043d || i != mo15094e) {
                            z = false;
                        }
                        c4255j.mo15080d(next, z);
                    }
                }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.C2268h.AbstractC2270b
    /* renamed from: a */
    public synchronized void mo8516a(C2268h<AbstractC4243c> c2268h) {
        C4256k.C4259c remove = this.f15968o.remove(c2268h);
        if (remove != null) {
            remove.mo15091n();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public long mo8279b() {
        return this.f15974u.mo8279b();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        return this.f15974u.mo8280c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        return this.f15974u.mo8281d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: e */
    public long mo8282e(long j, C2506v1 c2506v1) {
        C2268h<AbstractC4243c>[] c2268hArr;
        for (C2268h<AbstractC4243c> c2268h : this.f15972s) {
            if (c2268h.f9695a == 2) {
                return c2268h.mo8513e(j, c2506v1);
            }
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public long mo8283g() {
        return this.f15974u.mo8283g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public void mo8284h(long j) {
        this.f15974u.mo8284h(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: m */
    public void mo8285m() {
        this.f15962i.mo15042a();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: n */
    public long mo8286n(long j) {
        for (C2268h<AbstractC4243c> c2268h : this.f15972s) {
            c2268h.mo8511R(j);
        }
        for (C4255j c4255j : this.f15973t) {
            c4255j.mo15079c(j);
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: p */
    public long mo8287p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: q */
    public void mo8288q(AbstractC2191b0.AbstractC2192a abstractC2192a, long j) {
        this.f15971r = abstractC2192a;
        abstractC2192a.mo8292k(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: r */
    public long mo8289r(AbstractC2399h[] abstractC2399hArr, boolean[] zArr, AbstractC2231n0[] abstractC2231n0Arr, boolean[] zArr2, long j) {
        int[] m18274B = m18274B(abstractC2399hArr);
        m18279I(abstractC2399hArr, zArr, abstractC2231n0Arr);
        m18280J(abstractC2399hArr, abstractC2231n0Arr, m18274B);
        m18281K(abstractC2399hArr, abstractC2231n0Arr, zArr2, j, m18274B);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC2231n0 abstractC2231n0 : abstractC2231n0Arr) {
            if (abstractC2231n0 instanceof C2268h) {
                arrayList.add((C2268h) abstractC2231n0);
            } else if (abstractC2231n0 instanceof C4255j) {
                arrayList2.add((C4255j) abstractC2231n0);
            }
        }
        C2268h<AbstractC4243c>[] m18277E = m18277E(arrayList.size());
        this.f15972s = m18277E;
        arrayList.toArray(m18277E);
        C4255j[] c4255jArr = new C4255j[arrayList2.size()];
        this.f15973t = c4255jArr;
        arrayList2.toArray(c4255jArr);
        this.f15974u = this.f15966m.mo8450a(this.f15972s);
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: s */
    public C2247s0 mo8290s() {
        return this.f15964k;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: u */
    public void mo8291u(long j, boolean z) {
        for (C2268h<AbstractC4243c> c2268h : this.f15972s) {
            c2268h.mo8514u(j, z);
        }
    }
}
