package p063c.p118i.p119a.p120a.p154n2.p163v;

import android.text.TextUtils;
import java.util.ArrayList;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2317d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2321h;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.n2.v.i */
/* loaded from: classes.dex */
public final class C2392i extends AbstractC2317d {

    /* renamed from: o */
    private final C2437b0 f10191o = new C2437b0();

    /* renamed from: p */
    private final C2381c f10192p = new C2381c();

    public C2392i() {
        super("WebvttDecoder");
    }

    /* renamed from: B */
    private static int m17797B(C2437b0 c2437b0) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = c2437b0.m17603e();
            String m17592p = c2437b0.m17592p();
            i = m17592p == null ? 0 : "STYLE".equals(m17592p) ? 2 : m17592p.startsWith("NOTE") ? 1 : 3;
        }
        c2437b0.m17609P(i2);
        return i;
    }

    /* renamed from: C */
    private static void m17796C(C2437b0 c2437b0) {
        do {
        } while (!TextUtils.isEmpty(c2437b0.m17592p()));
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2317d
    /* renamed from: y */
    protected AbstractC2319f mo17795y(byte[] bArr, int i, boolean z) {
        C2385g m17822m;
        this.f10191o.m17611N(bArr, i);
        ArrayList arrayList = new ArrayList();
        try {
            C2393j.m17790e(this.f10191o);
            do {
            } while (!TextUtils.isEmpty(this.f10191o.m17592p()));
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int m17797B = m17797B(this.f10191o);
                if (m17797B == 0) {
                    return new C2394k(arrayList2);
                }
                if (m17797B == 1) {
                    m17796C(this.f10191o);
                } else if (m17797B == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new C2321h("A style block was found after the first cue.");
                    }
                    this.f10191o.m17592p();
                    arrayList.addAll(this.f10192p.m17871d(this.f10191o));
                } else if (m17797B == 3 && (m17822m = C2386h.m17822m(this.f10191o, arrayList)) != null) {
                    arrayList2.add(m17822m);
                }
            }
        } catch (C1852h1 e) {
            throw new C2321h(e);
        }
    }
}
