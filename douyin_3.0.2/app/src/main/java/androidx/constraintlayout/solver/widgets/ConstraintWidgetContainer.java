package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: androidx.constraintlayout.solver.widgets.f */
/* loaded from: classes.dex */
public class ConstraintWidgetContainer extends WidgetContainer {

    /* renamed from: a */
    private static final boolean f2193a = true;

    /* renamed from: b */
    private static final int f2194b = 8;

    /* renamed from: bj */
    private static final boolean f2195bj = false;

    /* renamed from: c */
    private static final boolean f2196c = false;

    /* renamed from: d */
    static final boolean f2197d = false;

    /* renamed from: aR */
    protected LinearSystem f2198aR;

    /* renamed from: aS */
    int f2199aS;

    /* renamed from: aT */
    int f2200aT;

    /* renamed from: aU */
    int f2201aU;

    /* renamed from: aV */
    int f2202aV;

    /* renamed from: aW */
    int f2203aW;

    /* renamed from: aX */
    int f2204aX;

    /* renamed from: aY */
    ChainHead[] f2205aY;

    /* renamed from: aZ */
    ChainHead[] f2206aZ;

    /* renamed from: ba */
    public List<ConstraintWidgetGroup> f2207ba;

    /* renamed from: bb */
    public boolean f2208bb;

    /* renamed from: bc */
    public boolean f2209bc;

    /* renamed from: bd */
    public boolean f2210bd;

    /* renamed from: be */
    public int f2211be;

    /* renamed from: bf */
    public int f2212bf;

    /* renamed from: bg */
    public boolean f2213bg;

    /* renamed from: bh */
    int f2214bh;

    /* renamed from: bk */
    private boolean f2215bk;

    /* renamed from: bl */
    private Snapshot f2216bl;

    /* renamed from: bm */
    private int f2217bm;

    /* renamed from: bn */
    private boolean f2218bn;

    /* renamed from: bo */
    private boolean f2219bo;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: c_ */
    public String mo36790c_() {
        return "ConstraintLayout";
    }

    /* renamed from: m */
    public boolean mo36808m() {
        return false;
    }

    /* renamed from: a */
    public void m36830a(Metrics fVar) {
        this.f2198aR.m37093a(fVar);
    }

    public ConstraintWidgetContainer() {
        this.f2215bk = false;
        this.f2198aR = new LinearSystem();
        this.f2203aW = 0;
        this.f2204aX = 0;
        this.f2205aY = new ChainHead[4];
        this.f2206aZ = new ChainHead[4];
        this.f2207ba = new ArrayList();
        this.f2208bb = false;
        this.f2209bc = false;
        this.f2210bd = false;
        this.f2211be = 0;
        this.f2212bf = 0;
        this.f2217bm = 7;
        this.f2213bg = false;
        this.f2218bn = false;
        this.f2219bo = false;
        this.f2214bh = 0;
    }

    public ConstraintWidgetContainer(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.f2215bk = false;
        this.f2198aR = new LinearSystem();
        this.f2203aW = 0;
        this.f2204aX = 0;
        this.f2205aY = new ChainHead[4];
        this.f2206aZ = new ChainHead[4];
        this.f2207ba = new ArrayList();
        this.f2208bb = false;
        this.f2209bc = false;
        this.f2210bd = false;
        this.f2211be = 0;
        this.f2212bf = 0;
        this.f2217bm = 7;
        this.f2213bg = false;
        this.f2218bn = false;
        this.f2219bo = false;
        this.f2214bh = 0;
    }

    public ConstraintWidgetContainer(int i, int i2) {
        super(i, i2);
        this.f2215bk = false;
        this.f2198aR = new LinearSystem();
        this.f2203aW = 0;
        this.f2204aX = 0;
        this.f2205aY = new ChainHead[4];
        this.f2206aZ = new ChainHead[4];
        this.f2207ba = new ArrayList();
        this.f2208bb = false;
        this.f2209bc = false;
        this.f2210bd = false;
        this.f2211be = 0;
        this.f2212bf = 0;
        this.f2217bm = 7;
        this.f2213bg = false;
        this.f2218bn = false;
        this.f2219bo = false;
        this.f2214bh = 0;
    }

    /* renamed from: E */
    public void m36833E(int i) {
        this.f2217bm = i;
    }

    /* renamed from: aB */
    public int m36828aB() {
        return this.f2217bm;
    }

    /* renamed from: F */
    public boolean m36832F(int i) {
        return (this.f2217bm & i) == i;
    }

    @Override // androidx.constraintlayout.solver.widgets.WidgetContainer, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: s */
    public void mo36723s() {
        this.f2198aR.m37088b();
        this.f2199aS = 0;
        this.f2201aU = 0;
        this.f2200aT = 0;
        this.f2202aV = 0;
        this.f2207ba.clear();
        this.f2213bg = false;
        super.mo36723s();
    }

    /* renamed from: aC */
    public boolean m36827aC() {
        return this.f2218bn;
    }

    /* renamed from: aD */
    public boolean m36826aD() {
        return this.f2219bo;
    }

