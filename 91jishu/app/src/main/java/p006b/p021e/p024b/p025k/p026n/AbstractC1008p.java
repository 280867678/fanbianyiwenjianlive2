package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;

/* renamed from: b.e.b.k.n.p */
/* loaded from: classes.dex */
public abstract class AbstractC1008p implements AbstractC0992d {

    /* renamed from: a */
    public int f5396a;

    /* renamed from: b */
    C0974e f5397b;

    /* renamed from: c */
    C1003m f5398c;

    /* renamed from: d */
    protected C0974e.EnumC0976b f5399d;

    /* renamed from: e */
    C0996g f5400e = new C0996g(this);

    /* renamed from: f */
    public int f5401f = 0;

    /* renamed from: g */
    boolean f5402g = false;

    /* renamed from: h */
    public C0994f f5403h = new C0994f(this);

    /* renamed from: i */
    public C0994f f5404i = new C0994f(this);

    /* renamed from: j */
    protected EnumC1010b f5405j = EnumC1010b.NONE;

    /* renamed from: b.e.b.k.n.p$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1009a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5406a;

        static {
            int[] iArr = new int[C0971d.EnumC0973b.values().length];
            f5406a = iArr;
            try {
                iArr[C0971d.EnumC0973b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5406a[C0971d.EnumC0973b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5406a[C0971d.EnumC0973b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5406a[C0971d.EnumC0973b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5406a[C0971d.EnumC0973b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.p$b */
    /* loaded from: classes.dex */
    public enum EnumC1010b {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC1008p(C0974e c0974e) {
        this.f5397b = c0974e;
    }

    /* renamed from: l */
    private void m22031l(int i, int i2) {
        C0996g c0996g;
        int m22036g;
        int i3 = this.f5396a;
        if (i3 != 0) {
            if (i3 == 1) {
                int m22036g2 = m22036g(this.f5400e.f5366m, i);
                c0996g = this.f5400e;
                m22036g = Math.min(m22036g2, i2);
                c0996g.mo22075d(m22036g);
            } else if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                C0974e c0974e = this.f5397b;
                AbstractC1008p abstractC1008p = c0974e.f5186f;
                C0974e.EnumC0976b enumC0976b = abstractC1008p.f5399d;
                C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (enumC0976b == enumC0976b2 && abstractC1008p.f5396a == 3) {
                    C1004n c1004n = c0974e.f5188g;
                    if (c1004n.f5399d == enumC0976b2 && c1004n.f5396a == 3) {
                        return;
                    }
                }
                if (i == 0) {
                    abstractC1008p = c0974e.f5188g;
                }
                if (!abstractC1008p.f5400e.f5363j) {
                    return;
                }
                float m22248w = c0974e.m22248w();
                this.f5400e.mo22075d(i == 1 ? (int) ((abstractC1008p.f5400e.f5360g / m22248w) + 0.5f) : (int) ((m22248w * abstractC1008p.f5400e.f5360g) + 0.5f));
                return;
            } else {
                C0974e m22313L = this.f5397b.m22313L();
                if (m22313L == null) {
                    return;
                }
                C0996g c0996g2 = (i == 0 ? m22313L.f5186f : m22313L.f5188g).f5400e;
                if (!c0996g2.f5363j) {
                    return;
                }
                C0974e c0974e2 = this.f5397b;
                i2 = (int) ((c0996g2.f5360g * (i == 0 ? c0974e2.f5218v : c0974e2.f5224y)) + 0.5f);
            }
        }
        c0996g = this.f5400e;
        m22036g = m22036g(i2, i);
        c0996g.mo22075d(m22036g);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0992d
    /* renamed from: a */
    public void mo22042a(AbstractC0992d abstractC0992d) {
    }

    /* renamed from: b */
    public final void m22041b(C0994f c0994f, C0994f c0994f2, int i) {
        c0994f.f5365l.add(c0994f2);
        c0994f.f5359f = i;
        c0994f2.f5364k.add(c0994f);
    }

    /* renamed from: c */
    public final void m22040c(C0994f c0994f, C0994f c0994f2, int i, C0996g c0996g) {
        c0994f.f5365l.add(c0994f2);
        c0994f.f5365l.add(this.f5400e);
        c0994f.f5361h = i;
        c0994f.f5362i = c0996g;
        c0994f2.f5364k.add(c0994f);
        c0996g.f5364k.add(c0994f);
    }

