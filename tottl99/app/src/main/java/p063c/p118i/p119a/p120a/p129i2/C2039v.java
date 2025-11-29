package p063c.p118i.p119a.p120a.p129i2;

import java.io.EOFException;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2132h;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.v */
/* loaded from: classes.dex */
public final class C2039v {

    /* renamed from: a */
    private final C2419b0 f9016a = new C2419b0(10);

    /* renamed from: a */
    public C2092a mo7839a(AbstractC1910k abstractC1910k, C2132h.AbstractC2133a abstractC2133a) {
        C2092a c2092a = null;
        int i = 0;
        while (true) {
            try {
                abstractC1910k.mo7653o(this.f9016a.mo8870d(), 0, 10);
                this.f9016a.mo8865P(0);
                if (this.f9016a.mo8856G() != 4801587) {
                    break;
                }
                this.f9016a.mo8866Q(3);
                int mo8852C = this.f9016a.mo8852C();
                int i2 = mo8852C + 10;
                if (c2092a == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f9016a.mo8870d(), 0, bArr, 0, 10);
                    abstractC1910k.mo7653o(bArr, 10, mo8852C);
                    c2092a = new C2132h(abstractC2133a).mo8087d(bArr, i2);
                } else {
                    abstractC1910k.mo7646g(mo8852C);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        abstractC1910k.mo7650k();
        abstractC1910k.mo7646g(i);
        return c2092a;
    }
}
