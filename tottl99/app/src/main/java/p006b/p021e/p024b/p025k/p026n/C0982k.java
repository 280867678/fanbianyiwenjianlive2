package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0950a;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.p026n.C0976f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.k */
/* loaded from: classes.dex */
public class C0982k extends AbstractC0990p {
    public C0982k(C0956e c0956e) {
        super(c0956e);
    }

    /* renamed from: q */
    private void m5710q(C0976f c0976f) {
        this.f5397h.f5358k.add(c0976f);
        c0976f.f5359l.add(this.f5397h);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p, p006b.p021e.p024b.p025k.p026n.AbstractC0974d
    /* renamed from: a */
    public void mo5767a(AbstractC0974d abstractC0974d) {
        C0950a c0950a = (C0950a) this.f5391b;
        int mo5543i1 = c0950a.mo5543i1();
        int i = 0;
        int i2 = -1;
        for (C0976f c0976f : this.f5397h.f5359l) {
            int i3 = c0976f.f5354g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (mo5543i1 == 0 || mo5543i1 == 2) {
            this.f5397h.mo5785d(i2 + c0950a.mo5544j1());
        } else {
            this.f5397h.mo5785d(i + c0950a.mo5544j1());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: d */
    public void mo5768d() {
        AbstractC0990p abstractC0990p;
        C0956e c0956e = this.f5391b;
        if (c0956e instanceof C0950a) {
            this.f5397h.f5349b = true;
            C0950a c0950a = (C0950a) c0956e;
            int mo5543i1 = c0950a.mo5543i1();
            boolean mo5541h1 = c0950a.mo5541h1();
            int i = 0;
            if (mo5543i1 == 0) {
                this.f5397h.f5352e = C0976f.EnumC0977a.LEFT;
                while (i < c0950a.f5305O0) {
                    C0956e c0956e2 = c0950a.f5304N0[i];
                    if (mo5541h1 || c0956e2.mo5613T() != 8) {
                        C0976f c0976f = c0956e2.f5180f.f5397h;
                        c0976f.f5358k.add(this.f5397h);
                        this.f5397h.f5359l.add(c0976f);
                    }
                    i++;
                }
            } else if (mo5543i1 != 1) {
                if (mo5543i1 == 2) {
                    this.f5397h.f5352e = C0976f.EnumC0977a.TOP;
                    while (i < c0950a.f5305O0) {
                        C0956e c0956e3 = c0950a.f5304N0[i];
                        if (mo5541h1 || c0956e3.mo5613T() != 8) {
                            C0976f c0976f2 = c0956e3.f5182g.f5397h;
                            c0976f2.f5358k.add(this.f5397h);
                            this.f5397h.f5359l.add(c0976f2);
                        }
                        i++;
                    }
                } else if (mo5543i1 != 3) {
                    return;
                } else {
                    this.f5397h.f5352e = C0976f.EnumC0977a.BOTTOM;
                    while (i < c0950a.f5305O0) {
                        C0956e c0956e4 = c0950a.f5304N0[i];
                        if (mo5541h1 || c0956e4.mo5613T() != 8) {
                            C0976f c0976f3 = c0956e4.f5182g.f5398i;
                            c0976f3.f5358k.add(this.f5397h);
                            this.f5397h.f5359l.add(c0976f3);
                        }
                        i++;
                    }
                }
                m5710q(this.f5391b.f5182g.f5397h);
                abstractC0990p = this.f5391b.f5182g;
                m5710q(abstractC0990p.f5398i);
            } else {
                this.f5397h.f5352e = C0976f.EnumC0977a.RIGHT;
                while (i < c0950a.f5305O0) {
                    C0956e c0956e5 = c0950a.f5304N0[i];
                    if (mo5541h1 || c0956e5.mo5613T() != 8) {
                        C0976f c0976f4 = c0956e5.f5180f.f5398i;
                        c0976f4.f5358k.add(this.f5397h);
                        this.f5397h.f5359l.add(c0976f4);
                    }
                    i++;
                }
            }
            m5710q(this.f5391b.f5180f.f5397h);
            abstractC0990p = this.f5391b.f5180f;
            m5710q(abstractC0990p.f5398i);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: e */
    public void mo5769e() {
        C0956e c0956e = this.f5391b;
        if (c0956e instanceof C0950a) {
            int mo5543i1 = ((C0950a) c0956e).mo5543i1();
            if (mo5543i1 == 0 || mo5543i1 == 1) {
                this.f5391b.mo5626Z0(this.f5397h.f5354g);
            } else {
                this.f5391b.mo5628a1(this.f5397h.f5354g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: f */
    public void mo5770f() {
        this.f5392c = null;
        this.f5397h.mo5784c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: m */
    public boolean mo5772m() {
        return false;
    }
}
