package p063c.p118i.p119a.p120a.p154n2.p156o;

import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2317d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.n2.o.a */
/* loaded from: classes.dex */
public final class C2342a extends AbstractC2317d {

    /* renamed from: o */
    private final C2343b f9963o;

    public C2342a(List<byte[]> list) {
        super("DvbDecoder");
        C2437b0 c2437b0 = new C2437b0(list.get(0));
        this.f9963o = new C2343b(c2437b0.m17615J(), c2437b0.m17615J());
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2317d
    /* renamed from: y */
    protected AbstractC2319f mo17795y(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f9963o.m17988r();
        }
        return new C2352c(this.f9963o.m18004b(bArr, i));
    }
}
