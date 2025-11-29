package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.Optimizer;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class BasicMeasure {

    /* renamed from: a */
    public final ArrayList<ConstraintWidget> f2509a = new ArrayList<>();

    /* renamed from: b */
    public Measure f2510b = new Measure();

    /* renamed from: c */
    public ConstraintWidgetContainer f2511c;

    /* loaded from: classes.dex */
    public static class Measure {

        /* renamed from: a */
        public ConstraintWidget.DimensionBehaviour f2512a;

        /* renamed from: b */
        public ConstraintWidget.DimensionBehaviour f2513b;

        /* renamed from: c */
        public int f2514c;

        /* renamed from: d */
        public int f2515d;

        /* renamed from: e */
        public int f2516e;

        /* renamed from: f */
        public int f2517f;

        /* renamed from: g */
        public int f2518g;

        /* renamed from: h */
        public boolean f2519h;

        /* renamed from: i */
        public boolean f2520i;

        /* renamed from: j */
        public boolean f2521j;
    }

    /* loaded from: classes.dex */
    public enum MeasureType {
    }

    /* loaded from: classes.dex */
    public interface Measurer {
        /* renamed from: a */
        void mo40510a();

        /* renamed from: a */
        void mo40508a(ConstraintWidget constraintWidget, Measure measure);
    }

    public BasicMeasure(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f2511c = constraintWidgetContainer;
    }

    /* renamed from: a */
    public final void m40618a(ConstraintWidgetContainer constraintWidgetContainer) {
        int size = constraintWidgetContainer.f2508Ga.size();
        Measurer M = constraintWidgetContainer.m40743M();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = constraintWidgetContainer.f2508Ga.get(i);
            if (!(constraintWidget instanceof Guideline) && (!constraintWidget.f2370f.f2573e.f2543j || !constraintWidget.f2372g.f2573e.f2543j)) {
                ConstraintWidget.DimensionBehaviour b = constraintWidget.m40795b(0);
                boolean z = true;
                ConstraintWidget.DimensionBehaviour b2 = constraintWidget.m40795b(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (b != dimensionBehaviour || constraintWidget.f2384m == 1 || b2 != dimensionBehaviour || constraintWidget.f2386n == 1) {
                    z = false;
                }
                if (!z) {
                    m40615a(M, constraintWidget, false);
                    Metrics metrics = constraintWidgetContainer.f2423La;
                    if (metrics != null) {
                        metrics.f2116a++;
                    }
                }
            }
        }
        M.mo40510a();
    }

    /* renamed from: b */
    public void m40614b(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f2509a.clear();
        int size = constraintWidgetContainer.f2508Ga.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = constraintWidgetContainer.f2508Ga.get(i);
            if (constraintWidget.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || constraintWidget.m40746x() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.m40746x() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                this.f2509a.add(constraintWidget);
            }
        }
        constraintWidgetContainer.m40740P();
    }

    /* renamed from: a */
    public final void m40616a(ConstraintWidgetContainer constraintWidgetContainer, String str, int i, int i2) {
        int s = constraintWidgetContainer.m40752s();
        int r = constraintWidgetContainer.m40754r();
        constraintWidgetContainer.m40761n(0);
        constraintWidgetContainer.m40763m(0);
        constraintWidgetContainer.m40755q(i);
        constraintWidgetContainer.m40771i(i2);
        constraintWidgetContainer.m40761n(s);
        constraintWidgetContainer.m40763m(r);
        this.f2511c.mo40623K();
    }

    /* renamed from: a */
    public long m40617a(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10;
        boolean z;
        boolean z2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Metrics metrics;
        Measurer M = constraintWidgetContainer.m40743M();
        int size = constraintWidgetContainer.f2508Ga.size();
        int A = constraintWidgetContainer.m40821A();
        int k = constraintWidgetContainer.m40768k();
        boolean a = Optimizer.m40649a(i, 128);
        boolean z3 = a || Optimizer.m40649a(i, 64);
        if (z3) {
            for (int i18 = 0; i18 < size; i18++) {
                ConstraintWidget constraintWidget = constraintWidgetContainer.f2508Ga.get(i18);
                boolean z4 = (constraintWidget.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && (constraintWidget.m40746x() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.m40772i() > 0.0f;
                if ((constraintWidget.m40817E() && z4) || ((constraintWidget.m40815G() && z4) || (constraintWidget instanceof VirtualLayout) || constraintWidget.m40817E() || constraintWidget.m40815G())) {
                    z3 = false;
                    break;
                }
            }
        }
        if (z3 && (metrics = LinearSystem.f2092b) != null) {
            metrics.f2118c++;
        }
        if (z3 && ((i4 == 1073741824 && i6 == 1073741824) || a)) {
            int min = Math.min(constraintWidgetContainer.m40756q(), i5);
            int min2 = Math.min(constraintWidgetContainer.m40758p(), i7);
            if (i4 == 1073741824 && constraintWidgetContainer.m40821A() != min) {
                constraintWidgetContainer.m40755q(min);
                constraintWidgetContainer.m40740P();
            }
            if (i6 == 1073741824 && constraintWidgetContainer.m40768k() != min2) {
                constraintWidgetContainer.m40771i(min2);
                constraintWidgetContainer.m40740P();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                z = constraintWidgetContainer.m40725d(a);
                i10 = 2;
            } else {
                z = constraintWidgetContainer.m40723e(a);
                if (i4 == 1073741824) {
                    z &= constraintWidgetContainer.m40729a(a, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    z &= constraintWidgetContainer.m40729a(a, 1);
                    i10++;
                }
            }
            if (z) {
                constraintWidgetContainer.mo40728a(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            z = false;
            i10 = 0;
        }
        if (z && i10 == 2) {
            return 0L;
        }
        if (size > 0) {
            m40618a(constraintWidgetContainer);
        }
        int N = constraintWidgetContainer.m40742N();
        int size2 = this.f2509a.size();
        if (size > 0) {
            m40616a(constraintWidgetContainer, "First pass", A, k);
        }
        if (size2 > 0) {
            boolean z5 = constraintWidgetContainer.m40762n() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z6 = constraintWidgetContainer.m40746x() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            int max = Math.max(constraintWidgetContainer.m40821A(), this.f2511c.m40752s());
            int max2 = Math.max(constraintWidgetContainer.m40768k(), this.f2511c.m40754r());
            int i19 = 0;
            boolean z7 = false;
            while (i19 < size2) {
                ConstraintWidget constraintWidget2 = this.f2509a.get(i19);
                if (!(constraintWidget2 instanceof VirtualLayout)) {
                    i15 = N;
                    i17 = A;
                    i16 = k;
                } else {
                    int A2 = constraintWidget2.m40821A();
                    int k2 = constraintWidget2.m40768k();
                    i15 = N;
                    boolean a2 = z7 | m40615a(M, constraintWidget2, true);
                    Metrics metrics2 = constraintWidgetContainer.f2423La;
                    if (metrics2 != null) {
                        i17 = A;
                        i16 = k;
                        metrics2.f2117b++;
                    } else {
                        i17 = A;
                        i16 = k;
                    }
                    int A3 = constraintWidget2.m40821A();
                    int k3 = constraintWidget2.m40768k();
                    if (A3 != A2) {
                        constraintWidget2.m40755q(A3);
                        if (z5 && constraintWidget2.m40749u() > max) {
                            max = Math.max(max, constraintWidget2.m40749u() + constraintWidget2.mo40659a(ConstraintAnchor.Type.RIGHT).m40835a());
                        }
                        a2 = true;
                    }
                    if (k3 != k2) {
                        constraintWidget2.m40771i(k3);
                        if (z6 && constraintWidget2.m40778f() > max2) {
                            max2 = Math.max(max2, constraintWidget2.m40778f() + constraintWidget2.mo40659a(ConstraintAnchor.Type.BOTTOM).m40835a());
                        }
                        a2 = true;
                    }
                    z7 = ((VirtualLayout) constraintWidget2).m40639R() | a2;
                }
                i19++;
                N = i15;
                A = i17;
                k = i16;
            }
            N = N;
            int i20 = A;
            int i21 = k;
            int i22 = 0;
            for (int i23 = 2; i22 < i23; i23 = 2) {
                boolean z8 = z7;
                int i24 = 0;
                while (i24 < size2) {
                    ConstraintWidget constraintWidget3 = this.f2509a.get(i24);
                    if ((!(constraintWidget3 instanceof Helper) || (constraintWidget3 instanceof VirtualLayout)) && !(constraintWidget3 instanceof Guideline) && constraintWidget3.m40744z() != 8 && ((!constraintWidget3.f2370f.f2573e.f2543j || !constraintWidget3.f2372g.f2573e.f2543j) && !(constraintWidget3 instanceof VirtualLayout))) {
                        int A4 = constraintWidget3.m40821A();
                        int k4 = constraintWidget3.m40768k();
                        int e = constraintWidget3.m40780e();
                        boolean z9 = z8 | m40615a(M, constraintWidget3, true);
                        Metrics metrics3 = constraintWidgetContainer.f2423La;
                        if (metrics3 != null) {
                            i14 = i22;
                            i13 = size2;
                            metrics3.f2117b++;
                        } else {
                            i14 = i22;
                            i13 = size2;
                        }
                        int A5 = constraintWidget3.m40821A();
                        int k5 = constraintWidget3.m40768k();
                        if (A5 != A4) {
                            constraintWidget3.m40755q(A5);
                            if (z5 && constraintWidget3.m40749u() > max) {
                                max = Math.max(max, constraintWidget3.m40749u() + constraintWidget3.mo40659a(ConstraintAnchor.Type.RIGHT).m40835a());
                            }
                            z9 = true;
                        }
                        if (k5 != k4) {
                            constraintWidget3.m40771i(k5);
                            if (z6 && constraintWidget3.m40778f() > max2) {
                                max2 = Math.max(max2, constraintWidget3.m40778f() + constraintWidget3.mo40659a(ConstraintAnchor.Type.BOTTOM).m40835a());
                            }
                            z9 = true;
                        }
                        z8 = (!constraintWidget3.m40818D() || e == constraintWidget3.m40780e()) ? z9 : true;
                    } else {
                        i14 = i22;
                        i13 = size2;
                    }
                    i24++;
                    size2 = i13;
                    i22 = i14;
                }
                int i25 = i22;
                size2 = size2;
                if (z8) {
                    i12 = i20;
                    i11 = i21;
                    m40616a(constraintWidgetContainer, "intermediate pass", i12, i11);
                    z7 = false;
                } else {
                    i12 = i20;
                    i11 = i21;
                    z7 = z8;
                }
                i22 = i25 + 1;
                i20 = i12;
                i21 = i11;
            }
            int i26 = i20;
            int i27 = i21;
            if (z7) {
                m40616a(constraintWidgetContainer, "2nd pass", i26, i27);
                if (constraintWidgetContainer.m40821A() < max) {
                    constraintWidgetContainer.m40755q(max);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (constraintWidgetContainer.m40768k() < max2) {
                    constraintWidgetContainer.m40771i(max2);
                    z2 = true;
                }
                if (z2) {
                    m40616a(constraintWidgetContainer, "3rd pass", i26, i27);
                }
            }
        }
        constraintWidgetContainer.m40720u(N);
        return 0L;
    }

    /* renamed from: a */
    public final boolean m40615a(Measurer measurer, ConstraintWidget constraintWidget, boolean z) {
        this.f2510b.f2512a = constraintWidget.m40762n();
        this.f2510b.f2513b = constraintWidget.m40746x();
        this.f2510b.f2514c = constraintWidget.m40821A();
        this.f2510b.f2515d = constraintWidget.m40768k();
        Measure measure = this.f2510b;
        measure.f2520i = false;
        measure.f2521j = z;
        boolean z2 = measure.f2512a == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z3 = this.f2510b.f2513b == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z4 = z2 && constraintWidget.f2354T > 0.0f;
        boolean z5 = z3 && constraintWidget.f2354T > 0.0f;
        if (z4 && constraintWidget.f2388o[0] == 4) {
            this.f2510b.f2512a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z5 && constraintWidget.f2388o[1] == 4) {
            this.f2510b.f2513b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        measurer.mo40508a(constraintWidget, this.f2510b);
        constraintWidget.m40755q(this.f2510b.f2516e);
        constraintWidget.m40771i(this.f2510b.f2517f);
        constraintWidget.m40799a(this.f2510b.f2519h);
        constraintWidget.m40773h(this.f2510b.f2518g);
        Measure measure2 = this.f2510b;
        measure2.f2521j = false;
        return measure2.f2520i;
    }
}
