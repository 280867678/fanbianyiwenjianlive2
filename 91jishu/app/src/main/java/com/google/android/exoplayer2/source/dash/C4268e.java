package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.source.dash.AbstractC4265c;
import com.google.android.exoplayer2.source.dash.C4278k;
import com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i;
import com.google.android.exoplayer2.source.dash.p319l.C4282a;
import com.google.android.exoplayer2.source.dash.p319l.C4283b;
import com.google.android.exoplayer2.source.dash.p319l.C4286d;
import com.google.android.exoplayer2.source.dash.p319l.C4287e;
import com.google.android.exoplayer2.source.dash.p319l.C4288f;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4523g0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2259q;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.C2267t;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2286h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p186d.C2764c;

/* renamed from: com.google.android.exoplayer2.source.dash.e */
/* loaded from: classes.dex */
final class C4268e implements AbstractC2209b0, AbstractC2253o0.AbstractC2254a<C2286h<AbstractC4265c>>, C2286h.AbstractC2288b<AbstractC4265c> {

    /* renamed from: a */
    private static final Pattern f15967a = Pattern.compile("CC([1-4])=(.+)");

    /* renamed from: b */
    private static final Pattern f15968b = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: c */
    final int f15969c;

    /* renamed from: d */
    private final AbstractC4265c.AbstractC4266a f15970d;

    /* renamed from: e */
    private final AbstractC4539l0 f15971e;

    /* renamed from: f */
    private final AbstractC1847y f15972f;

    /* renamed from: g */
    private final AbstractC4509e0 f15973g;

    /* renamed from: h */
    private final long f15974h;

    /* renamed from: i */
    private final AbstractC4523g0 f15975i;

    /* renamed from: j */
    private final AbstractC4511f f15976j;

    /* renamed from: k */
    private final C2265s0 f15977k;

    /* renamed from: l */
    private final C4269a[] f15978l;

    /* renamed from: m */
    private final AbstractC2259q f15979m;

    /* renamed from: n */
    private final C4278k f15980n;

    /* renamed from: p */
    private final AbstractC2222g0.C2223a f15982p;

    /* renamed from: q */
    private final AbstractC1843w.C1844a f15983q;

    /* renamed from: r */
    private AbstractC2209b0.AbstractC2210a f15984r;

    /* renamed from: u */
    private AbstractC2253o0 f15987u;

    /* renamed from: v */
    private C4283b f15988v;

    /* renamed from: w */
    private int f15989w;

    /* renamed from: x */
    private List<C4287e> f15990x;

    /* renamed from: s */
    private C2286h<AbstractC4265c>[] f15985s = m12205E(0);

    /* renamed from: t */
    private C4277j[] f15986t = new C4277j[0];

    /* renamed from: o */
    private final IdentityHashMap<C2286h<AbstractC4265c>, C4278k.C4281c> f15981o = new IdentityHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.e$a */
    /* loaded from: classes.dex */
    public static final class C4269a {

        /* renamed from: a */
        public final int[] f15991a;

        /* renamed from: b */
        public final int f15992b;

        /* renamed from: c */
        public final int f15993c;

        /* renamed from: d */
        public final int f15994d;

        /* renamed from: e */
        public final int f15995e;

        /* renamed from: f */
        public final int f15996f;

        /* renamed from: g */
        public final int f15997g;

        private C4269a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f15992b = i;
            this.f15991a = iArr;
            this.f15993c = i2;
            this.f15995e = i3;
            this.f15996f = i4;
            this.f15997g = i5;
            this.f15994d = i6;
        }

