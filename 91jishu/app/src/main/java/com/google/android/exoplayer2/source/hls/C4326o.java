package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.hls.C4328q;
import com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k;
import com.google.android.exoplayer2.source.hls.p320v.C4346f;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2259q;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import p063c.p118i.p182b.p186d.C2764c;

/* renamed from: com.google.android.exoplayer2.source.hls.o */
/* loaded from: classes.dex */
public final class C4326o implements AbstractC2209b0, C4328q.AbstractC4330b, AbstractC4361k.AbstractC4363b {

    /* renamed from: a */
    private final AbstractC4322k f16246a;

    /* renamed from: b */
    private final AbstractC4361k f16247b;

    /* renamed from: c */
    private final AbstractC4321j f16248c;

    /* renamed from: d */
    private final AbstractC4539l0 f16249d;

    /* renamed from: e */
    private final AbstractC1847y f16250e;

    /* renamed from: f */
    private final AbstractC1843w.C1844a f16251f;

    /* renamed from: g */
    private final AbstractC4509e0 f16252g;

    /* renamed from: h */
    private final AbstractC2222g0.C2223a f16253h;

    /* renamed from: i */
    private final AbstractC4511f f16254i;

    /* renamed from: l */
    private final AbstractC2259q f16257l;

    /* renamed from: m */
    private final boolean f16258m;

    /* renamed from: n */
    private final int f16259n;

    /* renamed from: o */
    private final boolean f16260o;

    /* renamed from: p */
    private AbstractC2209b0.AbstractC2210a f16261p;

    /* renamed from: q */
    private int f16262q;

    /* renamed from: r */
    private C2265s0 f16263r;

    /* renamed from: v */
    private AbstractC2253o0 f16267v;

    /* renamed from: j */
    private final IdentityHashMap<AbstractC2249n0, Integer> f16255j = new IdentityHashMap<>();

    /* renamed from: k */
    private final C4338t f16256k = new C4338t();

    /* renamed from: s */
    private C4328q[] f16264s = new C4328q[0];

    /* renamed from: t */
    private C4328q[] f16265t = new C4328q[0];

    /* renamed from: u */
    private int[][] f16266u = new int[0];

    public C4326o(AbstractC4322k abstractC4322k, AbstractC4361k abstractC4361k, AbstractC4321j abstractC4321j, AbstractC4539l0 abstractC4539l0, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a, AbstractC4509e0 abstractC4509e0, AbstractC2222g0.C2223a c2223a, AbstractC4511f abstractC4511f, AbstractC2259q abstractC2259q, boolean z, int i, boolean z2) {
        this.f16246a = abstractC4322k;
        this.f16247b = abstractC4361k;
        this.f16248c = abstractC4321j;
        this.f16249d = abstractC4539l0;
        this.f16250e = abstractC1847y;
        this.f16251f = c1844a;
        this.f16252g = abstractC4509e0;
        this.f16253h = c2223a;
        this.f16254i = abstractC4511f;
        this.f16257l = abstractC2259q;
        this.f16258m = z;
        this.f16259n = i;
        this.f16260o = z2;
        this.f16267v = abstractC2259q.mo18266a(new AbstractC2253o0[0]);
    }

