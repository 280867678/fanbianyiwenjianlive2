package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes.dex */
public class PriorityGoalRow extends ArrayRow {

    /* renamed from: h */
    public SolverVariable[] f2145h;

    /* renamed from: i */
    public SolverVariable[] f2146i;

    /* renamed from: l */
    public Cache f2149l;

    /* renamed from: g */
    public int f2144g = 128;

    /* renamed from: j */
    public int f2147j = 0;

    /* renamed from: k */
    public GoalVariableAccessor f2148k = new GoalVariableAccessor(this);

    /* loaded from: classes.dex */
    class GoalVariableAccessor implements Comparable {

        /* renamed from: a */
        public SolverVariable f2150a;

        /* renamed from: b */
        public PriorityGoalRow f2151b;

        public GoalVariableAccessor(PriorityGoalRow priorityGoalRow) {
            this.f2151b = priorityGoalRow;
        }

        /* renamed from: a */
        public void m40878a(SolverVariable solverVariable) {
            this.f2150a = solverVariable;
        }

        /* renamed from: b */
        public final boolean m40876b(SolverVariable solverVariable) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = solverVariable.f2161j[i];
                float f2 = this.f2150a.f2161j[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: c */
        public void m40875c() {
            Arrays.fill(this.f2150a.f2161j, 0.0f);
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f2150a.f2155d - ((SolverVariable) obj).f2155d;
        }

        public String toString() {
            String str = "[ ";
            if (this.f2150a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.f2150a.f2161j[i] + " ";
                }
            }
            return str + "] " + this.f2150a;
        }

        /* renamed from: a */
        public boolean m40877a(SolverVariable solverVariable, float f) {
            boolean z = true;
            if (this.f2150a.f2153b) {
                for (int i = 0; i < 9; i++) {
                    float[] fArr = this.f2150a.f2161j;
                    fArr[i] = fArr[i] + (solverVariable.f2161j[i] * f);
                    if (Math.abs(fArr[i]) < 1.0E-4f) {
                        this.f2150a.f2161j[i] = 0.0f;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    PriorityGoalRow.this.m40881f(this.f2150a);
                }
                return false;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float f2 = solverVariable.f2161j[i2];
                if (f2 != 0.0f) {
                    float f3 = f2 * f;
                    if (Math.abs(f3) < 1.0E-4f) {
                        f3 = 0.0f;
                    }
                    this.f2150a.f2161j[i2] = f3;
                } else {
                    this.f2150a.f2161j[i2] = 0.0f;
                }
            }
            return true;
        }

        /* renamed from: a */
        public final boolean m40879a() {
            for (int i = 8; i >= 0; i--) {
                float f = this.f2150a.f2161j[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }
    }

    public PriorityGoalRow(Cache cache) {
        super(cache);
        int i = this.f2144g;
        this.f2145h = new SolverVariable[i];
        this.f2146i = new SolverVariable[i];
        this.f2149l = cache;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.Row
    public void clear() {
        this.f2147j = 0;
        this.f2082b = 0.0f;
    }

    /* renamed from: e */
    public final void m40882e(SolverVariable solverVariable) {
        int i;
        int i2 = this.f2147j + 1;
        SolverVariable[] solverVariableArr = this.f2145h;
        if (i2 > solverVariableArr.length) {
            this.f2145h = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            SolverVariable[] solverVariableArr2 = this.f2145h;
            this.f2146i = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f2145h;
        int i3 = this.f2147j;
        solverVariableArr3[i3] = solverVariable;
        this.f2147j = i3 + 1;
        int i4 = this.f2147j;
        if (i4 > 1 && solverVariableArr3[i4 - 1].f2155d > solverVariable.f2155d) {
            int i5 = 0;
            while (true) {
                i = this.f2147j;
                if (i5 >= i) {
                    break;
                }
                this.f2146i[i5] = this.f2145h[i5];
                i5++;
            }
            Arrays.sort(this.f2146i, 0, i, new Comparator<SolverVariable>() { // from class: androidx.constraintlayout.solver.PriorityGoalRow.1
                /* renamed from: a */
                public int compare(SolverVariable solverVariable2, SolverVariable solverVariable3) {
                    return solverVariable2.f2155d - solverVariable3.f2155d;
                }
            });
            for (int i6 = 0; i6 < this.f2147j; i6++) {
                this.f2145h[i6] = this.f2146i[i6];
            }
        }
        solverVariable.f2153b = true;
        solverVariable.m40873a(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        r5.f2147j = r2 - 1;
        r6.f2153b = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
        r2 = r5.f2147j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r1 >= (r2 - 1)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
        r2 = r5.f2145h;
        r3 = r1 + 1;
        r2[r1] = r2[r3];
        r1 = r3;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m40881f(androidx.constraintlayout.solver.SolverVariable r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
        L2:
            int r2 = r5.f2147j
            if (r1 >= r2) goto L26
            androidx.constraintlayout.solver.SolverVariable[] r2 = r5.f2145h
            r2 = r2[r1]
            if (r2 != r6) goto L23
        Lc:
            int r2 = r5.f2147j
            int r3 = r2 + (-1)
            if (r1 >= r3) goto L1c
            androidx.constraintlayout.solver.SolverVariable[] r2 = r5.f2145h
            int r3 = r1 + 1
            r4 = r2[r3]
            r2[r1] = r4
            r1 = r3
            goto Lc
        L1c:
            int r2 = r2 + (-1)
            r5.f2147j = r2
            r6.f2153b = r0
            return
        L23:
            int r1 = r1 + 1
            goto L2
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.PriorityGoalRow.m40881f(androidx.constraintlayout.solver.SolverVariable):void");
    }

    @Override // androidx.constraintlayout.solver.ArrayRow
    public String toString() {
        String str = " goal -> (" + this.f2082b + ") : ";
        for (int i = 0; i < this.f2147j; i++) {
            this.f2148k.m40878a(this.f2145h[i]);
            str = str + this.f2148k + " ";
        }
        return str;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.Row
    /* renamed from: a */
    public SolverVariable mo40885a(LinearSystem linearSystem, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f2147j; i2++) {
            SolverVariable solverVariable = this.f2145h[i2];
            if (!zArr[solverVariable.f2155d]) {
                this.f2148k.m40878a(solverVariable);
                if (i == -1) {
                    if (!this.f2148k.m40879a()) {
                    }
                    i = i2;
                } else {
                    if (!this.f2148k.m40876b(this.f2145h[i])) {
                    }
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f2145h[i];
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.Row
    /* renamed from: a */
    public void mo40883a(SolverVariable solverVariable) {
        this.f2148k.m40878a(solverVariable);
        this.f2148k.m40875c();
        solverVariable.f2161j[solverVariable.f2157f] = 1.0f;
        m40882e(solverVariable);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow
    /* renamed from: a */
    public void mo40886a(ArrayRow arrayRow, boolean z) {
        SolverVariable solverVariable = arrayRow.f2081a;
        if (solverVariable != null) {
            ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.f2085e;
            int b = arrayRowVariables.mo40857b();
            for (int i = 0; i < b; i++) {
                SolverVariable a = arrayRowVariables.mo40865a(i);
                float b2 = arrayRowVariables.mo40856b(i);
                this.f2148k.m40878a(a);
                if (this.f2148k.m40877a(solverVariable, b2)) {
                    m40882e(a);
                }
                this.f2082b += arrayRow.f2082b * b2;
            }
            m40881f(solverVariable);
        }
    }
}
