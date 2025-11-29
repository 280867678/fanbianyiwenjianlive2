package p063c.p120j.p197d.p213y;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Map;
import p063c.p120j.p197d.AbstractC2967m;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.EnumC2970p;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p213y.p214d.C3080j;
import p063c.p120j.p197d.p213y.p216e.C3084a;
import p063c.p120j.p197d.p213y.p216e.C3085b;

/* renamed from: c.j.d.y.b */
/* loaded from: classes.dex */
public final class C3067b implements AbstractC2967m {
    /* renamed from: b */
    private static C2969o[] m16367b(C2957c c2957c, Map<EnumC2959e, ?> map, boolean z) {
        ArrayList arrayList = new ArrayList();
        C3085b m16233b = C3084a.m16233b(c2957c, map, z);
        for (C2971q[] c2971qArr : m16233b.m16226b()) {
            C2985e m16273i = C3080j.m16273i(m16233b.m16227a(), c2971qArr[4], c2971qArr[5], c2971qArr[6], c2971qArr[7], m16364e(c2971qArr), m16366c(c2971qArr));
            C2969o c2969o = new C2969o(m16273i.m16659h(), m16273i.m16662e(), c2971qArr, EnumC2955a.PDF_417);
            c2969o.m16745h(EnumC2970p.ERROR_CORRECTION_LEVEL, m16273i.m16665b());
            C3068c c3068c = (C3068c) m16273i.m16663d();
            if (c3068c != null) {
                c2969o.m16745h(EnumC2970p.PDF417_EXTRA_METADATA, c3068c);
            }
            arrayList.add(c2969o);
        }
        return (C2969o[]) arrayList.toArray(new C2969o[arrayList.size()]);
    }

    /* renamed from: c */
    private static int m16366c(C2971q[] c2971qArr) {
        return Math.max(Math.max(m16365d(c2971qArr[0], c2971qArr[4]), (m16365d(c2971qArr[6], c2971qArr[2]) * 17) / 18), Math.max(m16365d(c2971qArr[1], c2971qArr[5]), (m16365d(c2971qArr[7], c2971qArr[3]) * 17) / 18));
    }

    /* renamed from: d */
    private static int m16365d(C2971q c2971q, C2971q c2971q2) {
        if (c2971q == null || c2971q2 == null) {
            return 0;
        }
        return (int) Math.abs(c2971q.m16742c() - c2971q2.m16742c());
    }

    /* renamed from: e */
    private static int m16364e(C2971q[] c2971qArr) {
        return Math.min(Math.min(m16363f(c2971qArr[0], c2971qArr[4]), (m16363f(c2971qArr[6], c2971qArr[2]) * 17) / 18), Math.min(m16363f(c2971qArr[1], c2971qArr[5]), (m16363f(c2971qArr[7], c2971qArr[3]) * 17) / 18));
    }

    /* renamed from: f */
    private static int m16363f(C2971q c2971q, C2971q c2971q2) {
        return (c2971q == null || c2971q2 == null) ? SubsamplingScaleImageView.TILE_SIZE_AUTO : (int) Math.abs(c2971q.m16742c() - c2971q2.m16742c());
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    /* renamed from: a */
    public C2969o mo16225a(C2957c c2957c, Map<EnumC2959e, ?> map) {
        C2969o[] m16367b = m16367b(c2957c, map, false);
        if (m16367b == null || m16367b.length == 0 || m16367b[0] == null) {
            throw C2964j.m16756a();
        }
        return m16367b[0];
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    public void reset() {
    }
}
