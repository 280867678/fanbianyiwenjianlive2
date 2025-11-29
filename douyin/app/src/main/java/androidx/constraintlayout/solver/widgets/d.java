package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.f;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.m.b;
import androidx.constraintlayout.solver.widgets.m.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: ConstraintWidgetContainer.java */
/* loaded from: classes.dex */
public class d extends l {
    private static final int S1 = 8;
    private static final boolean T1 = false;
    private static final boolean U1 = false;
    static final boolean V1 = false;
    static int W1;
    public int A1;
    c[] B1;
    c[] C1;
    public boolean D1;
    public boolean E1;
    public boolean F1;
    public int G1;
    public int H1;
    private int I1;
    public boolean J1;
    private boolean K1;
    private boolean L1;
    int M1;
    private WeakReference<ConstraintAnchor> N1;
    private WeakReference<ConstraintAnchor> O1;
    private WeakReference<ConstraintAnchor> P1;
    private WeakReference<ConstraintAnchor> Q1;
    public b.a R1;
    b p1;
    public e q1;
    protected b.AbstractC0010b r1;
    private boolean s1;
    public f t1;
    protected androidx.constraintlayout.solver.e u1;
    int v1;
    int w1;
    int x1;
    int y1;
    public int z1;

    public d() {
        this.p1 = new b(this);
        this.q1 = new e(this);
        this.r1 = null;
        this.s1 = false;
        this.u1 = new androidx.constraintlayout.solver.e();
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = new c[4];
        this.C1 = new c[4];
        this.D1 = false;
        this.E1 = false;
        this.F1 = false;
        this.G1 = 0;
        this.H1 = 0;
        this.I1 = 257;
        this.J1 = false;
        this.K1 = false;
        this.L1 = false;
        this.M1 = 0;
        this.N1 = null;
        this.O1 = null;
        this.P1 = null;
        this.Q1 = null;
        this.R1 = new b.a();
    }

    private void C0() {
        this.z1 = 0;
        this.A1 = 0;
    }

    public void A(int i) {
        this.I1 = i;
        androidx.constraintlayout.solver.e.v = z(512);
    }

    public boolean A0() {
        return this.K1;
    }

    public void B0() {
        this.p1.a(this);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String I() {
        return "ConstraintLayout";
    }

    public boolean a(boolean z, int i) {
        return this.q1.a(z, i);
    }

    public void b(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.Q1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.b() > this.Q1.get().b()) {
            this.Q1 = new WeakReference<>(constraintAnchor);
        }
    }

    public void c(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.O1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.b() > this.O1.get().b()) {
            this.O1 = new WeakReference<>(constraintAnchor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.P1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.b() > this.P1.get().b()) {
            this.P1 = new WeakReference<>(constraintAnchor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.N1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.b() > this.N1.get().b()) {
            this.N1 = new WeakReference<>(constraintAnchor);
        }
    }

    public boolean g(boolean z) {
        return this.q1.a(z);
    }

    public boolean h(boolean z) {
        return this.q1.b(z);
    }

    @Override // androidx.constraintlayout.solver.widgets.l, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void h0() {
        this.u1.n();
        this.v1 = 0;
        this.x1 = 0;
        this.w1 = 0;
        this.y1 = 0;
        this.J1 = false;
        super.h0();
    }

