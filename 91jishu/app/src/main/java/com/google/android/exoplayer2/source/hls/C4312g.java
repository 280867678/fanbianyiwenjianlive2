package com.google.android.exoplayer2.source.hls;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.p135j0.C1923f;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1947i;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1995f;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2000h;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2001h0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2010j;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2014l;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2475p;
import p063c.p118i.p119a.p120a.p165p2.C2488x;

/* renamed from: com.google.android.exoplayer2.source.hls.g */
/* loaded from: classes.dex */
public final class C4312g implements AbstractC4322k {

    /* renamed from: b */
    private static final int[] f16180b = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: c */
    private final int f16181c;

    /* renamed from: d */
    private final boolean f16182d;

    public C4312g() {
        this(0, true);
    }

    public C4312g(int i, boolean z) {
        this.f16181c = i;
        this.f16182d = z;
    }

    /* renamed from: b */
    private static void m12014b(int i, List<Integer> list) {
        if (i == -1 || list.contains(Integer.valueOf(i))) {
            return;
        }
        list.add(Integer.valueOf(i));
    }

    @SuppressLint({"SwitchIntDef"})
    /* renamed from: d */
    private AbstractC1917j m12012d(int i, C2521v0 c2521v0, List<C2521v0> list, C2467m0 c2467m0) {
        if (i != 0) {
            if (i == 1) {
                return new C2000h();
            }
            if (i == 2) {
                return new C2010j();
            }
            if (i == 7) {
                return new C1923f(0, 0L);
            }
            if (i == 8) {
                return m12011e(c2467m0, c2521v0, list);
            }
            if (i == 11) {
                return m12010f(this.f16181c, this.f16182d, c2521v0, list, c2467m0);
            }
            if (i == 13) {
                return new C4339u(c2521v0.f10659c, c2467m0);
            }
            return null;
        }
        return new C1995f();
    }

    /* renamed from: e */
    private static C1947i m12011e(C2467m0 c2467m0, C2521v0 c2521v0, List<C2521v0> list) {
        int i = m12009g(c2521v0) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new C1947i(i, c2467m0, null, list);
    }

    /* renamed from: f */
    private static C2001h0 m12010f(int i, boolean z, C2521v0 c2521v0, List<C2521v0> list, C2467m0 c2467m0) {
        int i2 = i | 16;
        if (list != null) {
            i2 |= 32;
        } else {
            list = z ? Collections.singletonList(new C2521v0.C2523b().m17007e0("application/cea-608").m17038E()) : Collections.emptyList();
        }
        String str = c2521v0.f10665i;
        if (!TextUtils.isEmpty(str)) {
            if (!C2488x.m17286b(str, "audio/mp4a-latm")) {
                i2 |= 2;
            }
            if (!C2488x.m17286b(str, "video/avc")) {
                i2 |= 4;
            }
        }
        return new C2001h0(2, c2467m0, new C2014l(i2, list));
    }

    /* renamed from: g */
    private static boolean m12009g(C2521v0 c2521v0) {
        C2110a c2110a = c2521v0.f10666j;
        if (c2110a == null) {
            return false;
        }
        for (int i = 0; i < c2110a.m18638E(); i++) {
            C2110a.AbstractC2112b m18639D = c2110a.m18639D(i);
            if (m18639D instanceof C4333r) {
                return !((C4333r) m18639D).f16333c.isEmpty();
            }
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m12008h(AbstractC1917j abstractC1917j, AbstractC1928k abstractC1928k) {
        try {
            boolean mo11858e = abstractC1917j.mo11858e(abstractC1928k);
            abstractC1928k.mo18892k();
            return mo11858e;
        } catch (EOFException unused) {
            abstractC1928k.mo18892k();
            return false;
        } catch (Throwable th) {
            abstractC1928k.mo18892k();
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4322k
    /* renamed from: c */
    public C4310e mo11975a(Uri uri, C2521v0 c2521v0, List<C2521v0> list, C2467m0 c2467m0, Map<String, List<String>> map, AbstractC1928k abstractC1928k) {
        int m17458a = C2475p.m17458a(c2521v0.f10668l);
        int m17457b = C2475p.m17457b(map);
        int m17456c = C2475p.m17456c(uri);
        int[] iArr = f16180b;
        ArrayList arrayList = new ArrayList(iArr.length);
        m12014b(m17458a, arrayList);
        m12014b(m17457b, arrayList);
        m12014b(m17456c, arrayList);
        for (int i : iArr) {
            m12014b(i, arrayList);
        }
        AbstractC1917j abstractC1917j = null;
        abstractC1928k.mo18892k();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            AbstractC1917j abstractC1917j2 = (AbstractC1917j) C2445f.m17560e(m12012d(intValue, c2521v0, list, c2467m0));
            if (m12008h(abstractC1917j2, abstractC1928k)) {
                return new C4310e(abstractC1917j2, c2521v0, c2467m0);
            }
            if (intValue == 11) {
                abstractC1917j = abstractC1917j2;
            }
        }
        return new C4310e((AbstractC1917j) C2445f.m17560e(abstractC1917j), c2521v0, c2467m0);
    }
}
