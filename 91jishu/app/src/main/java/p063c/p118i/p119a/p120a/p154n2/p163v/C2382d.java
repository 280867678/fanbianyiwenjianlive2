package p063c.p118i.p119a.p120a.p154n2.p163v;

import java.util.ArrayList;
import java.util.Collections;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2317d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p154n2.C2321h;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.v.d */
/* loaded from: classes.dex */
public final class C2382d extends AbstractC2317d {

    /* renamed from: o */
    private final C2437b0 f10145o = new C2437b0();

    public C2382d() {
        super("Mp4WebvttDecoder");
    }

    /* renamed from: B */
    private static C2314c m17861B(C2437b0 c2437b0, int i) {
        CharSequence charSequence = null;
        C2314c.C2316b c2316b = null;
        while (i > 0) {
            if (i < 8) {
                throw new C2321h("Incomplete vtt cue box header found.");
            }
            int m17594n = c2437b0.m17594n();
            int m17594n2 = c2437b0.m17594n();
            int i2 = m17594n - 8;
            String m17447E = C2476p0.m17447E(c2437b0.m17604d(), c2437b0.m17603e(), i2);
            c2437b0.m17608Q(i2);
            i = (i - 8) - i2;
            if (m17594n2 == 1937011815) {
                c2316b = C2386h.m17820o(m17447E);
            } else if (m17594n2 == 1885436268) {
                charSequence = C2386h.m17818q(null, m17447E.trim(), Collections.emptyList());
            }
        }
        if (charSequence == null) {
            charSequence = "";
        }
        return c2316b != null ? c2316b.m18129m(charSequence).m18141a() : C2386h.m17823l(charSequence);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2317d
    /* renamed from: y */
    protected AbstractC2319f mo17795y(byte[] bArr, int i, boolean z) {
        this.f10145o.m17611N(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f10145o.m17607a() > 0) {
            if (this.f10145o.m17607a() < 8) {
                throw new C2321h("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int m17594n = this.f10145o.m17594n();
            if (this.f10145o.m17594n() == 1987343459) {
                arrayList.add(m17861B(this.f10145o, m17594n - 8));
            } else {
                this.f10145o.m17608Q(m17594n - 8);
            }
        }
        return new C2383e(arrayList);
    }
}