    /* renamed from: l */
    private void m11952l(long j, List<C4346f.C4347a> list, List<C4328q> list2, List<int[]> list3, Map<String, C1836t> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).f16395d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (C2476p0.m17401b(str, list.get(i2).f16395d)) {
                        C4346f.C4347a c4347a = list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(c4347a.f16392a);
                        arrayList2.add(c4347a.f16393b);
                        z &= C2476p0.m17439I(c4347a.f16393b.f10665i, 1) == 1;
                    }
                }
                C4328q m11949v = m11949v(1, (Uri[]) arrayList.toArray((Uri[]) C2476p0.m17385j(new Uri[0])), (C2521v0[]) arrayList2.toArray(new C2521v0[0]), null, Collections.emptyList(), map, j);
                list3.add(C2764c.m16101h(arrayList3));
                list2.add(m11949v);
                if (this.f16258m && z) {
                    m11949v.m11909c0(new C2262r0[]{new C2262r0((C2521v0[]) arrayList2.toArray(new C2521v0[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11951o(C4346f c4346f, long j, List<C4328q> list, List<int[]> list2, Map<String, C1836t> map) {
        boolean z;
        boolean z2;
        int i;
        int size = c4346f.f16383f.size();
        int[] iArr = new int[size];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < c4346f.f16383f.size(); i4++) {
            C2521v0 c2521v0 = c4346f.f16383f.get(i4).f16397b;
            if (c2521v0.f10674r > 0 || C2476p0.m17437J(c2521v0.f10665i, 2) != null) {
                iArr[i4] = 2;
                i2++;
            } else if (C2476p0.m17437J(c2521v0.f10665i, 1) != null) {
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
            C2521v0[] c2521v0Arr = new C2521v0[size];
            int[] iArr2 = new int[size];
            int i5 = 0;
            for (i = 0; i < c4346f.f16383f.size(); i++) {
                if ((!z || iArr[i] == 2) && (!z2 || iArr[i] != 1)) {
                    C4346f.C4348b c4348b = c4346f.f16383f.get(i);
                    uriArr[i5] = c4348b.f16396a;
                    c2521v0Arr[i5] = c4348b.f16397b;
                    iArr2[i5] = i;
                    i5++;
                }
            }
            String str = c2521v0Arr[0].f10665i;
            int m17439I = C2476p0.m17439I(str, 2);
            int m17439I2 = C2476p0.m17439I(str, 1);
            boolean z3 = m17439I2 > 1 && m17439I <= 1 && m17439I2 + m17439I > 0;
            C4328q m11949v = m11949v(0, uriArr, c2521v0Arr, c4346f.f16388k, c4346f.f16389l, map, j);
            list.add(m11949v);
            list2.add(iArr2);
            if (this.f16258m || !z3) {
            }
            ArrayList arrayList = new ArrayList();
            if (m17439I > 0) {
                C2521v0[] c2521v0Arr2 = new C2521v0[size];
                for (int i6 = 0; i6 < size; i6++) {
                    c2521v0Arr2[i6] = m11946y(c2521v0Arr[i6]);
                }
                arrayList.add(new C2262r0(c2521v0Arr2));
                if (m17439I2 > 0 && (c4346f.f16388k != null || c4346f.f16385h.isEmpty())) {
                    arrayList.add(new C2262r0(m11948w(c2521v0Arr[0], c4346f.f16388k, false)));
                }
                List<C2521v0> list3 = c4346f.f16389l;
                if (list3 != null) {
                    for (int i7 = 0; i7 < list3.size(); i7++) {
                        arrayList.add(new C2262r0(list3.get(i7)));
                    }
                }
            } else {
                C2521v0[] c2521v0Arr3 = new C2521v0[size];
                for (int i8 = 0; i8 < size; i8++) {
                    c2521v0Arr3[i8] = m11948w(c2521v0Arr[i8], c4346f.f16388k, true);
                }
                arrayList.add(new C2262r0(c2521v0Arr3));
            }
            C2262r0 c2262r0 = new C2262r0(new C2521v0.C2523b().m17024S("ID3").m17007e0("application/id3").m17038E());
            arrayList.add(c2262r0);
            m11949v.m11909c0((C2262r0[]) arrayList.toArray(new C2262r0[0]), 0, arrayList.indexOf(c2262r0));
            return;
        } else {
            z = false;
        }
        z2 = false;
        Uri[] uriArr2 = new Uri[size];
        C2521v0[] c2521v0Arr4 = new C2521v0[size];
        int[] iArr22 = new int[size];
        int i52 = 0;
        while (i < c4346f.f16383f.size()) {
        }
        String str2 = c2521v0Arr4[0].f10665i;
        int m17439I3 = C2476p0.m17439I(str2, 2);
        int m17439I22 = C2476p0.m17439I(str2, 1);
        if (m17439I22 > 1) {
        }
        C4328q m11949v2 = m11949v(0, uriArr2, c2521v0Arr4, c4346f.f16388k, c4346f.f16389l, map, j);
        list.add(m11949v2);
        list2.add(iArr22);
        if (this.f16258m) {
        }
    }

    /* renamed from: t */
    private void m11950t(long j) {
        C4346f c4346f = (C4346f) C2445f.m17560e(this.f16247b.mo11761e());
        Map<String, C1836t> m11947x = this.f16260o ? m11947x(c4346f.f16391n) : Collections.emptyMap();
        boolean z = !c4346f.f16383f.isEmpty();
        List<C4346f.C4347a> list = c4346f.f16385h;
        List<C4346f.C4347a> list2 = c4346f.f16386i;
        this.f16262q = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            m11951o(c4346f, j, arrayList, arrayList2, m11947x);
        }
        m11952l(j, list, arrayList, arrayList2, m11947x);
        int i = 0;
        while (i < list2.size()) {
            C4346f.C4347a c4347a = list2.get(i);
            int i2 = i;
            C4328q m11949v = m11949v(3, new Uri[]{c4347a.f16392a}, new C2521v0[]{c4347a.f16393b}, null, Collections.emptyList(), m11947x, j);
            arrayList2.add(new int[]{i2});
            arrayList.add(m11949v);
            m11949v.m11909c0(new C2262r0[]{new C2262r0(c4347a.f16393b)}, 0, new int[0]);
            i = i2 + 1;
        }
        this.f16264s = (C4328q[]) arrayList.toArray(new C4328q[0]);
        this.f16266u = (int[][]) arrayList2.toArray(new int[0]);
        C4328q[] c4328qArr = this.f16264s;
        this.f16262q = c4328qArr.length;
        c4328qArr[0].m11898l0(true);
        for (C4328q c4328q : this.f16264s) {
            c4328q.m11885z();
        }
        this.f16265t = this.f16264s;
    }

    /* renamed from: v */
    private C4328q m11949v(int i, Uri[] uriArr, C2521v0[] c2521v0Arr, C2521v0 c2521v0, List<C2521v0> list, Map<String, C1836t> map, long j) {
        return new C4328q(i, this, new C4315i(this.f16246a, this.f16247b, uriArr, c2521v0Arr, this.f16248c, this.f16249d, this.f16256k, list), map, this.f16254i, j, c2521v0, this.f16250e, this.f16251f, this.f16252g, this.f16253h, this.f16259n);
    }

    /* renamed from: w */
    private static C2521v0 m11948w(C2521v0 c2521v0, C2521v0 c2521v02, boolean z) {
        String str;
        C2110a c2110a;
        int i;
        int i2;
        int i3;
        String str2;
        String str3;
        int i4 = -1;
        if (c2521v02 != null) {
            str2 = c2521v02.f10665i;
            c2110a = c2521v02.f10666j;
            int i5 = c2521v02.f10681y;
            i2 = c2521v02.f10660d;
            int i6 = c2521v02.f10661e;
            String str4 = c2521v02.f10659c;
            str3 = c2521v02.f10658b;
            i3 = i5;
            i = i6;
            str = str4;
        } else {
            String m17437J = C2476p0.m17437J(c2521v0.f10665i, 1);
            C2110a c2110a2 = c2521v0.f10666j;
            if (z) {
                int i7 = c2521v0.f10681y;
                int i8 = c2521v0.f10660d;
                int i9 = c2521v0.f10661e;
                str = c2521v0.f10659c;
                str2 = m17437J;
                str3 = c2521v0.f10658b;
                i3 = i7;
                i2 = i8;
                c2110a = c2110a2;
                i = i9;
            } else {
                str = null;
                c2110a = c2110a2;
                i = 0;
                i2 = 0;
                i3 = -1;
                str2 = m17437J;
                str3 = null;
            }
        }
        String m17281g = C2488x.m17281g(str2);
        int i10 = z ? c2521v0.f10662f : -1;
        if (z) {
            i4 = c2521v0.f10663g;
        }
        return new C2521v0.C2523b().m17024S(c2521v0.f10657a).m17022U(str3).m17032K(c2521v0.f10667k).m17007e0(m17281g).m17034I(str2).m17019X(c2110a).m17036G(i10).m17017Z(i4).m17035H(i3).m17003g0(i2).m17011c0(i).m17021V(str).m17038E();
    }

    /* renamed from: x */
    private static Map<String, C1836t> m11947x(List<C1836t> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap hashMap = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            C1836t c1836t = list.get(i);
            String str = c1836t.f7918c;
            i++;
            int i2 = i;
            while (i2 < arrayList.size()) {
                C1836t c1836t2 = (C1836t) arrayList.get(i2);
                if (TextUtils.equals(c1836t2.f7918c, str)) {
                    c1836t = c1836t.m19655G(c1836t2);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            hashMap.put(str, c1836t);
        }
        return hashMap;
    }

    /* renamed from: y */
    private static C2521v0 m11946y(C2521v0 c2521v0) {
        String m17437J = C2476p0.m17437J(c2521v0.f10665i, 2);
        return new C2521v0.C2523b().m17024S(c2521v0.f10657a).m17022U(c2521v0.f10658b).m17032K(c2521v0.f10667k).m17007e0(C2488x.m17281g(m17437J)).m17034I(m17437J).m17019X(c2521v0.f10666j).m17036G(c2521v0.f10662f).m17017Z(c2521v0.f10663g).m16997j0(c2521v0.f10673q).m17026Q(c2521v0.f10674r).m17027P(c2521v0.f10675s).m17003g0(c2521v0.f10660d).m17011c0(c2521v0.f10661e).m17038E();
    }

    /* renamed from: A */
    public void m11953A() {
        this.f16247b.mo11764b(this);
        for (C4328q c4328q : this.f16264s) {
            c4328q.m11907e0();
        }
        this.f16261p = null;
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k.AbstractC4363b
    /* renamed from: a */
    public void mo11754a() {
        for (C4328q c4328q : this.f16264s) {
            c4328q.m11911a0();
        }
        this.f16261p.mo11717i(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public long mo11724b() {
        return this.f16267v.mo11724b();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        if (this.f16263r == null) {
            for (C4328q c4328q : this.f16264s) {
                c4328q.m11885z();
            }
            return false;
        }
        return this.f16267v.mo11723c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        return this.f16267v.mo11722d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: e */
    public long mo11721e(long j, C2524v1 c2524v1) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k.AbstractC4363b
    /* renamed from: f */
    public boolean mo11753f(Uri uri, long j) {
        boolean z = true;
        for (C4328q c4328q : this.f16264s) {
            z &= c4328q.m11913Z(uri, j);
        }
        this.f16261p.mo11717i(this);
        return z;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public long mo11719g() {
        return this.f16267v.mo11719g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public void mo11718h(long j) {
        this.f16267v.mo11718h(j);
    }

    @Override // com.google.android.exoplayer2.source.hls.C4328q.AbstractC4330b
    /* renamed from: j */
    public void mo11884j(Uri uri) {
        this.f16247b.mo11758h(uri);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: m */
    public void mo11715m() {
        for (C4328q c4328q : this.f16264s) {
            c4328q.m11897m();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: n */
    public long mo11714n(long j) {
        C4328q[] c4328qArr = this.f16265t;
        if (c4328qArr.length > 0) {
            boolean m11903h0 = c4328qArr[0].m11903h0(j, false);
            int i = 1;
            while (true) {
                C4328q[] c4328qArr2 = this.f16265t;
                if (i >= c4328qArr2.length) {
                    break;
                }
                c4328qArr2[i].m11903h0(j, m11903h0);
                i++;
            }
            if (m11903h0) {
                this.f16256k.m11863b();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.C4328q.AbstractC4330b
    public void onPrepared() {
        C4328q[] c4328qArr;
        int i = this.f16262q - 1;
        this.f16262q = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (C4328q c4328q : this.f16264s) {
            i2 += c4328q.m11891s().f9640b;
        }
        C2262r0[] c2262r0Arr = new C2262r0[i2];
        int i3 = 0;
        for (C4328q c4328q2 : this.f16264s) {
            int i4 = c4328q2.m11891s().f9640b;
            int i5 = 0;
            while (i5 < i4) {
                c2262r0Arr[i3] = c4328q2.m11891s().m18258l(i5);
                i5++;
                i3++;
            }
        }
        this.f16263r = new C2265s0(c2262r0Arr);
        this.f16261p.mo17103k(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: p */
    public long mo11712p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: q */
    public void mo11711q(AbstractC2209b0.AbstractC2210a abstractC2210a, long j) {
        this.f16261p = abstractC2210a;
        this.f16247b.mo11757i(this);
        m11950t(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: r */
    public long mo11710r(AbstractC2417h[] abstractC2417hArr, boolean[] zArr, AbstractC2249n0[] abstractC2249n0Arr, boolean[] zArr2, long j) {
        AbstractC2249n0[] abstractC2249n0Arr2 = abstractC2249n0Arr;
        int[] iArr = new int[abstractC2417hArr.length];
        int[] iArr2 = new int[abstractC2417hArr.length];
        for (int i = 0; i < abstractC2417hArr.length; i++) {
            iArr[i] = abstractC2249n0Arr2[i] == null ? -1 : this.f16255j.get(abstractC2249n0Arr2[i]).intValue();
            iArr2[i] = -1;
            if (abstractC2417hArr[i] != null) {
                C2262r0 mo17669a = abstractC2417hArr[i].mo17669a();
                int i2 = 0;
                while (true) {
                    C4328q[] c4328qArr = this.f16264s;
                    if (i2 >= c4328qArr.length) {
                        break;
                    } else if (c4328qArr[i2].m11891s().m18260C(mo17669a) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f16255j.clear();
        int length = abstractC2417hArr.length;
        AbstractC2249n0[] abstractC2249n0Arr3 = new AbstractC2249n0[length];
        AbstractC2249n0[] abstractC2249n0Arr4 = new AbstractC2249n0[abstractC2417hArr.length];
        AbstractC2417h[] abstractC2417hArr2 = new AbstractC2417h[abstractC2417hArr.length];
        C4328q[] c4328qArr2 = new C4328q[this.f16264s.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i4 < this.f16264s.length) {
            for (int i5 = 0; i5 < abstractC2417hArr.length; i5++) {
                AbstractC2417h abstractC2417h = null;
                abstractC2249n0Arr4[i5] = iArr[i5] == i4 ? abstractC2249n0Arr2[i5] : null;
                if (iArr2[i5] == i4) {
                    abstractC2417h = abstractC2417hArr[i5];
                }
                abstractC2417hArr2[i5] = abstractC2417h;
            }
            C4328q c4328q = this.f16264s[i4];
            int i6 = i3;
            int i7 = length;
            int i8 = i4;
            AbstractC2417h[] abstractC2417hArr3 = abstractC2417hArr2;
            C4328q[] c4328qArr3 = c4328qArr2;
            boolean m11901i0 = c4328q.m11901i0(abstractC2417hArr2, zArr, abstractC2249n0Arr4, zArr2, j, z);
            int i9 = 0;
            boolean z2 = false;
            while (true) {
                boolean z3 = true;
                if (i9 >= abstractC2417hArr.length) {
                    break;
                }
                AbstractC2249n0 abstractC2249n0 = abstractC2249n0Arr4[i9];
                if (iArr2[i9] == i8) {
                    C2445f.m17560e(abstractC2249n0);
                    abstractC2249n0Arr3[i9] = abstractC2249n0;
                    this.f16255j.put(abstractC2249n0, Integer.valueOf(i8));
                    z2 = true;
                } else if (iArr[i9] == i8) {
                    if (abstractC2249n0 != null) {
                        z3 = false;
                    }
                    C2445f.m17559f(z3);
                }
                i9++;
            }
            if (z2) {
                c4328qArr3[i6] = c4328q;
                i3 = i6 + 1;
                if (i6 == 0) {
                    c4328q.m11898l0(true);
                    if (!m11901i0) {
                        C4328q[] c4328qArr4 = this.f16265t;
                        if (c4328qArr4.length != 0) {
                            if (c4328q == c4328qArr4[0]) {
                            }
                            this.f16256k.m11863b();
                            z = true;
                        }
                    }
                    this.f16256k.m11863b();
                    z = true;
                } else {
                    c4328q.m11898l0(false);
                }
            } else {
                i3 = i6;
            }
            i4 = i8 + 1;
            c4328qArr2 = c4328qArr3;
            length = i7;
            abstractC2417hArr2 = abstractC2417hArr3;
            abstractC2249n0Arr2 = abstractC2249n0Arr;
        }
        System.arraycopy(abstractC2249n0Arr3, 0, abstractC2249n0Arr2, 0, length);
        C4328q[] c4328qArr5 = (C4328q[]) C2476p0.m17452B0(c4328qArr2, i3);
        this.f16265t = c4328qArr5;
        this.f16267v = this.f16257l.mo18266a(c4328qArr5);
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: s */
    public C2265s0 mo11709s() {
        return (C2265s0) C2445f.m17560e(this.f16263r);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: u */
    public void mo11707u(long j, boolean z) {
        for (C4328q c4328q : this.f16265t) {
            c4328q.m11890u(j, z);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0.AbstractC2254a
    /* renamed from: z */
    public void mo11717i(C4328q c4328q) {
        this.f16261p.mo11717i(this);
    }
}