        /* renamed from: a */
        public static C4269a m12187a(int[] iArr, int i) {
            return new C4269a(3, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: b */
        public static C4269a m12186b(int[] iArr, int i) {
            return new C4269a(5, 1, iArr, i, -1, -1, -1);
        }

        /* renamed from: c */
        public static C4269a m12185c(int i) {
            return new C4269a(5, 2, new int[0], -1, -1, -1, i);
        }

        /* renamed from: d */
        public static C4269a m12184d(int i, int[] iArr, int i2, int i3, int i4) {
            return new C4269a(i, 0, iArr, i2, i3, i4, -1);
        }
    }

    public C4268e(int i, C4283b c4283b, int i2, AbstractC4265c.AbstractC4266a abstractC4266a, AbstractC4539l0 abstractC4539l0, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a, AbstractC4509e0 abstractC4509e0, AbstractC2222g0.C2223a c2223a, long j, AbstractC4523g0 abstractC4523g0, AbstractC4511f abstractC4511f, AbstractC2259q abstractC2259q, C4278k.AbstractC4280b abstractC4280b) {
        this.f15969c = i;
        this.f15988v = c4283b;
        this.f15989w = i2;
        this.f15970d = abstractC4266a;
        this.f15971e = abstractC4539l0;
        this.f15972f = abstractC1847y;
        this.f15983q = c1844a;
        this.f15973g = abstractC4509e0;
        this.f15982p = c2223a;
        this.f15974h = j;
        this.f15975i = abstractC4523g0;
        this.f15976j = abstractC4511f;
        this.f15979m = abstractC2259q;
        this.f15980n = new C4278k(c4283b, abstractC4280b, abstractC4511f);
        this.f15987u = abstractC2259q.mo18266a(this.f15985s);
        C4288f m12128d = c4283b.m12128d(i2);
        List<C4287e> list = m12128d.f16089d;
        this.f15990x = list;
        Pair<C2265s0, C4269a[]> m12193t = m12193t(abstractC1847y, m12128d.f16088c, list);
        this.f15977k = (C2265s0) m12193t.first;
        this.f15978l = (C4269a[]) m12193t.second;
    }

    /* renamed from: A */
    private int m12209A(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f15978l[i2].f15995e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f15978l[i5].f15993c == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: B */
    private int[] m12208B(AbstractC2417h[] abstractC2417hArr) {
        int[] iArr = new int[abstractC2417hArr.length];
        for (int i = 0; i < abstractC2417hArr.length; i++) {
            if (abstractC2417hArr[i] != null) {
                iArr[i] = this.f15977k.m18260C(abstractC2417hArr[i].mo17669a());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* renamed from: C */
    private static boolean m12207C(List<C4282a> list, int[] iArr) {
        for (int i : iArr) {
            List<AbstractC4291i> list2 = list.get(i).f16049c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f16104e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: D */
    private static int m12206D(int i, List<C4282a> list, int[][] iArr, boolean[] zArr, C2521v0[][] c2521v0Arr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m12207C(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            c2521v0Arr[i3] = m12189y(list, iArr[i3]);
            if (c2521v0Arr[i3].length != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: E */
    private static C2286h<AbstractC4265c>[] m12205E(int i) {
        return new C2286h[i];
    }

    /* renamed from: G */
    private static C2521v0[] m12203G(C4286d c4286d, Pattern pattern, C2521v0 c2521v0) {
        String str = c4286d.f16079b;
        if (str == null) {
            return new C2521v0[]{c2521v0};
        }
        String[] m17428N0 = C2476p0.m17428N0(str, ";");
        C2521v0[] c2521v0Arr = new C2521v0[m17428N0.length];
        for (int i = 0; i < m17428N0.length; i++) {
            Matcher matcher = pattern.matcher(m17428N0[i]);
            if (!matcher.matches()) {
                return new C2521v0[]{c2521v0};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            C2521v0.C2523b m17045l = c2521v0.m17045l();
            String str2 = c2521v0.f10657a;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 12);
            sb.append(str2);
            sb.append(":");
            sb.append(parseInt);
            c2521v0Arr[i] = m17045l.m17024S(sb.toString()).m17037F(parseInt).m17021V(matcher.group(2)).m17038E();
        }
        return c2521v0Arr;
    }

    /* renamed from: I */
    private void m12201I(AbstractC2417h[] abstractC2417hArr, boolean[] zArr, AbstractC2249n0[] abstractC2249n0Arr) {
        for (int i = 0; i < abstractC2417hArr.length; i++) {
            if (abstractC2417hArr[i] == null || !zArr[i]) {
                if (abstractC2249n0Arr[i] instanceof C2286h) {
                    ((C2286h) abstractC2249n0Arr[i]).m18214P(this);
                } else if (abstractC2249n0Arr[i] instanceof C2286h.C2287a) {
                    ((C2286h.C2287a) abstractC2249n0Arr[i]).m18201c();
                }
                abstractC2249n0Arr[i] = null;
            }
        }
    }

    /* renamed from: J */
    private void m12200J(AbstractC2417h[] abstractC2417hArr, AbstractC2249n0[] abstractC2249n0Arr, int[] iArr) {
        for (int i = 0; i < abstractC2417hArr.length; i++) {
            if ((abstractC2249n0Arr[i] instanceof C2267t) || (abstractC2249n0Arr[i] instanceof C2286h.C2287a)) {
                int m12209A = m12209A(i, iArr);
                if (!(m12209A == -1 ? abstractC2249n0Arr[i] instanceof C2267t : (abstractC2249n0Arr[i] instanceof C2286h.C2287a) && ((C2286h.C2287a) abstractC2249n0Arr[i]).f9724a == abstractC2249n0Arr[m12209A])) {
                    if (abstractC2249n0Arr[i] instanceof C2286h.C2287a) {
                        ((C2286h.C2287a) abstractC2249n0Arr[i]).m18201c();
                    }
                    abstractC2249n0Arr[i] = null;
                }
            }
        }
    }

    /* renamed from: K */
    private void m12199K(AbstractC2417h[] abstractC2417hArr, AbstractC2249n0[] abstractC2249n0Arr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < abstractC2417hArr.length; i++) {
            AbstractC2417h abstractC2417h = abstractC2417hArr[i];
            if (abstractC2417h != null) {
                if (abstractC2249n0Arr[i] == null) {
                    zArr[i] = true;
                    C4269a c4269a = this.f15978l[iArr[i]];
                    int i2 = c4269a.f15993c;
                    if (i2 == 0) {
                        abstractC2249n0Arr[i] = m12194o(c4269a, abstractC2417h, j);
                    } else if (i2 == 2) {
                        abstractC2249n0Arr[i] = new C4277j(this.f15990x.get(c4269a.f15994d), abstractC2417h.mo17669a().m18264l(0), this.f15988v.f16056d);
                    }
                } else if (abstractC2249n0Arr[i] instanceof C2286h) {
                    ((AbstractC4265c) ((C2286h) abstractC2249n0Arr[i]).m18226D()).mo12182b(abstractC2417h);
                }
            }
        }
        for (int i3 = 0; i3 < abstractC2417hArr.length; i3++) {
            if (abstractC2249n0Arr[i3] == null && abstractC2417hArr[i3] != null) {
                C4269a c4269a2 = this.f15978l[iArr[i3]];
                if (c4269a2.f15993c == 1) {
                    int m12209A = m12209A(i3, iArr);
                    if (m12209A == -1) {
                        abstractC2249n0Arr[i3] = new C2267t();
                    } else {
                        abstractC2249n0Arr[i3] = ((C2286h) abstractC2249n0Arr[m12209A]).m18211S(j, c4269a2.f15992b);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    private static void m12196f(List<C4287e> list, C2262r0[] c2262r0Arr, C4269a[] c4269aArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            c2262r0Arr[i] = new C2262r0(new C2521v0.C2523b().m17024S(list.get(i2).m12057a()).m17007e0("application/x-emsg").m17038E());
            c4269aArr[i] = C4269a.m12185c(i2);
            i2++;
            i++;
        }
    }

    /* renamed from: l */
    private static int m12195l(AbstractC1847y abstractC1847y, List<C4282a> list, int[][] iArr, int i, boolean[] zArr, C2521v0[][] c2521v0Arr, C2262r0[] c2262r0Arr, C4269a[] c4269aArr) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(list.get(i6).f16049c);
            }
            int size = arrayList.size();
            C2521v0[] c2521v0Arr2 = new C2521v0[size];
            for (int i7 = 0; i7 < size; i7++) {
                C2521v0 c2521v0 = ((AbstractC4291i) arrayList.get(i7)).f16101b;
                c2521v0Arr2[i7] = c2521v0.m17050C(abstractC1847y.mo19614b(c2521v0));
            }
            C4282a c4282a = list.get(iArr2[0]);
            int i8 = i5 + 1;
            if (zArr[i4]) {
                i2 = i8 + 1;
            } else {
                i2 = i8;
                i8 = -1;
            }
            if (c2521v0Arr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            c2262r0Arr[i5] = new C2262r0(c2521v0Arr2);
            c4269aArr[i5] = C4269a.m12184d(c4282a.f16048b, iArr2, i5, i8, i2);
            if (i8 != -1) {
                C2521v0.C2523b c2523b = new C2521v0.C2523b();
                int i9 = c4282a.f16047a;
                StringBuilder sb = new StringBuilder(16);
                sb.append(i9);
                sb.append(":emsg");
                c2262r0Arr[i8] = new C2262r0(c2523b.m17024S(sb.toString()).m17007e0("application/x-emsg").m17038E());
                c4269aArr[i8] = C4269a.m12186b(iArr2, i5);
            }
            if (i2 != -1) {
                c2262r0Arr[i2] = new C2262r0(c2521v0Arr[i4]);
                c4269aArr[i2] = C4269a.m12187a(iArr2, i5);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    /* renamed from: o */
    private C2286h<AbstractC4265c> m12194o(C4269a c4269a, AbstractC2417h abstractC2417h, long j) {
        C2262r0 c2262r0;
        int i;
        C2262r0 c2262r02;
        int i2;
        int i3 = c4269a.f15996f;
        boolean z = i3 != -1;
        C4278k.C4281c c4281c = null;
        if (z) {
            c2262r0 = this.f15977k.m18258l(i3);
            i = 1;
        } else {
            c2262r0 = null;
            i = 0;
        }
        int i4 = c4269a.f15997g;
        boolean z2 = i4 != -1;
        if (z2) {
            c2262r02 = this.f15977k.m18258l(i4);
            i += c2262r02.f9628a;
        } else {
            c2262r02 = null;
        }
        C2521v0[] c2521v0Arr = new C2521v0[i];
        int[] iArr = new int[i];
        if (z) {
            c2521v0Arr[0] = c2262r0.m18264l(0);
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z2) {
            for (int i5 = 0; i5 < c2262r02.f9628a; i5++) {
                c2521v0Arr[i2] = c2262r02.m18264l(i5);
                iArr[i2] = 3;
                arrayList.add(c2521v0Arr[i2]);
                i2++;
            }
        }
        if (this.f15988v.f16056d && z) {
            c4281c = this.f15980n.m12147k();
        }
        C4278k.C4281c c4281c2 = c4281c;
        C2286h<AbstractC4265c> c2286h = new C2286h<>(c4269a.f15992b, iArr, c2521v0Arr, this.f15970d.mo12174a(this.f15975i, this.f15988v, this.f15989w, c4269a.f15991a, abstractC2417h, c4269a.f15992b, this.f15974h, z, arrayList, c4281c2, this.f15971e), this, this.f15976j, j, this.f15972f, this.f15983q, this.f15973g, this.f15982p);
        synchronized (this) {
            this.f15981o.put(c2286h, c4281c2);
        }
        return c2286h;
    }

    /* renamed from: t */
    private static Pair<C2265s0, C4269a[]> m12193t(AbstractC1847y abstractC1847y, List<C4282a> list, List<C4287e> list2) {
        int[][] m12188z = m12188z(list);
        int length = m12188z.length;
        boolean[] zArr = new boolean[length];
        C2521v0[][] c2521v0Arr = new C2521v0[length];
        int m12206D = m12206D(length, list, m12188z, zArr, c2521v0Arr) + length + list2.size();
        C2262r0[] c2262r0Arr = new C2262r0[m12206D];
        C4269a[] c4269aArr = new C4269a[m12206D];
        m12196f(list2, c2262r0Arr, c4269aArr, m12195l(abstractC1847y, list, m12188z, length, zArr, c2521v0Arr, c2262r0Arr, c4269aArr));
        return Pair.create(new C2265s0(c2262r0Arr), c4269aArr);
    }

    /* renamed from: v */
    private static C4286d m12192v(List<C4286d> list) {
        return m12191w(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    /* renamed from: w */
    private static C4286d m12191w(List<C4286d> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            C4286d c4286d = list.get(i);
            if (str.equals(c4286d.f16078a)) {
                return c4286d;
            }
        }
        return null;
    }

    /* renamed from: x */
    private static C4286d m12190x(List<C4286d> list) {
        return m12191w(list, "http://dashif.org/guidelines/trickmode");
    }

    /* renamed from: y */
    private static C2521v0[] m12189y(List<C4282a> list, int[] iArr) {
        C2521v0 m17038E;
        Pattern pattern;
        for (int i : iArr) {
            C4282a c4282a = list.get(i);
            List<C4286d> list2 = list.get(i).f16050d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                C4286d c4286d = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(c4286d.f16078a)) {
                    C2521v0.C2523b m17007e0 = new C2521v0.C2523b().m17007e0("application/cea-608");
                    int i3 = c4282a.f16047a;
                    StringBuilder sb = new StringBuilder(18);
                    sb.append(i3);
                    sb.append(":cea608");
                    m17038E = m17007e0.m17024S(sb.toString()).m17038E();
                    pattern = f15967a;
                } else if ("urn:scte:dash:cc:cea-708:2015".equals(c4286d.f16078a)) {
                    C2521v0.C2523b m17007e02 = new C2521v0.C2523b().m17007e0("application/cea-708");
                    int i4 = c4282a.f16047a;
                    StringBuilder sb2 = new StringBuilder(18);
                    sb2.append(i4);
                    sb2.append(":cea708");
                    m17038E = m17007e02.m17024S(sb2.toString()).m17038E();
                    pattern = f15968b;
                }
                return m12203G(c4286d, pattern, m17038E);
            }
        }
        return new C2521v0[0];
    }

    /* renamed from: z */
    private static int[][] m12188z(List<C4282a> list) {
        int i;
        C4286d m12192v;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i2 = 0; i2 < size; i2++) {
            sparseIntArray.put(list.get(i2).f16047a, i2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i2));
            arrayList.add(arrayList2);
            sparseArray.put(i2, arrayList2);
        }
        for (int i3 = 0; i3 < size; i3++) {
            C4282a c4282a = list.get(i3);
            C4286d m12190x = m12190x(c4282a.f16051e);
            if (m12190x == null) {
                m12190x = m12190x(c4282a.f16052f);
            }
            if (m12190x == null || (i = sparseIntArray.get(Integer.parseInt(m12190x.f16079b), -1)) == -1) {
                i = i3;
            }
            if (i == i3 && (m12192v = m12192v(c4282a.f16052f)) != null) {
                for (String str : C2476p0.m17428N0(m12192v.f16079b, ",")) {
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
            iArr[i5] = C2764c.m16101h((Collection) arrayList.get(i5));
            Arrays.sort(iArr[i5]);
        }
        return iArr;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0.AbstractC2254a
    /* renamed from: F */
    public void mo11717i(C2286h<AbstractC4265c> c2286h) {
        this.f15984r.mo11717i(this);
    }

    /* renamed from: H */
    public void m12202H() {
        this.f15980n.m12143o();
        for (C2286h<AbstractC4265c> c2286h : this.f15985s) {
            c2286h.m18214P(this);
        }
        this.f15984r = null;
    }

    /* renamed from: L */
    public void m12198L(C4283b c4283b, int i) {
        C4277j[] c4277jArr;
        this.f15988v = c4283b;
        this.f15989w = i;
        this.f15980n.m12141q(c4283b);
        C2286h<AbstractC4265c>[] c2286hArr = this.f15985s;
        if (c2286hArr != null) {
            for (C2286h<AbstractC4265c> c2286h : c2286hArr) {
                c2286h.m18226D().mo12181g(c4283b, i);
            }
            this.f15984r.mo11717i(this);
        }
        this.f15990x = c4283b.m12128d(i).f16089d;
        for (C4277j c4277j : this.f15986t) {
            Iterator<C4287e> it = this.f15990x.iterator();
            while (true) {
                if (it.hasNext()) {
                    C4287e next = it.next();
                    if (next.m12057a().equals(c4277j.m12160b())) {
                        boolean z = true;
                        int m12127e = c4283b.m12127e() - 1;
                        if (!c4283b.f16056d || i != m12127e) {
                            z = false;
                        }
                        c4277j.m12158d(next, z);
                    }
                }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.C2286h.AbstractC2288b
    /* renamed from: a */
    public synchronized void mo12197a(C2286h<AbstractC4265c> c2286h) {
        C4278k.C4281c remove = this.f15981o.remove(c2286h);
        if (remove != null) {
            remove.m12131n();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public long mo11724b() {
        return this.f15987u.mo11724b();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        return this.f15987u.mo11723c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        return this.f15987u.mo11722d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: e */
    public long mo11721e(long j, C2524v1 c2524v1) {
        C2286h<AbstractC4265c>[] c2286hArr;
        for (C2286h<AbstractC4265c> c2286h : this.f15985s) {
            if (c2286h.f9701a == 2) {
                return c2286h.m18210e(j, c2524v1);
            }
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public long mo11719g() {
        return this.f15987u.mo11719g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public void mo11718h(long j) {
        this.f15987u.mo11718h(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: m */
    public void mo11715m() {
        this.f15975i.mo11208a();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: n */
    public long mo11714n(long j) {
        for (C2286h<AbstractC4265c> c2286h : this.f15985s) {
            c2286h.m18212R(j);
        }
        for (C4277j c4277j : this.f15986t) {
            c4277j.m12159c(j);
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: p */
    public long mo11712p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: q */
    public void mo11711q(AbstractC2209b0.AbstractC2210a abstractC2210a, long j) {
        this.f15984r = abstractC2210a;
        abstractC2210a.mo17103k(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: r */
    public long mo11710r(AbstractC2417h[] abstractC2417hArr, boolean[] zArr, AbstractC2249n0[] abstractC2249n0Arr, boolean[] zArr2, long j) {
        int[] m12208B = m12208B(abstractC2417hArr);
        m12201I(abstractC2417hArr, zArr, abstractC2249n0Arr);
        m12200J(abstractC2417hArr, abstractC2249n0Arr, m12208B);
        m12199K(abstractC2417hArr, abstractC2249n0Arr, zArr2, j, m12208B);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC2249n0 abstractC2249n0 : abstractC2249n0Arr) {
            if (abstractC2249n0 instanceof C2286h) {
                arrayList.add((C2286h) abstractC2249n0);
            } else if (abstractC2249n0 instanceof C4277j) {
                arrayList2.add((C4277j) abstractC2249n0);
            }
        }
        C2286h<AbstractC4265c>[] m12205E = m12205E(arrayList.size());
        this.f15985s = m12205E;
        arrayList.toArray(m12205E);
        C4277j[] c4277jArr = new C4277j[arrayList2.size()];
        this.f15986t = c4277jArr;
        arrayList2.toArray(c4277jArr);
        this.f15987u = this.f15979m.mo18266a(this.f15985s);
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: s */
    public C2265s0 mo11709s() {
        return this.f15977k;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: u */
    public void mo11707u(long j, boolean z) {
        for (C2286h<AbstractC4265c> c2286h : this.f15985s) {
            c2286h.m18208u(j, z);
        }
    }
}
