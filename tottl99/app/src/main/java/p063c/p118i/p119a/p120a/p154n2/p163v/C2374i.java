package p063c.p118i.p119a.p120a.p154n2.p163v;

import android.text.TextUtils;
import java.util.ArrayList;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2299d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2303h;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.n2.v.i */
/* loaded from: classes.dex */
public final class C2374i extends AbstractC2299d {

    /* renamed from: o */
    private final C2419b0 f10185o = new C2419b0();

    /* renamed from: p */
    private final C2363c f10186p = new C2363c();

    public C2374i() {
        super("WebvttDecoder");
    }

    /* renamed from: B */
    private static int m11485B(C2419b0 c2419b0) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = c2419b0.mo8871e();
            String mo8882p = c2419b0.mo8882p();
            i = mo8882p == null ? 0 : "STYLE".equals(mo8882p) ? 2 : mo8882p.startsWith("NOTE") ? 1 : 3;
        }
        c2419b0.mo8865P(i2);
        return i;
    }

    /* renamed from: C */
    private static void m11486C(C2419b0 c2419b0) {
        do {
        } while (!TextUtils.isEmpty(c2419b0.mo8882p()));
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2299d
    /* renamed from: y */
    protected AbstractC2301f mo8591y(byte[] bArr, int i, boolean z) {
        C2367g m11460m;
        this.f10185o.mo8863N(bArr, i);
        ArrayList arrayList = new ArrayList();
        try {
            C2375j.m11492e(this.f10185o);
            do {
            } while (!TextUtils.isEmpty(this.f10185o.mo8882p()));
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int m11485B = m11485B(this.f10185o);
                if (m11485B == 0) {
                    return new C2376k(arrayList2);
                }
                if (m11485B == 1) {
                    m11486C(this.f10185o);
                } else if (m11485B == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new C2303h("A style block was found after the first cue.");
                    }
                    this.f10185o.mo8882p();
                    arrayList.addAll(this.f10186p.mo8683d(this.f10185o));
                } else if (m11485B == 3 && (m11460m = C2368h.m11460m(this.f10185o, arrayList)) != null) {
                    arrayList2.add(m11460m);
                }
            }
        } catch (C1834h1 e) {
            throw new C2303h(e);
        }
    }
}
