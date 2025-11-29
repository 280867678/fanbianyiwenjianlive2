package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.p018a.BasicMeasure;
import androidx.constraintlayout.solver.widgets.p018a.DependencyGraph;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.d */
/* loaded from: classes.dex */
public class ConstraintWidgetContainer extends WidgetContainer {

    /* renamed from: a */
    static final boolean f3244a = false;

    /* renamed from: bp */
    static int f3245bp = 0;

    /* renamed from: br */
    private static final int f3246br = 8;

    /* renamed from: bs */
    private static final boolean f3247bs = false;

    /* renamed from: bt */
    private static final boolean f3248bt = false;

    /* renamed from: aY */
    protected LinearSystem f3249aY;

    /* renamed from: aZ */
    int f3250aZ;

    /* renamed from: b */
    BasicMeasure f3251b;

    /* renamed from: bA */
    private WeakReference<ConstraintAnchor> f3252bA;

    /* renamed from: bB */
    private WeakReference<ConstraintAnchor> f3253bB;

    /* renamed from: ba */
    int f3254ba;

    /* renamed from: bb */
    int f3255bb;

    /* renamed from: bc */
    int f3256bc;

    /* renamed from: bd */
    public int f3257bd;

    /* renamed from: be */
    public int f3258be;

    /* renamed from: bf */
    ChainHead[] f3259bf;

    /* renamed from: bg */
    ChainHead[] f3260bg;

    /* renamed from: bh */
    public boolean f3261bh;

    /* renamed from: bi */
    public boolean f3262bi;

    /* renamed from: bj */
    public boolean f3263bj;

    /* renamed from: bk */
    public int f3264bk;

    /* renamed from: bl */
    public int f3265bl;

    /* renamed from: bm */
    public boolean f3266bm;

    /* renamed from: bn */
    int f3267bn;

    /* renamed from: bo */
    public BasicMeasure.C0396a f3268bo;

    /* renamed from: bu */
    private boolean f3269bu;

    /* renamed from: bv */
    private int f3270bv;

    /* renamed from: bw */
    private boolean f3271bw;

    /* renamed from: bx */
    private boolean f3272bx;

    /* renamed from: by */
    private WeakReference<ConstraintAnchor> f3273by;

    /* renamed from: bz */
    private WeakReference<ConstraintAnchor> f3274bz;

    /* renamed from: c */
    public DependencyGraph f3275c;

    /* renamed from: d */
    protected BasicMeasure.AbstractC0397b f3276d;

    /* renamed from: e */
    public Metrics f3277e;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: D */
    public String mo40810D() {
        return "ConstraintLayout";
    }

    /* renamed from: au */
    public boolean m40889au() {
        return false;
    }

    /* renamed from: b */
    public void m40885b() {
        this.f3275c.m40987b();
    }

    /* renamed from: c */
    public void m40879c() {
        this.f3275c.m40985c();
    }

    /* renamed from: a */
    public boolean m40896a(boolean z) {
        return this.f3275c.m40989a(z);
    }

    /* renamed from: h */
    public boolean m40870h(boolean z) {
        return this.f3275c.m40986b(z);
    }

    /* renamed from: a */
    public boolean m40895a(boolean z, int i) {
        return this.f3275c.m40988a(z, i);
    }

    /* renamed from: f */
    public void m40873f() {
        this.f3275c.m41002a(m41090aj(), m41089ak());
    }

