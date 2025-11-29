package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0275e;
import android.support.constraint.solver.C0277f;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: android.support.constraint.solver.widgets.e */
/* loaded from: classes3.dex */
public class C0289e extends C0300n {

    /* renamed from: a */
    private static final boolean f873a = true;

    /* renamed from: aW */
    private static final boolean f874aW = false;

    /* renamed from: b */
    private static final int f875b = 8;

    /* renamed from: c */
    private static final boolean f876c = false;

    /* renamed from: d */
    static final boolean f877d = false;

    /* renamed from: aL */
    protected C0275e f878aL;

    /* renamed from: aM */
    int f879aM;

    /* renamed from: aN */
    int f880aN;

    /* renamed from: aO */
    int f881aO;

    /* renamed from: aP */
    int f882aP;

    /* renamed from: aQ */
    int f883aQ;

    /* renamed from: aR */
    int f884aR;

    /* renamed from: aS */
    C0285c[] f885aS;

    /* renamed from: aT */
    C0285c[] f886aT;

    /* renamed from: aU */
    int f887aU;

    /* renamed from: aX */
    private boolean f888aX;

    /* renamed from: aY */
    private C0298m f889aY;

    /* renamed from: aZ */
    private int f890aZ;

    /* renamed from: ba */
    private boolean f891ba;

    /* renamed from: bb */
    private boolean f892bb;

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public String mo71745d() {
        return "ConstraintLayout";
    }

    /* renamed from: m */
    public boolean mo71756m() {
        return false;
    }

    /* renamed from: a */
    public void m71777a(C0277f fVar) {
        this.f878aL.m72019a(fVar);
    }

    public C0289e() {
        this.f888aX = false;
        this.f878aL = new C0275e();
        this.f883aQ = 0;
        this.f884aR = 0;
        this.f885aS = new C0285c[4];
        this.f886aT = new C0285c[4];
        this.f890aZ = 3;
        this.f891ba = false;
        this.f892bb = false;
        this.f887aU = 0;
    }

    public C0289e(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.f888aX = false;
        this.f878aL = new C0275e();
        this.f883aQ = 0;
        this.f884aR = 0;
        this.f885aS = new C0285c[4];
        this.f886aT = new C0285c[4];
        this.f890aZ = 3;
        this.f891ba = false;
        this.f892bb = false;
        this.f887aU = 0;
    }

    public C0289e(int i, int i2) {
        super(i, i2);
        this.f888aX = false;
        this.f878aL = new C0275e();
        this.f883aQ = 0;
        this.f884aR = 0;
        this.f885aS = new C0285c[4];
        this.f886aT = new C0285c[4];
        this.f890aZ = 3;
        this.f891ba = false;
        this.f892bb = false;
        this.f887aU = 0;
    }

    /* renamed from: A */
    public void m71780A(int i) {
        this.f890aZ = i;
    }

    /* renamed from: aB */
    public int m71775aB() {
        return this.f890aZ;
    }

    /* renamed from: B */
    public boolean m71779B(int i) {
        return (this.f890aZ & i) == i;
    }

    @Override // android.support.constraint.solver.widgets.C0300n, android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: s */
    public void mo71680s() {
        this.f878aL.m72014b();
        this.f879aM = 0;
        this.f881aO = 0;
        this.f880aN = 0;
        this.f882aP = 0;
        super.mo71680s();
    }

    /* renamed from: aC */
    public boolean m71774aC() {
        return this.f891ba;
    }

    /* renamed from: aD */
    public boolean m71773aD() {
        return this.f892bb;
    }

