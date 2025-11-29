package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;

/* renamed from: b.e.b.k.n.p */
/* loaded from: classes.dex */
public abstract class AbstractC1016p implements AbstractC1000d {

    /* renamed from: a */
    public int f5381a;

    /* renamed from: b */
    C0982e f5382b;

    /* renamed from: c */
    C1011m f5383c;

    /* renamed from: d */
    protected C0982e.EnumC0984b f5384d;

    /* renamed from: e */
    C1004g f5385e = new C1004g(this);

    /* renamed from: f */
    public int f5386f = 0;

    /* renamed from: g */
    boolean f5387g = false;

    /* renamed from: h */
    public C1002f f5388h = new C1002f(this);

    /* renamed from: i */
    public C1002f f5389i = new C1002f(this);

    /* renamed from: j */
    protected EnumC1018b f5390j = EnumC1018b.NONE;

    /* renamed from: b.e.b.k.n.p$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1017a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5391a;

        static {
            int[] iArr = new int[C0979d.EnumC0981b.values().length];
            f5391a = iArr;
            try {
                iArr[C0979d.EnumC0981b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5391a[C0979d.EnumC0981b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5391a[C0979d.EnumC0981b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5391a[C0979d.EnumC0981b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5391a[C0979d.EnumC0981b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.p$b */
    /* loaded from: classes.dex */
    public enum EnumC1018b {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC1016p(C0982e c0982e) {
        this.f5382b = c0982e;
    }

    /* renamed from: l */
    private void m23076l(int i, int i2) {
        C1004g c1004g;
        int m23081g;
        int i3 = this.f5381a;
        if (i3 != 0) {
            if (i3 == 1) {
                int m23081g2 = m23081g(this.f5385e.f5351m, i);
                c1004g = this.f5385e;
                m23081g = Math.min(m23081g2, i2);
                c1004g.mo23120d(m23081g);
            } else if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                C0982e c0982e = this.f5382b;
                AbstractC1016p abstractC1016p = c0982e.f5171f;
                C0982e.EnumC0984b enumC0984b = abstractC1016p.f5384d;
                C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (enumC0984b == enumC0984b2 && abstractC1016p.f5381a == 3) {
                    C1012n c1012n = c0982e.f5173g;
                    if (c1012n.f5384d == enumC0984b2 && c1012n.f5381a == 3) {
                        return;
                    }
                }
                if (i == 0) {
                    abstractC1016p = c0982e.f5173g;
                }
                if (!abstractC1016p.f5385e.f5348j) {
                    return;
                }
                float m23293w = c0982e.m23293w();
                this.f5385e.mo23120d(i == 1 ? (int) ((abstractC1016p.f5385e.f5345g / m23293w) + 0.5f) : (int) ((m23293w * abstractC1016p.f5385e.f5345g) + 0.5f));
                return;
            } else {
                C0982e m23358L = this.f5382b.m23358L();
                if (m23358L == null) {
                    return;
                }
                C1004g c1004g2 = (i == 0 ? m23358L.f5171f : m23358L.f5173g).f5385e;
                if (!c1004g2.f5348j) {
                    return;
                }
                C0982e c0982e2 = this.f5382b;
                i2 = (int) ((c1004g2.f5345g * (i == 0 ? c0982e2.f5203v : c0982e2.f5209y)) + 0.5f);
            }
        }
        c1004g = this.f5385e;
        m23081g = m23081g(i2, i);
        c1004g.mo23120d(m23081g);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1000d
    /* renamed from: a */
    public void mo23087a(AbstractC1000d abstractC1000d) {
    }

    /* renamed from: b */
    public final void m23086b(C1002f c1002f, C1002f c1002f2, int i) {
        c1002f.f5350l.add(c1002f2);
        c1002f.f5344f = i;
        c1002f2.f5349k.add(c1002f);
    }

    /* renamed from: c */
    public final void m23085c(C1002f c1002f, C1002f c1002f2, int i, C1004g c1004g) {
        c1002f.f5350l.add(c1002f2);
        c1002f.f5350l.add(this.f5385e);
        c1002f.f5346h = i;
        c1002f.f5347i = c1004g;
        c1002f2.f5349k.add(c1002f);
        c1004g.f5349k.add(c1002f);
    }

