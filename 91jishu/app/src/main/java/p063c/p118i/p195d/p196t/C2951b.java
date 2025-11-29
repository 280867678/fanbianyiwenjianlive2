package p063c.p118i.p195d.p196t;

import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2943m;
import p063c.p118i.p195d.AbstractC2948r;
import p063c.p118i.p195d.C2933c;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.EnumC2946p;
import p063c.p118i.p195d.p196t.p197c.C2952a;
import p063c.p118i.p195d.p196t.p198d.C2955a;
import p063c.p118i.p195d.p199u.C2961e;

/* renamed from: c.i.d.t.b */
/* loaded from: classes.dex */
public final class C2951b implements AbstractC2943m {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e A[LOOP:0: B:24:0x005c->B:25:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // p063c.p118i.p195d.AbstractC2943m
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2945o mo15218a(C2933c c2933c, Map<EnumC2935e, ?> map) {
        C2947q[] c2947qArr;
        C2947q[] c2947qArr2;
        C2937g c2937g;
        C2947q[] c2947qArr3;
        List<byte[]> m15659a;
        String m15658b;
        AbstractC2948r abstractC2948r;
        C2955a c2955a = new C2955a(c2933c.m15765a());
        C2961e c2961e = null;
        try {
            C2950a m15718a = c2955a.m15718a(false);
            c2947qArr = m15718a.m15645b();
            try {
                c2947qArr2 = c2947qArr;
                c2937g = null;
                c2961e = new C2952a().m15726c(m15718a);
                e = null;
            } catch (C2937g e) {
                e = e;
                c2947qArr2 = c2947qArr;
                c2937g = e;
                e = null;
                if (c2961e == null) {
                }
                c2947qArr3 = c2947qArr2;
                if (map != null) {
                    while (r11 < r0) {
                    }
                }
                C2945o c2945o = new C2945o(c2961e.m15652h(), c2961e.m15655e(), c2961e.m15657c(), c2947qArr3, EnumC2931a.AZTEC, System.currentTimeMillis());
                m15659a = c2961e.m15659a();
                if (m15659a != null) {
                }
                m15658b = c2961e.m15658b();
                if (m15658b != null) {
                }
                return c2945o;
            } catch (C2940j e2) {
                e = e2;
                c2947qArr2 = c2947qArr;
                c2937g = null;
                if (c2961e == null) {
                }
                c2947qArr3 = c2947qArr2;
                if (map != null) {
                }
                C2945o c2945o2 = new C2945o(c2961e.m15652h(), c2961e.m15655e(), c2961e.m15657c(), c2947qArr3, EnumC2931a.AZTEC, System.currentTimeMillis());
                m15659a = c2961e.m15659a();
                if (m15659a != null) {
                }
                m15658b = c2961e.m15658b();
                if (m15658b != null) {
                }
                return c2945o2;
            }
        } catch (C2937g e3) {
            e = e3;
            c2947qArr = null;
        } catch (C2940j e4) {
            e = e4;
            c2947qArr = null;
        }
        if (c2961e == null) {
            try {
                C2950a m15718a2 = c2955a.m15718a(true);
                c2947qArr2 = m15718a2.m15645b();
                c2961e = new C2952a().m15726c(m15718a2);
            } catch (C2937g | C2940j e5) {
                if (e != null) {
                    throw e;
                }
                if (c2937g == null) {
                    throw e5;
                }
                throw c2937g;
            }
        }
        c2947qArr3 = c2947qArr2;
        if (map != null && (abstractC2948r = (AbstractC2948r) map.get(EnumC2935e.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (C2947q c2947q : c2947qArr3) {
                abstractC2948r.m15732a(c2947q);
            }
        }
        C2945o c2945o22 = new C2945o(c2961e.m15652h(), c2961e.m15655e(), c2961e.m15657c(), c2947qArr3, EnumC2931a.AZTEC, System.currentTimeMillis());
        m15659a = c2961e.m15659a();
        if (m15659a != null) {
            c2945o22.m15738h(EnumC2946p.BYTE_SEGMENTS, m15659a);
        }
        m15658b = c2961e.m15658b();
        if (m15658b != null) {
            c2945o22.m15738h(EnumC2946p.ERROR_CORRECTION_LEVEL, m15658b);
        }
        return c2945o22;
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    public void reset() {
    }
}
