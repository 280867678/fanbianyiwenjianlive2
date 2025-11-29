package p063c.p118i.p119a.p120a.p129i2;

import java.io.EOFException;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2150h;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.v */
/* loaded from: classes.dex */
public final class C2057v {

    /* renamed from: a */
    private final C2437b0 f9022a = new C2437b0(10);

    /* renamed from: a */
    public C2110a m18884a(AbstractC1928k abstractC1928k, C2150h.AbstractC2151a abstractC2151a) {
        C2110a c2110a = null;
        int i = 0;
        while (true) {
            try {
                abstractC1928k.mo18889o(this.f9022a.m17604d(), 0, 10);
                this.f9022a.m17609P(0);
                if (this.f9022a.m17618G() != 4801587) {
                    break;
                }
                this.f9022a.m17608Q(3);
                int m17622C = this.f9022a.m17622C();
                int i2 = m17622C + 10;
                if (c2110a == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f9022a.m17604d(), 0, bArr, 0, 10);
                    abstractC1928k.mo18889o(bArr, 10, m17622C);
                    c2110a = new C2150h(abstractC2151a).m18592d(bArr, i2);
                } else {
                    abstractC1928k.mo18895g(m17622C);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        abstractC1928k.mo18892k();
        abstractC1928k.mo18895g(i);
        return c2110a;
    }
}
