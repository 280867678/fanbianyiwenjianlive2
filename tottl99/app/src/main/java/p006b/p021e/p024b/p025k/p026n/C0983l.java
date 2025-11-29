package p006b.p021e.p024b.p025k.p026n;

import java.util.List;
import p006b.p021e.p024b.p025k.AbstractC0964i;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.p026n.AbstractC0990p;
import p006b.p021e.p024b.p025k.p026n.C0976f;

/* renamed from: b.e.b.k.n.l */
/* loaded from: classes.dex */
public class C0983l extends AbstractC0990p {

    /* renamed from: k */
    private static int[] f5362k = new int[2];

    /* renamed from: b.e.b.k.n.l$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0984a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5363a;

        static {
            int[] iArr = new int[AbstractC0990p.EnumC0992b.values().length];
            f5363a = iArr;
            try {
                iArr[AbstractC0990p.EnumC0992b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5363a[AbstractC0990p.EnumC0992b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5363a[AbstractC0990p.EnumC0992b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C0983l(C0956e c0956e) {
        super(c0956e);
        this.f5397h.f5352e = C0976f.EnumC0977a.LEFT;
        this.f5398i.f5352e = C0976f.EnumC0977a.RIGHT;
        this.f5395f = 0;
    }

    /* renamed from: q */
    private void m5716q(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else if (i5 != 1) {
                return;
            } else {
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6 && i7 <= i7) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i6 > i6 || i9 > i7) {
        } else {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0295, code lost:
        if (r14 != 1) goto L130;
     */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p, p006b.p021e.p024b.p025k.p026n.AbstractC0974d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5767a(AbstractC0974d abstractC0974d) {
        int i;
        int mo5804g;
        int mo5804g2;
        float f;
        C0978g c0978g;
        int mo5804g3;
        int mo5804g4;
        float f2;
        float mo5664w;
        int i2 = C0984a.f5363a[this.f5399j.ordinal()];
        if (i2 == 1) {
            mo5810p(abstractC0974d);
        } else if (i2 == 2) {
            mo5809o(abstractC0974d);
        } else if (i2 == 3) {
            C0956e c0956e = this.f5391b;
            mo5808n(abstractC0974d, c0956e.f5152K, c0956e.f5156M, 0);
            return;
        }
        if (!this.f5394e.f5357j && this.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
            C0956e c0956e2 = this.f5391b;
            int i3 = c0956e2.f5202q;
            if (i3 == 2) {
                C0956e mo5597L = c0956e2.mo5597L();
                if (mo5597L != null) {
                    C0978g c0978g2 = mo5597L.f5180f.f5394e;
                    if (c0978g2.f5357j) {
                        i = (int) ((c0978g2.f5354g * this.f5391b.f5212v) + 0.5f);
                        this.f5394e.mo5785d(i);
                    }
                }
            } else if (i3 == 3) {
                int i4 = c0956e2.f5204r;
                if (i4 == 0 || i4 == 3) {
                    C0986n c0986n = c0956e2.f5182g;
                    C0976f c0976f = c0986n.f5397h;
                    C0976f c0976f2 = c0986n.f5398i;
                    boolean z = c0956e2.f5152K.f5126f != null;
                    boolean z2 = c0956e2.f5154L.f5126f != null;
                    boolean z3 = c0956e2.f5156M.f5126f != null;
                    boolean z4 = c0956e2.f5158N.f5126f != null;
                    int mo5666x = c0956e2.mo5666x();
                    if (z && z2 && z3 && z4) {
                        float mo5664w2 = this.f5391b.mo5664w();
                        if (c0976f.f5357j && c0976f2.f5357j) {
                            C0976f c0976f3 = this.f5397h;
                            if (!c0976f3.f5350c || !this.f5398i.f5350c) {
                                return;
                            }
                            m5716q(f5362k, c0976f3.f5359l.get(0).f5354g + this.f5397h.f5353f, this.f5398i.f5359l.get(0).f5354g - this.f5398i.f5353f, c0976f.f5354g + c0976f.f5353f, c0976f2.f5354g - c0976f2.f5353f, mo5664w2, mo5666x);
                            this.f5394e.mo5785d(f5362k[0]);
                            this.f5391b.f5182g.f5394e.mo5785d(f5362k[1]);
                            return;
                        }
                        C0976f c0976f4 = this.f5397h;
                        if (c0976f4.f5357j) {
                            C0976f c0976f5 = this.f5398i;
                            if (c0976f5.f5357j) {
                                if (!c0976f.f5350c || !c0976f2.f5350c) {
                                    return;
                                }
                                m5716q(f5362k, c0976f4.f5354g + c0976f4.f5353f, c0976f5.f5354g - c0976f5.f5353f, c0976f.f5359l.get(0).f5354g + c0976f.f5353f, c0976f2.f5359l.get(0).f5354g - c0976f2.f5353f, mo5664w2, mo5666x);
                                this.f5394e.mo5785d(f5362k[0]);
                                this.f5391b.f5182g.f5394e.mo5785d(f5362k[1]);
                            }
                        }
                        C0976f c0976f6 = this.f5397h;
                        if (!c0976f6.f5350c || !this.f5398i.f5350c || !c0976f.f5350c || !c0976f2.f5350c) {
                            return;
                        }
                        m5716q(f5362k, c0976f6.f5359l.get(0).f5354g + this.f5397h.f5353f, this.f5398i.f5359l.get(0).f5354g - this.f5398i.f5353f, c0976f.f5359l.get(0).f5354g + c0976f.f5353f, c0976f2.f5359l.get(0).f5354g - c0976f2.f5353f, mo5664w2, mo5666x);
                        this.f5394e.mo5785d(f5362k[0]);
                        c0978g = this.f5391b.f5182g.f5394e;
                        mo5804g = f5362k[1];
                    } else if (!z || !z3) {
                        if (z2 && z4) {
                            if (!c0976f.f5350c || !c0976f2.f5350c) {
                                return;
                            }
                            float mo5664w3 = this.f5391b.mo5664w();
                            int i5 = c0976f.f5359l.get(0).f5354g + c0976f.f5353f;
                            int i6 = c0976f2.f5359l.get(0).f5354g - c0976f2.f5353f;
                            if (mo5666x != -1) {
                                if (mo5666x == 0) {
                                    mo5804g = mo5804g(i6 - i5, 1);
                                    int i7 = (int) ((mo5804g * mo5664w3) + 0.5f);
                                    mo5804g2 = mo5804g(i7, 0);
                                    if (i7 != mo5804g2) {
                                        f = mo5804g2 / mo5664w3;
                                        mo5804g = (int) (f + 0.5f);
                                    }
                                    this.f5394e.mo5785d(mo5804g2);
                                    c0978g = this.f5391b.f5182g.f5394e;
                                }
                            }
                            mo5804g = mo5804g(i6 - i5, 1);
                            int i8 = (int) ((mo5804g / mo5664w3) + 0.5f);
                            mo5804g2 = mo5804g(i8, 0);
                            if (i8 != mo5804g2) {
                                f = mo5804g2 * mo5664w3;
                                mo5804g = (int) (f + 0.5f);
                            }
                            this.f5394e.mo5785d(mo5804g2);
                            c0978g = this.f5391b.f5182g.f5394e;
                        }
                    } else if (!this.f5397h.f5350c || !this.f5398i.f5350c) {
                        return;
                    } else {
                        float mo5664w4 = this.f5391b.mo5664w();
                        int i9 = this.f5397h.f5359l.get(0).f5354g + this.f5397h.f5353f;
                        int i10 = this.f5398i.f5359l.get(0).f5354g - this.f5398i.f5353f;
                        if (mo5666x == -1 || mo5666x == 0) {
                            mo5804g3 = mo5804g(i10 - i9, 0);
                            int i11 = (int) ((mo5804g3 * mo5664w4) + 0.5f);
                            mo5804g4 = mo5804g(i11, 1);
                            if (i11 != mo5804g4) {
                                f2 = mo5804g4 / mo5664w4;
                                mo5804g3 = (int) (f2 + 0.5f);
                            }
                            this.f5394e.mo5785d(mo5804g3);
                            this.f5391b.f5182g.f5394e.mo5785d(mo5804g4);
                        } else if (mo5666x == 1) {
                            mo5804g3 = mo5804g(i10 - i9, 0);
                            int i12 = (int) ((mo5804g3 / mo5664w4) + 0.5f);
                            mo5804g4 = mo5804g(i12, 1);
                            if (i12 != mo5804g4) {
                                f2 = mo5804g4 * mo5664w4;
                                mo5804g3 = (int) (f2 + 0.5f);
                            }
                            this.f5394e.mo5785d(mo5804g3);
                            this.f5391b.f5182g.f5394e.mo5785d(mo5804g4);
                        }
                    }
                    c0978g.mo5785d(mo5804g);
                } else {
                    int mo5666x2 = c0956e2.mo5666x();
                    if (mo5666x2 != -1) {
                        if (mo5666x2 == 0) {
                            C0956e c0956e3 = this.f5391b;
                            mo5664w = c0956e3.f5182g.f5394e.f5354g / c0956e3.mo5664w();
                            i = (int) (mo5664w + 0.5f);
                            this.f5394e.mo5785d(i);
                        } else if (mo5666x2 != 1) {
                            i = 0;
                            this.f5394e.mo5785d(i);
                        }
                    }
                    C0956e c0956e4 = this.f5391b;
                    mo5664w = c0956e4.f5182g.f5394e.f5354g * c0956e4.mo5664w();
                    i = (int) (mo5664w + 0.5f);
                    this.f5394e.mo5785d(i);
                }
            }
        }
        C0976f c0976f7 = this.f5397h;
        if (c0976f7.f5350c) {
            C0976f c0976f8 = this.f5398i;
            if (!c0976f8.f5350c) {
                return;
            }
            if (c0976f7.f5357j && c0976f8.f5357j && this.f5394e.f5357j) {
                return;
            }
            if (!this.f5394e.f5357j && this.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                C0956e c0956e5 = this.f5391b;
                if (c0956e5.f5202q == 0 && !c0956e5.mo5630c0()) {
                    int i13 = this.f5397h.f5359l.get(0).f5354g;
                    C0976f c0976f9 = this.f5397h;
                    int i14 = i13 + c0976f9.f5353f;
                    int i15 = this.f5398i.f5359l.get(0).f5354g + this.f5398i.f5353f;
                    c0976f9.mo5785d(i14);
                    this.f5398i.mo5785d(i15);
                    this.f5394e.mo5785d(i15 - i14);
                    return;
                }
            }
            if (!this.f5394e.f5357j && this.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT && this.f5390a == 1 && this.f5397h.f5359l.size() > 0 && this.f5398i.f5359l.size() > 0) {
                int min = Math.min((this.f5398i.f5359l.get(0).f5354g + this.f5398i.f5353f) - (this.f5397h.f5359l.get(0).f5354g + this.f5397h.f5353f), this.f5394e.f5360m);
                C0956e c0956e6 = this.f5391b;
                int i16 = c0956e6.f5210u;
                int max = Math.max(c0956e6.f5208t, min);
                if (i16 > 0) {
                    max = Math.min(i16, max);
                }
                this.f5394e.mo5785d(max);
            }
            if (!this.f5394e.f5357j) {
                return;
            }
            C0976f c0976f10 = this.f5397h.f5359l.get(0);
            C0976f c0976f11 = this.f5398i.f5359l.get(0);
            int i17 = c0976f10.f5354g + this.f5397h.f5353f;
            int i18 = c0976f11.f5354g + this.f5398i.f5353f;
            float mo5670z = this.f5391b.mo5670z();
            if (c0976f10 == c0976f11) {
                i17 = c0976f10.f5354g;
                i18 = c0976f11.f5354g;
                mo5670z = 0.5f;
            }
            this.f5397h.mo5785d((int) (i17 + 0.5f + (((i18 - i17) - this.f5394e.f5354g) * mo5670z)));
            this.f5398i.mo5785d(this.f5397h.f5354g + this.f5394e.f5354g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: d */
    public void mo5768d() {
        C0956e mo5597L;
        C0976f c0976f;
        C0976f c0976f2;
        int mo5617V;
        C0976f c0976f3;
        C0953d c0953d;
        List<AbstractC0974d> list;
        AbstractC0974d abstractC0974d;
        C0976f c0976f4;
        C0976f c0976f5;
        C0976f c0976f6;
        int mo5617V2;
        C0976f c0976f7;
        C0976f c0976f8;
        int i;
        C0956e mo5597L2;
        C0956e c0956e = this.f5391b;
        if (c0956e.f5172b) {
            this.f5394e.mo5785d(c0956e.mo5615U());
        }
        if (!this.f5394e.f5357j) {
            C0956e.EnumC0958b mo5577B = this.f5391b.mo5577B();
            this.f5393d = mo5577B;
            if (mo5577B != C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.MATCH_PARENT;
                if (mo5577B == enumC0958b && (((mo5597L2 = this.f5391b.mo5597L()) != null && mo5597L2.mo5577B() == C0956e.EnumC0958b.FIXED) || mo5597L2.mo5577B() == enumC0958b)) {
                    int mo5615U = (mo5597L2.mo5615U() - this.f5391b.f5152K.mo5558f()) - this.f5391b.f5156M.mo5558f();
                    mo5802b(this.f5397h, mo5597L2.f5180f.f5397h, this.f5391b.f5152K.mo5558f());
                    mo5802b(this.f5398i, mo5597L2.f5180f.f5398i, -this.f5391b.f5156M.mo5558f());
                    this.f5394e.mo5785d(mo5615U);
                    return;
                } else if (this.f5393d == C0956e.EnumC0958b.FIXED) {
                    this.f5394e.mo5785d(this.f5391b.mo5615U());
                }
            }
        } else {
            C0956e.EnumC0958b enumC0958b2 = this.f5393d;
            C0956e.EnumC0958b enumC0958b3 = C0956e.EnumC0958b.MATCH_PARENT;
            if (enumC0958b2 == enumC0958b3 && (((mo5597L = this.f5391b.mo5597L()) != null && mo5597L.mo5577B() == C0956e.EnumC0958b.FIXED) || mo5597L.mo5577B() == enumC0958b3)) {
                mo5802b(this.f5397h, mo5597L.f5180f.f5397h, this.f5391b.f5152K.mo5558f());
                mo5802b(this.f5398i, mo5597L.f5180f.f5398i, -this.f5391b.f5156M.mo5558f());
                return;
            }
        }
        C0978g c0978g = this.f5394e;
        if (c0978g.f5357j) {
            C0956e c0956e2 = this.f5391b;
            if (c0956e2.f5172b) {
                C0953d[] c0953dArr = c0956e2.f5163S;
                if (c0953dArr[0].f5126f != null && c0953dArr[1].f5126f != null) {
                    if (c0956e2.mo5630c0()) {
                        this.f5397h.f5353f = this.f5391b.f5163S[0].mo5558f();
                        c0976f3 = this.f5398i;
                        c0953d = this.f5391b.f5163S[1];
                        c0976f3.f5353f = -c0953d.mo5558f();
                        return;
                    }
                    C0976f mo5805h = mo5805h(this.f5391b.f5163S[0]);
                    if (mo5805h != null) {
                        mo5802b(this.f5397h, mo5805h, this.f5391b.f5163S[0].mo5558f());
                    }
                    C0976f mo5805h2 = mo5805h(this.f5391b.f5163S[1]);
                    if (mo5805h2 != null) {
                        mo5802b(this.f5398i, mo5805h2, -this.f5391b.f5163S[1].mo5558f());
                    }
                    this.f5397h.f5349b = true;
                    this.f5398i.f5349b = true;
                    return;
                }
                if (c0953dArr[0].f5126f != null) {
                    c0976f5 = mo5805h(c0953dArr[0]);
                    if (c0976f5 == null) {
                        return;
                    }
                    c0976f6 = this.f5397h;
                    mo5617V2 = this.f5391b.f5163S[0].mo5558f();
                } else if (c0953dArr[1].f5126f != null) {
                    C0976f mo5805h3 = mo5805h(c0953dArr[1]);
                    if (mo5805h3 == null) {
                        return;
                    }
                    mo5802b(this.f5398i, mo5805h3, -this.f5391b.f5163S[1].mo5558f());
                    c0976f7 = this.f5397h;
                    c0976f8 = this.f5398i;
                    i = -this.f5394e.f5354g;
                    mo5802b(c0976f7, c0976f8, i);
                    return;
                } else if ((c0956e2 instanceof AbstractC0964i) || c0956e2.mo5597L() == null || this.f5391b.mo5650p(C0953d.EnumC0955b.CENTER).f5126f != null) {
                    return;
                } else {
                    c0976f5 = this.f5391b.mo5597L().f5180f.f5397h;
                    c0976f6 = this.f5397h;
                    mo5617V2 = this.f5391b.mo5617V();
                }
                mo5802b(c0976f6, c0976f5, mo5617V2);
                c0976f7 = this.f5398i;
                c0976f8 = this.f5397h;
                i = this.f5394e.f5354g;
                mo5802b(c0976f7, c0976f8, i);
                return;
            }
        }
        if (this.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
            C0956e c0956e3 = this.f5391b;
            int i2 = c0956e3.f5202q;
            if (i2 == 2) {
                C0956e mo5597L3 = c0956e3.mo5597L();
                if (mo5597L3 != null) {
                    C0978g c0978g2 = mo5597L3.f5182g.f5394e;
                    this.f5394e.f5359l.add(c0978g2);
                    c0978g2.f5358k.add(this.f5394e);
                    C0978g c0978g3 = this.f5394e;
                    c0978g3.f5349b = true;
                    c0978g3.f5358k.add(this.f5397h);
                    list = this.f5394e.f5358k;
                    abstractC0974d = this.f5398i;
                    list.add(abstractC0974d);
                }
            } else if (i2 == 3) {
                if (c0956e3.f5204r == 3) {
                    this.f5397h.f5348a = this;
                    this.f5398i.f5348a = this;
                    C0986n c0986n = c0956e3.f5182g;
                    c0986n.f5397h.f5348a = this;
                    c0986n.f5398i.f5348a = this;
                    c0978g.f5348a = this;
                    if (c0956e3.mo5635e0()) {
                        this.f5394e.f5359l.add(this.f5391b.f5182g.f5394e);
                        this.f5391b.f5182g.f5394e.f5358k.add(this.f5394e);
                        C0986n c0986n2 = this.f5391b.f5182g;
                        c0986n2.f5394e.f5348a = this;
                        this.f5394e.f5359l.add(c0986n2.f5397h);
                        this.f5394e.f5359l.add(this.f5391b.f5182g.f5398i);
                        this.f5391b.f5182g.f5397h.f5358k.add(this.f5394e);
                        list = this.f5391b.f5182g.f5398i.f5358k;
                        abstractC0974d = this.f5394e;
                        list.add(abstractC0974d);
                    } else if (this.f5391b.mo5630c0()) {
                        this.f5391b.f5182g.f5394e.f5359l.add(this.f5394e);
                        list = this.f5394e.f5358k;
                        abstractC0974d = this.f5391b.f5182g.f5394e;
                        list.add(abstractC0974d);
                    } else {
                        c0976f4 = this.f5391b.f5182g.f5394e;
                    }
                } else {
                    C0978g c0978g4 = c0956e3.f5182g.f5394e;
                    c0978g.f5359l.add(c0978g4);
                    c0978g4.f5358k.add(this.f5394e);
                    this.f5391b.f5182g.f5397h.f5358k.add(this.f5394e);
                    this.f5391b.f5182g.f5398i.f5358k.add(this.f5394e);
                    C0978g c0978g5 = this.f5394e;
                    c0978g5.f5349b = true;
                    c0978g5.f5358k.add(this.f5397h);
                    this.f5394e.f5358k.add(this.f5398i);
                    this.f5397h.f5359l.add(this.f5394e);
                    c0976f4 = this.f5398i;
                }
                list = c0976f4.f5359l;
                abstractC0974d = this.f5394e;
                list.add(abstractC0974d);
            }
            c0976f3.f5353f = -c0953d.mo5558f();
            return;
        }
        C0956e c0956e4 = this.f5391b;
        C0953d[] c0953dArr2 = c0956e4.f5163S;
        if (c0953dArr2[0].f5126f != null && c0953dArr2[1].f5126f != null) {
            if (c0956e4.mo5630c0()) {
                this.f5397h.f5353f = this.f5391b.f5163S[0].mo5558f();
                c0976f3 = this.f5398i;
                c0953d = this.f5391b.f5163S[1];
                c0976f3.f5353f = -c0953d.mo5558f();
                return;
            }
            C0976f mo5805h4 = mo5805h(this.f5391b.f5163S[0]);
            C0976f mo5805h5 = mo5805h(this.f5391b.f5163S[1]);
            mo5805h4.mo5783b(this);
            mo5805h5.mo5783b(this);
            this.f5399j = AbstractC0990p.EnumC0992b.CENTER;
            return;
        }
        if (c0953dArr2[0].f5126f != null) {
            c0976f = mo5805h(c0953dArr2[0]);
            if (c0976f == null) {
                return;
            }
            c0976f2 = this.f5397h;
            mo5617V = this.f5391b.f5163S[0].mo5558f();
        } else if (c0953dArr2[1].f5126f != null) {
            C0976f mo5805h6 = mo5805h(c0953dArr2[1]);
            if (mo5805h6 == null) {
                return;
            }
            mo5802b(this.f5398i, mo5805h6, -this.f5391b.f5163S[1].mo5558f());
            mo5803c(this.f5397h, this.f5398i, -1, this.f5394e);
            return;
        } else if ((c0956e4 instanceof AbstractC0964i) || c0956e4.mo5597L() == null) {
            return;
        } else {
            c0976f = this.f5391b.mo5597L().f5180f.f5397h;
            c0976f2 = this.f5397h;
            mo5617V = this.f5391b.mo5617V();
        }
        mo5802b(c0976f2, c0976f, mo5617V);
        mo5803c(this.f5398i, this.f5397h, 1, this.f5394e);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: e */
    public void mo5769e() {
        C0976f c0976f = this.f5397h;
        if (c0976f.f5357j) {
            this.f5391b.mo5626Z0(c0976f.f5354g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: f */
    public void mo5770f() {
        this.f5392c = null;
        this.f5397h.mo5784c();
        this.f5398i.mo5784c();
        this.f5394e.mo5784c();
        this.f5396g = false;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: m */
    public boolean mo5772m() {
        return this.f5393d != C0956e.EnumC0958b.MATCH_CONSTRAINT || this.f5391b.f5202q == 0;
    }

    /* renamed from: r */
    public void mo5787r() {
        this.f5396g = false;
        this.f5397h.mo5784c();
        this.f5397h.f5357j = false;
        this.f5398i.mo5784c();
        this.f5398i.f5357j = false;
        this.f5394e.f5357j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f5391b.mo5660u();
    }
}
