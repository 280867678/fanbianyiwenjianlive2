package com.google.android.exoplayer2.source.hls;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.p137j0.C1947f;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1971i;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2019f;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2024h;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2025h0;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2034j;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2038l;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2499p;
import p063c.p120j.p121a.p122a.p167p2.C2512x;

/* renamed from: com.google.android.exoplayer2.source.hls.g */
/* loaded from: classes.dex */
public final class C4385g implements AbstractC4395k {

    /* renamed from: b */
    private static final int[] f16353b = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: c */
    private final int f16354c;

    /* renamed from: d */
    private final boolean f16355d;

    public C4385g() {
        this(0, true);
    }

    public C4385g(int i, boolean z) {
        this.f16354c = i;
        this.f16355d = z;
    }

    /* renamed from: b */
    private static void m12924b(int i, List<Integer> list) {
        if (i == -1 || list.contains(Integer.valueOf(i))) {
            return;
        }
        list.add(Integer.valueOf(i));
    }

    @SuppressLint({"SwitchIntDef"})
    /* renamed from: d */
    private AbstractC1941j m12922d(int i, C2545v0 c2545v0, List<C2545v0> list, C2491m0 c2491m0) {
        if (i != 0) {
            if (i == 1) {
                return new C2024h();
            }
            if (i == 2) {
                return new C2034j();
            }
            if (i == 7) {
                return new C1947f(0, 0L);
            }
            if (i == 8) {
                return m12921e(c2491m0, c2545v0, list);
            }
            if (i == 11) {
                return m12920f(this.f16354c, this.f16355d, c2545v0, list, c2491m0);
            }
            if (i == 13) {
                return new C4412u(c2545v0.f10687c, c2491m0);
            }
            return null;
        }
        return new C2019f();
    }

    /* renamed from: e */
    private static C1971i m12921e(C2491m0 c2491m0, C2545v0 c2545v0, List<C2545v0> list) {
        int i = m12919g(c2545v0) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new C1971i(i, c2491m0, null, list);
    }

    /* renamed from: f */
    private static C2025h0 m12920f(int i, boolean z, C2545v0 c2545v0, List<C2545v0> list, C2491m0 c2491m0) {
        int i2 = i | 16;
        if (list != null) {
            i2 |= 32;
        } else {
            list = z ? Collections.singletonList(new C2545v0.C2547b().m18014e0("application/cea-608").m18045E()) : Collections.emptyList();
        }
        String str = c2545v0.f10693i;
        if (!TextUtils.isEmpty(str)) {
            if (!C2512x.m18293b(str, "audio/mp4a-latm")) {
                i2 |= 2;
            }
            if (!C2512x.m18293b(str, "video/avc")) {
                i2 |= 4;
            }
        }
        return new C2025h0(2, c2491m0, new C2038l(i2, list));
    }

    /* renamed from: g */
    private static boolean m12919g(C2545v0 c2545v0) {
        C2134a c2134a = c2545v0.f10694j;
        if (c2134a == null) {
            return false;
        }
        for (int i = 0; i < c2134a.m19645E(); i++) {
            C2134a.AbstractC2136b m19646D = c2134a.m19646D(i);
            if (m19646D instanceof C4406r) {
                return !((C4406r) m19646D).f16506c.isEmpty();
            }
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m12918h(AbstractC1941j abstractC1941j, AbstractC1952k abstractC1952k) {
        try {
            boolean mo12768e = abstractC1941j.mo12768e(abstractC1952k);
            abstractC1952k.mo19899k();
            return mo12768e;
        } catch (EOFException unused) {
            abstractC1952k.mo19899k();
            return false;
        } catch (Throwable th) {
            abstractC1952k.mo19899k();
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4395k
    /* renamed from: c */
    public C4383e mo12885a(Uri uri, C2545v0 c2545v0, List<C2545v0> list, C2491m0 c2491m0, Map<String, List<String>> map, AbstractC1952k abstractC1952k) {
        int m18465a = C2499p.m18465a(c2545v0.f10696l);
        int m18464b = C2499p.m18464b(map);
        int m18463c = C2499p.m18463c(uri);
        int[] iArr = f16353b;
        ArrayList arrayList = new ArrayList(iArr.length);
        m12924b(m18465a, arrayList);
        m12924b(m18464b, arrayList);
        m12924b(m18463c, arrayList);
        for (int i : iArr) {
            m12924b(i, arrayList);
        }
        AbstractC1941j abstractC1941j = null;
        abstractC1952k.mo19899k();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            AbstractC1941j abstractC1941j2 = (AbstractC1941j) C2469f.m18567e(m12922d(intValue, c2545v0, list, c2491m0));
            if (m12918h(abstractC1941j2, abstractC1952k)) {
                return new C4383e(abstractC1941j2, c2545v0, c2491m0);
            }
            if (intValue == 11) {
                abstractC1941j = abstractC1941j2;
            }
        }
        return new C4383e((AbstractC1941j) C2469f.m18567e(abstractC1941j), c2545v0, c2491m0);
    }
}