    /* renamed from: d */
    public boolean m36816d(LinearSystem eVar) {
        mo36798a(eVar);
        int size = this.f2300bi.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f2300bi.get(i);
            if (constraintWidget instanceof ConstraintWidgetContainer) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget.f2110ad[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget.f2110ad[1];
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget.m36966a(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget.m36933b(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                constraintWidget.mo36798a(eVar);
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget.m36966a(dimensionBehaviour);
                }
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    constraintWidget.m36933b(dimensionBehaviour2);
                }
            } else {
                Optimizer.m36768a(this, eVar, constraintWidget);
                constraintWidget.mo36798a(eVar);
            }
        }
        if (this.f2203aW > 0) {
            Chain.m36866a(this, eVar, 0);
        }
        if (this.f2204aX > 0) {
            Chain.m36866a(this, eVar, 1);
        }
        return true;
    }

    /* renamed from: a */
    public void m36831a(LinearSystem eVar, boolean[] zArr) {
        zArr[2] = false;
        mo36792b(eVar);
        int size = this.f2300bi.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f2300bi.get(i);
            constraintWidget.mo36792b(eVar);
            if (constraintWidget.f2110ad[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.m36997M() < constraintWidget.m36994P()) {
                zArr[2] = true;
            }
            if (constraintWidget.f2110ad[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.m36993Q() < constraintWidget.m36992R()) {
                zArr[2] = true;
            }
        }
    }

    /* renamed from: b */
    public void m36817b(int i, int i2, int i3, int i4) {
        this.f2199aS = i;
        this.f2200aT = i2;
        this.f2201aU = i3;
        this.f2202aV = i4;
    }

    /* renamed from: d */
    public void m36815d(boolean z) {
        this.f2215bk = z;
    }

    /* renamed from: aE */
    public boolean m36825aE() {
        return this.f2215bk;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo36793b(int i) {
        super.mo36793b(i);
        int size = this.f2300bi.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f2300bi.get(i2).mo36793b(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e2  */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // androidx.constraintlayout.solver.widgets.WidgetContainer
    /* renamed from: aF */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo36732aF() {
        /*
            Method dump skipped, instructions count: 853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer.mo36732aF():void");
    }

    /* renamed from: aG */
    public void m36824aG() {
        m36821aJ();
        mo36793b(this.f2217bm);
    }

    /* renamed from: aH */
    public void m36823aH() {
        ResolutionAnchor a = mo36797a(ConstraintAnchor.Type.LEFT).m37045a();
        ResolutionAnchor a2 = mo36797a(ConstraintAnchor.Type.TOP).m37045a();
        a.m36758a((ResolutionAnchor) null, 0.0f);
        a2.m36758a((ResolutionAnchor) null, 0.0f);
    }

    /* renamed from: aI */
    public void m36822aI() {
        ResolutionAnchor a = mo36797a(ConstraintAnchor.Type.LEFT).m37045a();
        ResolutionAnchor a2 = mo36797a(ConstraintAnchor.Type.TOP).m37045a();
        a.m36743f();
        a2.m36743f();
        a.m36758a((ResolutionAnchor) null, 0.0f);
        a2.m36758a((ResolutionAnchor) null, 0.0f);
    }

    /* renamed from: j */
    public void m36810j(int i, int i2) {
        if (!(this.f2110ad[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || this.f2138w == null)) {
            this.f2138w.m36750a(i);
        }
        if (this.f2110ad[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this.f2139x != null) {
            this.f2139x.m36750a(i2);
        }
    }

    /* renamed from: aJ */
    public void m36821aJ() {
        int size = this.f2300bi.size();
        mo36868c();
        for (int i = 0; i < size; i++) {
            this.f2300bi.get(i).mo36868c();
        }
    }

    /* renamed from: aK */
    public void m36820aK() {
        if (!m36832F(8)) {
            mo36793b(this.f2217bm);
        }
        m36823aH();
    }

    /* renamed from: j */
    public ArrayList<Guideline> mo36811j() {
        ArrayList<Guideline> arrayList = new ArrayList<>();
        int size = this.f2300bi.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f2300bi.get(i);
            if (constraintWidget instanceof Guideline) {
                Guideline hVar = (Guideline) constraintWidget;
                if (hVar.m36781h() == 1) {
                    arrayList.add(hVar);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public ArrayList<Guideline> mo36809k() {
        ArrayList<Guideline> arrayList = new ArrayList<>();
        int size = this.f2300bi.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f2300bi.get(i);
            if (constraintWidget instanceof Guideline) {
                Guideline hVar = (Guideline) constraintWidget;
                if (hVar.m36781h() == 0) {
                    arrayList.add(hVar);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: aL */
    public LinearSystem m36819aL() {
        return this.f2198aR;
    }

    /* renamed from: e */
    private void m36814e() {
        this.f2203aW = 0;
        this.f2204aX = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36829a(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            m36813h(constraintWidget);
        } else if (i == 1) {
            m36812i(constraintWidget);
        }
    }

    /* renamed from: h */
    private void m36813h(ConstraintWidget constraintWidget) {
        int i = this.f2203aW + 1;
        ChainHead[] dVarArr = this.f2206aZ;
        if (i >= dVarArr.length) {
            this.f2206aZ = (ChainHead[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        this.f2206aZ[this.f2203aW] = new ChainHead(constraintWidget, 0, m36825aE());
        this.f2203aW++;
    }

    /* renamed from: i */
    private void m36812i(ConstraintWidget constraintWidget) {
        int i = this.f2204aX + 1;
        ChainHead[] dVarArr = this.f2205aY;
        if (i >= dVarArr.length) {
            this.f2205aY = (ChainHead[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        this.f2205aY[this.f2204aX] = new ChainHead(constraintWidget, 1, m36825aE());
        this.f2204aX++;
    }

    /* renamed from: aM */
    public List<ConstraintWidgetGroup> m36818aM() {
        return this.f2207ba;
    }
}
