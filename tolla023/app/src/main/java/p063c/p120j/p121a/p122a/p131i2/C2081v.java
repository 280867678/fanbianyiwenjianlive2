package p063c.p120j.p121a.p122a.p131i2;

import java.io.EOFException;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2174h;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.v */
/* loaded from: classes.dex */
public final class C2081v {

    /* renamed from: a */
    private final C2461b0 f9050a = new C2461b0(10);

    /* renamed from: a */
    public C2134a m19891a(AbstractC1952k abstractC1952k, C2174h.AbstractC2175a abstractC2175a) {
        C2134a c2134a = null;
        int i = 0;
        while (true) {
            try {
                abstractC1952k.mo19896o(this.f9050a.m18611d(), 0, 10);
                this.f9050a.m18616P(0);
                if (this.f9050a.m18625G() != 4801587) {
                    break;
                }
                this.f9050a.m18615Q(3);
                int m18629C = this.f9050a.m18629C();
                int i2 = m18629C + 10;
                if (c2134a == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f9050a.m18611d(), 0, bArr, 0, 10);
                    abstractC1952k.mo19896o(bArr, 10, m18629C);
                    c2134a = new C2174h(abstractC2175a).m19599d(bArr, i2);
                } else {
                    abstractC1952k.mo19902g(m18629C);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        abstractC1952k.mo19899k();
        abstractC1952k.mo19902g(i);
        return c2134a;
    }
}
