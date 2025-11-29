package p469k.p470a0.p471a;

import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.C2796m;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p446h.AbstractC7323f0;
import p469k.AbstractC7696h;

/* renamed from: k.a0.a.c */
/* loaded from: classes2.dex */
final class C7652c<T> implements AbstractC7696h<AbstractC7323f0, T> {

    /* renamed from: a */
    private final C2783f f30426a;

    /* renamed from: b */
    private final AbstractC2807v<T> f30427b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7652c(C2783f c2783f, AbstractC2807v<T> abstractC2807v) {
        this.f30426a = c2783f;
        this.f30427b = abstractC2807v;
    }

    @Override // p469k.AbstractC7696h
    /* renamed from: b */
    public T mo318a(AbstractC7323f0 abstractC7323f0) {
        C2768a m16037o = this.f30426a.m16037o(abstractC7323f0.charStream());
        try {
            T mo15787d = this.f30427b.mo15787d(m16037o);
            if (m16037o.mo15890V() == EnumC2770b.END_DOCUMENT) {
                return mo15787d;
            }
            throw new C2796m("JSON document was not fully consumed.");
        } finally {
            abstractC7323f0.close();
        }
    }
}
