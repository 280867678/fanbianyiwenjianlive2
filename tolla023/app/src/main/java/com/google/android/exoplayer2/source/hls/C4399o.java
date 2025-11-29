package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.hls.C4401q;
import com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k;
import com.google.android.exoplayer2.source.hls.p325v.C4419f;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2548v1;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2283q;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import p063c.p120j.p184b.p188d.C2788c;

/* renamed from: com.google.android.exoplayer2.source.hls.o */
/* loaded from: classes.dex */
public final class C4399o implements AbstractC2233b0, C4401q.AbstractC4403b, AbstractC4434k.AbstractC4436b {

    /* renamed from: a */
    private final AbstractC4395k f16419a;

    /* renamed from: b */
    private final AbstractC4434k f16420b;

    /* renamed from: c */
    private final AbstractC4394j f16421c;

    /* renamed from: d */
    private final AbstractC4612l0 f16422d;

    /* renamed from: e */
    private final AbstractC1871y f16423e;

    /* renamed from: f */
    private final AbstractC1867w.C1868a f16424f;

    /* renamed from: g */
    private final AbstractC4582e0 f16425g;

    /* renamed from: h */
    private final AbstractC2246g0.C2247a f16426h;

    /* renamed from: i */
    private final AbstractC4584f f16427i;

    /* renamed from: l */
    private final AbstractC2283q f16430l;

    /* renamed from: m */
    private final boolean f16431m;

    /* renamed from: n */
    private final int f16432n;

    /* renamed from: o */
    private final boolean f16433o;

    /* renamed from: p */
    private AbstractC2233b0.AbstractC2234a f16434p;

    /* renamed from: q */
    private int f16435q;

    /* renamed from: r */
    private C2289s0 f16436r;

    /* renamed from: v */
    private AbstractC2277o0 f16440v;

    /* renamed from: j */
    private final IdentityHashMap<AbstractC2273n0, Integer> f16428j = new IdentityHashMap<>();

    /* renamed from: k */
    private final C4411t f16429k = new C4411t();

    /* renamed from: s */
    private C4401q[] f16437s = new C4401q[0];

    /* renamed from: t */
    private C4401q[] f16438t = new C4401q[0];

    /* renamed from: u */
    private int[][] f16439u = new int[0];

    public C4399o(AbstractC4395k abstractC4395k, AbstractC4434k abstractC4434k, AbstractC4394j abstractC4394j, AbstractC4612l0 abstractC4612l0, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a, AbstractC4582e0 abstractC4582e0, AbstractC2246g0.C2247a c2247a, AbstractC4584f abstractC4584f, AbstractC2283q abstractC2283q, boolean z, int i, boolean z2) {
        this.f16419a = abstractC4395k;
        this.f16420b = abstractC4434k;
        this.f16421c = abstractC4394j;
        this.f16422d = abstractC4612l0;
        this.f16423e = abstractC1871y;
        this.f16424f = c1868a;
        this.f16425g = abstractC4582e0;
        this.f16426h = c2247a;
        this.f16427i = abstractC4584f;
        this.f16430l = abstractC2283q;
        this.f16431m = z;
        this.f16432n = i;
        this.f16433o = z2;
        this.f16440v = abstractC2283q.mo19273a(new AbstractC2277o0[0]);
    }

