package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.hls.C4306q;
import com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k;
import com.google.android.exoplayer2.source.hls.p321v.C4324f;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2241q;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p063c.p118i.p182b.p186d.C2746c;

/* renamed from: com.google.android.exoplayer2.source.hls.o */
/* loaded from: classes.dex */
public final class C4304o implements AbstractC2191b0, C4306q.AbstractC4308b, AbstractC4339k.AbstractC4341b {

    /* renamed from: a */
    private final AbstractC4300k f16233a;

    /* renamed from: b */
    private final AbstractC4339k f16234b;

    /* renamed from: c */
    private final AbstractC4299j f16235c;

    /* renamed from: d */
    private final AbstractC4517l0 f16236d;

    /* renamed from: e */
    private final AbstractC1829y f16237e;

    /* renamed from: f */
    private final AbstractC1825w.C1826a f16238f;

    /* renamed from: g */
    private final AbstractC4487e0 f16239g;

    /* renamed from: h */
    private final AbstractC2204g0.C2205a f16240h;

    /* renamed from: i */
    private final AbstractC4489f f16241i;

    /* renamed from: l */
    private final AbstractC2241q f16244l;

    /* renamed from: m */
    private final boolean f16245m;

    /* renamed from: n */
    private final int f16246n;

    /* renamed from: o */
    private final boolean f16247o;

    /* renamed from: p */
    private AbstractC2191b0.AbstractC2192a f16248p;

    /* renamed from: q */
    private int f16249q;

    /* renamed from: r */
    private C2247s0 f16250r;

    /* renamed from: v */
    private AbstractC2235o0 f16254v;

    /* renamed from: j */
    private final IdentityHashMap<AbstractC2231n0, Integer> f16242j = new IdentityHashMap<>();

    /* renamed from: k */
    private final C4316t f16243k = new C4316t();

    /* renamed from: s */
    private C4306q[] f16251s = new C4306q[0];

    /* renamed from: t */
    private C4306q[] f16252t = new C4306q[0];

    /* renamed from: u */
    private int[][] f16253u = new int[0];

    public C4304o(AbstractC4300k abstractC4300k, AbstractC4339k abstractC4339k, AbstractC4299j abstractC4299j, AbstractC4517l0 abstractC4517l0, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a, AbstractC4487e0 abstractC4487e0, AbstractC2204g0.C2205a c2205a, AbstractC4489f abstractC4489f, AbstractC2241q abstractC2241q, boolean z, int i, boolean z2) {
        this.f16233a = abstractC4300k;
        this.f16234b = abstractC4339k;
        this.f16235c = abstractC4299j;
        this.f16236d = abstractC4517l0;
        this.f16237e = abstractC1829y;
        this.f16238f = c1826a;
        this.f16239g = abstractC4487e0;
        this.f16240h = c2205a;
        this.f16241i = abstractC4489f;
        this.f16244l = abstractC2241q;
        this.f16245m = z;
        this.f16246n = i;
        this.f16247o = z2;
        this.f16254v = abstractC2241q.mo8450a(new AbstractC2235o0[0]);
    }