    /* renamed from: a */
    public long m40903a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f3250aZ = i8;
        this.f3254ba = i9;
        return this.f3251b.m41009a(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    /* renamed from: g */
    public void m40872g() {
        this.f3251b.m41010a(this);
    }

    /* renamed from: a */
    public void m40897a(BasicMeasure.AbstractC0397b bVar) {
        this.f3276d = bVar;
        this.f3275c.m41000a(bVar);
    }

    /* renamed from: h */
    public BasicMeasure.AbstractC0397b m40871h() {
        return this.f3276d;
    }

    /* renamed from: a */
    public void m40901a(Metrics fVar) {
        this.f3277e = fVar;
        this.f3249aY.m41397a(fVar);
    }

    public ConstraintWidgetContainer() {
        this.f3251b = new BasicMeasure(this);
        this.f3275c = new DependencyGraph(this);
        this.f3276d = null;
        this.f3269bu = false;
        this.f3249aY = new LinearSystem();
        this.f3257bd = 0;
        this.f3258be = 0;
        this.f3259bf = new ChainHead[4];
        this.f3260bg = new ChainHead[4];
        this.f3261bh = false;
        this.f3262bi = false;
        this.f3263bj = false;
        this.f3264bk = 0;
        this.f3265bl = 0;
        this.f3270bv = 257;
        this.f3266bm = false;
        this.f3271bw = false;
        this.f3272bx = false;
        this.f3267bn = 0;
        this.f3273by = null;
        this.f3274bz = null;
        this.f3252bA = null;
        this.f3253bB = null;
        this.f3268bo = new BasicMeasure.C0396a();
    }

    public ConstraintWidgetContainer(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.f3251b = new BasicMeasure(this);
        this.f3275c = new DependencyGraph(this);
        this.f3276d = null;
        this.f3269bu = false;
        this.f3249aY = new LinearSystem();
        this.f3257bd = 0;
        this.f3258be = 0;
        this.f3259bf = new ChainHead[4];
        this.f3260bg = new ChainHead[4];
        this.f3261bh = false;
        this.f3262bi = false;
        this.f3263bj = false;
        this.f3264bk = 0;
        this.f3265bl = 0;
        this.f3270bv = 257;
        this.f3266bm = false;
        this.f3271bw = false;
        this.f3272bx = false;
        this.f3267bn = 0;
        this.f3273by = null;
        this.f3274bz = null;
        this.f3252bA = null;
        this.f3253bB = null;
        this.f3268bo = new BasicMeasure.C0396a();
    }

    public ConstraintWidgetContainer(int i, int i2) {
        super(i, i2);
        this.f3251b = new BasicMeasure(this);
        this.f3275c = new DependencyGraph(this);
        this.f3276d = null;
        this.f3269bu = false;
        this.f3249aY = new LinearSystem();
        this.f3257bd = 0;
        this.f3258be = 0;
        this.f3259bf = new ChainHead[4];
        this.f3260bg = new ChainHead[4];
        this.f3261bh = false;
        this.f3262bi = false;
        this.f3263bj = false;
        this.f3264bk = 0;
        this.f3265bl = 0;
        this.f3270bv = 257;
        this.f3266bm = false;
        this.f3271bw = false;
        this.f3272bx = false;
        this.f3267bn = 0;
        this.f3273by = null;
        this.f3274bz = null;
        this.f3252bA = null;
        this.f3253bB = null;
        this.f3268bo = new BasicMeasure.C0396a();
    }

    public ConstraintWidgetContainer(String str, int i, int i2) {
        super(i, i2);
        this.f3251b = new BasicMeasure(this);
        this.f3275c = new DependencyGraph(this);
        this.f3276d = null;
        this.f3269bu = false;
        this.f3249aY = new LinearSystem();
        this.f3257bd = 0;
        this.f3258be = 0;
        this.f3259bf = new ChainHead[4];
        this.f3260bg = new ChainHead[4];
        this.f3261bh = false;
        this.f3262bi = false;
        this.f3263bj = false;
        this.f3264bk = 0;
        this.f3265bl = 0;
        this.f3270bv = 257;
        this.f3266bm = false;
        this.f3271bw = false;
        this.f3272bx = false;
        this.f3267bn = 0;
        this.f3273by = null;
        this.f3274bz = null;
        this.f3252bA = null;
        this.f3253bB = null;
        this.f3268bo = new BasicMeasure.C0396a();
        m41078b(str);
    }

    /* renamed from: a */
    public void m40904a(int i) {
        this.f3270bv = i;
        LinearSystem eVar = this.f3249aY;
        LinearSystem.f2759d = m40884b(512);
    }

    /* renamed from: i */
    public int m40869i() {
        return this.f3270bv;
    }

    /* renamed from: b */
    public boolean m40884b(int i) {
        return (this.f3270bv & i) == i;
    }

    @Override // androidx.constraintlayout.solver.widgets.WidgetContainer, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: w */
    public void mo40743w() {
        this.f3249aY.m41392b();
        this.f3250aZ = 0;
        this.f3255bb = 0;
        this.f3254ba = 0;
        this.f3256bc = 0;
        this.f3266bm = false;
        super.mo40743w();
    }

    /* renamed from: aq */
    public boolean m40892aq() {
        return this.f3271bw;
    }

    /* renamed from: ar */
    public boolean m40891ar() {
        return this.f3272bx;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m40881b(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f3273by;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m41163d() > this.f3273by.get().m41163d()) {
            this.f3273by = new WeakReference<>(constraintAnchor);
        }
    }

    /* renamed from: c */
    public void m40878c(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f3274bz;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m41163d() > this.f3274bz.get().m41163d()) {
            this.f3274bz = new WeakReference<>(constraintAnchor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m40877d(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f3252bA;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m41163d() > this.f3252bA.get().m41163d()) {
            this.f3252bA = new WeakReference<>(constraintAnchor);
        }
    }

    /* renamed from: e */
    public void m40875e(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f3253bB;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m41163d() > this.f3253bB.get().m41163d()) {
            this.f3253bB = new WeakReference<>(constraintAnchor);
        }
    }

    /* renamed from: a */
    private void m40900a(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f3249aY.m41406a(this.f3249aY.m41395a(constraintAnchor), solverVariable, 0, 5);
    }

    /* renamed from: b */
    private void m40880b(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f3249aY.m41406a(solverVariable, this.f3249aY.m41395a(constraintAnchor), 0, 5);
    }

    /* renamed from: b */
    public boolean m40882b(LinearSystem eVar) {
        boolean b = m40884b(64);
        mo40805a(eVar, b);
        int size = this.f3381bq.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f3381bq.get(i);
            constraintWidget.m41116a(0, false);
            constraintWidget.m41116a(1, false);
            if (constraintWidget instanceof Barrier) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                ConstraintWidget constraintWidget2 = this.f3381bq.get(i2);
                if (constraintWidget2 instanceof Barrier) {
                    ((Barrier) constraintWidget2).m41016f();
                }
            }
        }
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget3 = this.f3381bq.get(i3);
            if (constraintWidget3.m41084ap()) {
                constraintWidget3.mo40805a(eVar, b);
            }
        }
        if (LinearSystem.f2759d) {
            HashSet<ConstraintWidget> hashSet = new HashSet<>();
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget4 = this.f3381bq.get(i4);
                if (!constraintWidget4.m41084ap()) {
                    hashSet.add(constraintWidget4);
                }
            }
            m41104a(this, eVar, hashSet, m41090aj() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            Iterator<ConstraintWidget> it = hashSet.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                Optimizer.m40781a(this, eVar, next);
                next.mo40805a(eVar, b);
            }
        } else {
            for (int i5 = 0; i5 < size; i5++) {
                ConstraintWidget constraintWidget5 = this.f3381bq.get(i5);
                if (constraintWidget5 instanceof ConstraintWidgetContainer) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget5.f3057ak[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget5.f3057ak[1];
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        constraintWidget5.m41106a(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        constraintWidget5.m41079b(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget5.mo40805a(eVar, b);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        constraintWidget5.m41106a(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        constraintWidget5.m41079b(dimensionBehaviour2);
                    }
                } else {
                    Optimizer.m40781a(this, eVar, constraintWidget5);
                    if (!constraintWidget5.m41084ap()) {
                        constraintWidget5.mo40805a(eVar, b);
                    }
                }
            }
        }
        if (this.f3257bd > 0) {
            Chain.m40916a(this, eVar, null, 0);
        }
        if (this.f3258be > 0) {
            Chain.m40916a(this, eVar, null, 1);
        }
        return true;
    }

    /* renamed from: a */
    public void m40902a(LinearSystem eVar, boolean[] zArr) {
        zArr[2] = false;
        boolean b = m40884b(64);
        mo40796b(eVar, b);
        int size = this.f3381bq.size();
        for (int i = 0; i < size; i++) {
            this.f3381bq.get(i).mo40796b(eVar, b);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40894a(boolean z, boolean z2) {
        super.mo40894a(z, z2);
        int size = this.f3381bq.size();
        for (int i = 0; i < size; i++) {
            this.f3381bq.get(i).mo40894a(z, z2);
        }
    }

    /* renamed from: b */
    public void m40883b(int i, int i2, int i3, int i4) {
        this.f3250aZ = i;
        this.f3254ba = i2;
        this.f3255bb = i3;
        this.f3256bc = i4;
    }

    /* renamed from: i */
    public void m40868i(boolean z) {
        this.f3269bu = z;
    }

    /* renamed from: as */
    public boolean m40890as() {
        return this.f3269bu;
    }

    /* renamed from: a */
    public static boolean m40898a(ConstraintWidget constraintWidget, BasicMeasure.AbstractC0397b bVar, BasicMeasure.C0396a aVar, int i) {
        int i2;
        int i3;
        if (bVar == null) {
            return false;
        }
        aVar.f3123d = constraintWidget.m41090aj();
        aVar.f3124e = constraintWidget.m41089ak();
        aVar.f3125f = constraintWidget.m41142I();
        aVar.f3126g = constraintWidget.m41139L();
        aVar.f3131l = false;
        aVar.f3132m = i;
        boolean z = aVar.f3123d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z2 = aVar.f3124e == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z3 = z && constraintWidget.f3061ao > 0.0f;
        boolean z4 = z2 && constraintWidget.f3061ao > 0.0f;
        if (z && constraintWidget.m41061g(0) && constraintWidget.f3008G == 0 && !z3) {
            aVar.f3123d = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z2 && constraintWidget.f3009H == 0) {
                aVar.f3123d = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z = false;
        }
        if (z2 && constraintWidget.m41061g(1) && constraintWidget.f3009H == 0 && !z4) {
            aVar.f3124e = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z && constraintWidget.f3008G == 0) {
                aVar.f3124e = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z2 = false;
        }
        if (constraintWidget.mo40794d()) {
            aVar.f3123d = ConstraintWidget.DimensionBehaviour.FIXED;
            z = false;
        }
        if (constraintWidget.mo40793e()) {
            aVar.f3124e = ConstraintWidget.DimensionBehaviour.FIXED;
            z2 = false;
        }
        if (z3) {
            if (constraintWidget.f3010I[0] == 4) {
                aVar.f3123d = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z2) {
                if (aVar.f3124e == ConstraintWidget.DimensionBehaviour.FIXED) {
                    i3 = aVar.f3126g;
                } else {
                    aVar.f3123d = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.mo40663a(constraintWidget, aVar);
                    i3 = aVar.f3128i;
                }
                aVar.f3123d = ConstraintWidget.DimensionBehaviour.FIXED;
                if (constraintWidget.f3062ap == 0 || constraintWidget.f3062ap == -1) {
                    aVar.f3125f = (int) (constraintWidget.m41097ac() * i3);
                } else {
                    aVar.f3125f = (int) (constraintWidget.m41097ac() / i3);
                }
            }
        }
        if (z4) {
            if (constraintWidget.f3010I[1] == 4) {
                aVar.f3124e = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z) {
                if (aVar.f3123d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    i2 = aVar.f3125f;
                } else {
                    aVar.f3124e = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.mo40663a(constraintWidget, aVar);
                    i2 = aVar.f3127h;
                }
                aVar.f3124e = ConstraintWidget.DimensionBehaviour.FIXED;
                if (constraintWidget.f3062ap == 0 || constraintWidget.f3062ap == -1) {
                    aVar.f3126g = (int) (i2 / constraintWidget.m41097ac());
                } else {
                    aVar.f3126g = (int) (i2 * constraintWidget.m41097ac());
                }
            }
        }
        bVar.mo40663a(constraintWidget, aVar);
        constraintWidget.m41041p(aVar.f3127h);
        constraintWidget.m41039q(aVar.f3128i);
        constraintWidget.m41072c(aVar.f3130k);
        constraintWidget.m41031u(aVar.f3129j);
        aVar.f3132m = BasicMeasure.C0396a.f3120a;
        return aVar.f3131l;
    }

    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v8, types: [boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // androidx.constraintlayout.solver.widgets.WidgetContainer
    /* renamed from: at */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo40749at() {
        /*
            Method dump skipped, instructions count: 836
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer.mo40749at():void");
    }

    /* renamed from: av */
    public ArrayList<Guideline> m40888av() {
        ArrayList<Guideline> arrayList = new ArrayList<>();
        int size = this.f3381bq.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f3381bq.get(i);
            if (constraintWidget instanceof Guideline) {
                Guideline fVar = (Guideline) constraintWidget;
                if (fVar.m40791f() == 1) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: aw */
    public ArrayList<Guideline> m40887aw() {
        ArrayList<Guideline> arrayList = new ArrayList<>();
        int size = this.f3381bq.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f3381bq.get(i);
            if (constraintWidget instanceof Guideline) {
                Guideline fVar = (Guideline) constraintWidget;
                if (fVar.m40791f() == 0) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: ax */
    public LinearSystem m40886ax() {
        return this.f3249aY;
    }

    /* renamed from: aB */
    private void m40893aB() {
        this.f3257bd = 0;
        this.f3258be = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m40899a(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            m40876d(constraintWidget);
        } else if (i == 1) {
            m40874e(constraintWidget);
        }
    }

    /* renamed from: d */
    private void m40876d(ConstraintWidget constraintWidget) {
        int i = this.f3257bd + 1;
        ChainHead[] cVarArr = this.f3260bg;
        if (i >= cVarArr.length) {
            this.f3260bg = (ChainHead[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f3260bg[this.f3257bd] = new ChainHead(constraintWidget, 0, m40890as());
        this.f3257bd++;
    }

    /* renamed from: e */
    private void m40874e(ConstraintWidget constraintWidget) {
        int i = this.f3258be + 1;
        ChainHead[] cVarArr = this.f3259bf;
        if (i >= cVarArr.length) {
            this.f3259bf = (ChainHead[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f3259bf[this.f3258be] = new ChainHead(constraintWidget, 1, m40890as());
        this.f3258be++;
    }
}
