package p472k.p473a0.p474a;

import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.C2778m;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p448h.AbstractC7296f0;
import p472k.AbstractC7669h;

/* renamed from: k.a0.a.c */
/* loaded from: classes2.dex */
final class C7625c<T> implements AbstractC7669h<AbstractC7296f0, T> {

    /* renamed from: a */
    private final C2765f f27577a;

    /* renamed from: b */
    private final AbstractC2789v<T> f27578b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7625c(C2765f c2765f, AbstractC2789v<T> abstractC2789v) {
        this.f27577a = c2765f;
        this.f27578b = abstractC2789v;
    }

    @Override // p472k.AbstractC7669h
    /* renamed from: b */
    public T mo21084a(AbstractC7296f0 abstractC7296f0) {
        C2750a mo9873o = this.f27577a.mo9873o(abstractC7296f0.charStream());
        try {
            T mo9816d = this.f27578b.mo9816d(mo9873o);
            if (mo9873o.mo9835V() == EnumC2752b.END_DOCUMENT) {
                return mo9816d;
            }
            throw new C2778m("JSON document was not fully consumed.");
        } finally {
            abstractC7296f0.close();
        }
    }
}
