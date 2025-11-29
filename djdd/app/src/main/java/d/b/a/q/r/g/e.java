package d.b.a.q.r.g;

import a.b.a.g0;
import d.b.a.q.p.q;
import d.b.a.q.r.e.b;

/* compiled from: GifDrawableResource.java */
/* loaded from: classes.dex */
public class e extends b<c> implements q {
    public e(c cVar) {
        super(cVar);
    }

    @Override // d.b.a.q.p.u
    public void a() {
        ((c) this.f7021a).stop();
        ((c) this.f7021a).j();
    }

    @Override // d.b.a.q.p.u
    public int b() {
        return ((c) this.f7021a).h();
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<c> c() {
        return c.class;
    }

    @Override // d.b.a.q.r.e.b, d.b.a.q.p.q
    public void initialize() {
        ((c) this.f7021a).d().prepareToDraw();
    }
}
