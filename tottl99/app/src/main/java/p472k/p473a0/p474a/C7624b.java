package p472k.p473a0.p474a;

import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p188a0.C2753c;
import p448h.AbstractC7286d0;
import p448h.C7533y;
import p462i.C7557f;
import p472k.AbstractC7669h;

/* renamed from: k.a0.a.b */
/* loaded from: classes2.dex */
final class C7624b<T> implements AbstractC7669h<T, AbstractC7286d0> {

    /* renamed from: a */
    private static final C7533y f27573a = C7533y.m31965e("application/json; charset=UTF-8");

    /* renamed from: b */
    private static final Charset f27574b = Charset.forName("UTF-8");

    /* renamed from: c */
    private final C2765f f27575c;

    /* renamed from: d */
    private final AbstractC2789v<T> f27576d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7624b(C2765f c2765f, AbstractC2789v<T> abstractC2789v) {
        this.f27575c = c2765f;
        this.f27576d = abstractC2789v;
    }

    @Override // p472k.AbstractC7669h
    /* renamed from: b */
    public AbstractC7286d0 mo21084a(T t) {
        C7557f c7557f = new C7557f();
        C2753c mo9874p = this.f27575c.mo9874p(new OutputStreamWriter(c7557f.mo25978J(), f27574b));
        this.f27576d.mo9817f(mo9874p, t);
        mo9874p.close();
        return AbstractC7286d0.m30860d(f27573a, c7557f.mo26021r());
    }
}
