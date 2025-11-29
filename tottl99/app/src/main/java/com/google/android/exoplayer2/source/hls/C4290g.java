package com.google.android.exoplayer2.source.hls;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.p135j0.C1905f;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1929i;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1977f;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1982h;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1983h0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1992j;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1996l;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2457p;
import p063c.p118i.p119a.p120a.p165p2.C2470x;

/* renamed from: com.google.android.exoplayer2.source.hls.g */
/* loaded from: classes.dex */
public final class C4290g implements AbstractC4300k {

    /* renamed from: b */
    private static final int[] f16167b = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: c */
    private final int f16168c;

    /* renamed from: d */
    private final boolean f16169d;

    public C4290g() {
        this(0, true);
    }

    public C4290g(int i, boolean z) {
        this.f16168c = i;
        this.f16169d = z;
    }

    /* renamed from: b */
    private static void m18560b(int i, List<Integer> list) {
        if (i == -1 || list.contains(Integer.valueOf(i))) {
            return;
        }
        list.add(Integer.valueOf(i));
    }

    @SuppressLint({"SwitchIntDef"})
    /* renamed from: d */
    private AbstractC1899j m18561d(int i, C2503v0 c2503v0, List<C2503v0> list, C2449m0 c2449m0) {
        if (i != 0) {
            if (i == 1) {
                return new C1982h();
            }
            if (i == 2) {
                return new C1992j();
            }
            if (i == 7) {
                return new C1905f(0, 0L);
            }
            if (i == 8) {
                return m18562e(c2449m0, c2503v0, list);
            }
            if (i == 11) {
                return m18563f(this.f16168c, this.f16169d, c2503v0, list, c2449m0);
            }
            if (i == 13) {
                return new C4317u(c2503v0.f10653c, c2449m0);
            }
            return null;
        }
        return new C1977f();
    }

    /* renamed from: e */
    private static C1929i m18562e(C2449m0 c2449m0, C2503v0 c2503v0, List<C2503v0> list) {
        int i = m18564g(c2503v0) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new C1929i(i, c2449m0, null, list);
    }

    /* renamed from: f */
    private static C1983h0 m18563f(int i, boolean z, C2503v0 c2503v0, List<C2503v0> list, C2449m0 c2449m0) {
        int i2 = i | 16;
        if (list != null) {
            i2 |= 32;
        } else {
            list = z ? Collections.singletonList(new C2503v0.C2505b().mo9076e0("application/cea-608").mo9050E()) : Collections.emptyList();
        }
        String str = c2503v0.f10659i;
        if (!TextUtils.isEmpty(str)) {
            if (!C2470x.m12064b(str, "audio/mp4a-latm")) {
                i2 |= 2;
            }
            if (!C2470x.m12064b(str, "video/avc")) {
                i2 |= 4;
            }
        }
        return new C1983h0(2, c2449m0, new C1996l(i2, list));
    }

    /* renamed from: g */
    private static boolean m18564g(C2503v0 c2503v0) {
        C2092a c2092a = c2503v0.f10660j;
        if (c2092a == null) {
            return false;
        }
        for (int i = 0; i < c2092a.mo7970E(); i++) {
            C2092a.AbstractC2094b mo7969D = c2092a.mo7969D(i);
            if (mo7969D instanceof C4311r) {
                return !((C4311r) mo7969D).f16320c.isEmpty();
            }
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m18565h(AbstractC1899j abstractC1899j, AbstractC1910k abstractC1910k) {
        try {
            boolean mo7638e = abstractC1899j.mo7638e(abstractC1910k);
            abstractC1910k.mo7650k();
            return mo7638e;
        } catch (EOFException unused) {
            abstractC1910k.mo7650k();
            return false;
        } catch (Throwable th) {
            abstractC1910k.mo7650k();
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4300k
    /* renamed from: c */
    public C4288e mo15188a(Uri uri, C2503v0 c2503v0, List<C2503v0> list, C2449m0 c2449m0, Map<String, List<String>> map, AbstractC1910k abstractC1910k) {
        int m11891a = C2457p.m11891a(c2503v0.f10662l);
        int m11892b = C2457p.m11892b(map);
        int m11893c = C2457p.m11893c(uri);
        int[] iArr = f16167b;
        ArrayList arrayList = new ArrayList(iArr.length);
        m18560b(m11891a, arrayList);
        m18560b(m11892b, arrayList);
        m18560b(m11893c, arrayList);
        for (int i : iArr) {
            m18560b(i, arrayList);
        }
        AbstractC1899j abstractC1899j = null;
        abstractC1910k.mo7650k();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            AbstractC1899j abstractC1899j2 = (AbstractC1899j) C2427f.m11766e(m18561d(intValue, c2503v0, list, c2449m0));
            if (m18565h(abstractC1899j2, abstractC1910k)) {
                return new C4288e(abstractC1899j2, c2503v0, c2449m0);
            }
            if (intValue == 11) {
                abstractC1899j = abstractC1899j2;
            }
        }
        return new C4288e((AbstractC1899j) C2427f.m11766e(abstractC1899j), c2503v0, c2449m0);
    }
}
