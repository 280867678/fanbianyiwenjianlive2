package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: androidx.constraintlayout.solver.h */
/* loaded from: classes.dex */
public class PriorityGoalRow extends ArrayRow {

    /* renamed from: i */
    static final int f2834i = -1;

    /* renamed from: j */
    private static final float f2835j = 1.0E-4f;

    /* renamed from: k */
    private static final boolean f2836k = false;

    /* renamed from: h */
    Cache f2838h;

    /* renamed from: m */
    private SolverVariable[] f2840m;

    /* renamed from: n */
    private SolverVariable[] f2841n;

    /* renamed from: l */
    private int f2839l = 128;

    /* renamed from: o */
    private int f2842o = 0;

    /* renamed from: g */
    C0386a f2837g = new C0386a(this);

    /* compiled from: PriorityGoalRow.java */
    /* renamed from: androidx.constraintlayout.solver.h$a */
    /* loaded from: classes.dex */
    class C0386a implements Comparable {

        /* renamed from: a */
        SolverVariable f2844a;

        /* renamed from: b */
        PriorityGoalRow f2845b;

        public C0386a(PriorityGoalRow hVar) {
            this.f2845b = hVar;
        }

        /* renamed from: a */
        public void m41343a(SolverVariable solverVariable) {
            this.f2844a = solverVariable;
        }

        /* renamed from: a */
        public boolean m41342a(SolverVariable solverVariable, float f) {
            boolean z = true;
            if (this.f2844a.f2711j) {
                for (int i = 0; i < 9; i++) {
                    float[] fArr = this.f2844a.f2718r;
                    fArr[i] = fArr[i] + (solverVariable.f2718r[i] * f);
                    if (Math.abs(this.f2844a.f2718r[i]) < 1.0E-4f) {
                        this.f2844a.f2718r[i] = 0.0f;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    PriorityGoalRow.this.m41347f(this.f2844a);
                }
                return false;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float f2 = solverVariable.f2718r[i2];
                if (f2 != 0.0f) {
                    float f3 = f2 * f;
                    if (Math.abs(f3) < 1.0E-4f) {
                        f3 = 0.0f;
                    }
                    this.f2844a.f2718r[i2] = f3;
                } else {
                    this.f2844a.f2718r[i2] = 0.0f;
                }
            }
            return true;
        }

        /* renamed from: b */
        public void m41340b(SolverVariable solverVariable) {
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f2844a.f2718r;
                fArr[i] = fArr[i] + solverVariable.f2718r[i];
                if (Math.abs(this.f2844a.f2718r[i]) < 1.0E-4f) {
                    this.f2844a.f2718r[i] = 0.0f;
                }
            }
        }

