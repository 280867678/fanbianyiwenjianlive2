package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0980h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.j */
/* loaded from: classes.dex */
public class C0999j extends AbstractC1008p {
    public C0999j(C0974e c0974e) {
        super(c0974e);
        c0974e.f5186f.mo22037f();
        c0974e.f5188g.mo22037f();
        this.f5401f = ((C0980h) c0974e).m22151f1();
    }

    /* renamed from: q */
    private void m22061q(C0994f c0994f) {
        this.f5403h.f5364k.add(c0994f);
        c0994f.f5365l.add(this.f5403h);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p, p006b.p021e.p024b.p025k.p026n.AbstractC0992d
    /* renamed from: a */
    public void mo22042a(AbstractC0992d abstractC0992d) {
        C0994f c0994f = this.f5403h;
        if (c0994f.f5356c && !c0994f.f5363j) {
            this.f5403h.mo22075d((int) ((c0994f.f5365l.get(0).f5360g * ((C0980h) this.f5397b).m22144i1()) + 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: d */
    public void mo22039d() {
        C0994f c0994f;
        AbstractC1008p abstractC1008p;
        C0994f c0994f2;
        C0980h c0980h = (C0980h) this.f5397b;
        int m22149g1 = c0980h.m22149g1();
        int m22146h1 = c0980h.m22146h1();
        c0980h.m22144i1();
        if (c0980h.m22151f1() == 1) {
            C0994f c0994f3 = this.f5403h;
            if (m22149g1 != -1) {
                c0994f3.f5365l.add(this.f5397b.f5173W.f5186f.f5403h);
                this.f5397b.f5173W.f5186f.f5403h.f5364k.add(this.f5403h);
                c0994f2 = this.f5403h;
            } else if (m22146h1 != -1) {
                c0994f3.f5365l.add(this.f5397b.f5173W.f5186f.f5404i);
                this.f5397b.f5173W.f5186f.f5404i.f5364k.add(this.f5403h);
                c0994f2 = this.f5403h;
                m22149g1 = -m22146h1;
            } else {
                c0994f3.f5355b = true;
                c0994f3.f5365l.add(this.f5397b.f5173W.f5186f.f5404i);
                this.f5397b.f5173W.f5186f.f5404i.f5364k.add(this.f5403h);
                m22061q(this.f5397b.f5186f.f5403h);
                abstractC1008p = this.f5397b.f5186f;
            }
            c0994f2.f5359f = m22149g1;
            m22061q(this.f5397b.f5186f.f5403h);
            abstractC1008p = this.f5397b.f5186f;
        } else {
            C0994f c0994f4 = this.f5403h;
            if (m22149g1 != -1) {
                c0994f4.f5365l.add(this.f5397b.f5173W.f5188g.f5403h);
                this.f5397b.f5173W.f5188g.f5403h.f5364k.add(this.f5403h);
                c0994f = this.f5403h;
            } else if (m22146h1 != -1) {
                c0994f4.f5365l.add(this.f5397b.f5173W.f5188g.f5404i);
                this.f5397b.f5173W.f5188g.f5404i.f5364k.add(this.f5403h);
                c0994f = this.f5403h;
                m22149g1 = -m22146h1;
            } else {
                c0994f4.f5355b = true;
                c0994f4.f5365l.add(this.f5397b.f5173W.f5188g.f5404i);
                this.f5397b.f5173W.f5188g.f5404i.f5364k.add(this.f5403h);
                m22061q(this.f5397b.f5188g.f5403h);
                abstractC1008p = this.f5397b.f5188g;
            }
            c0994f.f5359f = m22149g1;
            m22061q(this.f5397b.f5188g.f5403h);
            abstractC1008p = this.f5397b.f5188g;
        }
        m22061q(abstractC1008p.f5404i);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: e */
    public void mo22038e() {
        if (((C0980h) this.f5397b).m22151f1() == 1) {
            this.f5397b.m22284Z0(this.f5403h.f5360g);
        } else {
            this.f5397b.m22282a1(this.f5403h.f5360g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: f */
    public void mo22037f() {
        this.f5403h.m22076c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: m */
    public boolean mo22030m() {
        return false;
    }
}
