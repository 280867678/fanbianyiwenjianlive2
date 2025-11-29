package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;

/* renamed from: androidx.constraintlayout.solver.widgets.l */
/* loaded from: classes.dex */
public class ResolutionAnchor extends ResolutionNode {

    /* renamed from: h */
    public static final int f2265h = 0;

    /* renamed from: i */
    public static final int f2266i = 1;

    /* renamed from: j */
    public static final int f2267j = 2;

    /* renamed from: k */
    public static final int f2268k = 3;

    /* renamed from: l */
    public static final int f2269l = 4;

    /* renamed from: m */
    public static final int f2270m = 5;

    /* renamed from: a */
    ConstraintAnchor f2271a;

    /* renamed from: b */
    float f2272b;

    /* renamed from: c */
    ResolutionAnchor f2273c;

    /* renamed from: d */
    float f2274d;

    /* renamed from: e */
    ResolutionAnchor f2275e;

    /* renamed from: f */
    float f2276f;

    /* renamed from: s */
    private ResolutionAnchor f2278s;

    /* renamed from: t */
    private float f2279t;

    /* renamed from: g */
    int f2277g = 0;

    /* renamed from: u */
    private ResolutionDimension f2280u = null;

    /* renamed from: v */
    private int f2281v = 1;

    /* renamed from: w */
    private ResolutionDimension f2282w = null;

    /* renamed from: x */
    private int f2283x = 1;