        /* renamed from: a */
        public final boolean m41344a() {
            for (int i = 8; i >= 0; i--) {
                float f = this.f2844a.f2718r[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: c */
        public final boolean m41338c(SolverVariable solverVariable) {
            for (int i = 8; i >= 0; i--) {
                float f = solverVariable.f2718r[i];
                float f2 = this.f2844a.f2718r[i];
                if (f2 != f) {
                    return f2 < f;
                }
            }
            return false;
        }

        /* renamed from: b */
        public final boolean m41341b() {
            for (int i = 0; i < 9; i++) {
                if (this.f2844a.f2718r[i] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f2844a.f2712k - ((SolverVariable) obj).f2712k;
        }

        /* renamed from: c */
        public void m41339c() {
            Arrays.fill(this.f2844a.f2718r, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f2844a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.f2844a.f2718r[i] + " ";
                }
            }
            return str + "] " + this.f2844a;
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: g */
    public void mo41346g() {
        this.f2842o = 0;
        this.f2747b = 0.0f;
    }

    public PriorityGoalRow(Cache cVar) {
        super(cVar);
        int i = this.f2839l;
        this.f2840m = new SolverVariable[i];
        this.f2841n = new SolverVariable[i];
        this.f2838h = cVar;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: f */
    public boolean mo41348f() {
        return this.f2842o == 0;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: a */
    public SolverVariable mo41352a(LinearSystem eVar, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f2842o; i2++) {
            SolverVariable solverVariable = this.f2840m[i2];
            if (!zArr[solverVariable.f2712k]) {
                this.f2837g.m41343a(solverVariable);
                if (i == -1) {
                    if (!this.f2837g.m41344a()) {
                    }
                    i = i2;
                } else {
                    if (!this.f2837g.m41338c(this.f2840m[i])) {
                    }
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f2840m[i];
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: d */
    public void mo41350d(SolverVariable solverVariable) {
        this.f2837g.m41343a(solverVariable);
        this.f2837g.m41339c();
        solverVariable.f2718r[solverVariable.f2714m] = 1.0f;
        m41349e(solverVariable);
    }

    /* renamed from: e */
    private final void m41349e(SolverVariable solverVariable) {
        int i;
        int i2 = this.f2842o + 1;
        SolverVariable[] solverVariableArr = this.f2840m;
        if (i2 > solverVariableArr.length) {
            this.f2840m = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            SolverVariable[] solverVariableArr2 = this.f2840m;
            this.f2841n = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f2840m;
        int i3 = this.f2842o;
        solverVariableArr3[i3] = solverVariable;
        this.f2842o = i3 + 1;
        int i4 = this.f2842o;
        if (i4 > 1 && solverVariableArr3[i4 - 1].f2712k > solverVariable.f2712k) {
            int i5 = 0;
            while (true) {
                i = this.f2842o;
                if (i5 >= i) {
                    break;
                }
                this.f2841n[i5] = this.f2840m[i5];
                i5++;
            }
            Arrays.sort(this.f2841n, 0, i, new Comparator<SolverVariable>() { // from class: androidx.constraintlayout.solver.h.1
                /* renamed from: a */
                public int compare(SolverVariable solverVariable2, SolverVariable solverVariable3) {
                    return solverVariable2.f2712k - solverVariable3.f2712k;
                }
            });
            for (int i6 = 0; i6 < this.f2842o; i6++) {
                this.f2840m[i6] = this.f2841n[i6];
            }
        }
        solverVariable.f2711j = true;
        solverVariable.m41457a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        r5.f2842o = r2 - 1;
        r6.f2711j = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
        r2 = r5.f2842o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r1 >= (r2 - 1)) goto L_0x001c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
        r2 = r5.f2840m;
        r3 = r1 + 1;
        r2[r1] = r2[r3];
        r1 = r3;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m41347f(androidx.constraintlayout.solver.SolverVariable r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            int r2 = r5.f2842o
            if (r1 >= r2) goto L_0x0026
            androidx.constraintlayout.solver.SolverVariable[] r2 = r5.f2840m
            r2 = r2[r1]
            if (r2 != r6) goto L_0x0023
        L_0x000c:
            int r2 = r5.f2842o
            int r3 = r2 + (-1)
            if (r1 >= r3) goto L_0x001c
            androidx.constraintlayout.solver.SolverVariable[] r2 = r5.f2840m
            int r3 = r1 + 1
            r4 = r2[r3]
            r2[r1] = r4
            r1 = r3
            goto L_0x000c
        L_0x001c:
            int r2 = r2 + (-1)
            r5.f2842o = r2
            r6.f2711j = r0
            return
        L_0x0023:
            int r1 = r1 + 1
            goto L_0x0002
        L_0x0026:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.PriorityGoalRow.m41347f(androidx.constraintlayout.solver.SolverVariable):void");
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: a */
    public void mo41353a(LinearSystem eVar, ArrayRow bVar, boolean z) {
        SolverVariable solverVariable = bVar.f2746a;
        if (solverVariable != null) {
            ArrayRow.AbstractC0380a aVar = bVar.f2750e;
            int e = aVar.mo41320e();
            for (int i = 0; i < e; i++) {
                SolverVariable d = aVar.mo41322d(i);
                float e2 = aVar.mo41319e(i);
                this.f2837g.m41343a(d);
                if (this.f2837g.m41342a(solverVariable, e2)) {
                    m41349e(d);
                }
                this.f2747b += bVar.f2747b * e2;
            }
            m41347f(solverVariable);
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow
    public String toString() {
        String str = " goal -> (" + this.f2747b + ") : ";
        for (int i = 0; i < this.f2842o; i++) {
            this.f2837g.m41343a(this.f2840m[i]);
            str = str + this.f2837g + " ";
        }
        return str;
    }
}
