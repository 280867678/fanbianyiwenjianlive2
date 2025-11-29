package p063c.p118i.p195d.p211y;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2943m;
import p063c.p118i.p195d.C2933c;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.EnumC2946p;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p211y.p212d.C3056j;
import p063c.p118i.p195d.p211y.p214e.C3060a;
import p063c.p118i.p195d.p211y.p214e.C3061b;

/* renamed from: c.i.d.y.b */
/* loaded from: classes.dex */
public final class C3043b implements AbstractC2943m {
    /* renamed from: b */
    private static C2945o[] m15360b(C2933c c2933c, Map<EnumC2935e, ?> map, boolean z) {
        ArrayList arrayList = new ArrayList();
        C3061b m15226b = C3060a.m15226b(c2933c, map, z);
        for (C2947q[] c2947qArr : m15226b.m15219b()) {
            C2961e m15266i = C3056j.m15266i(m15226b.m15220a(), c2947qArr[4], c2947qArr[5], c2947qArr[6], c2947qArr[7], m15357e(c2947qArr), m15359c(c2947qArr));
            C2945o c2945o = new C2945o(m15266i.m15652h(), m15266i.m15655e(), c2947qArr, EnumC2931a.PDF_417);
            c2945o.m15738h(EnumC2946p.ERROR_CORRECTION_LEVEL, m15266i.m15658b());
            C3044c c3044c = (C3044c) m15266i.m15656d();
            if (c3044c != null) {
                c2945o.m15738h(EnumC2946p.PDF417_EXTRA_METADATA, c3044c);
            }
            arrayList.add(c2945o);
        }
        return (C2945o[]) arrayList.toArray(new C2945o[arrayList.size()]);
    }

    /* renamed from: c */
    private static int m15359c(C2947q[] c2947qArr) {
        return Math.max(Math.max(m15358d(c2947qArr[0], c2947qArr[4]), (m15358d(c2947qArr[6], c2947qArr[2]) * 17) / 18), Math.max(m15358d(c2947qArr[1], c2947qArr[5]), (m15358d(c2947qArr[7], c2947qArr[3]) * 17) / 18));
    }

    /* renamed from: d */
    private static int m15358d(C2947q c2947q, C2947q c2947q2) {
        if (c2947q == null || c2947q2 == null) {
            return 0;
        }
        return (int) Math.abs(c2947q.m15735c() - c2947q2.m15735c());
    }

    /* renamed from: e */
    private static int m15357e(C2947q[] c2947qArr) {
        return Math.min(Math.min(m15356f(c2947qArr[0], c2947qArr[4]), (m15356f(c2947qArr[6], c2947qArr[2]) * 17) / 18), Math.min(m15356f(c2947qArr[1], c2947qArr[5]), (m15356f(c2947qArr[7], c2947qArr[3]) * 17) / 18));
    }

    /* renamed from: f */
    private static int m15356f(C2947q c2947q, C2947q c2947q2) {
        return (c2947q == null || c2947q2 == null) ? SubsamplingScaleImageView.TILE_SIZE_AUTO : (int) Math.abs(c2947q.m15735c() - c2947q2.m15735c());
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    /* renamed from: a */
    public C2945o mo15218a(C2933c c2933c, Map<EnumC2935e, ?> map) {
        C2945o[] m15360b = m15360b(c2933c, map, false);
        if (m15360b == null || m15360b.length == 0 || m15360b[0] == null) {
            throw C2940j.m15749a();
        }
        return m15360b[0];
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    public void reset() {
    }
}
