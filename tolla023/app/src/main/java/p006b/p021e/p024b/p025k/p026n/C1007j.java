package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0988h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.j */
/* loaded from: classes.dex */
public class C1007j extends AbstractC1016p {
    public C1007j(C0982e c0982e) {
        super(c0982e);
        c0982e.f5171f.mo23082f();
        c0982e.f5173g.mo23082f();
        this.f5386f = ((C0988h) c0982e).m23196f1();
    }

    /* renamed from: q */
    private void m23106q(C1002f c1002f) {
        this.f5388h.f5349k.add(c1002f);
        c1002f.f5350l.add(this.f5388h);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p, p006b.p021e.p024b.p025k.p026n.AbstractC1000d
    /* renamed from: a */
    public void mo23087a(AbstractC1000d abstractC1000d) {
        C1002f c1002f = this.f5388h;
        if (c1002f.f5341c && !c1002f.f5348j) {
            this.f5388h.mo23120d((int) ((c1002f.f5350l.get(0).f5345g * ((C0988h) this.f5382b).m23189i1()) + 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: d */
    public void mo23084d() {
        C1002f c1002f;
        AbstractC1016p abstractC1016p;
        C1002f c1002f2;
        C0988h c0988h = (C0988h) this.f5382b;
        int m23194g1 = c0988h.m23194g1();
        int m23191h1 = c0988h.m23191h1();
        c0988h.m23189i1();
        if (c0988h.m23196f1() == 1) {
            C1002f c1002f3 = this.f5388h;
            if (m23194g1 != -1) {
                c1002f3.f5350l.add(this.f5382b.f5158W.f5171f.f5388h);
                this.f5382b.f5158W.f5171f.f5388h.f5349k.add(this.f5388h);
                c1002f2 = this.f5388h;
            } else if (m23191h1 != -1) {
                c1002f3.f5350l.add(this.f5382b.f5158W.f5171f.f5389i);
                this.f5382b.f5158W.f5171f.f5389i.f5349k.add(this.f5388h);
                c1002f2 = this.f5388h;
                m23194g1 = -m23191h1;
            } else {
                c1002f3.f5340b = true;
                c1002f3.f5350l.add(this.f5382b.f5158W.f5171f.f5389i);
                this.f5382b.f5158W.f5171f.f5389i.f5349k.add(this.f5388h);
                m23106q(this.f5382b.f5171f.f5388h);
                abstractC1016p = this.f5382b.f5171f;
            }
            c1002f2.f5344f = m23194g1;
            m23106q(this.f5382b.f5171f.f5388h);
            abstractC1016p = this.f5382b.f5171f;
        } else {
            C1002f c1002f4 = this.f5388h;
            if (m23194g1 != -1) {
                c1002f4.f5350l.add(this.f5382b.f5158W.f5173g.f5388h);
                this.f5382b.f5158W.f5173g.f5388h.f5349k.add(this.f5388h);
                c1002f = this.f5388h;
            } else if (m23191h1 != -1) {
                c1002f4.f5350l.add(this.f5382b.f5158W.f5173g.f5389i);
                this.f5382b.f5158W.f5173g.f5389i.f5349k.add(this.f5388h);
                c1002f = this.f5388h;
                m23194g1 = -m23191h1;
            } else {
                c1002f4.f5340b = true;
                c1002f4.f5350l.add(this.f5382b.f5158W.f5173g.f5389i);
                this.f5382b.f5158W.f5173g.f5389i.f5349k.add(this.f5388h);
                m23106q(this.f5382b.f5173g.f5388h);
                abstractC1016p = this.f5382b.f5173g;
            }
            c1002f.f5344f = m23194g1;
            m23106q(this.f5382b.f5173g.f5388h);
            abstractC1016p = this.f5382b.f5173g;
        }
        m23106q(abstractC1016p.f5389i);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: e */
    public void mo23083e() {
        if (((C0988h) this.f5382b).m23196f1() == 1) {
            this.f5382b.m23329Z0(this.f5388h.f5345g);
        } else {
            this.f5382b.m23327a1(this.f5388h.f5345g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: f */
    public void mo23082f() {
        this.f5388h.m23121c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: m */
    public boolean mo23075m() {
        return false;
    }
}
