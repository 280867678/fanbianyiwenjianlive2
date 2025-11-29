package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.AbstractC0964i;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.p026n.AbstractC0990p;
import p006b.p021e.p024b.p025k.p026n.C0976f;

/* renamed from: b.e.b.k.n.n */
/* loaded from: classes.dex */
public class C0986n extends AbstractC0990p {

    /* renamed from: k */
    public C0976f f5372k;

    /* renamed from: l */
    C0978g f5373l = null;

    /* renamed from: b.e.b.k.n.n$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0987a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5374a;

        static {
            int[] iArr = new int[AbstractC0990p.EnumC0992b.values().length];
            f5374a = iArr;
            try {
                iArr[AbstractC0990p.EnumC0992b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5374a[AbstractC0990p.EnumC0992b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5374a[AbstractC0990p.EnumC0992b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C0986n(C0956e c0956e) {
        super(c0956e);
        C0976f c0976f = new C0976f(this);
        this.f5372k = c0976f;
        this.f5397h.f5352e = C0976f.EnumC0977a.TOP;
        this.f5398i.f5352e = C0976f.EnumC0977a.BOTTOM;
        c0976f.f5352e = C0976f.EnumC0977a.BASELINE;
        this.f5395f = 1;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p, p006b.p021e.p024b.p025k.p026n.AbstractC0974d
    /* renamed from: a */
    public void mo5767a(AbstractC0974d abstractC0974d) {
        int i;
        float mo5664w;
        int i2 = C0987a.f5374a[this.f5399j.ordinal()];
        if (i2 == 1) {
            mo5810p(abstractC0974d);
        } else if (i2 == 2) {
            mo5809o(abstractC0974d);
        } else if (i2 == 3) {
            C0956e c0956e = this.f5391b;
            mo5808n(abstractC0974d, c0956e.f5154L, c0956e.f5158N, 1);
            return;
        }
        C0978g c0978g = this.f5394e;
        if (c0978g.f5350c && !c0978g.f5357j && this.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
            C0956e c0956e2 = this.f5391b;
            int i3 = c0956e2.f5204r;
            if (i3 == 2) {
                C0956e mo5597L = c0956e2.mo5597L();
                if (mo5597L != null) {
                    C0978g c0978g2 = mo5597L.f5182g.f5394e;
                    if (c0978g2.f5357j) {
                        i = (int) ((c0978g2.f5354g * this.f5391b.f5218y) + 0.5f);
                        this.f5394e.mo5785d(i);
                    }
                }
            } else if (i3 == 3 && c0956e2.f5180f.f5394e.f5357j) {
                int mo5666x = c0956e2.mo5666x();
                if (mo5666x != -1) {
                    if (mo5666x == 0) {
                        C0956e c0956e3 = this.f5391b;
                        mo5664w = c0956e3.f5180f.f5394e.f5354g * c0956e3.mo5664w();
                        i = (int) (mo5664w + 0.5f);
                        this.f5394e.mo5785d(i);
                    } else if (mo5666x != 1) {
                        i = 0;
                        this.f5394e.mo5785d(i);
                    }
                }
                C0956e c0956e4 = this.f5391b;
                mo5664w = c0956e4.f5180f.f5394e.f5354g / c0956e4.mo5664w();
                i = (int) (mo5664w + 0.5f);
                this.f5394e.mo5785d(i);
            }
        }
        C0976f c0976f = this.f5397h;
        if (c0976f.f5350c) {
            C0976f c0976f2 = this.f5398i;
            if (!c0976f2.f5350c) {
                return;
            }
            if (c0976f.f5357j && c0976f2.f5357j && this.f5394e.f5357j) {
                return;
            }
            if (!this.f5394e.f5357j && this.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                C0956e c0956e5 = this.f5391b;
                if (c0956e5.f5202q == 0 && !c0956e5.mo5635e0()) {
                    int i4 = this.f5397h.f5359l.get(0).f5354g;
                    C0976f c0976f3 = this.f5397h;
                    int i5 = i4 + c0976f3.f5353f;
                    int i6 = this.f5398i.f5359l.get(0).f5354g + this.f5398i.f5353f;
                    c0976f3.mo5785d(i5);
                    this.f5398i.mo5785d(i6);
                    this.f5394e.mo5785d(i6 - i5);
                    return;
                }
            }
            if (!this.f5394e.f5357j && this.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT && this.f5390a == 1 && this.f5397h.f5359l.size() > 0 && this.f5398i.f5359l.size() > 0) {
                int i7 = (this.f5398i.f5359l.get(0).f5354g + this.f5398i.f5353f) - (this.f5397h.f5359l.get(0).f5354g + this.f5397h.f5353f);
                C0978g c0978g3 = this.f5394e;
                int i8 = c0978g3.f5360m;
                if (i7 < i8) {
                    c0978g3.mo5785d(i7);
                } else {
                    c0978g3.mo5785d(i8);
                }
            }
            if (!this.f5394e.f5357j || this.f5397h.f5359l.size() <= 0 || this.f5398i.f5359l.size() <= 0) {
                return;
            }
            C0976f c0976f4 = this.f5397h.f5359l.get(0);
            C0976f c0976f5 = this.f5398i.f5359l.get(0);
            int i9 = c0976f4.f5354g + this.f5397h.f5353f;
            int i10 = c0976f5.f5354g + this.f5398i.f5353f;
            float mo5605P = this.f5391b.mo5605P();
            if (c0976f4 == c0976f5) {
                i9 = c0976f4.f5354g;
                i10 = c0976f5.f5354g;
                mo5605P = 0.5f;
            }
            this.f5397h.mo5785d((int) (i9 + 0.5f + (((i10 - i9) - this.f5394e.f5354g) * mo5605P)));
            this.f5398i.mo5785d(this.f5397h.f5354g + this.f5394e.f5354g);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x02e3, code lost:
        if (r9.f5391b.mo5621X() != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02e5, code lost:
        r0 = r9.f5372k;
        r1 = r9.f5397h;
        r2 = r9.f5373l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x033e, code lost:
        if (r0.f5393d == r1) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x03e9, code lost:
        r0.f5394e.f5358k.add(r9.f5394e);
        r9.f5394e.f5359l.add(r9.f5391b.f5180f.f5394e);
        r9.f5394e.f5348a = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0370, code lost:
        if (r9.f5391b.mo5621X() != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03e7, code lost:
        if (r0.f5393d == r1) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5768d() {
        C0956e mo5597L;
        C0983l c0983l;
        C0976f c0976f;
        C0976f c0976f2;
        C0978g c0978g;
        AbstractC0990p abstractC0990p;
        C0976f c0976f3;
        C0976f c0976f4;
        int i;
        C0956e mo5597L2;
        C0956e c0956e = this.f5391b;
        if (c0956e.f5172b) {
            this.f5394e.mo5785d(c0956e.mo5668y());
        }
        if (!this.f5394e.f5357j) {
            this.f5393d = this.f5391b.mo5609R();
            if (this.f5391b.mo5621X()) {
                this.f5373l = new C0969a(this);
            }
            C0956e.EnumC0958b enumC0958b = this.f5393d;
            if (enumC0958b != C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                if (enumC0958b == C0956e.EnumC0958b.MATCH_PARENT && (mo5597L2 = this.f5391b.mo5597L()) != null && mo5597L2.mo5609R() == C0956e.EnumC0958b.FIXED) {
                    int mo5668y = (mo5597L2.mo5668y() - this.f5391b.f5154L.mo5558f()) - this.f5391b.f5158N.mo5558f();
                    mo5802b(this.f5397h, mo5597L2.f5182g.f5397h, this.f5391b.f5154L.mo5558f());
                    mo5802b(this.f5398i, mo5597L2.f5182g.f5398i, -this.f5391b.f5158N.mo5558f());
                    this.f5394e.mo5785d(mo5668y);
                    return;
                } else if (this.f5393d == C0956e.EnumC0958b.FIXED) {
                    this.f5394e.mo5785d(this.f5391b.mo5668y());
                }
            }
        } else if (this.f5393d == C0956e.EnumC0958b.MATCH_PARENT && (mo5597L = this.f5391b.mo5597L()) != null && mo5597L.mo5609R() == C0956e.EnumC0958b.FIXED) {
            mo5802b(this.f5397h, mo5597L.f5182g.f5397h, this.f5391b.f5154L.mo5558f());
            mo5802b(this.f5398i, mo5597L.f5182g.f5398i, -this.f5391b.f5158N.mo5558f());
            return;
        }
        C0978g c0978g2 = this.f5394e;
        boolean z = c0978g2.f5357j;
        if (z) {
            C0956e c0956e2 = this.f5391b;
            if (c0956e2.f5172b) {
                C0953d[] c0953dArr = c0956e2.f5163S;
                if (c0953dArr[2].f5126f != null && c0953dArr[3].f5126f != null) {
                    if (c0956e2.mo5635e0()) {
                        this.f5397h.f5353f = this.f5391b.f5163S[2].mo5558f();
                        this.f5398i.f5353f = -this.f5391b.f5163S[3].mo5558f();
                    } else {
                        C0976f mo5805h = mo5805h(this.f5391b.f5163S[2]);
                        if (mo5805h != null) {
                            mo5802b(this.f5397h, mo5805h, this.f5391b.f5163S[2].mo5558f());
                        }
                        C0976f mo5805h2 = mo5805h(this.f5391b.f5163S[3]);
                        if (mo5805h2 != null) {
                            mo5802b(this.f5398i, mo5805h2, -this.f5391b.f5163S[3].mo5558f());
                        }
                        this.f5397h.f5349b = true;
                        this.f5398i.f5349b = true;
                    }
                    if (!this.f5391b.mo5621X()) {
                        return;
                    }
                } else if (c0953dArr[2].f5126f != null) {
                    C0976f mo5805h3 = mo5805h(c0953dArr[2]);
                    if (mo5805h3 == null) {
                        return;
                    }
                    mo5802b(this.f5397h, mo5805h3, this.f5391b.f5163S[2].mo5558f());
                    mo5802b(this.f5398i, this.f5397h, this.f5394e.f5354g);
                    if (!this.f5391b.mo5621X()) {
                        return;
                    }
                } else if (c0953dArr[3].f5126f != null) {
                    C0976f mo5805h4 = mo5805h(c0953dArr[3]);
                    if (mo5805h4 != null) {
                        mo5802b(this.f5398i, mo5805h4, -this.f5391b.f5163S[3].mo5558f());
                        mo5802b(this.f5397h, this.f5398i, -this.f5394e.f5354g);
                    }
                    if (!this.f5391b.mo5621X()) {
                        return;
                    }
                } else if (c0953dArr[4].f5126f != null) {
                    C0976f mo5805h5 = mo5805h(c0953dArr[4]);
                    if (mo5805h5 == null) {
                        return;
                    }
                    mo5802b(this.f5372k, mo5805h5, 0);
                    mo5802b(this.f5397h, this.f5372k, -this.f5391b.mo5652q());
                    c0976f3 = this.f5398i;
                    c0976f4 = this.f5397h;
                    i = this.f5394e.f5354g;
                    mo5802b(c0976f3, c0976f4, i);
                    return;
                } else if ((c0956e2 instanceof AbstractC0964i) || c0956e2.mo5597L() == null || this.f5391b.mo5650p(C0953d.EnumC0955b.CENTER).f5126f != null) {
                    return;
                } else {
                    mo5802b(this.f5397h, this.f5391b.mo5597L().f5182g.f5397h, this.f5391b.mo5619W());
                    mo5802b(this.f5398i, this.f5397h, this.f5394e.f5354g);
                    if (!this.f5391b.mo5621X()) {
                        return;
                    }
                }
                c0976f3 = this.f5372k;
                c0976f4 = this.f5397h;
                i = this.f5391b.mo5652q();
                mo5802b(c0976f3, c0976f4, i);
                return;
            }
        }
        if (z || this.f5393d != C0956e.EnumC0958b.MATCH_CONSTRAINT) {
            c0978g2.mo5783b(this);
        } else {
            C0956e c0956e3 = this.f5391b;
            int i2 = c0956e3.f5204r;
            if (i2 == 2) {
                C0956e mo5597L3 = c0956e3.mo5597L();
                if (mo5597L3 != null) {
                    abstractC0990p = mo5597L3.f5182g;
                    C0978g c0978g3 = abstractC0990p.f5394e;
                    this.f5394e.f5359l.add(c0978g3);
                    c0978g3.f5358k.add(this.f5394e);
                    C0978g c0978g4 = this.f5394e;
                    c0978g4.f5349b = true;
                    c0978g4.f5358k.add(this.f5397h);
                    this.f5394e.f5358k.add(this.f5398i);
                }
            } else if (i2 == 3 && !c0956e3.mo5635e0()) {
                C0956e c0956e4 = this.f5391b;
                if (c0956e4.f5202q != 3) {
                    abstractC0990p = c0956e4.f5180f;
                    C0978g c0978g32 = abstractC0990p.f5394e;
                    this.f5394e.f5359l.add(c0978g32);
                    c0978g32.f5358k.add(this.f5394e);
                    C0978g c0978g42 = this.f5394e;
                    c0978g42.f5349b = true;
                    c0978g42.f5358k.add(this.f5397h);
                    this.f5394e.f5358k.add(this.f5398i);
                }
            }
        }
        C0956e c0956e5 = this.f5391b;
        C0953d[] c0953dArr2 = c0956e5.f5163S;
        if (c0953dArr2[2].f5126f == null || c0953dArr2[3].f5126f == null) {
            if (c0953dArr2[2].f5126f != null) {
                C0976f mo5805h6 = mo5805h(c0953dArr2[2]);
                if (mo5805h6 != null) {
                    mo5802b(this.f5397h, mo5805h6, this.f5391b.f5163S[2].mo5558f());
                    mo5803c(this.f5398i, this.f5397h, 1, this.f5394e);
                    if (this.f5391b.mo5621X()) {
                        mo5803c(this.f5372k, this.f5397h, 1, this.f5373l);
                    }
                    C0956e.EnumC0958b enumC0958b2 = this.f5393d;
                    C0956e.EnumC0958b enumC0958b3 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                    if (enumC0958b2 == enumC0958b3 && this.f5391b.mo5664w() > 0.0f) {
                        c0983l = this.f5391b.f5180f;
                    }
                }
            } else if (c0953dArr2[3].f5126f != null) {
                C0976f mo5805h7 = mo5805h(c0953dArr2[3]);
                if (mo5805h7 != null) {
                    mo5802b(this.f5398i, mo5805h7, -this.f5391b.f5163S[3].mo5558f());
                    mo5803c(this.f5397h, this.f5398i, -1, this.f5394e);
                }
            } else if (c0953dArr2[4].f5126f != null) {
                C0976f mo5805h8 = mo5805h(c0953dArr2[4]);
                if (mo5805h8 != null) {
                    mo5802b(this.f5372k, mo5805h8, 0);
                    mo5803c(this.f5397h, this.f5372k, -1, this.f5373l);
                    c0976f = this.f5398i;
                    c0976f2 = this.f5397h;
                    c0978g = this.f5394e;
                }
            } else if (!(c0956e5 instanceof AbstractC0964i) && c0956e5.mo5597L() != null) {
                mo5802b(this.f5397h, this.f5391b.mo5597L().f5182g.f5397h, this.f5391b.mo5619W());
                mo5803c(this.f5398i, this.f5397h, 1, this.f5394e);
                if (this.f5391b.mo5621X()) {
                    mo5803c(this.f5372k, this.f5397h, 1, this.f5373l);
                }
                C0956e.EnumC0958b enumC0958b4 = this.f5393d;
                C0956e.EnumC0958b enumC0958b5 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (enumC0958b4 == enumC0958b5 && this.f5391b.mo5664w() > 0.0f) {
                    c0983l = this.f5391b.f5180f;
                }
            }
            if (this.f5394e.f5359l.size() == 0) {
                return;
            }
            this.f5394e.f5350c = true;
            return;
        } else if (c0956e5.mo5635e0()) {
            this.f5397h.f5353f = this.f5391b.f5163S[2].mo5558f();
            this.f5398i.f5353f = -this.f5391b.f5163S[3].mo5558f();
        } else {
            C0976f mo5805h9 = mo5805h(this.f5391b.f5163S[2]);
            C0976f mo5805h10 = mo5805h(this.f5391b.f5163S[3]);
            mo5805h9.mo5783b(this);
            mo5805h10.mo5783b(this);
            this.f5399j = AbstractC0990p.EnumC0992b.CENTER;
        }
        mo5803c(c0976f, c0976f2, 1, c0978g);
        if (this.f5394e.f5359l.size() == 0) {
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: e */
    public void mo5769e() {
        C0976f c0976f = this.f5397h;
        if (c0976f.f5357j) {
            this.f5391b.mo5628a1(c0976f.f5354g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: f */
    public void mo5770f() {
        this.f5392c = null;
        this.f5397h.mo5784c();
        this.f5398i.mo5784c();
        this.f5372k.mo5784c();
        this.f5394e.mo5784c();
        this.f5396g = false;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: m */
    public boolean mo5772m() {
        return this.f5393d != C0956e.EnumC0958b.MATCH_CONSTRAINT || this.f5391b.f5204r == 0;
    }

    /* renamed from: q */
    public void mo5791q() {
        this.f5396g = false;
        this.f5397h.mo5784c();
        this.f5397h.f5357j = false;
        this.f5398i.mo5784c();
        this.f5398i.f5357j = false;
        this.f5372k.mo5784c();
        this.f5372k.f5357j = false;
        this.f5394e.f5357j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f5391b.mo5660u();
    }
}