    /* renamed from: a */
    String m36761a(int i) {
        return i == 1 ? "DIRECT" : i == 2 ? "CENTER" : i == 3 ? "MATCH" : i == 4 ? "CHAIN" : i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public ResolutionAnchor(ConstraintAnchor constraintAnchor) {
        this.f2271a = constraintAnchor;
    }

    @Override // androidx.constraintlayout.solver.widgets.ResolutionNode
    /* renamed from: a */
    public void mo36747a(ResolutionDimension mVar) {
        ResolutionDimension mVar2 = this.f2280u;
        if (mVar2 == mVar) {
            this.f2280u = null;
            this.f2274d = this.f2281v;
        } else if (mVar2 == this.f2282w) {
            this.f2282w = null;
            this.f2279t = this.f2283x;
        }
        mo36748a();
    }

    public String toString() {
        if (this.f2289r != 1) {
            return "{ " + this.f2271a + " UNRESOLVED} type: " + m36761a(this.f2277g);
        } else if (this.f2275e == this) {
            return "[" + this.f2271a + ", RESOLVED: " + this.f2276f + "]  type: " + m36761a(this.f2277g);
        } else {
            return "[" + this.f2271a + ", RESOLVED: " + this.f2275e + ":" + this.f2276f + "] type: " + m36761a(this.f2277g);
        }
    }

    /* renamed from: a */
    public void m36758a(ResolutionAnchor lVar, float f) {
        if (this.f2289r == 0 || !(this.f2275e == lVar || this.f2276f == f)) {
            this.f2275e = lVar;
            this.f2276f = f;
            if (this.f2289r == 1) {
                m36744e();
            }
            m36742g();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ResolutionNode
    /* renamed from: a */
    public void mo36748a() {
        ResolutionAnchor lVar;
        ResolutionAnchor lVar2;
        ResolutionAnchor lVar3;
        ResolutionAnchor lVar4;
        ResolutionAnchor lVar5;
        ResolutionAnchor lVar6;
        float f;
        float f2;
        float f3;
        ResolutionAnchor lVar7;
        boolean z = true;
        if (this.f2289r != 1 && this.f2277g != 4) {
            ResolutionDimension mVar = this.f2280u;
            if (mVar != null) {
                if (mVar.f2289r == 1) {
                    this.f2274d = this.f2281v * this.f2280u.f2284a;
                } else {
                    return;
                }
            }
            ResolutionDimension mVar2 = this.f2282w;
            if (mVar2 != null) {
                if (mVar2.f2289r == 1) {
                    this.f2279t = this.f2283x * this.f2282w.f2284a;
                } else {
                    return;
                }
            }
            if (this.f2277g == 1 && ((lVar7 = this.f2273c) == null || lVar7.f2289r == 1)) {
                ResolutionAnchor lVar8 = this.f2273c;
                if (lVar8 == null) {
                    this.f2275e = this;
                    this.f2276f = this.f2274d;
                } else {
                    this.f2275e = lVar8.f2275e;
                    this.f2276f = lVar8.f2276f + this.f2274d;
                }
                m36742g();
            } else if (this.f2277g == 2 && (lVar4 = this.f2273c) != null && lVar4.f2289r == 1 && (lVar5 = this.f2278s) != null && (lVar6 = lVar5.f2273c) != null && lVar6.f2289r == 1) {
                if (LinearSystem.m37111a() != null) {
                    LinearSystem.m37111a().f2008w++;
                }
                this.f2275e = this.f2273c.f2275e;
                ResolutionAnchor lVar9 = this.f2278s;
                lVar9.f2275e = lVar9.f2273c.f2275e;
                int i = 0;
                if (!(this.f2271a.f2021e == ConstraintAnchor.Type.RIGHT || this.f2271a.f2021e == ConstraintAnchor.Type.BOTTOM)) {
                    z = false;
                }
                if (z) {
                    f = this.f2273c.f2276f - this.f2278s.f2273c.f2276f;
                } else {
                    f = this.f2278s.f2273c.f2276f - this.f2273c.f2276f;
                }
                if (this.f2271a.f2021e == ConstraintAnchor.Type.LEFT || this.f2271a.f2021e == ConstraintAnchor.Type.RIGHT) {
                    f3 = f - this.f2271a.f2020d.m36997M();
                    f2 = this.f2271a.f2020d.f2125at;
                } else {
                    f3 = f - this.f2271a.f2020d.m36993Q();
                    f2 = this.f2271a.f2020d.f2126au;
                }
                i = this.f2271a.m37025e();
                int e = this.f2278s.f2271a.m37025e();
                if (this.f2271a.m37023g() == this.f2278s.f2271a.m37023g()) {
                    f2 = 0.5f;
                    e = 0;
                }
                float f4 = i;
                float f5 = e;
                float f6 = (f3 - f4) - f5;
                if (z) {
                    ResolutionAnchor lVar10 = this.f2278s;
                    lVar10.f2276f = lVar10.f2273c.f2276f + f5 + (f6 * f2);
                    this.f2276f = (this.f2273c.f2276f - f4) - (f6 * (1.0f - f2));
                } else {
                    this.f2276f = this.f2273c.f2276f + f4 + (f6 * f2);
                    ResolutionAnchor lVar11 = this.f2278s;
                    lVar11.f2276f = (lVar11.f2273c.f2276f - f5) - (f6 * (1.0f - f2));
                }
                m36742g();
                this.f2278s.m36742g();
            } else if (this.f2277g == 3 && (lVar = this.f2273c) != null && lVar.f2289r == 1 && (lVar2 = this.f2278s) != null && (lVar3 = lVar2.f2273c) != null && lVar3.f2289r == 1) {
                if (LinearSystem.m37111a() != null) {
                    LinearSystem.m37111a().f2009x++;
                }
                ResolutionAnchor lVar12 = this.f2273c;
                this.f2275e = lVar12.f2275e;
                ResolutionAnchor lVar13 = this.f2278s;
                ResolutionAnchor lVar14 = lVar13.f2273c;
                lVar13.f2275e = lVar14.f2275e;
                this.f2276f = lVar12.f2276f + this.f2274d;
                lVar13.f2276f = lVar14.f2276f + lVar13.f2274d;
                m36742g();
                this.f2278s.m36742g();
            } else if (this.f2277g == 5) {
                this.f2271a.f2020d.mo36867d();
            }
        }
    }

    /* renamed from: b */
    public void m36755b(int i) {
        this.f2277g = i;
    }

    @Override // androidx.constraintlayout.solver.widgets.ResolutionNode
    /* renamed from: b */
    public void mo36745b() {
        super.mo36745b();
        this.f2273c = null;
        this.f2274d = 0.0f;
        this.f2280u = null;
        this.f2281v = 1;
        this.f2282w = null;
        this.f2283x = 1;
        this.f2275e = null;
        this.f2276f = 0.0f;
        this.f2272b = 0.0f;
        this.f2278s = null;
        this.f2279t = 0.0f;
        this.f2277g = 0;
    }

    /* renamed from: c */
    public void m36752c() {
        ConstraintAnchor g = this.f2271a.m37023g();
        if (g != null) {
            if (g.m37023g() == this.f2271a) {
                this.f2277g = 4;
                g.m37045a().f2277g = 4;
            }
            int e = this.f2271a.m37025e();
            if (this.f2271a.f2021e == ConstraintAnchor.Type.RIGHT || this.f2271a.f2021e == ConstraintAnchor.Type.BOTTOM) {
                e = -e;
            }
            m36757a(g.m37045a(), e);
        }
    }

    /* renamed from: a */
    public void m36760a(int i, ResolutionAnchor lVar, int i2) {
        this.f2277g = i;
        this.f2273c = lVar;
        this.f2274d = i2;
        this.f2273c.m36746a(this);
    }

    /* renamed from: a */
    public void m36757a(ResolutionAnchor lVar, int i) {
        this.f2273c = lVar;
        this.f2274d = i;
        this.f2273c.m36746a(this);
    }

    /* renamed from: a */
    public void m36756a(ResolutionAnchor lVar, int i, ResolutionDimension mVar) {
        this.f2273c = lVar;
        this.f2273c.m36746a(this);
        this.f2280u = mVar;
        this.f2281v = i;
        this.f2280u.m36746a(this);
    }

    /* renamed from: b */
    public void m36754b(ResolutionAnchor lVar, float f) {
        this.f2278s = lVar;
        this.f2279t = f;
    }

    /* renamed from: b */
    public void m36753b(ResolutionAnchor lVar, int i, ResolutionDimension mVar) {
        this.f2278s = lVar;
        this.f2282w = mVar;
        this.f2283x = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36759a(LinearSystem eVar) {
        SolverVariable b = this.f2271a.m37032b();
        ResolutionAnchor lVar = this.f2275e;
        if (lVar == null) {
            eVar.m37086b(b, (int) (this.f2276f + 0.5f));
        } else {
            eVar.m37076c(b, eVar.m37091a(lVar.f2271a), (int) (this.f2276f + 0.5f), 6);
        }
    }

    /* renamed from: d */
    public float m36751d() {
        return this.f2276f;
    }
}
