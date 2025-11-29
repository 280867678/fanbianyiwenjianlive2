package p063c.p118i.p195d.p196t;

import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2925m;
import p063c.p118i.p195d.AbstractC2930r;
import p063c.p118i.p195d.C2915c;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.EnumC2928p;
import p063c.p118i.p195d.p196t.p197c.C2934a;
import p063c.p118i.p195d.p196t.p198d.C2937a;
import p063c.p118i.p195d.p199u.C2943e;

/* renamed from: c.i.d.t.b */
/* loaded from: classes.dex */
public final class C2933b implements AbstractC2925m {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e A[LOOP:0: B:24:0x005c->B:25:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // p063c.p118i.p195d.AbstractC2925m
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2927o mo10136a(C2915c c2915c, Map<EnumC2917e, ?> map) {
        C2929q[] c2929qArr;
        C2929q[] c2929qArr2;
        C2919g c2919g;
        C2929q[] c2929qArr3;
        List<byte[]> mo10209a;
        String mo10210b;
        AbstractC2930r abstractC2930r;
        C2937a c2937a = new C2937a(c2915c.mo10121a());
        C2943e c2943e = null;
        try {
            C2932a mo10160a = c2937a.mo10160a(false);
            c2929qArr = mo10160a.mo10225b();
            try {
                c2929qArr2 = c2929qArr;
                c2919g = null;
                c2943e = new C2934a().mo10159c(mo10160a);
                e = null;
            } catch (C2919g e) {
                e = e;
                c2929qArr2 = c2929qArr;
                c2919g = e;
                e = null;
                if (c2943e == null) {
                }
                c2929qArr3 = c2929qArr2;
                if (map != null) {
                    while (r11 < r0) {
                    }
                }
                C2927o c2927o = new C2927o(c2943e.mo10216h(), c2943e.mo10213e(), c2943e.mo10211c(), c2929qArr3, EnumC2913a.AZTEC, System.currentTimeMillis());
                mo10209a = c2943e.mo10209a();
                if (mo10209a != null) {
                }
                mo10210b = c2943e.mo10210b();
                if (mo10210b != null) {
                }
                return c2927o;
            } catch (C2922j e2) {
                e = e2;
                c2929qArr2 = c2929qArr;
                c2919g = null;
                if (c2943e == null) {
                }
                c2929qArr3 = c2929qArr2;
                if (map != null) {
                }
                C2927o c2927o2 = new C2927o(c2943e.mo10216h(), c2943e.mo10213e(), c2943e.mo10211c(), c2929qArr3, EnumC2913a.AZTEC, System.currentTimeMillis());
                mo10209a = c2943e.mo10209a();
                if (mo10209a != null) {
                }
                mo10210b = c2943e.mo10210b();
                if (mo10210b != null) {
                }
                return c2927o2;
            }
        } catch (C2919g e3) {
            e = e3;
            c2929qArr = null;
        } catch (C2922j e4) {
            e = e4;
            c2929qArr = null;
        }
        if (c2943e == null) {
            try {
                C2932a mo10160a2 = c2937a.mo10160a(true);
                c2929qArr2 = mo10160a2.mo10225b();
                c2943e = new C2934a().mo10159c(mo10160a2);
            } catch (C2919g | C2922j e5) {
                if (e != null) {
                    throw e;
                }
                if (c2919g == null) {
                    throw e5;
                }
                throw c2919g;
            }
        }
        c2929qArr3 = c2929qArr2;
        if (map != null && (abstractC2930r = (AbstractC2930r) map.get(EnumC2917e.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (C2929q c2929q : c2929qArr3) {
                abstractC2930r.mo10155a(c2929q);
            }
        }
        C2927o c2927o22 = new C2927o(c2943e.mo10216h(), c2943e.mo10213e(), c2943e.mo10211c(), c2929qArr3, EnumC2913a.AZTEC, System.currentTimeMillis());
        mo10209a = c2943e.mo10209a();
        if (mo10209a != null) {
            c2927o22.mo10148h(EnumC2928p.BYTE_SEGMENTS, mo10209a);
        }
        mo10210b = c2943e.mo10210b();
        if (mo10210b != null) {
            c2927o22.mo10148h(EnumC2928p.ERROR_CORRECTION_LEVEL, mo10210b);
        }
        return c2927o22;
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    public void reset() {
    }
}