    /* renamed from: l */
    private void m18624l(long j, List<C4324f.C4325a> list, List<C4306q> list2, List<int[]> list3, Map<String, C1818t> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).f16382d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (C2458p0.m11948b(str, list.get(i2).f16382d)) {
                        C4324f.C4325a c4325a = list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(c4325a.f16379a);
                        arrayList2.add(c4325a.f16380b);
                        z &= C2458p0.m11910I(c4325a.f16380b.f10659i, 1) == 1;
                    }
                }
                C4306q m18627v = m18627v(1, (Uri[]) arrayList.toArray((Uri[]) C2458p0.m11964j(new Uri[0])), (C2503v0[]) arrayList2.toArray(new C2503v0[0]), null, Collections.emptyList(), map, j);
                list3.add(C2746c.m13439h(arrayList3));
                list2.add(m18627v);
                if (this.f16245m && z) {
                    m18627v.mo15232c0(new C2244r0[]{new C2244r0((C2503v0[]) arrayList2.toArray(new C2503v0[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m18625o(C4324f c4324f, long j, List<C4306q> list, List<int[]> list2, Map<String, C1818t> map) {
        boolean z;
        boolean z2;
        int i;
        int size = c4324f.f16370f.size();
        int[] iArr = new int[size];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < c4324f.f16370f.size(); i4++) {
            C2503v0 c2503v0 = c4324f.f16370f.get(i4).f16384b;
            if (c2503v0.f10668r > 0 || C2458p0.m11912J(c2503v0.f10659i, 2) != null) {
                iArr[i4] = 2;
                i2++;
            } else if (C2458p0.m11912J(c2503v0.f10659i, 1) != null) {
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
            C2503v0[] c2503v0Arr = new C2503v0[size];
            int[] iArr2 = new int[size];
            int i5 = 0;
            for (i = 0; i < c4324f.f16370f.size(); i++) {
                if ((!z || iArr[i] == 2) && (!z2 || iArr[i] != 1)) {
                    C4324f.C4326b c4326b = c4324f.f16370f.get(i);
                    uriArr[i5] = c4326b.f16383a;
                    c2503v0Arr[i5] = c4326b.f16384b;
                    iArr2[i5] = i;
                    i5++;
                }
            }
            String str = c2503v0Arr[0].f10659i;
            int m11910I = C2458p0.m11910I(str, 2);
            int m11910I2 = C2458p0.m11910I(str, 1);
            boolean z3 = m11910I2 > 1 && m11910I <= 1 && m11910I2 + m11910I > 0;
            C4306q m18627v = m18627v(0, uriArr, c2503v0Arr, c4324f.f16375k, c4324f.f16376l, map, j);
            list.add(m18627v);
            list2.add(iArr2);
            if (this.f16245m || !z3) {
            }
            ArrayList arrayList = new ArrayList();
            if (m11910I > 0) {
                C2503v0[] c2503v0Arr2 = new C2503v0[size];
                for (int i6 = 0; i6 < size; i6++) {
                    c2503v0Arr2[i6] = m18630y(c2503v0Arr[i6]);
                }
                arrayList.add(new C2244r0(c2503v0Arr2));
                if (m11910I2 > 0 && (c4324f.f16375k != null || c4324f.f16372h.isEmpty())) {
                    arrayList.add(new C2244r0(m18628w(c2503v0Arr[0], c4324f.f16375k, false)));
                }
                List<C2503v0> list3 = c4324f.f16376l;
                if (list3 != null) {
                    for (int i7 = 0; i7 < list3.size(); i7++) {
                        arrayList.add(new C2244r0(list3.get(i7)));
                    }
                }
            } else {
                C2503v0[] c2503v0Arr3 = new C2503v0[size];
                for (int i8 = 0; i8 < size; i8++) {
                    c2503v0Arr3[i8] = m18628w(c2503v0Arr[i8], c4324f.f16375k, true);
                }
                arrayList.add(new C2244r0(c2503v0Arr3));
            }
            C2244r0 c2244r0 = new C2244r0(new C2503v0.C2505b().mo9064S("ID3").mo9076e0("application/id3").mo9050E());
            arrayList.add(c2244r0);
            m18627v.mo15232c0((C2244r0[]) arrayList.toArray(new C2244r0[0]), 0, arrayList.indexOf(c2244r0));
            return;
        } else {
            z = false;
        }
        z2 = false;
        Uri[] uriArr2 = new Uri[size];
        C2503v0[] c2503v0Arr4 = new C2503v0[size];
        int[] iArr22 = new int[size];
        int i52 = 0;
        while (i < c4324f.f16370f.size()) {
        }
        String str2 = c2503v0Arr4[0].f10659i;
        int m11910I3 = C2458p0.m11910I(str2, 2);
        int m11910I22 = C2458p0.m11910I(str2, 1);
        if (m11910I22 > 1) {
        }
        C4306q m18627v2 = m18627v(0, uriArr2, c2503v0Arr4, c4324f.f16375k, c4324f.f16376l, map, j);
        list.add(m18627v2);
        list2.add(iArr22);
        if (this.f16245m) {
        }
    }

    /* renamed from: t */
    private void m18626t(long j) {
        C4324f c4324f = (C4324f) C2427f.m11766e(this.f16234b.mo15279e());
        Map<String, C1818t> m18629x = this.f16247o ? m18629x(c4324f.f16378n) : Collections.emptyMap();
        boolean z = !c4324f.f16370f.isEmpty();
        List<C4324f.C4325a> list = c4324f.f16372h;
        List<C4324f.C4325a> list2 = c4324f.f16373i;
        this.f16249q = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            m18625o(c4324f, j, arrayList, arrayList2, m18629x);
        }
        m18624l(j, list, arrayList, arrayList2, m18629x);
        int i = 0;
        while (i < list2.size()) {
            C4324f.C4325a c4325a = list2.get(i);
            int i2 = i;
            C4306q m18627v = m18627v(3, new Uri[]{c4325a.f16379a}, new C2503v0[]{c4325a.f16380b}, null, Collections.emptyList(), m18629x, j);
            arrayList2.add(new int[]{i2});
            arrayList.add(m18627v);
            m18627v.mo15232c0(new C2244r0[]{new C2244r0(c4325a.f16380b)}, 0, new int[0]);
            i = i2 + 1;
        }
        this.f16251s = (C4306q[]) arrayList.toArray(new C4306q[0]);
        this.f16253u = (int[][]) arrayList2.toArray(new int[0]);
        C4306q[] c4306qArr = this.f16251s;
        this.f16249q = c4306qArr.length;
        c4306qArr[0].mo15238l0(true);
        for (C4306q c4306q : this.f16251s) {
            c4306q.mo15246z();
        }
        this.f16252t = this.f16251s;
    }

    /* renamed from: v */
    private C4306q m18627v(int i, Uri[] uriArr, C2503v0[] c2503v0Arr, C2503v0 c2503v0, List<C2503v0> list, Map<String, C1818t> map, long j) {
        return new C4306q(i, this, new C4293i(this.f16233a, this.f16234b, uriArr, c2503v0Arr, this.f16235c, this.f16236d, this.f16243k, list), map, this.f16241i, j, c2503v0, this.f16237e, this.f16238f, this.f16239g, this.f16240h, this.f16246n);
    }

    /* renamed from: w */
    private static C2503v0 m18628w(C2503v0 c2503v0, C2503v0 c2503v02, boolean z) {
        String str;
        C2092a c2092a;
        int i;
        int i2;
        int i3;
        String str2;
        String str3;
        int i4 = -1;
        if (c2503v02 != null) {
            str2 = c2503v02.f10659i;
            c2092a = c2503v02.f10660j;
            int i5 = c2503v02.f10675y;
            i2 = c2503v02.f10654d;
            int i6 = c2503v02.f10655e;
            String str4 = c2503v02.f10653c;
            str3 = c2503v02.f10652b;
            i3 = i5;
            i = i6;
            str = str4;
        } else {
            String m11912J = C2458p0.m11912J(c2503v0.f10659i, 1);
            C2092a c2092a2 = c2503v0.f10660j;
            if (z) {
                int i7 = c2503v0.f10675y;
                int i8 = c2503v0.f10654d;
                int i9 = c2503v0.f10655e;
                str = c2503v0.f10653c;
                str2 = m11912J;
                str3 = c2503v0.f10652b;
                i3 = i7;
                i2 = i8;
                c2092a = c2092a2;
                i = i9;
            } else {
                str = null;
                c2092a = c2092a2;
                i = 0;
                i2 = 0;
                i3 = -1;
                str2 = m11912J;
                str3 = null;
            }
        }
        String m12069g = C2470x.m12069g(str2);
        int i10 = z ? c2503v0.f10656f : -1;
        if (z) {
            i4 = c2503v0.f10657g;
        }
        return new C2503v0.C2505b().mo9064S(c2503v0.f10651a).mo9066U(str3).mo9056K(c2503v0.f10661k).mo9076e0(m12069g).mo9054I(str2).mo9069X(c2092a).mo9052G(i10).mo9071Z(i4).mo9053H(i3).mo9078g0(i2).mo9074c0(i).mo9067V(str).mo9050E();
    }

    /* renamed from: x */
    private static Map<String, C1818t> m18629x(List<C1818t> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap hashMap = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            C1818t c1818t = list.get(i);
            String str = c1818t.f7912c;
            i++;
            int i2 = i;
            while (i2 < arrayList.size()) {
                C1818t c1818t2 = (C1818t) arrayList.get(i2);
                if (TextUtils.equals(c1818t2.f7912c, str)) {
                    c1818t = c1818t.mo7522G(c1818t2);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            hashMap.put(str, c1818t);
        }
        return hashMap;
    }

    /* renamed from: y */
    private static C2503v0 m18630y(C2503v0 c2503v0) {
        String m11912J = C2458p0.m11912J(c2503v0.f10659i, 2);
        return new C2503v0.C2505b().mo9064S(c2503v0.f10651a).mo9066U(c2503v0.f10652b).mo9056K(c2503v0.f10661k).mo9076e0(C2470x.m12069g(m11912J)).mo9054I(m11912J).mo9069X(c2503v0.f10660j).mo9052G(c2503v0.f10656f).mo9071Z(c2503v0.f10657g).mo9081j0(c2503v0.f10667q).mo9062Q(c2503v0.f10668r).mo9061P(c2503v0.f10669s).mo9078g0(c2503v0.f10654d).mo9074c0(c2503v0.f10655e).mo9050E();
    }

    /* renamed from: A */
    public void mo15215A() {
        this.f16234b.mo15276b(this);
        for (C4306q c4306q : this.f16251s) {
            c4306q.mo15234e0();
        }
        this.f16248p = null;
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k.AbstractC4341b
    /* renamed from: a */
    public void mo15216a() {
        for (C4306q c4306q : this.f16251s) {
            c4306q.mo15231a0();
        }
        this.f16248p.mo8433i(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public long mo8279b() {
        return this.f16254v.mo8279b();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        if (this.f16250r == null) {
            for (C4306q c4306q : this.f16251s) {
                c4306q.mo15246z();
            }
            return false;
        }
        return this.f16254v.mo8280c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        return this.f16254v.mo8281d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: e */
    public long mo8282e(long j, C2506v1 c2506v1) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k.AbstractC4341b
    /* renamed from: f */
    public boolean mo15217f(Uri uri, long j) {
        boolean z = true;
        for (C4306q c4306q : this.f16251s) {
            z &= c4306q.mo15230Z(uri, j);
        }
        this.f16248p.mo8433i(this);
        return z;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public long mo8283g() {
        return this.f16254v.mo8283g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public void mo8284h(long j) {
        this.f16254v.mo8284h(j);
    }

    @Override // com.google.android.exoplayer2.source.hls.C4306q.AbstractC4308b
    /* renamed from: j */
    public void mo15218j(Uri uri) {
        this.f16234b.mo15282h(uri);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: m */
    public void mo8285m() {
        for (C4306q c4306q : this.f16251s) {
            c4306q.mo15239m();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: n */
    public long mo8286n(long j) {
        C4306q[] c4306qArr = this.f16252t;
        if (c4306qArr.length > 0) {
            boolean mo15235h0 = c4306qArr[0].mo15235h0(j, false);
            int i = 1;
            while (true) {
                C4306q[] c4306qArr2 = this.f16252t;
                if (i >= c4306qArr2.length) {
                    break;
                }
                c4306qArr2[i].mo15235h0(j, mo15235h0);
                i++;
            }
            if (mo15235h0) {
                this.f16243k.mo15267b();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.C4306q.AbstractC4308b
    public void onPrepared() {
        C4306q[] c4306qArr;
        int i = this.f16249q - 1;
        this.f16249q = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (C4306q c4306q : this.f16251s) {
            i2 += c4306q.mo15243s().f9634b;
        }
        C2244r0[] c2244r0Arr = new C2244r0[i2];
        int i3 = 0;
        for (C4306q c4306q2 : this.f16251s) {
            int i4 = c4306q2.mo15243s().f9634b;
            int i5 = 0;
            while (i5 < i4) {
                c2244r0Arr[i3] = c4306q2.mo15243s().mo8468l(i5);
                i5++;
                i3++;
            }
        }
        this.f16250r = new C2247s0(c2244r0Arr);
        this.f16248p.mo8292k(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: p */
    public long mo8287p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: q */
    public void mo8288q(AbstractC2191b0.AbstractC2192a abstractC2192a, long j) {
        this.f16248p = abstractC2192a;
        this.f16234b.mo15283i(this);
        m18626t(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: r */
    public long mo8289r(AbstractC2399h[] abstractC2399hArr, boolean[] zArr, AbstractC2231n0[] abstractC2231n0Arr, boolean[] zArr2, long j) {
        AbstractC2231n0[] abstractC2231n0Arr2 = abstractC2231n0Arr;
        int[] iArr = new int[abstractC2399hArr.length];
        int[] iArr2 = new int[abstractC2399hArr.length];
        for (int i = 0; i < abstractC2399hArr.length; i++) {
            iArr[i] = abstractC2231n0Arr2[i] == null ? -1 : this.f16242j.get(abstractC2231n0Arr2[i]).intValue();
            iArr2[i] = -1;
            if (abstractC2399hArr[i] != null) {
                C2244r0 mo8742a = abstractC2399hArr[i].mo8742a();
                int i2 = 0;
                while (true) {
                    C4306q[] c4306qArr = this.f16251s;
                    if (i2 >= c4306qArr.length) {
                        break;
                    } else if (c4306qArr[i2].mo15243s().mo8463C(mo8742a) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f16242j.clear();
        int length = abstractC2399hArr.length;
        AbstractC2231n0[] abstractC2231n0Arr3 = new AbstractC2231n0[length];
        AbstractC2231n0[] abstractC2231n0Arr4 = new AbstractC2231n0[abstractC2399hArr.length];
        AbstractC2399h[] abstractC2399hArr2 = new AbstractC2399h[abstractC2399hArr.length];
        C4306q[] c4306qArr2 = new C4306q[this.f16251s.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i4 < this.f16251s.length) {
            for (int i5 = 0; i5 < abstractC2399hArr.length; i5++) {
                AbstractC2399h abstractC2399h = null;
                abstractC2231n0Arr4[i5] = iArr[i5] == i4 ? abstractC2231n0Arr2[i5] : null;
                if (iArr2[i5] == i4) {
                    abstractC2399h = abstractC2399hArr[i5];
                }
                abstractC2399hArr2[i5] = abstractC2399h;
            }
            C4306q c4306q = this.f16251s[i4];
            int i6 = i3;
            int i7 = length;
            int i8 = i4;
            AbstractC2399h[] abstractC2399hArr3 = abstractC2399hArr2;
            C4306q[] c4306qArr3 = c4306qArr2;
            boolean mo15236i0 = c4306q.mo15236i0(abstractC2399hArr2, zArr, abstractC2231n0Arr4, zArr2, j, z);
            int i9 = 0;
            boolean z2 = false;
            while (true) {
                boolean z3 = true;
                if (i9 >= abstractC2399hArr.length) {
                    break;
                }
                AbstractC2231n0 abstractC2231n0 = abstractC2231n0Arr4[i9];
                if (iArr2[i9] == i8) {
                    C2427f.m11766e(abstractC2231n0);
                    abstractC2231n0Arr3[i9] = abstractC2231n0;
                    this.f16242j.put(abstractC2231n0, Integer.valueOf(i8));
                    z2 = true;
                } else if (iArr[i9] == i8) {
                    if (abstractC2231n0 != null) {
                        z3 = false;
                    }
                    C2427f.m11767f(z3);
                }
                i9++;
            }
            if (z2) {
                c4306qArr3[i6] = c4306q;
                i3 = i6 + 1;
                if (i6 == 0) {
                    c4306q.mo15238l0(true);
                    if (!mo15236i0) {
                        C4306q[] c4306qArr4 = this.f16252t;
                        if (c4306qArr4.length != 0) {
                            if (c4306q == c4306qArr4[0]) {
                            }
                            this.f16243k.mo15267b();
                            z = true;
                        }
                    }
                    this.f16243k.mo15267b();
                    z = true;
                } else {
                    c4306q.mo15238l0(false);
                }
            } else {
                i3 = i6;
            }
            i4 = i8 + 1;
            c4306qArr2 = c4306qArr3;
            length = i7;
            abstractC2399hArr2 = abstractC2399hArr3;
            abstractC2231n0Arr2 = abstractC2231n0Arr;
        }
        System.arraycopy(abstractC2231n0Arr3, 0, abstractC2231n0Arr2, 0, length);
        C4306q[] c4306qArr5 = (C4306q[]) C2458p0.m11897B0(c4306qArr2, i3);
        this.f16252t = c4306qArr5;
        this.f16254v = this.f16244l.mo8450a(c4306qArr5);
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: s */
    public C2247s0 mo8290s() {
        return (C2247s0) C2427f.m11766e(this.f16250r);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: u */
    public void mo8291u(long j, boolean z) {
        for (C4306q c4306q : this.f16252t) {
            c4306q.mo15244u(j, z);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0.AbstractC2236a
    /* renamed from: z */
    public void mo8433i(C4306q c4306q) {
        this.f16248p.mo8433i(this);
    }
}
