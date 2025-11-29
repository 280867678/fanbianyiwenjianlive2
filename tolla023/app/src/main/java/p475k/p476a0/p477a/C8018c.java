package p475k.p476a0.p477a;

import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.C2820m;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p451h.AbstractC7666f0;
import p475k.AbstractC8062h;

/* renamed from: k.a0.a.c */
/* loaded from: classes2.dex */
final class C8018c<T> implements AbstractC8062h<AbstractC7666f0, T> {

    /* renamed from: a */
    private final C2807f f31298a;

    /* renamed from: b */
    private final AbstractC2831v<T> f31299b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8018c(C2807f c2807f, AbstractC2831v<T> abstractC2831v) {
        this.f31298a = c2807f;
        this.f31299b = abstractC2831v;
    }

    @Override // p475k.AbstractC8062h
    /* renamed from: b */
    public T mo350a(AbstractC7666f0 abstractC7666f0) {
        C2792a m17044o = this.f31298a.m17044o(abstractC7666f0.charStream());
        try {
            T mo16794d = this.f31299b.mo16794d(m17044o);
            if (m17044o.mo16897X() == EnumC2794b.END_DOCUMENT) {
                return mo16794d;
            }
            throw new C2820m("JSON document was not fully consumed.");
        } finally {
            abstractC7666f0.close();
        }
    }
}
