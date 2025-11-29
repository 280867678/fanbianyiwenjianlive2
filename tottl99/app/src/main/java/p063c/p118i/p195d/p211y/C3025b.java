package p063c.p118i.p195d.p211y;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2925m;
import p063c.p118i.p195d.C2915c;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.EnumC2928p;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p211y.p212d.C3038j;
import p063c.p118i.p195d.p211y.p214e.C3042a;
import p063c.p118i.p195d.p211y.p214e.C3043b;

/* renamed from: c.i.d.y.b */
/* loaded from: classes.dex */
public final class C3025b implements AbstractC2925m {
    /* renamed from: b */
    private static C2927o[] m14398b(C2915c c2915c, Map<EnumC2917e, ?> map, boolean z) {
        ArrayList arrayList = new ArrayList();
        C3043b m14533b = C3042a.m14533b(c2915c, map, z);
        for (C2929q[] c2929qArr : m14533b.mo10437b()) {
            C2943e m14493i = C3038j.m14493i(m14533b.mo10436a(), c2929qArr[4], c2929qArr[5], c2929qArr[6], c2929qArr[7], m14401e(c2929qArr), m14399c(c2929qArr));
            C2927o c2927o = new C2927o(m14493i.mo10216h(), m14493i.mo10213e(), c2929qArr, EnumC2913a.PDF_417);
            c2927o.mo10148h(EnumC2928p.ERROR_CORRECTION_LEVEL, m14493i.mo10210b());
            C3026c c3026c = (C3026c) m14493i.mo10212d();
            if (c3026c != null) {
                c2927o.mo10148h(EnumC2928p.PDF417_EXTRA_METADATA, c3026c);
            }
            arrayList.add(c2927o);
        }
        return (C2927o[]) arrayList.toArray(new C2927o[arrayList.size()]);
    }

    /* renamed from: c */
    private static int m14399c(C2929q[] c2929qArr) {
        return Math.max(Math.max(m14400d(c2929qArr[0], c2929qArr[4]), (m14400d(c2929qArr[6], c2929qArr[2]) * 17) / 18), Math.max(m14400d(c2929qArr[1], c2929qArr[5]), (m14400d(c2929qArr[7], c2929qArr[3]) * 17) / 18));
    }

    /* renamed from: d */
    private static int m14400d(C2929q c2929q, C2929q c2929q2) {
        if (c2929q == null || c2929q2 == null) {
            return 0;
        }
        return (int) Math.abs(c2929q.mo10150c() - c2929q2.mo10150c());
    }

    /* renamed from: e */
    private static int m14401e(C2929q[] c2929qArr) {
        return Math.min(Math.min(m14402f(c2929qArr[0], c2929qArr[4]), (m14402f(c2929qArr[6], c2929qArr[2]) * 17) / 18), Math.min(m14402f(c2929qArr[1], c2929qArr[5]), (m14402f(c2929qArr[7], c2929qArr[3]) * 17) / 18));
    }

    /* renamed from: f */
    private static int m14402f(C2929q c2929q, C2929q c2929q2) {
        return (c2929q == null || c2929q2 == null) ? SubsamplingScaleImageView.TILE_SIZE_AUTO : (int) Math.abs(c2929q.mo10150c() - c2929q2.mo10150c());
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    /* renamed from: a */
    public C2927o mo10136a(C2915c c2915c, Map<EnumC2917e, ?> map) {
        C2927o[] m14398b = m14398b(c2915c, map, false);
        if (m14398b == null || m14398b.length == 0 || m14398b[0] == null) {
            throw C2922j.m13963a();
        }
        return m14398b[0];
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    public void reset() {
    }
}
