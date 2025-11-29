package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.source.dash.AbstractC4338c;
import com.google.android.exoplayer2.source.dash.C4351k;
import com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i;
import com.google.android.exoplayer2.source.dash.p324l.C4355a;
import com.google.android.exoplayer2.source.dash.p324l.C4356b;
import com.google.android.exoplayer2.source.dash.p324l.C4359d;
import com.google.android.exoplayer2.source.dash.p324l.C4360e;
import com.google.android.exoplayer2.source.dash.p324l.C4361f;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4596g0;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2548v1;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2283q;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.C2291t;
import p063c.p120j.p121a.p122a.p153m2.p155v0.C2310h;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p188d.C2788c;

/* renamed from: com.google.android.exoplayer2.source.dash.e */
/* loaded from: classes.dex */
final class C4341e implements AbstractC2233b0, AbstractC2277o0.AbstractC2278a<C2310h<AbstractC4338c>>, C2310h.AbstractC2312b<AbstractC4338c> {

    /* renamed from: a */
    private static final Pattern f16140a = Pattern.compile("CC([1-4])=(.+)");

    /* renamed from: b */
    private static final Pattern f16141b = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: c */
    final int f16142c;

    /* renamed from: d */
    private final AbstractC4338c.AbstractC4339a f16143d;

    /* renamed from: e */
    private final AbstractC4612l0 f16144e;

    /* renamed from: f */
    private final AbstractC1871y f16145f;

    /* renamed from: g */
    private final AbstractC4582e0 f16146g;

    /* renamed from: h */
    private final long f16147h;

    /* renamed from: i */
    private final AbstractC4596g0 f16148i;

    /* renamed from: j */
    private final AbstractC4584f f16149j;

    /* renamed from: k */
    private final C2289s0 f16150k;

    /* renamed from: l */
    private final C4342a[] f16151l;

    /* renamed from: m */
    private final AbstractC2283q f16152m;

    /* renamed from: n */
    private final C4351k f16153n;

    /* renamed from: p */
    private final AbstractC2246g0.C2247a f16155p;

    /* renamed from: q */
    private final AbstractC1867w.C1868a f16156q;

    /* renamed from: r */
    private AbstractC2233b0.AbstractC2234a f16157r;

    /* renamed from: u */
    private AbstractC2277o0 f16160u;

    /* renamed from: v */
    private C4356b f16161v;

    /* renamed from: w */
    private int f16162w;

    /* renamed from: x */
    private List<C4360e> f16163x;

    /* renamed from: s */
    private C2310h<AbstractC4338c>[] f16158s = m13115E(0);

    /* renamed from: t */
    private C4350j[] f16159t = new C4350j[0];

    /* renamed from: o */
    private final IdentityHashMap<C2310h<AbstractC4338c>, C4351k.C4354c> f16154o = new IdentityHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.e$a */
    /* loaded from: classes.dex */
    public static final class C4342a {

        /* renamed from: a */
        public final int[] f16164a;

        /* renamed from: b */
        public final int f16165b;

        /* renamed from: c */
        public final int f16166c;

        /* renamed from: d */
        public final int f16167d;

        /* renamed from: e */
        public final int f16168e;

        /* renamed from: f */
        public final int f16169f;

        /* renamed from: g */
        public final int f16170g;

        private C4342a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f16165b = i;
            this.f16164a = iArr;
            this.f16166c = i2;
            this.f16168e = i3;
            this.f16169f = i4;
            this.f16170g = i5;
            this.f16167d = i6;
        }

