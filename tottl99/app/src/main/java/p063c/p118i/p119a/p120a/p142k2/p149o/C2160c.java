package p063c.p118i.p119a.p120a.p142k2.p149o;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2102h;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2099e;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;

/* renamed from: c.i.a.a.k2.o.c */
/* loaded from: classes.dex */
public final class C2160c extends AbstractC2102h {

    /* renamed from: a */
    private final C2419b0 f9314a = new C2419b0();

    /* renamed from: b */
    private final C2417a0 f9315b = new C2417a0();

    /* renamed from: c */
    private C2449m0 f9316c;

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2102h
    /* renamed from: b */
    protected C2092a mo7988b(C2099e c2099e, ByteBuffer byteBuffer) {
        C2449m0 c2449m0 = this.f9316c;
        if (c2449m0 == null || c2099e.f9204i != c2449m0.mo8959e()) {
            C2449m0 c2449m02 = new C2449m0(c2099e.f7725e);
            this.f9316c = c2449m02;
            c2449m02.mo8955a(c2099e.f7725e - c2099e.f9204i);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f9314a.mo8863N(array, limit);
        this.f9315b.mo8844o(array, limit);
        this.f9315b.mo8847r(39);
        long mo8837h = (this.f9315b.mo8837h(1) << 32) | this.f9315b.mo8837h(32);
        this.f9315b.mo8847r(20);
        int mo8837h2 = this.f9315b.mo8837h(12);
        int mo8837h3 = this.f9315b.mo8837h(8);
        C2092a.AbstractC2094b abstractC2094b = null;
        this.f9314a.mo8866Q(14);
        if (mo8837h3 == 0) {
            abstractC2094b = new C2164e();
        } else if (mo8837h3 == 255) {
            abstractC2094b = C2157a.m10331l(this.f9314a, mo8837h2, mo8837h);
        } else if (mo8837h3 == 4) {
            abstractC2094b = C2166f.m10344l(this.f9314a);
        } else if (mo8837h3 == 5) {
            abstractC2094b = C2161d.m10337l(this.f9314a, mo8837h, this.f9316c);
        } else if (mo8837h3 == 6) {
            abstractC2094b = C2170g.m10358l(this.f9314a, mo8837h, this.f9316c);
        }
        return abstractC2094b == null ? new C2092a(new C2092a.AbstractC2094b[0]) : new C2092a(abstractC2094b);
    }
}
