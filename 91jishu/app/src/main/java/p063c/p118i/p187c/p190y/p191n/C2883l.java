package p063c.p118i.p187c.p190y.p191n;

import p063c.p118i.p187c.AbstractC2793j;
import p063c.p118i.p187c.AbstractC2794k;
import p063c.p118i.p187c.AbstractC2795l;
import p063c.p118i.p187c.AbstractC2801r;
import p063c.p118i.p187c.AbstractC2802s;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p190y.C2851l;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.l */
/* loaded from: classes.dex */
public final class C2883l<T> extends AbstractC2807v<T> {

    /* renamed from: a */
    private final AbstractC2802s<T> f12369a;

    /* renamed from: b */
    private final AbstractC2794k<T> f12370b;

    /* renamed from: c */
    final C2783f f12371c;

    /* renamed from: d */
    private final C2930a<T> f12372d;

    /* renamed from: e */
    private final AbstractC2809w f12373e;

    /* renamed from: f */
    private final C2883l<T>.C2885b f12374f = new C2885b();

    /* renamed from: g */
    private AbstractC2807v<T> f12375g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.n.l$b */
    /* loaded from: classes.dex */
    public final class C2885b implements AbstractC2801r, AbstractC2793j {
        private C2885b() {
            C2883l.this = r1;
        }
    }

    public C2883l(AbstractC2802s<T> abstractC2802s, AbstractC2794k<T> abstractC2794k, C2783f c2783f, C2930a<T> c2930a, AbstractC2809w abstractC2809w) {
        this.f12369a = abstractC2802s;
        this.f12370b = abstractC2794k;
        this.f12371c = c2783f;
        this.f12372d = c2930a;
        this.f12373e = abstractC2809w;
    }

    /* renamed from: g */
    private AbstractC2807v<T> m15851g() {
        AbstractC2807v<T> abstractC2807v = this.f12375g;
        if (abstractC2807v != null) {
            return abstractC2807v;
        }
        AbstractC2807v<T> m16039m = this.f12371c.m16039m(this.f12373e, this.f12372d);
        this.f12375g = m16039m;
        return m16039m;
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: d */
    public T mo15787d(C2768a c2768a) {
        if (this.f12370b == null) {
            return m15851g().mo15787d(c2768a);
        }
        AbstractC2795l m15914a = C2851l.m15914a(c2768a);
        if (!m15914a.m16005f()) {
            return this.f12370b.m16010a(m15914a, this.f12372d.m15769e(), this.f12374f);
        }
        return null;
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: f */
    public void mo15786f(C2771c c2771c, T t) {
        AbstractC2802s<T> abstractC2802s = this.f12369a;
        if (abstractC2802s == null) {
            m15851g().mo15786f(c2771c, t);
        } else if (t == null) {
            c2771c.mo15877K();
        } else {
            C2851l.m15913b(abstractC2802s.m15987a(t, this.f12372d.m15769e(), this.f12374f), c2771c);
        }
    }
}