        /* renamed from: a */
        public static C4342a m13097a(int[] iArr, int i) {
            return new C4342a(3, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: b */
        public static C4342a m13096b(int[] iArr, int i) {
            return new C4342a(5, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: c */
        public static C4342a m13095c(int i) {
            return new C4342a(5, 2, new int[0], -1, -1, -1, i);
        }

        /* renamed from: d */
        public static C4342a m13094d(int i, int[] iArr, int i2, int i3, int i4) {
            return new C4342a(i, 0, iArr, i2, i3, i4, -1);
        }
    }

    public C4341e(int i, C4356b c4356b, int i2, AbstractC4338c.AbstractC4339a abstractC4339a, AbstractC4612l0 abstractC4612l0, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a, AbstractC4582e0 abstractC4582e0, AbstractC2246g0.C2247a c2247a, long j, AbstractC4596g0 abstractC4596g0, AbstractC4584f abstractC4584f, AbstractC2283q abstractC2283q, C4351k.AbstractC4353b abstractC4353b) {
        this.f16142c = i;
        this.f16161v = c4356b;
        this.f16162w = i2;
        this.f16143d = abstractC4339a;
        this.f16144e = abstractC4612l0;
        this.f16145f = abstractC1871y;
        this.f16156q = c1868a;
        this.f16146g = abstractC4582e0;
        this.f16155p = c2247a;
        this.f16147h = j;
        this.f16148i = abstractC4596g0;
        this.f16149j = abstractC4584f;
        this.f16152m = abstractC2283q;
        this.f16153n = new C4351k(c4356b, abstractC4353b, abstractC4584f);
        this.f16160u = abstractC2283q.mo19273a(this.f16158s);
        C4361f m13038d = c4356b.m13038d(i2);
        List<C4360e> list = m13038d.f16262d;
        this.f16163x = list;
        Pair<C2289s0, C4342a[]> m13103t = m13103t(abstractC1871y, m13038d.f16261c, list);
        this.f16150k = (C2289s0) m13103t.first;
        this.f16151l = (C4342a[]) m13103t.second;
    }

    /* renamed from: A */
    private int m13119A(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f16151l[i2].f16168e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f16151l[i5].f16166c == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: B */
    private int[] m13118B(AbstractC2441h[] abstractC2441hArr) {
        int[] iArr = new int[abstractC2441hArr.length];
        for (int i = 0; i < abstractC2441hArr.length; i++) {
            if (abstractC2441hArr[i] != null) {
                iArr[i] = this.f16150k.m19267C(abstractC2441hArr[i].mo18676a());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* renamed from: C */
    private static boolean m13117C(List<C4355a> list, int[] iArr) {
        for (int i : iArr) {
            List<AbstractC4364i> list2 = list.get(i).f16222c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f16277e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: D */
    private static int m13116D(int i, List<C4355a> list, int[][] iArr, boolean[] zArr, C2545v0[][] c2545v0Arr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m13117C(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            c2545v0Arr[i3] = m13099y(list, iArr[i3]);
            if (c2545v0Arr[i3].length != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: E */
    private static C2310h<AbstractC4338c>[] m13115E(int i) {
        return new C2310h[i];
    }

    /* renamed from: G */
    private static C2545v0[] m13113G(C4359d c4359d, Pattern pattern, C2545v0 c2545v0) {
        String str = c4359d.f16252b;
        if (str == null) {
            return new C2545v0[]{c2545v0};
        }
        String[] m18435N0 = C2500p0.m18435N0(str, ";");
        C2545v0[] c2545v0Arr = new C2545v0[m18435N0.length];
        for (int i = 0; i < m18435N0.length; i++) {
            Matcher matcher = pattern.matcher(m18435N0[i]);
            if (!matcher.matches()) {
                return new C2545v0[]{c2545v0};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            C2545v0.C2547b m18052n = c2545v0.m18052n();
            String str2 = c2545v0.f10685a;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 12);
            sb.append(str2);
            sb.append(":");
            sb.append(parseInt);
            c2545v0Arr[i] = m18052n.m18031S(sb.toString()).m18044F(parseInt).m18028V(matcher.group(2)).m18045E();
        }
        return c2545v0Arr;
    }

    /* renamed from: I */
    private void m13111I(AbstractC2441h[] abstractC2441hArr, boolean[] zArr, AbstractC2273n0[] abstractC2273n0Arr) {
        for (int i = 0; i < abstractC2441hArr.length; i++) {
            if (abstractC2441hArr[i] == null || !zArr[i]) {
                if (abstractC2273n0Arr[i] instanceof C2310h) {
                    ((C2310h) abstractC2273n0Arr[i]).m19221P(this);
                } else if (abstractC2273n0Arr[i] instanceof C2310h.C2311a) {
                    ((C2310h.C2311a) abstractC2273n0Arr[i]).m19208c();
                }
                abstractC2273n0Arr[i] = null;
            }
        }
    }

    /* renamed from: J */
    private void m13110J(AbstractC2441h[] abstractC2441hArr, AbstractC2273n0[] abstractC2273n0Arr, int[] iArr) {
        for (int i = 0; i < abstractC2441hArr.length; i++) {
            if ((abstractC2273n0Arr[i] instanceof C2291t) || (abstractC2273n0Arr[i] instanceof C2310h.C2311a)) {
                int m13119A = m13119A(i, iArr);
                if (!(m13119A == -1 ? abstractC2273n0Arr[i] instanceof C2291t : (abstractC2273n0Arr[i] instanceof C2310h.C2311a) && ((C2310h.C2311a) abstractC2273n0Arr[i]).f9752a == abstractC2273n0Arr[m13119A])) {
                    if (abstractC2273n0Arr[i] instanceof C2310h.C2311a) {
                        ((C2310h.C2311a) abstractC2273n0Arr[i]).m19208c();
                    }
                    abstractC2273n0Arr[i] = null;
                }
            }
        }
    }

    /* renamed from: K */
    private void m13109K(AbstractC2441h[] abstractC2441hArr, AbstractC2273n0[] abstractC2273n0Arr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < abstractC2441hArr.length; i++) {
            AbstractC2441h abstractC2441h = abstractC2441hArr[i];
            if (abstractC2441h != null) {
                if (abstractC2273n0Arr[i] == null) {
                    zArr[i] = true;
                    C4342a c4342a = this.f16151l[iArr[i]];
                    int i2 = c4342a.f16166c;
                    if (i2 == 0) {
                        abstractC2273n0Arr[i] = m13104o(c4342a, abstractC2441h, j);
                    } else if (i2 == 2) {
                        abstractC2273n0Arr[i] = new C4350j(this.f16163x.get(c4342a.f16167d), abstractC2441h.mo18676a().m19271n(0), this.f16161v.f16229d);
                    }
                } else if (abstractC2273n0Arr[i] instanceof C2310h) {
                    ((AbstractC4338c) ((C2310h) abstractC2273n0Arr[i]).m19233D()).mo13092b(abstractC2441h);
                }
            }
        }
        for (int i3 = 0; i3 < abstractC2441hArr.length; i3++) {
            if (abstractC2273n0Arr[i3] == null && abstractC2441hArr[i3] != null) {
                C4342a c4342a2 = this.f16151l[iArr[i3]];
                if (c4342a2.f16166c == 1) {
                    int m13119A = m13119A(i3, iArr);
                    if (m13119A == -1) {
                        abstractC2273n0Arr[i3] = new C2291t();
                    } else {
                        abstractC2273n0Arr[i3] = ((C2310h) abstractC2273n0Arr[m13119A]).m19218S(j, c4342a2.f16165b);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    private static void m13106f(List<C4360e> list, C2286r0[] c2286r0Arr, C4342a[] c4342aArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            c2286r0Arr[i] = new C2286r0(new C2545v0.C2547b().m18031S(list.get(i2).m12967a()).m18014e0("application/x-emsg").m18045E());
            c4342aArr[i] = C4342a.m13095c(i2);
            i2++;
            i++;
        }
    }

    /* renamed from: l */
    private static int m13105l(AbstractC1871y abstractC1871y, List<C4355a> list, int[][] iArr, int i, boolean[] zArr, C2545v0[][] c2545v0Arr, C2286r0[] c2286r0Arr, C4342a[] c4342aArr) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(list.get(i6).f16222c);
            }
            int size = arrayList.size();
            C2545v0[] c2545v0Arr2 = new C2545v0[size];
            for (int i7 = 0; i7 < size; i7++) {
                C2545v0 c2545v0 = ((AbstractC4364i) arrayList.get(i7)).f16274b;
                c2545v0Arr2[i7] = c2545v0.m18057C(abstractC1871y.mo20621b(c2545v0));
            }
            C4355a c4355a = list.get(iArr2[0]);
            int i8 = i5 + 1;
            if (zArr[i4]) {
                i2 = i8 + 1;
            } else {
                i2 = i8;
                i8 = -1;
            }
            if (c2545v0Arr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            c2286r0Arr[i5] = new C2286r0(c2545v0Arr2);
            c4342aArr[i5] = C4342a.m13094d(c4355a.f16221b, iArr2, i5, i8, i2);
            if (i8 != -1) {
                C2545v0.C2547b c2547b = new C2545v0.C2547b();
                int i9 = c4355a.f16220a;
                StringBuilder sb = new StringBuilder(16);
                sb.append(i9);
                sb.append(":emsg");
                c2286r0Arr[i8] = new C2286r0(c2547b.m18031S(sb.toString()).m18014e0("application/x-emsg").m18045E());
                c4342aArr[i8] = C4342a.m13096b(iArr2, i5);
            }
            if (i2 != -1) {
                c2286r0Arr[i2] = new C2286r0(c2545v0Arr[i4]);
                c4342aArr[i2] = C4342a.m13097a(iArr2, i5);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    /* renamed from: o */
    private C2310h<AbstractC4338c> m13104o(C4342a c4342a, AbstractC2441h abstractC2441h, long j) {
        C2286r0 c2286r0;
        int i;
        C2286r0 c2286r02;
        int i2;
        int i3 = c4342a.f16169f;
        boolean z = i3 != -1;
        C4351k.C4354c c4354c = null;
        if (z) {
            c2286r0 = this.f16150k.m19265n(i3);
            i = 1;
        } else {
            c2286r0 = null;
            i = 0;
        }
        int i4 = c4342a.f16170g;
        boolean z2 = i4 != -1;
        if (z2) {
            c2286r02 = this.f16150k.m19265n(i4);
            i += c2286r02.f9656a;
        } else {
            c2286r02 = null;
        }
        C2545v0[] c2545v0Arr = new C2545v0[i];
        int[] iArr = new int[i];
        if (z) {
            c2545v0Arr[0] = c2286r0.m19271n(0);
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z2) {
            for (int i5 = 0; i5 < c2286r02.f9656a; i5++) {
                c2545v0Arr[i2] = c2286r02.m19271n(i5);
                iArr[i2] = 3;
                arrayList.add(c2545v0Arr[i2]);
                i2++;
            }
        }
        if (this.f16161v.f16229d && z) {
            c4354c = this.f16153n.m13057k();
        }
        C4351k.C4354c c4354c2 = c4354c;
        C2310h<AbstractC4338c> c2310h = new C2310h<>(c4342a.f16165b, iArr, c2545v0Arr, this.f16143d.mo13084a(this.f16148i, this.f16161v, this.f16162w, c4342a.f16164a, abstractC2441h, c4342a.f16165b, this.f16147h, z, arrayList, c4354c2, this.f16144e), this, this.f16149j, j, this.f16145f, this.f16156q, this.f16146g, this.f16155p);
        synchronized (this) {
            this.f16154o.put(c2310h, c4354c2);
        }
        return c2310h;
    }

    /* renamed from: t */
    private static Pair<C2289s0, C4342a[]> m13103t(AbstractC1871y abstractC1871y, List<C4355a> list, List<C4360e> list2) {
        int[][] m13098z = m13098z(list);
        int length = m13098z.length;
        boolean[] zArr = new boolean[length];
        C2545v0[][] c2545v0Arr = new C2545v0[length];
        int m13116D = m13116D(length, list, m13098z, zArr, c2545v0Arr) + length + list2.size();
        C2286r0[] c2286r0Arr = new C2286r0[m13116D];
        C4342a[] c4342aArr = new C4342a[m13116D];
        m13106f(list2, c2286r0Arr, c4342aArr, m13105l(abstractC1871y, list, m13098z, length, zArr, c2545v0Arr, c2286r0Arr, c4342aArr));
        return Pair.create(new C2289s0(c2286r0Arr), c4342aArr);
    }

    /* renamed from: v */
    private static C4359d m13102v(List<C4359d> list) {
        return m13101w(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    /* renamed from: w */
    private static C4359d m13101w(List<C4359d> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            C4359d c4359d = list.get(i);
            if (str.equals(c4359d.f16251a)) {
                return c4359d;
            }
        }
        return null;
    }

    /* renamed from: x */
    private static C4359d m13100x(List<C4359d> list) {
        return m13101w(list, "http://dashif.org/guidelines/trickmode");
    }

    /* renamed from: y */
    private static C2545v0[] m13099y(List<C4355a> list, int[] iArr) {
        C2545v0 m18045E;
        Pattern pattern;
        for (int i : iArr) {
            C4355a c4355a = list.get(i);
            List<C4359d> list2 = list.get(i).f16223d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                C4359d c4359d = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(c4359d.f16251a)) {
                    C2545v0.C2547b m18014e0 = new C2545v0.C2547b().m18014e0("application/cea-608");
                    int i3 = c4355a.f16220a;
                    StringBuilder sb = new StringBuilder(18);
                    sb.append(i3);
                    sb.append(":cea608");
                    m18045E = m18014e0.m18031S(sb.toString()).m18045E();
                    pattern = f16140a;
                } else if ("urn:scte:dash:cc:cea-708:2015".equals(c4359d.f16251a)) {
                    C2545v0.C2547b m18014e02 = new C2545v0.C2547b().m18014e0("application/cea-708");
                    int i4 = c4355a.f16220a;
                    StringBuilder sb2 = new StringBuilder(18);
                    sb2.append(i4);
                    sb2.append(":cea708");
                    m18045E = m18014e02.m18031S(sb2.toString()).m18045E();
                    pattern = f16141b;
                }
                return m13113G(c4359d, pattern, m18045E);
            }
        }
        return new C2545v0[0];
    }

    /* renamed from: z */
    private static int[][] m13098z(List<C4355a> list) {
        int i;
        C4359d m13102v;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i2 = 0; i2 < size; i2++) {
            sparseIntArray.put(list.get(i2).f16220a, i2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i2));
            arrayList.add(arrayList2);
            sparseArray.put(i2, arrayList2);
        }
        for (int i3 = 0; i3 < size; i3++) {
            C4355a c4355a = list.get(i3);
            C4359d m13100x = m13100x(c4355a.f16224e);
            if (m13100x == null) {
                m13100x = m13100x(c4355a.f16225f);
            }
            if (m13100x == null || (i = sparseIntArray.get(Integer.parseInt(m13100x.f16252b), -1)) == -1) {
                i = i3;
            }
            if (i == i3 && (m13102v = m13102v(c4355a.f16225f)) != null) {
                for (String str : C2500p0.m18435N0(m13102v.f16252b, ",")) {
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
            iArr[i5] = C2788c.m17108h((Collection) arrayList.get(i5));
            Arrays.sort(iArr[i5]);
        }
        return iArr;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0.AbstractC2278a
    /* renamed from: F */
    public void mo12627i(C2310h<AbstractC4338c> c2310h) {
        this.f16157r.mo12627i(this);
    }

    /* renamed from: H */
    public void m13112H() {
        this.f16153n.m13053o();
        for (C2310h<AbstractC4338c> c2310h : this.f16158s) {
            c2310h.m19221P(this);
        }
        this.f16157r = null;
    }

    /* renamed from: L */
    public void m13108L(C4356b c4356b, int i) {
        C4350j[] c4350jArr;
        this.f16161v = c4356b;
        this.f16162w = i;
        this.f16153n.m13051q(c4356b);
        C2310h<AbstractC4338c>[] c2310hArr = this.f16158s;
        if (c2310hArr != null) {
            for (C2310h<AbstractC4338c> c2310h : c2310hArr) {
                c2310h.m19233D().mo13091g(c4356b, i);
            }
            this.f16157r.mo12627i(this);
        }
        this.f16163x = c4356b.m13038d(i).f16262d;
        for (C4350j c4350j : this.f16159t) {
            Iterator<C4360e> it = this.f16163x.iterator();
            while (true) {
                if (it.hasNext()) {
                    C4360e next = it.next();
                    if (next.m12967a().equals(c4350j.m13070b())) {
                        boolean z = true;
                        int m13037e = c4356b.m13037e() - 1;
                        if (!c4356b.f16229d || i != m13037e) {
                            z = false;
                        }
                        c4350j.m13068d(next, z);
                    }
                }
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.C2310h.AbstractC2312b
    /* renamed from: a */
    public synchronized void mo13107a(C2310h<AbstractC4338c> c2310h) {
        C4351k.C4354c remove = this.f16154o.remove(c2310h);
        if (remove != null) {
            remove.m13041n();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: b */
    public long mo12634b() {
        return this.f16160u.mo12634b();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: c */
    public boolean mo12633c(long j) {
        return this.f16160u.mo12633c(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: d */
    public boolean mo12632d() {
        return this.f16160u.mo12632d();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: e */
    public long mo12631e(long j, C2548v1 c2548v1) {
        C2310h<AbstractC4338c>[] c2310hArr;
        for (C2310h<AbstractC4338c> c2310h : this.f16158s) {
            if (c2310h.f9729a == 2) {
                return c2310h.m19217e(j, c2548v1);
            }
        }
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: g */
    public long mo12629g() {
        return this.f16160u.mo12629g();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: h */
    public void mo12628h(long j) {
        this.f16160u.mo12628h(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: m */
    public void mo12625m() {
        this.f16148i.mo12118a();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: n */
    public long mo12624n(long j) {
        for (C2310h<AbstractC4338c> c2310h : this.f16158s) {
            c2310h.m19219R(j);
        }
        for (C4350j c4350j : this.f16159t) {
            c4350j.m13069c(j);
        }
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: p */
    public long mo12622p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: q */
    public void mo12621q(AbstractC2233b0.AbstractC2234a abstractC2234a, long j) {
        this.f16157r = abstractC2234a;
        abstractC2234a.mo18110k(this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: r */
    public long mo12620r(AbstractC2441h[] abstractC2441hArr, boolean[] zArr, AbstractC2273n0[] abstractC2273n0Arr, boolean[] zArr2, long j) {
        int[] m13118B = m13118B(abstractC2441hArr);
        m13111I(abstractC2441hArr, zArr, abstractC2273n0Arr);
        m13110J(abstractC2441hArr, abstractC2273n0Arr, m13118B);
        m13109K(abstractC2441hArr, abstractC2273n0Arr, zArr2, j, m13118B);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC2273n0 abstractC2273n0 : abstractC2273n0Arr) {
            if (abstractC2273n0 instanceof C2310h) {
                arrayList.add((C2310h) abstractC2273n0);
            } else if (abstractC2273n0 instanceof C4350j) {
                arrayList2.add((C4350j) abstractC2273n0);
            }
        }
        C2310h<AbstractC4338c>[] m13115E = m13115E(arrayList.size());
        this.f16158s = m13115E;
        arrayList.toArray(m13115E);
        C4350j[] c4350jArr = new C4350j[arrayList2.size()];
        this.f16159t = c4350jArr;
        arrayList2.toArray(c4350jArr);
        this.f16160u = this.f16152m.mo19273a(this.f16158s);
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: s */
    public C2289s0 mo12619s() {
        return this.f16150k;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: u */
    public void mo12617u(long j, boolean z) {
        for (C2310h<AbstractC4338c> c2310h : this.f16158s) {
            c2310h.m19215u(j, z);
        }
    }
}