    /* renamed from: d */
    public abstract void mo23084d();

    /* renamed from: e */
    public abstract void mo23083e();

    /* renamed from: f */
    public abstract void mo23082f();

    /* renamed from: g */
    public final int m23081g(int i, int i2) {
        int max;
        if (i2 == 0) {
            C0982e c0982e = this.f5382b;
            int i3 = c0982e.f5201u;
            max = Math.max(c0982e.f5199t, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max == i) {
                return i;
            }
        } else {
            C0982e c0982e2 = this.f5382b;
            int i4 = c0982e2.f5207x;
            max = Math.max(c0982e2.f5205w, i);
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
    public final C1002f m23080h(C0979d c0979d) {
        AbstractC1016p abstractC1016p;
        AbstractC1016p abstractC1016p2;
        C0979d c0979d2 = c0979d.f5117f;
        if (c0979d2 == null) {
            return null;
        }
        C0982e c0982e = c0979d2.f5115d;
        int i = C1017a.f5391a[c0979d2.f5116e.ordinal()];
        if (i != 1) {
            if (i == 2) {
                abstractC1016p2 = c0982e.f5171f;
            } else if (i == 3) {
                abstractC1016p = c0982e.f5173g;
            } else if (i == 4) {
                return c0982e.f5173g.f5363k;
            } else {
                if (i != 5) {
                    return null;
                }
                abstractC1016p2 = c0982e.f5173g;
            }
            return abstractC1016p2.f5389i;
        }
        abstractC1016p = c0982e.f5171f;
        return abstractC1016p.f5388h;
    }

    /* renamed from: i */
    public final C1002f m23079i(C0979d c0979d, int i) {
        C0979d c0979d2 = c0979d.f5117f;
        if (c0979d2 == null) {
            return null;
        }
        C0982e c0982e = c0979d2.f5115d;
        AbstractC1016p abstractC1016p = i == 0 ? c0982e.f5171f : c0982e.f5173g;
        int i2 = C1017a.f5391a[c0979d2.f5116e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return abstractC1016p.f5389i;
        }
        return abstractC1016p.f5388h;
    }

    /* renamed from: j */
    public long mo23078j() {
        C1004g c1004g = this.f5385e;
        if (c1004g.f5348j) {
            return c1004g.f5345g;
        }
        return 0L;
    }

    /* renamed from: k */
    public boolean m23077k() {
        return this.f5387g;
    }

    /* renamed from: m */
    public abstract boolean mo23075m();

    /* renamed from: n */
    public void m23074n(AbstractC1000d abstractC1000d, C0979d c0979d, C0979d c0979d2, int i) {
        C1002f c1002f;
        C1002f m23080h = m23080h(c0979d);
        C1002f m23080h2 = m23080h(c0979d2);
        if (!m23080h.f5348j || !m23080h2.f5348j) {
            return;
        }
        int m23396f = m23080h.f5345g + c0979d.m23396f();
        int m23396f2 = m23080h2.f5345g - c0979d2.m23396f();
        int i2 = m23396f2 - m23396f;
        if (!this.f5385e.f5348j && this.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
            m23076l(i, i2);
        }
        C1004g c1004g = this.f5385e;
        if (!c1004g.f5348j) {
            return;
        }
        if (c1004g.f5345g == i2) {
            this.f5388h.mo23120d(m23396f);
            c1002f = this.f5389i;
        } else {
            C0982e c0982e = this.f5382b;
            float m23287z = i == 0 ? c0982e.m23287z() : c0982e.m23350P();
            if (m23080h == m23080h2) {
                m23396f = m23080h.f5345g;
                m23396f2 = m23080h2.f5345g;
                m23287z = 0.5f;
            }
            this.f5388h.mo23120d((int) (m23396f + 0.5f + (((m23396f2 - m23396f) - this.f5385e.f5345g) * m23287z)));
            c1002f = this.f5389i;
            m23396f2 = this.f5388h.f5345g + this.f5385e.f5345g;
        }
        c1002f.mo23120d(m23396f2);
    }

    /* renamed from: o */
    public void m23073o(AbstractC1000d abstractC1000d) {
    }

    /* renamed from: p */
    public void m23072p(AbstractC1000d abstractC1000d) {
    }
}
