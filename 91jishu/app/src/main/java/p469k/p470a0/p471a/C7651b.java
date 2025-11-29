package p469k.p470a0.p471a;

import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p188a0.C2771c;
import p446h.AbstractC7313d0;
import p446h.C7560y;
import p460i.C7584f;
import p469k.AbstractC7696h;

/* renamed from: k.a0.a.b */
/* loaded from: classes2.dex */
final class C7651b<T> implements AbstractC7696h<T, AbstractC7313d0> {

    /* renamed from: a */
    private static final C7560y f30422a = C7560y.m707e("application/json; charset=UTF-8");

    /* renamed from: b */
    private static final Charset f30423b = Charset.forName("UTF-8");

    /* renamed from: c */
    private final C2783f f30424c;

    /* renamed from: d */
    private final AbstractC2807v<T> f30425d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7651b(C2783f c2783f, AbstractC2807v<T> abstractC2807v) {
        this.f30424c = c2783f;
        this.f30425d = abstractC2807v;
    }

    @Override // p469k.AbstractC7696h
    /* renamed from: b */
    public AbstractC7313d0 mo318a(T t) {
        C7584f c7584f = new C7584f();
        C2771c m16036p = this.f30424c.m16036p(new OutputStreamWriter(c7584f.m635J(), f30423b));
        this.f30425d.mo15786f(m16036p, t);
        m16036p.close();
        return AbstractC7313d0.m1635d(f30422a, c7584f.mo515r());
    }
}