    /* renamed from: l */
    private void m12862l(long j, List<C4419f.C4420a> list, List<C4401q> list2, List<int[]> list3, Map<String, C1860t> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).f16568d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (C2500p0.m18408b(str, list.get(i2).f16568d)) {
                        C4419f.C4420a c4420a = list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(c4420a.f16565a);
                        arrayList2.add(c4420a.f16566b);
                        z &= C2500p0.m18446I(c4420a.f16566b.f10693i, 1) == 1;
                    }
                }
                C4401q m12859v = m12859v(1, (Uri[]) arrayList.toArray((Uri[]) C2500p0.m18392j(new Uri[0])), (C2545v0[]) arrayList2.toArray(new C2545v0[0]), null, Collections.emptyList(), map, j);
                list3.add(C2788c.m17108h(arrayList3));
                list2.add(m12859v);
                if (this.f16431m && z) {
                    m12859v.m12819c0(new C2286r0[]{new C2286r0((C2545v0[]) arrayList2.toArray(new C2545v0[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m12861o(C4419f c4419f, long j, List<C4401q> list, List<int[]> list2, Map<String, C1860t> map) {
        boolean z;
        boolean z2;
        int i;
        int size = c4419f.f16556f.size();
        int[] iArr = new int[size];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < c4419f.f16556f.size(); i4++) {
            C2545v0 c2545v0 = c4419f.f16556f.get(i4).f16570b;
            if (c2545v0.f10702r > 0 || C2500p0.m18444J(c2545v0.f10693i, 2) != null) {
                iArr[i4] = 2;
                i2++;
            } else if (C2500p0.m18444J(c2545v0.f10693i, 1) != null) {
                iArr[i4] = 1;
                i3++;
            } else {
                iArr[i4] = -1;
            }
        }
        if (i2 > 0) {
            size = i2;
            z = true;
        } else if (i3 < size) {
            size -= i3;
            z = false;
            z2 = true;
            Uri[] uriArr = new Uri[size];
            C2545v0[] c2545v0Arr = new C2545v0[size];
            int[] iArr2 = new int[size];
            int i5 = 0;
            for (i = 0; i < c4419f.f16556f.size(); i++) {
                if ((!z || iArr[i] == 2) && (!z2 || iArr[i] != 1)) {
                    C4419f.C4421b c4421b = c4419f.f16556f.get(i);
                    uriArr[i5] = c4421b.f16569a;
                    c2545v0Arr[i5] = c4421b.f16570b;
                    iArr2[i5] = i;
                    i5++;
                }
            }
            String str = c2545v0Arr[0].f10693i;
            int m18446I = C2500p0.m18446I(str, 2);
            int m18446I2 = C2500p0.m18446I(str, 1);
            boolean z3 = m18446I2 > 1 && m18446I <= 1 && m18446I2 + m18446I > 0;
            C4401q m12859v = m12859v(0, uriArr, c2545v0Arr, c4419f.f16561k, c4419f.f16562l, map, j);
            list.add(m12859v);
            list2.add(iArr2);
            if (this.f16431m || !z3) {
            }
            ArrayList arrayList = new ArrayList();
            if (m18446I > 0) {
                C2545v0[] c2545v0Arr2 = new C2545v0[size];
                for (int i6 = 0; i6 < size; i6++) {
                    c2545v0Arr2[i6] = m12856y(c2545v0Arr[i6]);
                }
                arrayList.add(new C2286r0(c2545v0Arr2));
                if (m18446I2 > 0 && (c4419f.f16561k != null || c4419f.f16558h.isEmpty())) {
                    arrayList.add(new C2286r0(m12858w(c2545v0Arr[0], c4419f.f16561k, false)));
                }
                List<C2545v0> list3 = c4419f.f16562l;
                if (list3 != null) {
                    for (int i7 = 0; i7 < list3.size(); i7++) {
                        arrayList.add(new C2286r0(list3.get(i7)));
                    }
                }
            } else {
                C2545v0[] c2545v0Arr3 = new C2545v0[size];
                for (int i8 = 0; i8 < size; i8++) {
                    c2545v0Arr3[i8] = m12858w(c2545v0Arr[i8], c4419f.f16561k, true);
                }
                arrayList.add(new C2286r0(c2545v0Arr3));
            }
            C2286r0 c2286r0 = new C2286r0(new C2545v0.C2547b().m18031S("ID3").m18014e0("application/id3").m18045E());
            arrayList.add(c2286r0);
            m12859v.m12819c0((C2286r0[]) arrayList.toArray(new C2286r0[0]), 0, arrayList.indexOf(c2286r0));
            return;
        } else {
            z = false;
        }
        z2 = false;
        Uri[] uriArr2 = new Uri[size];
        C2545v0[] c2545v0Arr4 = new C2545v0[size];
        int[] iArr22 = new int[size];
        int i52 = 0;
        while (i < c4419f.f16556f.size()) {
        }
        String str2 = c2545v0Arr4[0].f10693i;
        int m18446I3 = C2500p0.m18446I(str2, 2);
        int m18446I22 = C2500p0.m18446I(str2, 1);
        if (m18446I22 > 1) {
        }
        C4401q m12859v2 = m12859v(0, uriArr2, c2545v0Arr4, c4419f.f16561k, c4419f.f16562l, map, j);
        list.add(m12859v2);
        list2.add(iArr22);
        if (this.f16431m) {
        }
    }

    /* renamed from: t */
    private void m12860t(long j) {
        C4419f c4419f = (C4419f) C2469f.m18567e(this.f16420b.mo12671e());
        Map<String, C1860t> m12857x = this.f16433o ? m12857x(c4419f.f16564n) : Collections.emptyMap();
        boolean z = !c4419f.f16556f.isEmpty();
        List<C4419f.C4420a> list = c4419f.f16558h;
        List<C4419f.C4420a> list2 = c4419f.f16559i;
        this.f16435q = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            m12861o(c4419f, j, arrayList, arrayList2, m12857x);
        }
        m12862l(j, list, arrayList, arrayList2, m12857x);
        int i = 0;
        while (i < list2.size()) {
            C4419f.C4420a c4420a = list2.get(i);
            int i2 = i;
            C4401q m12859v = m12859v(3, new Uri[]{c4420a.f16565a}, new C2545v0[]{c4420a.f16566b}, null, Collections.emptyList(), m12857x, j);
            arrayList2.add(new int[]{i2});
            arrayList.add(m12859v);
            m12859v.m12819c0(new C2286r0[]{new C2286r0(c4420a.f16566b)}, 0, new int[0]);
            i = i2 + 1;
        }
        this.f16437s = (C4401q[]) arrayList.toArray(new C4401q[0]);
        this.f16439u = (int[][]) arrayList2.toArray(new int[0]);
        C4401q[] c4401qArr = this.f16437s;
        this.f16435q = c4401qArr.length;
        c4401qArr[0].m12808l0(true);
        for (C4401q c4401q : this.f16437s) {
            c4401q.m12795z();
        }
        this.f16438t = this.f16437s;
    }

    /* renamed from: v */
    private C4401q m12859v(int i, Uri[] uriArr, C2545v0[] c2545v0Arr, C2545v0 c2545v0, List<C2545v0> list, Map<String, C1860t> map, long j) {
        return new C4401q(i, this, new C4388i(this.f16419a, this.f16420b, uriArr, c2545v0Arr, this.f16421c, this.f16422d, this.f16429k, list), map, this.f16427i, j, c2545v0, this.f16423e, this.f16424f, this.f16425g, this.f16426h, this.f16432n);
    }

    /* renamed from: w */
    private static C2545v0 m12858w(C2545v0 c2545v0, C2545v0 c2545v02, boolean z) {
        String str;
        C2134a c2134a;
        int i;
        int i2;
        int i3;
        String str2;
        String str3;
        int i4 = -1;
        if (c2545v02 != null) {
            str2 = c2545v02.f10693i;
            c2134a = c2545v02.f10694j;
            int i5 = c2545v02.f10709y;
            i2 = c2545v02.f10688d;
            int i6 = c2545v02.f10689e;
            String str4 = c2545v02.f10687c;
            str3 = c2545v02.f10686b;
            i3 = i5;
            i = i6;
            str = str4;
        } else {
            String m18444J = C2500p0.m18444J(c2545v0.f10693i, 1);
            C2134a c2134a2 = c2545v0.f10694j;
            if (z) {
                int i7 = c2545v0.f10709y;
                int i8 = c2545v0.f10688d;
                int i9 = c2545v0.f10689e;
                str = c2545v0.f10687c;
                str2 = m18444J;
                str3 = c2545v0.f10686b;
                i3 = i7;
                i2 = i8;
                c2134a = c2134a2;
                i = i9;
            } else {
                str = null;
                c2134a = c2134a2;
                i = 0;
                i2 = 0;
                i3 = -1;
                str2 = m18444J;
                str3 = null;
            }
        }
        String m18288g = C2512x.m18288g(str2);
        int i10 = z ? c2545v0.f10690f : -1;
        if (z) {
            i4 = c2545v0.f10691g;
        }
        return new C2545v0.C2547b().m18031S(c2545v0.f10685a).m18029U(str3).m18039K(c2545v0.f10695k).m18014e0(m18288g).m18041I(str2).m18026X(c2134a).m18043G(i10).m18024Z(i4).m18042H(i3).m18010g0(i2).m18018c0(i).m18028V(str).m18045E();
    }

    /* renamed from: x */
    private static Map<String, C1860t> m12857x(List<C1860t> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap hashMap = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            C1860t c1860t = list.get(i);
            String str = c1860t.f7946c;
            i++;
            int i2 = i;
            while (i2 < arrayList.size()) {
                C1860t c1860t2 = (C1860t) arrayList.get(i2);
                if (TextUtils.equals(c1860t2.f7946c, str)) {
                    c1860t = c1860t.m20662G(c1860t2);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            hashMap.put(str, c1860t);
        }
        return hashMap;
    }

    /* renamed from: y */
    private static C2545v0 m12856y(C2545v0 c2545v0) {
        String m18444J = C2500p0.m18444J(c2545v0.f10693i, 2);
        return new C2545v0.C2547b().m18031S(c2545v0.f10685a).m18029U(c2545v0.f10686b).m18039K(c2545v0.f10695k).m18014e0(C2512x.m18288g(m18444J)).m18041I(m18444J).m18026X(c2545v0.f10694j).m18043G(c2545v0.f10690f).m18024Z(c2545v0.f10691g).m18004j0(c2545v0.f10701q).m18033Q(c2545v0.f10702r).m18034P(c2545v0.f10703s).m18010g0(c2545v0.f10688d).m18018c0(c2545v0.f10689e).m18045E();
    }

    /* renamed from: A */
    public void m12863A() {
        this.f16420b.mo12674b(this);
        for (C4401q c4401q : this.f16437s) {
            c4401q.m12817e0();
        }
        this.f16434p = null;
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k.AbstractC4436b
    /* renamed from: a */
    public void mo12664a() {
        for (C4401q c4401q : this.f16437s) {
            c4401q.m12821a0();
        }
        this.f16434p.mo12627i(this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: b */
    public long mo12634b() {
        return this.f16440v.mo12634b();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: c */
    public boolean mo12633c(long j) {
        if (this.f16436r == null) {
            for (C4401q c4401q : this.f16437s) {
                c4401q.m12795z();
            }
            return false;
        }
        return this.f16440v.mo12633c(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: d */
    public boolean mo12632d() {
        return this.f16440v.mo12632d();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: e */
    public long mo12631e(long j, C2548v1 c2548v1) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k.AbstractC4436b
    /* renamed from: f */
    public boolean mo12663f(Uri uri, long j) {
        boolean z = true;
        for (C4401q c4401q : this.f16437s) {
            z &= c4401q.m12823Z(uri, j);
        }
        this.f16434p.mo12627i(this);
        return z;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: g */
    public long mo12629g() {
        return this.f16440v.mo12629g();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: h */
    public void mo12628h(long j) {
        this.f16440v.mo12628h(j);
    }

    @Override // com.google.android.exoplayer2.source.hls.C4401q.AbstractC4403b
    /* renamed from: j */
    public void mo12794j(Uri uri) {
        this.f16420b.mo12668h(uri);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: m */
    public void mo12625m() {
        for (C4401q c4401q : this.f16437s) {
            c4401q.m12807m();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: n */
    public long mo12624n(long j) {
        C4401q[] c4401qArr = this.f16438t;
        if (c4401qArr.length > 0) {
            boolean m12813h0 = c4401qArr[0].m12813h0(j, false);
            int i = 1;
            while (true) {
                C4401q[] c4401qArr2 = this.f16438t;
                if (i >= c4401qArr2.length) {
                    break;
                }
                c4401qArr2[i].m12813h0(j, m12813h0);
                i++;
            }
            if (m12813h0) {
                this.f16429k.m12773b();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.C4401q.AbstractC4403b
    public void onPrepared() {
        C4401q[] c4401qArr;
        int i = this.f16435q - 1;
        this.f16435q = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (C4401q c4401q : this.f16437s) {
            i2 += c4401q.m12801s().f9668b;
        }
        C2286r0[] c2286r0Arr = new C2286r0[i2];
        int i3 = 0;
        for (C4401q c4401q2 : this.f16437s) {
            int i4 = c4401q2.m12801s().f9668b;
            int i5 = 0;
            while (i5 < i4) {
                c2286r0Arr[i3] = c4401q2.m12801s().m19265n(i5);
                i5++;
                i3++;
            }
        }
        this.f16436r = new C2289s0(c2286r0Arr);
        this.f16434p.mo18110k(this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: p */
    public long mo12622p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: q */
    public void mo12621q(AbstractC2233b0.AbstractC2234a abstractC2234a, long j) {
        this.f16434p = abstractC2234a;
        this.f16420b.mo12667i(this);
        m12860t(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: r */
    public long mo12620r(AbstractC2441h[] abstractC2441hArr, boolean[] zArr, AbstractC2273n0[] abstractC2273n0Arr, boolean[] zArr2, long j) {
        AbstractC2273n0[] abstractC2273n0Arr2 = abstractC2273n0Arr;
        int[] iArr = new int[abstractC2441hArr.length];
        int[] iArr2 = new int[abstractC2441hArr.length];
        for (int i = 0; i < abstractC2441hArr.length; i++) {
            iArr[i] = abstractC2273n0Arr2[i] == null ? -1 : this.f16428j.get(abstractC2273n0Arr2[i]).intValue();
            iArr2[i] = -1;
            if (abstractC2441hArr[i] != null) {
                C2286r0 mo18676a = abstractC2441hArr[i].mo18676a();
                int i2 = 0;
                while (true) {
                    C4401q[] c4401qArr = this.f16437s;
                    if (i2 >= c4401qArr.length) {
                        break;
                    } else if (c4401qArr[i2].m12801s().m19267C(mo18676a) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f16428j.clear();
        int length = abstractC2441hArr.length;
        AbstractC2273n0[] abstractC2273n0Arr3 = new AbstractC2273n0[length];
        AbstractC2273n0[] abstractC2273n0Arr4 = new AbstractC2273n0[abstractC2441hArr.length];
        AbstractC2441h[] abstractC2441hArr2 = new AbstractC2441h[abstractC2441hArr.length];
        C4401q[] c4401qArr2 = new C4401q[this.f16437s.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i4 < this.f16437s.length) {
            for (int i5 = 0; i5 < abstractC2441hArr.length; i5++) {
                AbstractC2441h abstractC2441h = null;
                abstractC2273n0Arr4[i5] = iArr[i5] == i4 ? abstractC2273n0Arr2[i5] : null;
                if (iArr2[i5] == i4) {
                    abstractC2441h = abstractC2441hArr[i5];
                }
                abstractC2441hArr2[i5] = abstractC2441h;
            }
            C4401q c4401q = this.f16437s[i4];
            int i6 = i3;
            int i7 = length;
            int i8 = i4;
            AbstractC2441h[] abstractC2441hArr3 = abstractC2441hArr2;
            C4401q[] c4401qArr3 = c4401qArr2;
            boolean m12811i0 = c4401q.m12811i0(abstractC2441hArr2, zArr, abstractC2273n0Arr4, zArr2, j, z);
            int i9 = 0;
            boolean z2 = false;
            while (true) {
                boolean z3 = true;
                if (i9 >= abstractC2441hArr.length) {
                    break;
                }
                AbstractC2273n0 abstractC2273n0 = abstractC2273n0Arr4[i9];
                if (iArr2[i9] == i8) {
                    C2469f.m18567e(abstractC2273n0);
                    abstractC2273n0Arr3[i9] = abstractC2273n0;
                    this.f16428j.put(abstractC2273n0, Integer.valueOf(i8));
                    z2 = true;
                } else if (iArr[i9] == i8) {
                    if (abstractC2273n0 != null) {
                        z3 = false;
                    }
                    C2469f.m18566f(z3);
                }
                i9++;
            }
            if (z2) {
                c4401qArr3[i6] = c4401q;
                i3 = i6 + 1;
                if (i6 == 0) {
                    c4401q.m12808l0(true);
                    if (!m12811i0) {
                        C4401q[] c4401qArr4 = this.f16438t;
                        if (c4401qArr4.length != 0) {
                            if (c4401q == c4401qArr4[0]) {
                            }
                            this.f16429k.m12773b();
                            z = true;
                        }
                    }
                    this.f16429k.m12773b();
                    z = true;
                } else {
                    c4401q.m12808l0(false);
                }
            } else {
                i3 = i6;
            }
            i4 = i8 + 1;
            c4401qArr2 = c4401qArr3;
            length = i7;
            abstractC2441hArr2 = abstractC2441hArr3;
            abstractC2273n0Arr2 = abstractC2273n0Arr;
        }
        System.arraycopy(abstractC2273n0Arr3, 0, abstractC2273n0Arr2, 0, length);
        C4401q[] c4401qArr5 = (C4401q[]) C2500p0.m18459B0(c4401qArr2, i3);
        this.f16438t = c4401qArr5;
        this.f16440v = this.f16430l.mo19273a(c4401qArr5);
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: s */
    public C2289s0 mo12619s() {
        return (C2289s0) C2469f.m18567e(this.f16436r);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: u */
    public void mo12617u(long j, boolean z) {
        for (C4401q c4401q : this.f16438t) {
            c4401q.m12800u(j, z);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0.AbstractC2278a
    /* renamed from: z */
    public void mo12627i(C4401q c4401q) {
        this.f16434p.mo12627i(this);
    }
}