    /* renamed from: d */
    public abstract void mo22039d();

    /* renamed from: e */
    public abstract void mo22038e();

    /* renamed from: f */
    public abstract void mo22037f();

    /* renamed from: g */
    public final int m22036g(int i, int i2) {
        int max;
        if (i2 == 0) {
            C0974e c0974e = this.f5397b;
            int i3 = c0974e.f5216u;
            max = Math.max(c0974e.f5214t, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max == i) {
                return i;
            }
        } else {
            C0974e c0974e2 = this.f5397b;
            int i4 = c0974e2.f5222x;
            max = Math.max(c0974e2.f5220w, i);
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
    public final C0994f m22035h(C0971d c0971d) {
        AbstractC1008p abstractC1008p;
        AbstractC1008p abstractC1008p2;
        C0971d c0971d2 = c0971d.f5132f;
        if (c0971d2 == null) {
            return null;
        }
        C0974e c0974e = c0971d2.f5130d;
        int i = C1009a.f5406a[c0971d2.f5131e.ordinal()];
        if (i != 1) {
            if (i == 2) {
                abstractC1008p2 = c0974e.f5186f;
            } else if (i == 3) {
                abstractC1008p = c0974e.f5188g;
            } else if (i == 4) {
                return c0974e.f5188g.f5378k;
            } else {
                if (i != 5) {
                    return null;
                }
                abstractC1008p2 = c0974e.f5188g;
            }
            return abstractC1008p2.f5404i;
        }
        abstractC1008p = c0974e.f5186f;
        return abstractC1008p.f5403h;
    }

    /* renamed from: i */
    public final C0994f m22034i(C0971d c0971d, int i) {
        C0971d c0971d2 = c0971d.f5132f;
        if (c0971d2 == null) {
            return null;
        }
        C0974e c0974e = c0971d2.f5130d;
        AbstractC1008p abstractC1008p = i == 0 ? c0974e.f5186f : c0974e.f5188g;
        int i2 = C1009a.f5406a[c0971d2.f5131e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return abstractC1008p.f5404i;
        }
        return abstractC1008p.f5403h;
    }

    /* renamed from: j */
    public long mo22033j() {
        C0996g c0996g = this.f5400e;
        if (c0996g.f5363j) {
            return c0996g.f5360g;
        }
        return 0L;
    }

    /* renamed from: k */
    public boolean m22032k() {
        return this.f5402g;
    }

    /* renamed from: m */
    public abstract boolean mo22030m();

    /* renamed from: n */
    public void m22029n(AbstractC0992d abstractC0992d, C0971d c0971d, C0971d c0971d2, int i) {
        C0994f c0994f;
        C0994f m22035h = m22035h(c0971d);
        C0994f m22035h2 = m22035h(c0971d2);
        if (!m22035h.f5363j || !m22035h2.f5363j) {
            return;
        }
        int m22351f = m22035h.f5360g + c0971d.m22351f();
        int m22351f2 = m22035h2.f5360g - c0971d2.m22351f();
        int i2 = m22351f2 - m22351f;
        if (!this.f5400e.f5363j && this.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
            m22031l(i, i2);
        }
        C0996g c0996g = this.f5400e;
        if (!c0996g.f5363j) {
            return;
        }
        if (c0996g.f5360g == i2) {
            this.f5403h.mo22075d(m22351f);
            c0994f = this.f5404i;
        } else {
            C0974e c0974e = this.f5397b;
            float m22242z = i == 0 ? c0974e.m22242z() : c0974e.m22305P();
            if (m22035h == m22035h2) {
                m22351f = m22035h.f5360g;
                m22351f2 = m22035h2.f5360g;
                m22242z = 0.5f;
            }
            this.f5403h.mo22075d((int) (m22351f + 0.5f + (((m22351f2 - m22351f) - this.f5400e.f5360g) * m22242z)));
            c0994f = this.f5404i;
            m22351f2 = this.f5403h.f5360g + this.f5400e.f5360g;
        }
        c0994f.mo22075d(m22351f2);
    }

    /* renamed from: o */
    public void m22028o(AbstractC0992d abstractC0992d) {
    }

    /* renamed from: p */
    public void m22027p(AbstractC0992d abstractC0992d) {
    }
}
