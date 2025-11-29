package p063c.p118i.p119a.p120a.p154n2.p163v;

import java.util.ArrayList;
import java.util.Collections;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2299d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p154n2.C2303h;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.v.d */
/* loaded from: classes.dex */
public final class C2364d extends AbstractC2299d {

    /* renamed from: o */
    private final C2419b0 f10139o = new C2419b0();

    public C2364d() {
        super("Mp4WebvttDecoder");
    }

    /* renamed from: B */
    private static C2296c m11416B(C2419b0 c2419b0, int i) {
        CharSequence charSequence = null;
        C2296c.C2298b c2298b = null;
        while (i > 0) {
            if (i < 8) {
                throw new C2303h("Incomplete vtt cue box header found.");
            }
            int mo8880n = c2419b0.mo8880n();
            int mo8880n2 = c2419b0.mo8880n();
            int i2 = mo8880n - 8;
            String m11902E = C2458p0.m11902E(c2419b0.mo8870d(), c2419b0.mo8871e(), i2);
            c2419b0.mo8866Q(i2);
            i = (i - 8) - i2;
            if (mo8880n2 == 1937011815) {
                c2298b = C2368h.m11462o(m11902E);
            } else if (mo8880n2 == 1885436268) {
                charSequence = C2368h.m11464q(null, m11902E.trim(), Collections.emptyList());
            }
        }
        if (charSequence == null) {
            charSequence = "";
        }
        return c2298b != null ? c2298b.mo8582m(charSequence).mo8570a() : C2368h.m11459l(charSequence);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2299d
    /* renamed from: y */
    protected AbstractC2301f mo8591y(byte[] bArr, int i, boolean z) {
        this.f10139o.mo8863N(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f10139o.mo8867a() > 0) {
            if (this.f10139o.mo8867a() < 8) {
                throw new C2303h("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int mo8880n = this.f10139o.mo8880n();
            if (this.f10139o.mo8880n() == 1987343459) {
                arrayList.add(m11416B(this.f10139o, mo8880n - 8));
            } else {
                this.f10139o.mo8866Q(mo8880n - 8);
            }
        }
        return new C2365e(arrayList);
    }
}
