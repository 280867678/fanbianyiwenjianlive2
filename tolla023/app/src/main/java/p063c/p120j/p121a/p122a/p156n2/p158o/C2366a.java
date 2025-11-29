package p063c.p120j.p121a.p122a.p156n2.p158o;

import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2341d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.n2.o.a */
/* loaded from: classes.dex */
public final class C2366a extends AbstractC2341d {

    /* renamed from: o */
    private final C2367b f9991o;

    public C2366a(List<byte[]> list) {
        super("DvbDecoder");
        C2461b0 c2461b0 = new C2461b0(list.get(0));
        this.f9991o = new C2367b(c2461b0.m18622J(), c2461b0.m18622J());
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2341d
    /* renamed from: y */
    protected AbstractC2343f mo18802y(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f9991o.m18995r();
        }
        return new C2376c(this.f9991o.m19011b(bArr, i));
    }
}
