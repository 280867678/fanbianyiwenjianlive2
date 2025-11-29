package p063c.p118i.p119a.p120a.p154n2.p156o;

import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2299d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.n2.o.a */
/* loaded from: classes.dex */
public final class C2324a extends AbstractC2299d {

    /* renamed from: o */
    private final C2325b f9957o;

    public C2324a(List<byte[]> list) {
        super("DvbDecoder");
        C2419b0 c2419b0 = new C2419b0(list.get(0));
        this.f9957o = new C2325b(c2419b0.mo8859J(), c2419b0.mo8859J());
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2299d
    /* renamed from: y */
    protected AbstractC2301f mo8591y(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f9957o.mo8639r();
        }
        return new C2334c(this.f9957o.mo8638b(bArr, i));
    }
}
