package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyGraph;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ConstraintWidgetContainer extends WidgetContainer {

    /* renamed from: La */
    public Metrics f2423La;

    /* renamed from: Na */
    public int f2425Na;

    /* renamed from: Oa */
    public int f2426Oa;

    /* renamed from: Pa */
    public int f2427Pa;

    /* renamed from: Qa */
    public int f2428Qa;

    /* renamed from: Ha */
    public BasicMeasure f2419Ha = new BasicMeasure(this);

    /* renamed from: Ia */
    public DependencyGraph f2420Ia = new DependencyGraph(this);

    /* renamed from: Ja */
    public BasicMeasure.Measurer f2421Ja = null;

    /* renamed from: Ka */
    public boolean f2422Ka = false;

    /* renamed from: Ma */
    public LinearSystem f2424Ma = new LinearSystem();

    /* renamed from: Ra */
    public int f2429Ra = 0;

    /* renamed from: Sa */
    public int f2430Sa = 0;

    /* renamed from: Ta */
    public ChainHead[] f2431Ta = new ChainHead[4];

    /* renamed from: Ua */
    public ChainHead[] f2432Ua = new ChainHead[4];

    /* renamed from: Va */
    public boolean f2433Va = false;

    /* renamed from: Wa */
    public boolean f2434Wa = false;

    /* renamed from: Xa */
    public boolean f2435Xa = false;

    /* renamed from: Ya */
    public int f2436Ya = 0;

    /* renamed from: Za */
    public int f2437Za = 0;

    /* renamed from: _a */
    public int f2438_a = 263;

    /* renamed from: ab */
    public boolean f2439ab = false;

    /* renamed from: bb */
    public boolean f2440bb = false;

    /* renamed from: cb */
    public boolean f2441cb = false;

    /* renamed from: db */
    public int f2442db = 0;

    @Override // androidx.constraintlayout.solver.widgets.WidgetContainer, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: H */
    public void mo40625H() {
        this.f2424Ma.m40891j();
        this.f2425Na = 0;
        this.f2427Pa = 0;
        this.f2426Oa = 0;
        this.f2428Qa = 0;
        this.f2439ab = false;
        super.mo40625H();
    }

    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean] */
    @Override // androidx.constraintlayout.solver.widgets.WidgetContainer
    /* renamed from: K */
    public void mo40623K() {
        boolean z;
        boolean z2;
        ?? r11;
        this.f2356V = 0;
        this.f2357W = 0;
        int max = Math.max(0, m40821A());
        int max2 = Math.max(0, m40768k());
        this.f2440bb = false;
        this.f2441cb = false;
        boolean z3 = m40721t(64) || m40721t(128);
        LinearSystem linearSystem = this.f2424Ma;
        linearSystem.f2102l = false;
        linearSystem.f2103m = false;
        if (this.f2438_a != 0 && z3) {
            linearSystem.f2103m = true;
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f2350P;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[1];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
        ArrayList<ConstraintWidget> arrayList = this.f2508Ga;
        boolean z4 = m40762n() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || m40746x() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        m40735U();
        int size = this.f2508Ga.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f2508Ga.get(i);
            if (constraintWidget instanceof WidgetContainer) {
                ((WidgetContainer) constraintWidget).mo40623K();
            }
        }
        int i2 = 0;
        boolean z5 = true;
        boolean z6 = false;
        while (z5) {
            int i3 = i2 + 1;
            try {
                this.f2424Ma.m40891j();
                m40735U();
                m40792b(this.f2424Ma);
                for (int i4 = 0; i4 < size; i4++) {
                    this.f2508Ga.get(i4).m40792b(this.f2424Ma);
                }
                z5 = m40727d(this.f2424Ma);
                if (z5) {
                    this.f2424Ma.m40893h();
                }
            } catch (Exception e) {
                e.printStackTrace();
                PrintStream printStream = System.out;
                printStream.println("EXCEPTION : " + e);
            }
            if (z5) {
                m40732a(this.f2424Ma, Optimizer.f2494a);
            } else {
                mo40658c(this.f2424Ma);
                for (int i5 = 0; i5 < size; i5++) {
                    this.f2508Ga.get(i5).mo40658c(this.f2424Ma);
                }
            }
            if (!z4 || i3 >= 8 || !Optimizer.f2494a[2]) {
                z = z6;
                z2 = false;
            } else {
                int i6 = 0;
                int i7 = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    ConstraintWidget constraintWidget2 = this.f2508Ga.get(i8);
                    i6 = Math.max(i6, constraintWidget2.f2356V + constraintWidget2.m40821A());
                    i7 = Math.max(i7, constraintWidget2.f2357W + constraintWidget2.m40768k());
                }
                int max3 = Math.max(this.f2365ca, i6);
                int max4 = Math.max(this.f2367da, i7);
                if (dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || m40821A() >= max3) {
                    z2 = false;
                } else {
                    m40755q(max3);
                    this.f2350P[0] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    z2 = true;
                    z6 = true;
                }
                if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || m40768k() >= max4) {
                    z = z6;
                } else {
                    m40771i(max4);
                    this.f2350P[1] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    z2 = true;
                    z = true;
                }
            }
            int max5 = Math.max(this.f2365ca, m40821A());
            if (max5 > m40821A()) {
                m40755q(max5);
                this.f2350P[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                z2 = true;
                z = true;
            }
            int max6 = Math.max(this.f2367da, m40768k());
            if (max6 > m40768k()) {
                m40771i(max6);
                r11 = 1;
                this.f2350P[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                z2 = true;
                z = true;
            } else {
                r11 = 1;
            }
            if (!z) {
                if (this.f2350P[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && max > 0 && m40821A() > max) {
                    this.f2440bb = r11;
                    this.f2350P[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                    m40755q(max);
                    z2 = true;
                    z = true;
                }
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f2350P;
                char c = r11 == true ? 1 : 0;
                char c2 = r11 == true ? 1 : 0;
                if (dimensionBehaviourArr2[c] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && max2 > 0 && m40768k() > max2) {
                    this.f2441cb = r11;
                    this.f2350P[r11] = ConstraintWidget.DimensionBehaviour.FIXED;
                    m40771i(max2);
                    z5 = true;
                    z6 = true;
                    i2 = i3;
                }
            }
            z5 = z2;
            z6 = z;
            i2 = i3;
        }
        this.f2508Ga = arrayList;
        if (z6) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr3 = this.f2350P;
            dimensionBehaviourArr3[0] = dimensionBehaviour2;
            dimensionBehaviourArr3[1] = dimensionBehaviour;
        }
        mo40621a(this.f2424Ma.m40896e());
    }

    /* renamed from: M */
    public BasicMeasure.Measurer m40743M() {
        return this.f2421Ja;
    }

    /* renamed from: N */
    public int m40742N() {
        return this.f2438_a;
    }

    /* renamed from: O */
    public boolean m40741O() {
        return false;
    }

    /* renamed from: P */
    public void m40740P() {
        this.f2420Ia.m40600b();
    }

    /* renamed from: Q */
    public void m40739Q() {
        this.f2420Ia.m40598c();
    }

    /* renamed from: R */
    public boolean m40738R() {
        return this.f2441cb;
    }

    /* renamed from: S */
    public boolean m40737S() {
        return this.f2422Ka;
    }

    /* renamed from: T */
    public boolean m40736T() {
        return this.f2440bb;
    }

    /* renamed from: U */
    public final void m40735U() {
        this.f2429Ra = 0;
        this.f2430Sa = 0;
    }

    /* renamed from: V */
    public void m40734V() {
        this.f2419Ha.m40614b(this);
    }

    /* renamed from: a */
    public boolean m40729a(boolean z, int i) {
        return this.f2420Ia.m40601a(z, i);
    }

    /* renamed from: d */
    public boolean m40725d(boolean z) {
        return this.f2420Ia.m40602a(z);
    }

    /* renamed from: e */
    public boolean m40723e(boolean z) {
        return this.f2420Ia.m40599b(z);
    }

    /* renamed from: f */
    public void m40722f(boolean z) {
        this.f2422Ka = z;
    }

    /* renamed from: t */
    public boolean m40721t(int i) {
        return (this.f2438_a & i) == i;
    }

    /* renamed from: u */
    public void m40720u(int i) {
        this.f2438_a = i;
        LinearSystem.f2093c = Optimizer.m40649a(i, 256);
    }

    /* renamed from: a */
    public long m40733a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f2425Na = i8;
        this.f2426Oa = i9;
        return this.f2419Ha.m40617a(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    /* renamed from: d */
    public boolean m40727d(LinearSystem linearSystem) {
        mo40660a(linearSystem);
        int size = this.f2508Ga.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f2508Ga.get(i);
            constraintWidget.m40808a(0, false);
            constraintWidget.m40808a(1, false);
            if (constraintWidget instanceof Barrier) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                ConstraintWidget constraintWidget2 = this.f2508Ga.get(i2);
                if (constraintWidget2 instanceof Barrier) {
                    ((Barrier) constraintWidget2).m40844M();
                }
            }
        }
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget3 = this.f2508Ga.get(i3);
            if (constraintWidget3.m40787c()) {
                constraintWidget3.mo40660a(linearSystem);
            }
        }
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget4 = this.f2508Ga.get(i4);
            if (constraintWidget4 instanceof ConstraintWidgetContainer) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget4.f2350P;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget4.m40803a(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget4.m40791b(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                constraintWidget4.mo40660a(linearSystem);
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget4.m40803a(dimensionBehaviour);
                }
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget4.m40791b(dimensionBehaviour2);
                }
            } else {
                Optimizer.m40648a(this, linearSystem, constraintWidget4);
                if (!constraintWidget4.m40787c()) {
                    constraintWidget4.mo40660a(linearSystem);
                }
            }
        }
        if (this.f2429Ra > 0) {
            Chain.m40840a(this, linearSystem, 0);
        }
        if (this.f2430Sa > 0) {
            Chain.m40840a(this, linearSystem, 1);
        }
        return true;
    }

    /* renamed from: e */
    public final void m40724e(ConstraintWidget constraintWidget) {
        int i = this.f2430Sa + 1;
        ChainHead[] chainHeadArr = this.f2431Ta;
        if (i >= chainHeadArr.length) {
            this.f2431Ta = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
        }
        this.f2431Ta[this.f2430Sa] = new ChainHead(constraintWidget, 1, m40737S());
        this.f2430Sa++;
    }

    /* renamed from: a */
    public void m40730a(BasicMeasure.Measurer measurer) {
        this.f2421Ja = measurer;
        this.f2420Ia.m40606a(measurer);
    }

    /* renamed from: a */
    public void m40732a(LinearSystem linearSystem, boolean[] zArr) {
        zArr[2] = false;
        mo40658c(linearSystem);
        int size = this.f2508Ga.size();
        for (int i = 0; i < size; i++) {
            this.f2508Ga.get(i).mo40658c(linearSystem);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40728a(boolean z, boolean z2) {
        super.mo40728a(z, z2);
        int size = this.f2508Ga.size();
        for (int i = 0; i < size; i++) {
            this.f2508Ga.get(i).mo40728a(z, z2);
        }
    }

    /* renamed from: a */
    public void m40731a(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            m40726d(constraintWidget);
        } else if (i == 1) {
            m40724e(constraintWidget);
        }
    }

    /* renamed from: d */
    public final void m40726d(ConstraintWidget constraintWidget) {
        int i = this.f2429Ra + 1;
        ChainHead[] chainHeadArr = this.f2432Ua;
        if (i >= chainHeadArr.length) {
            this.f2432Ua = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
        }
        this.f2432Ua[this.f2429Ra] = new ChainHead(constraintWidget, 0, m40737S());
        this.f2429Ra++;
    }
}
