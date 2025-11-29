package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class DependencyGraph {

    /* renamed from: a */
    public ConstraintWidgetContainer f2525a;

    /* renamed from: d */
    public ConstraintWidgetContainer f2528d;

    /* renamed from: b */
    public boolean f2526b = true;

    /* renamed from: c */
    public boolean f2527c = true;

    /* renamed from: e */
    public ArrayList<WidgetRun> f2529e = new ArrayList<>();

    /* renamed from: f */
    public ArrayList<RunGroup> f2530f = new ArrayList<>();

    /* renamed from: g */
    public BasicMeasure.Measurer f2531g = null;

    /* renamed from: h */
    public BasicMeasure.Measure f2532h = new BasicMeasure.Measure();

    /* renamed from: i */
    public ArrayList<RunGroup> f2533i = new ArrayList<>();

    public DependencyGraph(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f2525a = constraintWidgetContainer;
        this.f2528d = constraintWidgetContainer;
    }

    /* renamed from: a */
    public void m40606a(BasicMeasure.Measurer measurer) {
        this.f2531g = measurer;
    }

    /* renamed from: b */
    public boolean m40599b(boolean z) {
        if (this.f2526b) {
            Iterator<ConstraintWidget> it = this.f2525a.f2508Ga.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.f2362b = false;
                HorizontalWidgetRun horizontalWidgetRun = next.f2370f;
                horizontalWidgetRun.f2573e.f2543j = false;
                horizontalWidgetRun.f2575g = false;
                horizontalWidgetRun.m40590g();
                VerticalWidgetRun verticalWidgetRun = next.f2372g;
                verticalWidgetRun.f2573e.f2543j = false;
                verticalWidgetRun.f2575g = false;
                verticalWidgetRun.m40585g();
            }
            ConstraintWidgetContainer constraintWidgetContainer = this.f2525a;
            constraintWidgetContainer.f2362b = false;
            HorizontalWidgetRun horizontalWidgetRun2 = constraintWidgetContainer.f2370f;
            horizontalWidgetRun2.f2573e.f2543j = false;
            horizontalWidgetRun2.f2575g = false;
            horizontalWidgetRun2.m40590g();
            VerticalWidgetRun verticalWidgetRun2 = this.f2525a.f2372g;
            verticalWidgetRun2.f2573e.f2543j = false;
            verticalWidgetRun2.f2575g = false;
            verticalWidgetRun2.m40585g();
            m40610a();
        }
        if (m40608a(this.f2528d)) {
            return false;
        }
        this.f2525a.m40753r(0);
        this.f2525a.m40751s(0);
        this.f2525a.f2370f.f2576h.mo40594a(0);
        this.f2525a.f2372g.f2576h.mo40594a(0);
        return true;
    }

    /* renamed from: c */
    public void m40598c() {
        this.f2527c = true;
    }

    /* renamed from: d */
    public void m40597d() {
        DimensionDependency dimensionDependency;
        Iterator<ConstraintWidget> it = this.f2525a.f2508Ga.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (!next.f2362b) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = next.f2350P;
                boolean z = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i = next.f2384m;
                int i2 = next.f2386n;
                boolean z2 = dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i == 1);
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                DimensionDependency dimensionDependency2 = next.f2370f.f2573e;
                boolean z3 = dimensionDependency2.f2543j;
                DimensionDependency dimensionDependency3 = next.f2372g.f2573e;
                boolean z4 = dimensionDependency3.f2543j;
                if (z3 && z4) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
                    m40609a(next, dimensionBehaviour3, dimensionDependency2.f2540g, dimensionBehaviour3, dimensionDependency3.f2540g);
                    next.f2362b = true;
                } else if (z3 && z) {
                    m40609a(next, ConstraintWidget.DimensionBehaviour.FIXED, next.f2370f.f2573e.f2540g, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, next.f2372g.f2573e.f2540g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        next.f2372g.f2573e.f2555m = next.m40768k();
                    } else {
                        next.f2372g.f2573e.mo40594a(next.m40768k());
                        next.f2362b = true;
                    }
                } else if (z4 && z2) {
                    m40609a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, next.f2370f.f2573e.f2540g, ConstraintWidget.DimensionBehaviour.FIXED, next.f2372g.f2573e.f2540g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        next.f2370f.f2573e.f2555m = next.m40821A();
                    } else {
                        next.f2370f.f2573e.mo40594a(next.m40821A());
                        next.f2362b = true;
                    }
                }
                if (next.f2362b && (dimensionDependency = next.f2372g.f2567l) != null) {
                    dimensionDependency.mo40594a(next.m40780e());
                }
            }
        }
    }

    /* renamed from: a */
    public final int m40607a(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        int size = this.f2533i.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, this.f2533i.get(i2).m40589a(constraintWidgetContainer, i));
        }
        return (int) j;
    }

    /* renamed from: a */
    public boolean m40602a(boolean z) {
        boolean z2;
        boolean z3 = z & true;
        boolean z4 = false;
        if (this.f2526b || this.f2527c) {
            Iterator<ConstraintWidget> it = this.f2525a.f2508Ga.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.f2362b = false;
                next.f2370f.m40590g();
                next.f2372g.m40585g();
            }
            ConstraintWidgetContainer constraintWidgetContainer = this.f2525a;
            constraintWidgetContainer.f2362b = false;
            constraintWidgetContainer.f2370f.m40590g();
            this.f2525a.f2372g.m40585g();
            this.f2527c = false;
        }
        if (m40608a(this.f2528d)) {
            return false;
        }
        this.f2525a.m40753r(0);
        this.f2525a.m40751s(0);
        ConstraintWidget.DimensionBehaviour b = this.f2525a.m40795b(0);
        ConstraintWidget.DimensionBehaviour b2 = this.f2525a.m40795b(1);
        if (this.f2526b) {
            m40610a();
        }
        int B = this.f2525a.m40820B();
        int C = this.f2525a.m40819C();
        this.f2525a.f2370f.f2576h.mo40594a(B);
        this.f2525a.f2372g.f2576h.mo40594a(C);
        m40597d();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (b == dimensionBehaviour || b2 == dimensionBehaviour) {
            if (z3) {
                Iterator<WidgetRun> it2 = this.f2529e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().mo40569f()) {
                            z3 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z3 && b == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f2525a.m40803a(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer2 = this.f2525a;
                constraintWidgetContainer2.m40755q(m40607a(constraintWidgetContainer2, 0));
                ConstraintWidgetContainer constraintWidgetContainer3 = this.f2525a;
                constraintWidgetContainer3.f2370f.f2573e.mo40594a(constraintWidgetContainer3.m40821A());
            }
            if (z3 && b2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f2525a.m40791b(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer4 = this.f2525a;
                constraintWidgetContainer4.m40771i(m40607a(constraintWidgetContainer4, 1));
                ConstraintWidgetContainer constraintWidgetContainer5 = this.f2525a;
                constraintWidgetContainer5.f2372g.f2573e.mo40594a(constraintWidgetContainer5.m40768k());
            }
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f2525a.f2350P;
        if (dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int A = this.f2525a.m40821A() + B;
            this.f2525a.f2370f.f2577i.mo40594a(A);
            this.f2525a.f2370f.f2573e.mo40594a(A - B);
            m40597d();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f2525a.f2350P;
            if (dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int k = this.f2525a.m40768k() + C;
                this.f2525a.f2372g.f2577i.mo40594a(k);
                this.f2525a.f2372g.f2573e.mo40594a(k - C);
            }
            m40597d();
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator<WidgetRun> it3 = this.f2529e.iterator();
        while (it3.hasNext()) {
            WidgetRun next2 = it3.next();
            if (next2.f2570b != this.f2525a || next2.f2575g) {
                next2.mo40576b();
            }
        }
        Iterator<WidgetRun> it4 = this.f2529e.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z4 = true;
                break;
            }
            WidgetRun next3 = it4.next();
            if (z2 || next3.f2570b != this.f2525a) {
                if (!next3.f2576h.f2543j) {
                    break;
                }
                if (!next3.f2577i.f2543j) {
                    if (!(next3 instanceof GuidelineReference)) {
                        break;
                    }
                }
                if (!next3.f2573e.f2543j && !(next3 instanceof ChainRun) && !(next3 instanceof GuidelineReference)) {
                    break;
                }
            }
        }
        this.f2525a.m40803a(b);
        this.f2525a.m40791b(b2);
        return z4;
    }

    /* renamed from: b */
    public void m40600b() {
        this.f2526b = true;
    }

    /* renamed from: a */
    public boolean m40601a(boolean z, int i) {
        boolean z2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z3 = z & true;
        boolean z4 = false;
        ConstraintWidget.DimensionBehaviour b = this.f2525a.m40795b(0);
        ConstraintWidget.DimensionBehaviour b2 = this.f2525a.m40795b(1);
        int B = this.f2525a.m40820B();
        int C = this.f2525a.m40819C();
        if (z3 && (b == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || b2 == dimensionBehaviour)) {
            Iterator<WidgetRun> it = this.f2529e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WidgetRun next = it.next();
                if (next.f2574f == i && !next.mo40569f()) {
                    z3 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z3 && b == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f2525a.m40803a(ConstraintWidget.DimensionBehaviour.FIXED);
                    ConstraintWidgetContainer constraintWidgetContainer = this.f2525a;
                    constraintWidgetContainer.m40755q(m40607a(constraintWidgetContainer, 0));
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.f2525a;
                    constraintWidgetContainer2.f2370f.f2573e.mo40594a(constraintWidgetContainer2.m40821A());
                }
            } else if (z3 && b2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f2525a.m40791b(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer3 = this.f2525a;
                constraintWidgetContainer3.m40771i(m40607a(constraintWidgetContainer3, 1));
                ConstraintWidgetContainer constraintWidgetContainer4 = this.f2525a;
                constraintWidgetContainer4.f2372g.f2573e.mo40594a(constraintWidgetContainer4.m40768k());
            }
        }
        if (i == 0) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f2525a.f2350P;
            if (dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int A = this.f2525a.m40821A() + B;
                this.f2525a.f2370f.f2577i.mo40594a(A);
                this.f2525a.f2370f.f2573e.mo40594a(A - B);
                z2 = true;
            }
            z2 = false;
        } else {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f2525a.f2350P;
            if (dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int k = this.f2525a.m40768k() + C;
                this.f2525a.f2372g.f2577i.mo40594a(k);
                this.f2525a.f2372g.f2573e.mo40594a(k - C);
                z2 = true;
            }
            z2 = false;
        }
        m40597d();
        Iterator<WidgetRun> it2 = this.f2529e.iterator();
        while (it2.hasNext()) {
            WidgetRun next2 = it2.next();
            if (next2.f2574f == i && (next2.f2570b != this.f2525a || next2.f2575g)) {
                next2.mo40576b();
            }
        }
        Iterator<WidgetRun> it3 = this.f2529e.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z4 = true;
                break;
            }
            WidgetRun next3 = it3.next();
            if (next3.f2574f == i && (z2 || next3.f2570b != this.f2525a)) {
                if (next3.f2576h.f2543j) {
                    if (next3.f2577i.f2543j) {
                        if (!(next3 instanceof ChainRun) && !next3.f2573e.f2543j) {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.f2525a.m40803a(b);
        this.f2525a.m40791b(b2);
        return z4;
    }

    /* renamed from: a */
    public final void m40609a(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        BasicMeasure.Measure measure = this.f2532h;
        measure.f2512a = dimensionBehaviour;
        measure.f2513b = dimensionBehaviour2;
        measure.f2514c = i;
        measure.f2515d = i2;
        this.f2531g.mo40508a(constraintWidget, measure);
        constraintWidget.m40755q(this.f2532h.f2516e);
        constraintWidget.m40771i(this.f2532h.f2517f);
        constraintWidget.m40799a(this.f2532h.f2519h);
        constraintWidget.m40773h(this.f2532h.f2518g);
    }

    /* renamed from: a */
    public final boolean m40608a(ConstraintWidgetContainer constraintWidgetContainer) {
        int i;
        int i2;
        int i3;
        Iterator<ConstraintWidget> it = constraintWidgetContainer.f2508Ga.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = next.f2350P;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
            if (next.m40744z() == 8) {
                next.f2362b = true;
            } else {
                if (next.f2394r < 1.0f && dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f2384m = 2;
                }
                if (next.f2400u < 1.0f && dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f2386n = 2;
                }
                if (next.m40772i() > 0.0f) {
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f2384m = 3;
                    } else if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f2386n = 3;
                    } else {
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3) {
                            if (next.f2384m == 0) {
                                next.f2384m = 3;
                            }
                            if (next.f2386n == 0) {
                                next.f2386n = 3;
                            }
                        }
                    }
                }
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && next.f2384m == 1 && (next.f2337E.f2313d == null || next.f2341G.f2313d == null)) {
                    dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dimensionBehaviour;
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && next.f2386n == 1 && (next.f2339F.f2313d == null || next.f2342H.f2313d == null)) {
                    dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviour2;
                HorizontalWidgetRun horizontalWidgetRun = next.f2370f;
                horizontalWidgetRun.f2572d = dimensionBehaviour4;
                horizontalWidgetRun.f2569a = next.f2384m;
                VerticalWidgetRun verticalWidgetRun = next.f2372g;
                verticalWidgetRun.f2572d = dimensionBehaviour5;
                verticalWidgetRun.f2569a = next.f2386n;
                if ((dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    int A = next.m40821A();
                    if (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        i2 = (constraintWidgetContainer.m40821A() - next.f2337E.f2314e) - next.f2341G.f2314e;
                        dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i2 = A;
                    }
                    int k = next.m40768k();
                    if (dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        i3 = (constraintWidgetContainer.m40768k() - next.f2339F.f2314e) - next.f2342H.f2314e;
                        dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i3 = k;
                    }
                    m40609a(next, dimensionBehaviour4, i2, dimensionBehaviour5, i3);
                    next.f2370f.f2573e.mo40594a(next.m40821A());
                    next.f2372g.f2573e.mo40594a(next.m40768k());
                    next.f2362b = true;
                } else {
                    if (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        int i4 = next.f2384m;
                        if (i4 == 3) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            if (dimensionBehaviour5 == dimensionBehaviour6) {
                                m40609a(next, dimensionBehaviour6, 0, dimensionBehaviour6, 0);
                            }
                            int k2 = next.m40768k();
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
                            m40609a(next, dimensionBehaviour7, (int) ((k2 * next.f2354T) + 0.5f), dimensionBehaviour7, k2);
                            next.f2370f.f2573e.mo40594a(next.m40821A());
                            next.f2372g.f2573e.mo40594a(next.m40768k());
                            next.f2362b = true;
                        } else if (i4 == 1) {
                            m40609a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour5, 0);
                            next.f2370f.f2573e.f2555m = next.m40821A();
                        } else if (i4 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidgetContainer.f2350P;
                            if (dimensionBehaviourArr2[0] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr2[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                                m40609a(next, ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.f2394r * constraintWidgetContainer.m40821A()) + 0.5f), dimensionBehaviour5, next.m40768k());
                                next.f2370f.f2573e.mo40594a(next.m40821A());
                                next.f2372g.f2573e.mo40594a(next.m40768k());
                                next.f2362b = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr = next.f2347M;
                            if (constraintAnchorArr[0].f2313d == null || constraintAnchorArr[1].f2313d == null) {
                                m40609a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour5, 0);
                                next.f2370f.f2573e.mo40594a(next.m40821A());
                                next.f2372g.f2573e.mo40594a(next.m40768k());
                                next.f2362b = true;
                            }
                        }
                    }
                    if (dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        int i5 = next.f2386n;
                        if (i5 == 3) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            if (dimensionBehaviour4 == dimensionBehaviour8) {
                                m40609a(next, dimensionBehaviour8, 0, dimensionBehaviour8, 0);
                            }
                            int A2 = next.m40821A();
                            float f = next.f2354T;
                            if (next.m40770j() == -1) {
                                f = 1.0f / f;
                            }
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = ConstraintWidget.DimensionBehaviour.FIXED;
                            m40609a(next, dimensionBehaviour9, A2, dimensionBehaviour9, (int) ((A2 * f) + 0.5f));
                            next.f2370f.f2573e.mo40594a(next.m40821A());
                            next.f2372g.f2573e.mo40594a(next.m40768k());
                            next.f2362b = true;
                        } else if (i5 == 1) {
                            m40609a(next, dimensionBehaviour4, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            next.f2372g.f2573e.f2555m = next.m40768k();
                        } else if (i5 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr3 = constraintWidgetContainer.f2350P;
                            if (dimensionBehaviourArr3[1] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr3[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                                m40609a(next, dimensionBehaviour4, next.m40821A(), ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.f2400u * constraintWidgetContainer.m40768k()) + 0.5f));
                                next.f2370f.f2573e.mo40594a(next.m40821A());
                                next.f2372g.f2573e.mo40594a(next.m40768k());
                                next.f2362b = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr2 = next.f2347M;
                            if (constraintAnchorArr2[2].f2313d == null || constraintAnchorArr2[3].f2313d == null) {
                                m40609a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour5, 0);
                                next.f2370f.f2573e.mo40594a(next.m40821A());
                                next.f2372g.f2573e.mo40594a(next.m40768k());
                                next.f2362b = true;
                            }
                        }
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour10 && dimensionBehaviour5 == dimensionBehaviour10) {
                        int i6 = next.f2384m;
                        if (i6 == 1 || (i = next.f2386n) == 1) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            m40609a(next, dimensionBehaviour11, 0, dimensionBehaviour11, 0);
                            next.f2370f.f2573e.f2555m = next.m40821A();
                            next.f2372g.f2573e.f2555m = next.m40768k();
                        } else if (i == 2 && i6 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr4 = constraintWidgetContainer.f2350P;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviourArr4[0];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour12 == dimensionBehaviour13 || dimensionBehaviourArr4[0] == dimensionBehaviour13) {
                                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr5 = constraintWidgetContainer.f2350P;
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = dimensionBehaviourArr5[1];
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = ConstraintWidget.DimensionBehaviour.FIXED;
                                if (dimensionBehaviour14 == dimensionBehaviour15 || dimensionBehaviourArr5[1] == dimensionBehaviour15) {
                                    float f2 = next.f2394r;
                                    float f3 = next.f2400u;
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = ConstraintWidget.DimensionBehaviour.FIXED;
                                    m40609a(next, dimensionBehaviour16, (int) ((f2 * constraintWidgetContainer.m40821A()) + 0.5f), dimensionBehaviour16, (int) ((f3 * constraintWidgetContainer.m40768k()) + 0.5f));
                                    next.f2370f.f2573e.mo40594a(next.m40821A());
                                    next.f2372g.f2573e.mo40594a(next.m40768k());
                                    next.f2362b = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m40610a() {
        m40603a(this.f2529e);
        this.f2533i.clear();
        RunGroup.f2558a = 0;
        m40604a(this.f2525a.f2370f, 0, this.f2533i);
        m40604a(this.f2525a.f2372g, 1, this.f2533i);
        this.f2526b = false;
    }

    /* renamed from: a */
    public void m40603a(ArrayList<WidgetRun> arrayList) {
        arrayList.clear();
        this.f2528d.f2370f.mo40573c();
        this.f2528d.f2372g.mo40573c();
        arrayList.add(this.f2528d.f2370f);
        arrayList.add(this.f2528d.f2372g);
        Iterator<ConstraintWidget> it = this.f2528d.f2508Ga.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (next instanceof Guideline) {
                arrayList.add(new GuidelineReference(next));
            } else {
                if (next.m40817E()) {
                    if (next.f2366d == null) {
                        next.f2366d = new ChainRun(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f2366d);
                } else {
                    arrayList.add(next.f2370f);
                }
                if (next.m40815G()) {
                    if (next.f2368e == null) {
                        next.f2368e = new ChainRun(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f2368e);
                } else {
                    arrayList.add(next.f2372g);
                }
                if (next instanceof HelperWidget) {
                    arrayList.add(new HelperReferences(next));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().mo40573c();
        }
        Iterator<WidgetRun> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            WidgetRun next2 = it3.next();
            if (next2.f2570b != this.f2528d) {
                next2.mo40584a();
            }
        }
    }

    /* renamed from: a */
    public final void m40605a(DependencyNode dependencyNode, int i, int i2, DependencyNode dependencyNode2, ArrayList<RunGroup> arrayList, RunGroup runGroup) {
        WidgetRun widgetRun = dependencyNode.f2537d;
        if (widgetRun.f2571c == null) {
            ConstraintWidgetContainer constraintWidgetContainer = this.f2525a;
            if (!(widgetRun == constraintWidgetContainer.f2370f || widgetRun == constraintWidgetContainer.f2372g)) {
                if (runGroup == null) {
                    runGroup = new RunGroup(widgetRun, i2);
                    arrayList.add(runGroup);
                }
                widgetRun.f2571c = runGroup;
                runGroup.m40587a(widgetRun);
                for (Dependency dependency : widgetRun.f2576h.f2544k) {
                    if (dependency instanceof DependencyNode) {
                        m40605a((DependencyNode) dependency, i, 0, dependencyNode2, arrayList, runGroup);
                    }
                }
                for (Dependency dependency2 : widgetRun.f2577i.f2544k) {
                    if (dependency2 instanceof DependencyNode) {
                        m40605a((DependencyNode) dependency2, i, 1, dependencyNode2, arrayList, runGroup);
                    }
                }
                if (i == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                    for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).f2566k.f2544k) {
                        if (dependency3 instanceof DependencyNode) {
                            m40605a((DependencyNode) dependency3, i, 2, dependencyNode2, arrayList, runGroup);
                        }
                    }
                }
                for (DependencyNode dependencyNode3 : widgetRun.f2576h.f2545l) {
                    if (dependencyNode3 == dependencyNode2) {
                        runGroup.f2560c = true;
                    }
                    m40605a(dependencyNode3, i, 0, dependencyNode2, arrayList, runGroup);
                }
                for (DependencyNode dependencyNode4 : widgetRun.f2577i.f2545l) {
                    if (dependencyNode4 == dependencyNode2) {
                        runGroup.f2560c = true;
                    }
                    m40605a(dependencyNode4, i, 1, dependencyNode2, arrayList, runGroup);
                }
                if (i == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                    for (DependencyNode dependencyNode5 : ((VerticalWidgetRun) widgetRun).f2566k.f2545l) {
                        m40605a(dependencyNode5, i, 2, dependencyNode2, arrayList, runGroup);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m40604a(WidgetRun widgetRun, int i, ArrayList<RunGroup> arrayList) {
        for (Dependency dependency : widgetRun.f2576h.f2544k) {
            if (dependency instanceof DependencyNode) {
                m40605a((DependencyNode) dependency, i, 0, widgetRun.f2577i, arrayList, null);
            } else if (dependency instanceof WidgetRun) {
                m40605a(((WidgetRun) dependency).f2576h, i, 0, widgetRun.f2577i, arrayList, null);
            }
        }
        for (Dependency dependency2 : widgetRun.f2577i.f2544k) {
            if (dependency2 instanceof DependencyNode) {
                m40605a((DependencyNode) dependency2, i, 1, widgetRun.f2576h, arrayList, null);
            } else if (dependency2 instanceof WidgetRun) {
                m40605a(((WidgetRun) dependency2).f2577i, i, 1, widgetRun.f2576h, arrayList, null);
            }
        }
        if (i == 1) {
            for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).f2566k.f2544k) {
                if (dependency3 instanceof DependencyNode) {
                    m40605a((DependencyNode) dependency3, i, 2, null, arrayList, null);
                }
            }
        }
    }
}
