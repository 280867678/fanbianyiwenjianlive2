package p063c.p120j.p197d.p198t;

import java.util.List;
import java.util.Map;
import p063c.p120j.p197d.AbstractC2967m;
import p063c.p120j.p197d.AbstractC2972r;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.EnumC2970p;
import p063c.p120j.p197d.p198t.p199c.C2976a;
import p063c.p120j.p197d.p198t.p200d.C2979a;
import p063c.p120j.p197d.p201u.C2985e;

/* renamed from: c.j.d.t.b */
/* loaded from: classes.dex */
public final class C2975b implements AbstractC2967m {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e A[LOOP:0: B:25:0x005c->B:26:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // p063c.p120j.p197d.AbstractC2967m
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2969o mo16225a(C2957c c2957c, Map<EnumC2959e, ?> map) {
        C2971q[] c2971qArr;
        C2971q[] c2971qArr2;
        C2961g c2961g;
        C2971q[] c2971qArr3;
        List<byte[]> m16666a;
        String m16665b;
        AbstractC2972r abstractC2972r;
        C2974a m16725a;
        C2979a c2979a = new C2979a(c2957c.m16772a());
        C2985e c2985e = null;
        try {
            m16725a = c2979a.m16725a(false);
            c2971qArr = m16725a.m16652b();
        } catch (C2961g e) {
            e = e;
            c2971qArr = null;
        } catch (C2964j e2) {
            e = e2;
            c2971qArr = null;
        }
        try {
            c2971qArr2 = c2971qArr;
            c2961g = null;
            c2985e = new C2976a().m16733c(m16725a);
            e = null;
        } catch (C2961g e3) {
            e = e3;
            c2971qArr2 = c2971qArr;
            c2961g = e;
            e = null;
            if (c2985e == null) {
            }
            c2971qArr3 = c2971qArr2;
            if (map != null) {
                while (r11 < r0) {
                }
            }
            C2969o c2969o = new C2969o(c2985e.m16659h(), c2985e.m16662e(), c2985e.m16664c(), c2971qArr3, EnumC2955a.AZTEC, System.currentTimeMillis());
            m16666a = c2985e.m16666a();
            if (m16666a != null) {
            }
            m16665b = c2985e.m16665b();
            if (m16665b != null) {
            }
            return c2969o;
        } catch (C2964j e4) {
            e = e4;
            c2971qArr2 = c2971qArr;
            c2961g = null;
            if (c2985e == null) {
            }
            c2971qArr3 = c2971qArr2;
            if (map != null) {
            }
            C2969o c2969o2 = new C2969o(c2985e.m16659h(), c2985e.m16662e(), c2985e.m16664c(), c2971qArr3, EnumC2955a.AZTEC, System.currentTimeMillis());
            m16666a = c2985e.m16666a();
            if (m16666a != null) {
            }
            m16665b = c2985e.m16665b();
            if (m16665b != null) {
            }
            return c2969o2;
        }
        if (c2985e == null) {
            try {
                C2974a m16725a2 = c2979a.m16725a(true);
                c2971qArr2 = m16725a2.m16652b();
                c2985e = new C2976a().m16733c(m16725a2);
            } catch (C2961g | C2964j e5) {
                if (e != null) {
                    throw e;
                }
                if (c2961g == null) {
                    throw e5;
                }
                throw c2961g;
            }
        }
        c2971qArr3 = c2971qArr2;
        if (map != null && (abstractC2972r = (AbstractC2972r) map.get(EnumC2959e.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (C2971q c2971q : c2971qArr3) {
                abstractC2972r.m16739a(c2971q);
            }
        }
        C2969o c2969o22 = new C2969o(c2985e.m16659h(), c2985e.m16662e(), c2985e.m16664c(), c2971qArr3, EnumC2955a.AZTEC, System.currentTimeMillis());
        m16666a = c2985e.m16666a();
        if (m16666a != null) {
            c2969o22.m16745h(EnumC2970p.BYTE_SEGMENTS, m16666a);
        }
        m16665b = c2985e.m16665b();
        if (m16665b != null) {
            c2969o22.m16745h(EnumC2970p.ERROR_CORRECTION_LEVEL, m16665b);
        }
        return c2969o22;
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    public void reset() {
    }
}