    /* renamed from: d */
    public boolean m71764d(C0275e eVar) {
        mo71753a(eVar);
        int size = this.f961aV.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f961aV.get(i);
            if (constraintWidget instanceof C0289e) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget.f791ac[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget.f791ac[1];
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget.m71898a(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget.m71865b(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                constraintWidget.mo71753a(eVar);
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget.m71898a(dimensionBehaviour);
                }
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget.m71865b(dimensionBehaviour2);
                }
            } else {
                C0293h.m71724a(this, eVar, constraintWidget);
                constraintWidget.mo71753a(eVar);
            }
        }
        if (this.f883aQ > 0) {
            C0284b.m71813a(this, eVar, 0);
        }
        if (this.f884aR > 0) {
            C0284b.m71813a(this, eVar, 1);
        }
        return true;
    }

    /* renamed from: a */
    public void m71778a(C0275e eVar, boolean[] zArr) {
        zArr[2] = false;
        mo71747b(eVar);
        int size = this.f961aV.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f961aV.get(i);
            constraintWidget.mo71747b(eVar);
            if (constraintWidget.f791ac[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.m71927M() < constraintWidget.m71924P()) {
                zArr[2] = true;
            }
            if (constraintWidget.f791ac[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.m71923Q() < constraintWidget.m71922R()) {
                zArr[2] = true;
            }
        }
    }

    /* renamed from: b */
    public void m71765b(int i, int i2, int i3, int i4) {
        this.f879aM = i;
        this.f880aN = i2;
        this.f881aO = i3;
        this.f882aP = i4;
    }

    /* renamed from: d */
    public void m71763d(boolean z) {
        this.f888aX = z;
    }

    /* renamed from: aE */
    public boolean m71772aE() {
        return this.f888aX;
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo71748b(int i) {
        super.mo71748b(i);
        int size = this.f961aV.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f961aV.get(i2).mo71748b(i);
        }
    }

    /* JADX WARN: Type inference failed for: r12v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    @Override // android.support.constraint.solver.widgets.C0300n
    /* renamed from: aF */
    public void mo71689aF() {
        boolean z;
        boolean z2;
        ?? r12;
        int i = this.f797ai;
        int i2 = this.f798aj;
        char c = 0;
        int max = Math.max(0, m71927M());
        int max2 = Math.max(0, m71923Q());
        this.f891ba = false;
        this.f892bb = false;
        if (this.f792ad != null) {
            if (this.f889aY == null) {
                this.f889aY = new C0298m(this);
            }
            this.f889aY.m71696a(this);
            m71845j(this.f879aM);
            m71844k(this.f880aN);
            m71874au();
            mo71691a(this.f878aL.m71988n());
        } else {
            this.f797ai = 0;
            this.f798aj = 0;
        }
        if (this.f890aZ != 0) {
            if (!m71779B(8)) {
                m71768aJ();
            }
            m71767aK();
            this.f878aL.f654d = true;
        } else {
            this.f878aL.f654d = false;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f791ac[1];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f791ac[0];
        m71762e();
        int size = this.f961aV.size();
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = this.f961aV.get(i3);
            if (constraintWidget instanceof C0300n) {
                ((C0300n) constraintWidget).mo71689aF();
            }
        }
        int i4 = 0;
        boolean z3 = true;
        boolean z4 = false;
        while (z3) {
            int i5 = i4 + 1;
            try {
                this.f878aL.m72014b();
                m71860c(this.f878aL);
                for (int i6 = 0; i6 < size; i6++) {
                    this.f961aV.get(i6).m71860c(this.f878aL);
                }
                z3 = m71764d(this.f878aL);
                if (z3) {
                    this.f878aL.m71995g();
                }
            } catch (Exception e) {
                e.printStackTrace();
                PrintStream printStream = System.out;
                printStream.println("EXCEPTION : " + e);
            }
            if (!z3) {
                mo71747b(this.f878aL);
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        break;
                    }
                    ConstraintWidget constraintWidget2 = this.f961aV.get(i7);
                    if (constraintWidget2.f791ac[c] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget2.m71927M() < constraintWidget2.m71924P()) {
                        C0293h.f918h[2] = true;
                        break;
                    } else if (constraintWidget2.f791ac[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget2.m71923Q() < constraintWidget2.m71922R()) {
                        C0293h.f918h[2] = true;
                        break;
                    } else {
                        i7++;
                        c = 0;
                    }
                }
            } else {
                m71778a(this.f878aL, C0293h.f918h);
            }
            if (i5 >= 8 || !C0293h.f918h[2]) {
                z = z4;
                z2 = false;
            } else {
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    ConstraintWidget constraintWidget3 = this.f961aV.get(i10);
                    i8 = Math.max(i8, constraintWidget3.f797ai + constraintWidget3.m71927M());
                    i9 = Math.max(i9, constraintWidget3.f798aj + constraintWidget3.m71923Q());
                }
                int max3 = Math.max(this.f802an, i8);
                int max4 = Math.max(this.f803ao, i9);
                if (dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || m71927M() >= max3) {
                    z2 = false;
                } else {
                    m71837p(max3);
                    this.f791ac[0] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    z2 = true;
                    z4 = true;
                }
                if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || m71923Q() >= max4) {
                    z = z4;
                } else {
                    m71835q(max4);
                    this.f791ac[1] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    z2 = true;
                    z = true;
                }
            }
            int max5 = Math.max(this.f802an, m71927M());
            if (max5 > m71927M()) {
                m71837p(max5);
                this.f791ac[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                z2 = true;
                z = true;
            }
            int max6 = Math.max(this.f803ao, m71923Q());
            if (max6 > m71923Q()) {
                m71835q(max6);
                r12 = 1;
                this.f791ac[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                z2 = true;
                z = true;
            } else {
                r12 = 1;
            }
            if (!z) {
                if (this.f791ac[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && max > 0 && m71927M() > max) {
                    this.f891ba = r12;
                    this.f791ac[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                    m71837p(max);
                    z2 = true;
                    z = true;
                }
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f791ac;
                char c2 = r12 == true ? 1 : 0;
                char c3 = r12 == true ? 1 : 0;
                if (dimensionBehaviourArr[c2] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && max2 > 0 && m71923Q() > max2) {
                    this.f892bb = r12;
                    this.f791ac[r12] = ConstraintWidget.DimensionBehaviour.FIXED;
                    m71835q(max2);
                    z3 = true;
                    z4 = true;
                    i4 = i5;
                    c = 0;
                }
            }
            z3 = z2;
            z4 = z;
            i4 = i5;
            c = 0;
        }
        if (this.f792ad != null) {
            int max7 = Math.max(this.f802an, m71927M());
            int max8 = Math.max(this.f803ao, m71923Q());
            this.f889aY.m71695b(this);
            m71837p(max7 + this.f879aM + this.f881aO);
            m71835q(max8 + this.f880aN + this.f882aP);
        } else {
            this.f797ai = i;
            this.f798aj = i2;
        }
        if (z4) {
            this.f791ac[0] = dimensionBehaviour2;
            this.f791ac[1] = dimensionBehaviour;
        }
        mo71691a(this.f878aL.m71988n());
        if (this == m71687aN()) {
            mo71685am();
        }
    }

    /* renamed from: aG */
    public void m71771aG() {
        m71768aJ();
        mo71748b(this.f890aZ);
    }

    /* renamed from: aH */
    public void m71770aH() {
        C0295j a = mo71752a(ConstraintAnchor.Type.LEFT).m71971a();
        C0295j a2 = mo71752a(ConstraintAnchor.Type.TOP).m71971a();
        a.m71714a((C0295j) null, 0.0f);
        a2.m71714a((C0295j) null, 0.0f);
    }

    /* renamed from: aI */
    public void m71769aI() {
        C0295j a = mo71752a(ConstraintAnchor.Type.LEFT).m71971a();
        C0295j a2 = mo71752a(ConstraintAnchor.Type.TOP).m71971a();
        a.m71699f();
        a2.m71699f();
        a.m71714a((C0295j) null, 0.0f);
        a2.m71714a((C0295j) null, 0.0f);
    }

    /* renamed from: h */
    public void m71761h(int i, int i2) {
        if (!(this.f791ac[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || this.f818w == null)) {
            this.f818w.m71706a(i);
        }
        if (this.f791ac[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this.f819x != null) {
            this.f819x.m71706a(i2);
        }
    }

    /* renamed from: aJ */
    public void m71768aJ() {
        int size = this.f961aV.size();
        mo71815b();
        for (int i = 0; i < size; i++) {
            this.f961aV.get(i).mo71815b();
        }
    }

    /* renamed from: aK */
    public void m71767aK() {
        if (!m71779B(8)) {
            mo71748b(this.f890aZ);
        }
        m71770aH();
    }

    /* renamed from: j */
    public ArrayList<C0290f> mo71758j() {
        ArrayList<C0290f> arrayList = new ArrayList<>();
        int size = this.f961aV.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f961aV.get(i);
            if (constraintWidget instanceof C0290f) {
                C0290f fVar = (C0290f) constraintWidget;
                if (fVar.m71736h() == 1) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public ArrayList<C0290f> mo71757k() {
        ArrayList<C0290f> arrayList = new ArrayList<>();
        int size = this.f961aV.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f961aV.get(i);
            if (constraintWidget instanceof C0290f) {
                C0290f fVar = (C0290f) constraintWidget;
                if (fVar.m71736h() == 0) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: aL */
    public C0275e m71766aL() {
        return this.f878aL;
    }

    /* renamed from: e */
    private void m71762e() {
        this.f883aQ = 0;
        this.f884aR = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71776a(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            m71760h(constraintWidget);
        } else if (i == 1) {
            m71759i(constraintWidget);
        }
    }

    /* renamed from: h */
    private void m71760h(ConstraintWidget constraintWidget) {
        int i = this.f883aQ + 1;
        C0285c[] cVarArr = this.f886aT;
        if (i >= cVarArr.length) {
            this.f886aT = (C0285c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f886aT[this.f883aQ] = new C0285c(constraintWidget, 0, m71772aE());
        this.f883aQ++;
    }

    /* renamed from: i */
    private void m71759i(ConstraintWidget constraintWidget) {
        int i = this.f884aR + 1;
        C0285c[] cVarArr = this.f885aS;
        if (i >= cVarArr.length) {
            this.f885aS = (C0285c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f885aS[this.f884aR] = new C0285c(constraintWidget, 1, m71772aE());
        this.f884aR++;
    }
}