    public void i(boolean z) {
        this.s1 = z;
    }

    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v8, types: [boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // androidx.constraintlayout.solver.widgets.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0() {
        /*
            Method dump skipped, instructions count: 823
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.d.n0():void");
    }

    public void p0() {
        this.q1.a(s(), M());
    }

    public ArrayList<f> q0() {
        ArrayList<f> arrayList = new ArrayList<>();
        int size = this.o1.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.o1.get(i);
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                if (fVar.n0() == 0) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    public b.AbstractC0010b r0() {
        return this.r1;
    }

    public int s0() {
        return this.I1;
    }

    public androidx.constraintlayout.solver.e t0() {
        return this.u1;
    }

    public ArrayList<f> u0() {
        ArrayList<f> arrayList = new ArrayList<>();
        int size = this.o1.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.o1.get(i);
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                if (fVar.n0() == 1) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    public boolean v0() {
        return false;
    }

    public void w0() {
        this.q1.b();
    }

    public void x0() {
        this.q1.c();
    }

    public boolean y0() {
        return this.L1;
    }

    public boolean z(int i) {
        return (this.I1 & i) == i;
    }

    public boolean z0() {
        return this.s1;
    }

    public long a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.v1 = i8;
        this.w1 = i9;
        return this.p1.a(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    private void b(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.u1.b(this.u1.a(constraintAnchor), solverVariable, 0, 5);
    }

    private void d(ConstraintWidget constraintWidget) {
        int i = this.z1 + 1;
        c[] cVarArr = this.C1;
        if (i >= cVarArr.length) {
            this.C1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.C1[this.z1] = new c(constraintWidget, 0, z0());
        this.z1++;
    }

    private void e(ConstraintWidget constraintWidget) {
        int i = this.A1 + 1;
        c[] cVarArr = this.B1;
        if (i >= cVarArr.length) {
            this.B1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.B1[this.A1] = new c(constraintWidget, 1, z0());
        this.A1++;
    }

    public void a(b.AbstractC0010b bVar) {
        this.r1 = bVar;
        this.q1.a(bVar);
    }

    public boolean b(androidx.constraintlayout.solver.e eVar) {
        boolean z = z(64);
        a(eVar, z);
        int size = this.o1.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.o1.get(i);
            constraintWidget.a(0, false);
            constraintWidget.a(1, false);
            if (constraintWidget instanceof a) {
                z2 = true;
            }
        }
        if (z2) {
            for (int i2 = 0; i2 < size; i2++) {
                ConstraintWidget constraintWidget2 = this.o1.get(i2);
                if (constraintWidget2 instanceof a) {
                    ((a) constraintWidget2).q0();
                }
            }
        }
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget3 = this.o1.get(i3);
            if (constraintWidget3.b()) {
                constraintWidget3.a(eVar, z);
            }
        }
        if (androidx.constraintlayout.solver.e.v) {
            HashSet<ConstraintWidget> hashSet = new HashSet<>();
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget4 = this.o1.get(i4);
                if (!constraintWidget4.b()) {
                    hashSet.add(constraintWidget4);
                }
            }
            a(this, eVar, hashSet, s() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            Iterator<ConstraintWidget> it = hashSet.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                i.a(this, eVar, next);
                next.a(eVar, z);
            }
        } else {
            for (int i5 = 0; i5 < size; i5++) {
                ConstraintWidget constraintWidget5 = this.o1.get(i5);
                if (constraintWidget5 instanceof d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.U;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        constraintWidget5.a(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        constraintWidget5.b(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget5.a(eVar, z);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        constraintWidget5.a(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        constraintWidget5.b(dimensionBehaviour2);
                    }
                } else {
                    i.a(this, eVar, constraintWidget5);
                    if (!constraintWidget5.b()) {
                        constraintWidget5.a(eVar, z);
                    }
                }
            }
        }
        if (this.z1 > 0) {
            b.a(this, eVar, null, 0);
        }
        if (this.A1 > 0) {
            b.a(this, eVar, null, 1);
        }
        return true;
    }

    public void a(f fVar) {
        this.t1 = fVar;
        this.u1.a(fVar);
    }

    private void a(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.u1.b(solverVariable, this.u1.a(constraintAnchor), 0, 5);
    }

    public void a(androidx.constraintlayout.solver.e eVar, boolean[] zArr) {
        zArr[2] = false;
        boolean z = z(64);
        b(eVar, z);
        int size = this.o1.size();
        for (int i = 0; i < size; i++) {
            this.o1.get(i).b(eVar, z);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void a(boolean z, boolean z2) {
        super.a(z, z2);
        int size = this.o1.size();
        for (int i = 0; i < size; i++) {
            this.o1.get(i).a(z, z2);
        }
    }

    public static boolean a(ConstraintWidget constraintWidget, b.AbstractC0010b bVar, b.a aVar, int i) {
        int i2;
        int i3;
        if (bVar == null) {
            return false;
        }
        aVar.f515a = constraintWidget.s();
        aVar.f516b = constraintWidget.M();
        aVar.f517c = constraintWidget.P();
        aVar.f518d = constraintWidget.o();
        aVar.i = false;
        aVar.j = i;
        boolean z = aVar.f515a == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z2 = aVar.f516b == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z3 = z && constraintWidget.Y > 0.0f;
        boolean z4 = z2 && constraintWidget.Y > 0.0f;
        if (z && constraintWidget.h(0) && constraintWidget.p == 0 && !z3) {
            aVar.f515a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z2 && constraintWidget.q == 0) {
                aVar.f515a = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z = false;
        }
        if (z2 && constraintWidget.h(1) && constraintWidget.q == 0 && !z4) {
            aVar.f516b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z && constraintWidget.p == 0) {
                aVar.f516b = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z2 = false;
        }
        if (constraintWidget.a0()) {
            aVar.f515a = ConstraintWidget.DimensionBehaviour.FIXED;
            z = false;
        }
        if (constraintWidget.b0()) {
            aVar.f516b = ConstraintWidget.DimensionBehaviour.FIXED;
            z2 = false;
        }
        if (z3) {
            if (constraintWidget.r[0] == 4) {
                aVar.f515a = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z2) {
                if (aVar.f516b == ConstraintWidget.DimensionBehaviour.FIXED) {
                    i3 = aVar.f518d;
                } else {
                    aVar.f515a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.a(constraintWidget, aVar);
                    i3 = aVar.f;
                }
                aVar.f515a = ConstraintWidget.DimensionBehaviour.FIXED;
                int i4 = constraintWidget.Z;
                if (i4 == 0 || i4 == -1) {
                    aVar.f517c = (int) (constraintWidget.l() * i3);
                } else {
                    aVar.f517c = (int) (constraintWidget.l() / i3);
                }
            }
        }
        if (z4) {
            if (constraintWidget.r[1] == 4) {
                aVar.f516b = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z) {
                if (aVar.f515a == ConstraintWidget.DimensionBehaviour.FIXED) {
                    i2 = aVar.f517c;
                } else {
                    aVar.f516b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.a(constraintWidget, aVar);
                    i2 = aVar.e;
                }
                aVar.f516b = ConstraintWidget.DimensionBehaviour.FIXED;
                int i5 = constraintWidget.Z;
                if (i5 == 0 || i5 == -1) {
                    aVar.f518d = (int) (i2 / constraintWidget.l());
                } else {
                    aVar.f518d = (int) (i2 * constraintWidget.l());
                }
            }
        }
        bVar.a(constraintWidget, aVar);
        constraintWidget.w(aVar.e);
        constraintWidget.o(aVar.f);
        constraintWidget.a(aVar.h);
        constraintWidget.j(aVar.g);
        aVar.j = b.a.k;
        return aVar.i;
    }

    public d(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.p1 = new b(this);
        this.q1 = new e(this);
        this.r1 = null;
        this.s1 = false;
        this.u1 = new androidx.constraintlayout.solver.e();
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = new c[4];
        this.C1 = new c[4];
        this.D1 = false;
        this.E1 = false;
        this.F1 = false;
        this.G1 = 0;
        this.H1 = 0;
        this.I1 = 257;
        this.J1 = false;
        this.K1 = false;
        this.L1 = false;
        this.M1 = 0;
        this.N1 = null;
        this.O1 = null;
        this.P1 = null;
        this.Q1 = null;
        this.R1 = new b.a();
    }

    public void b(int i, int i2, int i3, int i4) {
        this.v1 = i;
        this.w1 = i2;
        this.x1 = i3;
        this.y1 = i4;
    }

    public d(int i, int i2) {
        super(i, i2);
        this.p1 = new b(this);
        this.q1 = new e(this);
        this.r1 = null;
        this.s1 = false;
        this.u1 = new androidx.constraintlayout.solver.e();
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = new c[4];
        this.C1 = new c[4];
        this.D1 = false;
        this.E1 = false;
        this.F1 = false;
        this.G1 = 0;
        this.H1 = 0;
        this.I1 = 257;
        this.J1 = false;
        this.K1 = false;
        this.L1 = false;
        this.M1 = 0;
        this.N1 = null;
        this.O1 = null;
        this.P1 = null;
        this.Q1 = null;
        this.R1 = new b.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            d(constraintWidget);
        } else if (i == 1) {
            e(constraintWidget);
        }
    }

    public d(String str, int i, int i2) {
        super(i, i2);
        this.p1 = new b(this);
        this.q1 = new e(this);
        this.r1 = null;
        this.s1 = false;
        this.u1 = new androidx.constraintlayout.solver.e();
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = new c[4];
        this.C1 = new c[4];
        this.D1 = false;
        this.E1 = false;
        this.F1 = false;
        this.G1 = 0;
        this.H1 = 0;
        this.I1 = 257;
        this.J1 = false;
        this.K1 = false;
        this.L1 = false;
        this.M1 = 0;
        this.N1 = null;
        this.O1 = null;
        this.P1 = null;
        this.Q1 = null;
        this.R1 = new b.a();
        a(str);
    }
}
