package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;

/* renamed from: b.e.b.k.n.p */
/* loaded from: classes.dex */
public abstract class AbstractC0990p implements AbstractC0974d {

    /* renamed from: a */
    public int f5390a;

    /* renamed from: b */
    C0956e f5391b;

    /* renamed from: c */
    C0985m f5392c;

    /* renamed from: d */
    protected C0956e.EnumC0958b f5393d;

    /* renamed from: e */
    C0978g f5394e = new C0978g(this);

    /* renamed from: f */
    public int f5395f = 0;

    /* renamed from: g */
    boolean f5396g = false;

    /* renamed from: h */
    public C0976f f5397h = new C0976f(this);

    /* renamed from: i */
    public C0976f f5398i = new C0976f(this);

    /* renamed from: j */
    protected EnumC0992b f5399j = EnumC0992b.NONE;

    /* renamed from: b.e.b.k.n.p$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0991a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5400a;

        static {
            int[] iArr = new int[C0953d.EnumC0955b.values().length];
            f5400a = iArr;
            try {
                iArr[C0953d.EnumC0955b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5400a[C0953d.EnumC0955b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5400a[C0953d.EnumC0955b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5400a[C0953d.EnumC0955b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5400a[C0953d.EnumC0955b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.p$b */
    /* loaded from: classes.dex */
    public enum EnumC0992b {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC0990p(C0956e c0956e) {
        this.f5391b = c0956e;
    }

    /* renamed from: l */
    private void m5743l(int i, int i2) {
        C0978g c0978g;
        int mo5804g;
        int i3 = this.f5390a;
        if (i3 != 0) {
            if (i3 == 1) {
                int mo5804g2 = mo5804g(this.f5394e.f5360m, i);
                c0978g = this.f5394e;
                mo5804g = Math.min(mo5804g2, i2);
                c0978g.mo5785d(mo5804g);
            } else if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                C0956e c0956e = this.f5391b;
                AbstractC0990p abstractC0990p = c0956e.f5180f;
                C0956e.EnumC0958b enumC0958b = abstractC0990p.f5393d;
                C0956e.EnumC0958b enumC0958b2 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (enumC0958b == enumC0958b2 && abstractC0990p.f5390a == 3) {
                    C0986n c0986n = c0956e.f5182g;
                    if (c0986n.f5393d == enumC0958b2 && c0986n.f5390a == 3) {
                        return;
                    }
                }
                if (i == 0) {
                    abstractC0990p = c0956e.f5182g;
                }
                if (!abstractC0990p.f5394e.f5357j) {
                    return;
                }
                float mo5664w = c0956e.mo5664w();
                this.f5394e.mo5785d(i == 1 ? (int) ((abstractC0990p.f5394e.f5354g / mo5664w) + 0.5f) : (int) ((mo5664w * abstractC0990p.f5394e.f5354g) + 0.5f));
                return;
            } else {
                C0956e mo5597L = this.f5391b.mo5597L();
                if (mo5597L == null) {
                    return;
                }
                C0978g c0978g2 = (i == 0 ? mo5597L.f5180f : mo5597L.f5182g).f5394e;
                if (!c0978g2.f5357j) {
                    return;
                }
                C0956e c0956e2 = this.f5391b;
                i2 = (int) ((c0978g2.f5354g * (i == 0 ? c0956e2.f5212v : c0956e2.f5218y)) + 0.5f);
            }
        }
        c0978g = this.f5394e;
        mo5804g = mo5804g(i2, i);
        c0978g.mo5785d(mo5804g);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0974d
    /* renamed from: a */
    public void mo5767a(AbstractC0974d abstractC0974d) {
    }

    /* renamed from: b */
    public final void mo5802b(C0976f c0976f, C0976f c0976f2, int i) {
        c0976f.f5359l.add(c0976f2);
        c0976f.f5353f = i;
        c0976f2.f5358k.add(c0976f);
    }

    /* renamed from: c */
    public final void mo5803c(C0976f c0976f, C0976f c0976f2, int i, C0978g c0978g) {
        c0976f.f5359l.add(c0976f2);
        c0976f.f5359l.add(this.f5394e);
        c0976f.f5355h = i;
        c0976f.f5356i = c0978g;
        c0976f2.f5358k.add(c0976f);
        c0978g.f5358k.add(c0976f);
    }

    /* renamed from: d */
    public abstract void mo5768d();

