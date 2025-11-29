package p063c.p118i.p119a.p120a.p142k2.p149o;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2120h;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2117e;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;

/* renamed from: c.i.a.a.k2.o.c */
/* loaded from: classes.dex */
public final class C2178c extends AbstractC2120h {

    /* renamed from: a */
    private final C2437b0 f9320a = new C2437b0();

    /* renamed from: b */
    private final C2435a0 f9321b = new C2435a0();

    /* renamed from: c */
    private C2467m0 f9322c;

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2120h
    /* renamed from: b */
    protected C2110a mo18540b(C2117e c2117e, ByteBuffer byteBuffer) {
        C2467m0 c2467m0 = this.f9322c;
        if (c2467m0 == null || c2117e.f9210i != c2467m0.m17484e()) {
            C2467m0 c2467m02 = new C2467m0(c2117e.f7731e);
            this.f9322c = c2467m02;
            c2467m02.m17488a(c2117e.f7731e - c2117e.f9210i);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f9320a.m17611N(array, limit);
        this.f9321b.m17629o(array, limit);
        this.f9321b.m17626r(39);
        long m17636h = (this.f9321b.m17636h(1) << 32) | this.f9321b.m17636h(32);
        this.f9321b.m17626r(20);
        int m17636h2 = this.f9321b.m17636h(12);
        int m17636h3 = this.f9321b.m17636h(8);
        C2110a.AbstractC2112b abstractC2112b = null;
        this.f9320a.m17608Q(14);
        if (m17636h3 == 0) {
            abstractC2112b = new C2182e();
        } else if (m17636h3 == 255) {
            abstractC2112b = C2175a.m18543l(this.f9320a, m17636h2, m17636h);
        } else if (m17636h3 == 4) {
            abstractC2112b = C2184f.m18532l(this.f9320a);
        } else if (m17636h3 == 5) {
            abstractC2112b = C2179d.m18539l(this.f9320a, m17636h, this.f9322c);
        } else if (m17636h3 == 6) {
            abstractC2112b = C2188g.m18518l(this.f9320a, m17636h, this.f9322c);
        }
        return abstractC2112b == null ? new C2110a(new C2110a.AbstractC2112b[0]) : new C2110a(abstractC2112b);
    }
}
