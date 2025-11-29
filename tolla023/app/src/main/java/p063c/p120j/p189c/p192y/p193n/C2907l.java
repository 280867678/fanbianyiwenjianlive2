package p063c.p120j.p189c.p192y.p193n;

import p063c.p120j.p189c.AbstractC2817j;
import p063c.p120j.p189c.AbstractC2818k;
import p063c.p120j.p189c.AbstractC2819l;
import p063c.p120j.p189c.AbstractC2825r;
import p063c.p120j.p189c.AbstractC2826s;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p192y.C2875l;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.l */
/* loaded from: classes.dex */
public final class C2907l<T> extends AbstractC2831v<T> {

    /* renamed from: a */
    private final AbstractC2826s<T> f12397a;

    /* renamed from: b */
    private final AbstractC2818k<T> f12398b;

    /* renamed from: c */
    final C2807f f12399c;

    /* renamed from: d */
    private final C2954a<T> f12400d;

    /* renamed from: e */
    private final AbstractC2833w f12401e;

    /* renamed from: f */
    private final C2907l<T>.C2909b f12402f = new C2909b();

    /* renamed from: g */
    private AbstractC2831v<T> f12403g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.c.y.n.l$b */
    /* loaded from: classes.dex */
    public final class C2909b implements AbstractC2825r, AbstractC2817j {
        private C2909b() {
            C2907l.this = r1;
        }
    }

    public C2907l(AbstractC2826s<T> abstractC2826s, AbstractC2818k<T> abstractC2818k, C2807f c2807f, C2954a<T> c2954a, AbstractC2833w abstractC2833w) {
        this.f12397a = abstractC2826s;
        this.f12398b = abstractC2818k;
        this.f12399c = c2807f;
        this.f12400d = c2954a;
        this.f12401e = abstractC2833w;
    }

    /* renamed from: g */
    private AbstractC2831v<T> m16858g() {
        AbstractC2831v<T> abstractC2831v = this.f12403g;
        if (abstractC2831v != null) {
            return abstractC2831v;
        }
        AbstractC2831v<T> m17046m = this.f12399c.m17046m(this.f12401e, this.f12400d);
        this.f12403g = m17046m;
        return m17046m;
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: d */
    public T mo16794d(C2792a c2792a) {
        if (this.f12398b == null) {
            return m16858g().mo16794d(c2792a);
        }
        AbstractC2819l m16921a = C2875l.m16921a(c2792a);
        if (!m16921a.m17012f()) {
            return this.f12398b.m17017a(m16921a, this.f12400d.m16776e(), this.f12402f);
        }
        return null;
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: f */
    public void mo16793f(C2795c c2795c, T t) {
        AbstractC2826s<T> abstractC2826s = this.f12397a;
        if (abstractC2826s == null) {
            m16858g().mo16793f(c2795c, t);
        } else if (t == null) {
            c2795c.mo16884M();
        } else {
            C2875l.m16920b(abstractC2826s.m16994a(t, this.f12400d.m16776e(), this.f12402f), c2795c);
        }
    }
}