    /* renamed from: e */
    public abstract void mo5769e();

    /* renamed from: f */
    public abstract void mo5770f();

    /* renamed from: g */
    public final int mo5804g(int i, int i2) {
        int max;
        if (i2 == 0) {
            C0956e c0956e = this.f5391b;
            int i3 = c0956e.f5210u;
            max = Math.max(c0956e.f5208t, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max == i) {
                return i;
            }
        } else {
            C0956e c0956e2 = this.f5391b;
            int i4 = c0956e2.f5216x;
            max = Math.max(c0956e2.f5214w, i);
            if (i4 > 0) {
                max = Math.min(i4, i);
            }
            if (max == i) {
                return i;
            }
        }
        return max;
    }

    /* renamed from: h */
    public final C0976f mo5805h(C0953d c0953d) {
        AbstractC0990p abstractC0990p;
        AbstractC0990p abstractC0990p2;
        C0953d c0953d2 = c0953d.f5126f;
        if (c0953d2 == null) {
            return null;
        }
        C0956e c0956e = c0953d2.f5124d;
        int i = C0991a.f5400a[c0953d2.f5125e.ordinal()];
        if (i != 1) {
            if (i == 2) {
                abstractC0990p2 = c0956e.f5180f;
            } else if (i == 3) {
                abstractC0990p = c0956e.f5182g;
            } else if (i == 4) {
                return c0956e.f5182g.f5372k;
            } else {
                if (i != 5) {
                    return null;
                }
                abstractC0990p2 = c0956e.f5182g;
            }
            return abstractC0990p2.f5398i;
        }
        abstractC0990p = c0956e.f5180f;
        return abstractC0990p.f5397h;
    }

    /* renamed from: i */
    public final C0976f mo5806i(C0953d c0953d, int i) {
        C0953d c0953d2 = c0953d.f5126f;
        if (c0953d2 == null) {
            return null;
        }
        C0956e c0956e = c0953d2.f5124d;
        AbstractC0990p abstractC0990p = i == 0 ? c0956e.f5180f : c0956e.f5182g;
        int i2 = C0991a.f5400a[c0953d2.f5125e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return abstractC0990p.f5398i;
        }
        return abstractC0990p.f5397h;
    }

    /* renamed from: j */
    public long mo5771j() {
        C0978g c0978g = this.f5394e;
        if (c0978g.f5357j) {
            return c0978g.f5354g;
        }
        return 0L;
    }

    /* renamed from: k */
    public boolean mo5807k() {
        return this.f5396g;
    }

    /* renamed from: m */
    public abstract boolean mo5772m();

    /* renamed from: n */
    public void mo5808n(AbstractC0974d abstractC0974d, C0953d c0953d, C0953d c0953d2, int i) {
        C0976f c0976f;
        C0976f mo5805h = mo5805h(c0953d);
        C0976f mo5805h2 = mo5805h(c0953d2);
        if (!mo5805h.f5357j || !mo5805h2.f5357j) {
            return;
        }
        int mo5558f = mo5805h.f5354g + c0953d.mo5558f();
        int mo5558f2 = mo5805h2.f5354g - c0953d2.mo5558f();
        int i2 = mo5558f2 - mo5558f;
        if (!this.f5394e.f5357j && this.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
            m5743l(i, i2);
        }
        C0978g c0978g = this.f5394e;
        if (!c0978g.f5357j) {
            return;
        }
        if (c0978g.f5354g == i2) {
            this.f5397h.mo5785d(mo5558f);
            c0976f = this.f5398i;
        } else {
            C0956e c0956e = this.f5391b;
            float mo5670z = i == 0 ? c0956e.mo5670z() : c0956e.mo5605P();
            if (mo5805h == mo5805h2) {
                mo5558f = mo5805h.f5354g;
                mo5558f2 = mo5805h2.f5354g;
                mo5670z = 0.5f;
            }
            this.f5397h.mo5785d((int) (mo5558f + 0.5f + (((mo5558f2 - mo5558f) - this.f5394e.f5354g) * mo5670z)));
            c0976f = this.f5398i;
            mo5558f2 = this.f5397h.f5354g + this.f5394e.f5354g;
        }
        c0976f.mo5785d(mo5558f2);
    }

    /* renamed from: o */
    public void mo5809o(AbstractC0974d abstractC0974d) {
    }

    /* renamed from: p */
    public void mo5810p(AbstractC0974d abstractC0974d) {
    }
}
