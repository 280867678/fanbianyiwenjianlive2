package p063c.p118i.p187c.p190y.p191n;

import p063c.p118i.p187c.AbstractC2775j;
import p063c.p118i.p187c.AbstractC2776k;
import p063c.p118i.p187c.AbstractC2777l;
import p063c.p118i.p187c.AbstractC2783r;
import p063c.p118i.p187c.AbstractC2784s;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p190y.C2833l;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.l */
/* loaded from: classes.dex */
public final class C2865l<T> extends AbstractC2789v<T> {

    /* renamed from: a */
    private final AbstractC2784s<T> f12363a;

    /* renamed from: b */
    private final AbstractC2776k<T> f12364b;

    /* renamed from: c */
    final C2765f f12365c;

    /* renamed from: d */
    private final C2912a<T> f12366d;

    /* renamed from: e */
    private final AbstractC2791w f12367e;

    /* renamed from: f */
    private final C2865l<T>.C2867b f12368f = new C2867b();

    /* renamed from: g */
    private AbstractC2789v<T> f12369g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.n.l$b */
    /* loaded from: classes.dex */
    public final class C2867b implements AbstractC2783r, AbstractC2775j {
        private C2867b() {
            C2865l.this = r1;
        }
    }

    public C2865l(AbstractC2784s<T> abstractC2784s, AbstractC2776k<T> abstractC2776k, C2765f c2765f, C2912a<T> c2912a, AbstractC2791w abstractC2791w) {
        this.f12363a = abstractC2784s;
        this.f12364b = abstractC2776k;
        this.f12365c = c2765f;
        this.f12366d = c2912a;
        this.f12367e = abstractC2791w;
    }

    /* renamed from: g */
    private AbstractC2789v<T> m13784g() {
        AbstractC2789v<T> abstractC2789v = this.f12369g;
        if (abstractC2789v != null) {
            return abstractC2789v;
        }
        AbstractC2789v<T> mo9872m = this.f12365c.mo9872m(this.f12367e, this.f12366d);
        this.f12369g = mo9872m;
        return mo9872m;
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: d */
    public T mo9816d(C2750a c2750a) {
        if (this.f12364b == null) {
            return m13784g().mo9816d(c2750a);
        }
        AbstractC2777l m13689a = C2833l.m13689a(c2750a);
        if (!m13689a.mo9908f()) {
            return this.f12364b.mo9903a(m13689a, this.f12366d.mo10111e(), this.f12368f);
        }
        return null;
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: f */
    public void mo9817f(C2753c c2753c, T t) {
        AbstractC2784s<T> abstractC2784s = this.f12363a;
        if (abstractC2784s == null) {
            m13784g().mo9817f(c2753c, t);
        } else if (t == null) {
            c2753c.mo9850K();
        } else {
            C2833l.m13690b(abstractC2784s.mo9931a(t, this.f12366d.mo10111e(), this.f12368f), c2753c);
        }
    }
}
