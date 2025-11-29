package p063c.p118i.p195d.p205w;

import java.util.Map;
import p063c.p118i.p195d.AbstractC2943m;
import p063c.p118i.p195d.C2933c;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.EnumC2946p;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p205w.p206b.C2994c;

/* renamed from: c.i.d.w.a */
/* loaded from: classes.dex */
public final class C2991a implements AbstractC2943m {

    /* renamed from: a */
    private static final C2947q[] f12602a = new C2947q[0];

    /* renamed from: b */
    private final C2994c f12603b = new C2994c();

    /* renamed from: b */
    private static C2958b m15539b(C2958b c2958b) {
        int[] m15673f = c2958b.m15673f();
        if (m15673f != null) {
            int i = m15673f[0];
            int i2 = m15673f[1];
            int i3 = m15673f[2];
            int i4 = m15673f[3];
            C2958b c2958b2 = new C2958b(30, 33);
            for (int i5 = 0; i5 < 33; i5++) {
                int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
                for (int i7 = 0; i7 < 30; i7++) {
                    if (c2958b.m15675d(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                        c2958b2.m15667m(i7, i5);
                    }
                }
            }
            return c2958b2;
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    /* renamed from: a */
    public C2945o mo15218a(C2933c c2933c, Map<EnumC2935e, ?> map) {
        if (map == null || !map.containsKey(EnumC2935e.PURE_BARCODE)) {
            throw C2940j.m15749a();
        }
        C2961e m15527b = this.f12603b.m15527b(m15539b(c2933c.m15765a()), map);
        C2945o c2945o = new C2945o(m15527b.m15652h(), m15527b.m15655e(), f12602a, EnumC2931a.MAXICODE);
        String m15658b = m15527b.m15658b();
        if (m15658b != null) {
            c2945o.m15738h(EnumC2946p.ERROR_CORRECTION_LEVEL, m15658b);
        }
        return c2945o;
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    public void reset() {
    }
}
