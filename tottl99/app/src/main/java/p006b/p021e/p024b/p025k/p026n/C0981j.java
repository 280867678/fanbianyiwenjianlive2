package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0962h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.j */
/* loaded from: classes.dex */
public class C0981j extends AbstractC0990p {
    public C0981j(C0956e c0956e) {
        super(c0956e);
        c0956e.f5180f.mo5770f();
        c0956e.f5182g.mo5770f();
        this.f5395f = ((C0962h) c0956e).mo5727f1();
    }

    /* renamed from: q */
    private void m5704q(C0976f c0976f) {
        this.f5397h.f5358k.add(c0976f);
        c0976f.f5359l.add(this.f5397h);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p, p006b.p021e.p024b.p025k.p026n.AbstractC0974d
    /* renamed from: a */
    public void mo5767a(AbstractC0974d abstractC0974d) {
        C0976f c0976f = this.f5397h;
        if (c0976f.f5350c && !c0976f.f5357j) {
            this.f5397h.mo5785d((int) ((c0976f.f5359l.get(0).f5354g * ((C0962h) this.f5391b).mo5730i1()) + 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: d */
    public void mo5768d() {
        C0976f c0976f;
        AbstractC0990p abstractC0990p;
        C0976f c0976f2;
        C0962h c0962h = (C0962h) this.f5391b;
        int mo5728g1 = c0962h.mo5728g1();
        int mo5729h1 = c0962h.mo5729h1();
        c0962h.mo5730i1();
        if (c0962h.mo5727f1() == 1) {
            C0976f c0976f3 = this.f5397h;
            if (mo5728g1 != -1) {
                c0976f3.f5359l.add(this.f5391b.f5167W.f5180f.f5397h);
                this.f5391b.f5167W.f5180f.f5397h.f5358k.add(this.f5397h);
                c0976f2 = this.f5397h;
            } else if (mo5729h1 != -1) {
                c0976f3.f5359l.add(this.f5391b.f5167W.f5180f.f5398i);
                this.f5391b.f5167W.f5180f.f5398i.f5358k.add(this.f5397h);
                c0976f2 = this.f5397h;
                mo5728g1 = -mo5729h1;
            } else {
                c0976f3.f5349b = true;
                c0976f3.f5359l.add(this.f5391b.f5167W.f5180f.f5398i);
                this.f5391b.f5167W.f5180f.f5398i.f5358k.add(this.f5397h);
                m5704q(this.f5391b.f5180f.f5397h);
                abstractC0990p = this.f5391b.f5180f;
            }
            c0976f2.f5353f = mo5728g1;
            m5704q(this.f5391b.f5180f.f5397h);
            abstractC0990p = this.f5391b.f5180f;
        } else {
            C0976f c0976f4 = this.f5397h;
            if (mo5728g1 != -1) {
                c0976f4.f5359l.add(this.f5391b.f5167W.f5182g.f5397h);
                this.f5391b.f5167W.f5182g.f5397h.f5358k.add(this.f5397h);
                c0976f = this.f5397h;
            } else if (mo5729h1 != -1) {
                c0976f4.f5359l.add(this.f5391b.f5167W.f5182g.f5398i);
                this.f5391b.f5167W.f5182g.f5398i.f5358k.add(this.f5397h);
                c0976f = this.f5397h;
                mo5728g1 = -mo5729h1;
            } else {
                c0976f4.f5349b = true;
                c0976f4.f5359l.add(this.f5391b.f5167W.f5182g.f5398i);
                this.f5391b.f5167W.f5182g.f5398i.f5358k.add(this.f5397h);
                m5704q(this.f5391b.f5182g.f5397h);
                abstractC0990p = this.f5391b.f5182g;
            }
            c0976f.f5353f = mo5728g1;
            m5704q(this.f5391b.f5182g.f5397h);
            abstractC0990p = this.f5391b.f5182g;
        }
        m5704q(abstractC0990p.f5398i);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: e */
    public void mo5769e() {
        if (((C0962h) this.f5391b).mo5727f1() == 1) {
            this.f5391b.mo5626Z0(this.f5397h.f5354g);
        } else {
            this.f5391b.mo5628a1(this.f5397h.f5354g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: f */
    public void mo5770f() {
        this.f5397h.mo5784c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: m */
    public boolean mo5772m() {
        return false;
    }
}
