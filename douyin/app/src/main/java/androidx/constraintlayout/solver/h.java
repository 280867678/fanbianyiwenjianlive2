package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.b;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: PriorityGoalRow.java */
/* loaded from: classes.dex */
public class h extends androidx.constraintlayout.solver.b {
    private static final float o = 1.0E-4f;
    private static final boolean p = false;
    static final int q = -1;
    private SolverVariable[] j;
    private SolverVariable[] k;
    c n;
    private int i = 128;
    private int l = 0;
    b m = new b(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PriorityGoalRow.java */
    /* loaded from: classes.dex */
    public class a implements Comparator<SolverVariable> {
        a() {
        }

        /* renamed from: a */
        public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f426c - solverVariable2.f426c;
        }
    }

    /* compiled from: PriorityGoalRow.java */
    /* loaded from: classes.dex */
    class b implements Comparable {
        SolverVariable o0;
        h p0;

        public b(h hVar) {
            this.p0 = hVar;
        }

        public boolean a(SolverVariable solverVariable, float f) {
            boolean z = true;
            if (this.o0.f424a) {
                for (int i = 0; i < 9; i++) {
                    float[] fArr = this.o0.i;
                    fArr[i] = fArr[i] + (solverVariable.i[i] * f);
                    if (Math.abs(fArr[i]) < 1.0E-4f) {
                        this.o0.i[i] = 0.0f;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    h.this.f(this.o0);
                }
                return false;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float f2 = solverVariable.i[i2];
                if (f2 != 0.0f) {
                    float f3 = f2 * f;
                    if (Math.abs(f3) < 1.0E-4f) {
                        f3 = 0.0f;
                    }
                    this.o0.i[i2] = f3;
                } else {
                    this.o0.i[i2] = 0.0f;
                }
            }
            return true;
        }

        public void b(SolverVariable solverVariable) {
            this.o0 = solverVariable;
        }

        public final boolean c(SolverVariable solverVariable) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = solverVariable.i[i];
                float f2 = this.o0.i[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.o0.f426c - ((SolverVariable) obj).f426c;
        }

        public void f() {
            Arrays.fill(this.o0.i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.o0 != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.o0.i[i] + " ";
                }
            }
            return str + "] " + this.o0;
        }

        public final boolean b() {
            for (int i = 0; i < 9; i++) {
                if (this.o0.i[i] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public void a(SolverVariable solverVariable) {
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.o0.i;
                fArr[i] = fArr[i] + solverVariable.i[i];
                if (Math.abs(fArr[i]) < 1.0E-4f) {
                    this.o0.i[i] = 0.0f;
                }
            }
        }

        public final boolean a() {
            for (int i = 8; i >= 0; i--) {
                float f = this.o0.i[i];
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

    public h(c cVar) {
        super(cVar);
        int i = this.i;
        this.j = new SolverVariable[i];
        this.k = new SolverVariable[i];
        this.n = cVar;
    }

    private final void e(SolverVariable solverVariable) {
        int i;
        int i2 = this.l + 1;
        SolverVariable[] solverVariableArr = this.j;
        if (i2 > solverVariableArr.length) {
            this.j = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            SolverVariable[] solverVariableArr2 = this.j;
            this.k = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.j;
        int i3 = this.l;
        solverVariableArr3[i3] = solverVariable;
        this.l = i3 + 1;
        int i4 = this.l;
        if (i4 > 1 && solverVariableArr3[i4 - 1].f426c > solverVariable.f426c) {
            int i5 = 0;
            while (true) {
                i = this.l;
                if (i5 >= i) {
                    break;
                }
                this.k[i5] = this.j[i5];
                i5++;
            }
            Arrays.sort(this.k, 0, i, new a());
            for (int i6 = 0; i6 < this.l; i6++) {
                this.j[i6] = this.k[i6];
            }
        }
        solverVariable.f424a = true;
        solverVariable.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        r5.l = r2 - 1;
        r6.f424a = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
        r2 = r5.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r1 >= (r2 - 1)) goto L_0x001c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
        r2 = r5.j;
        r3 = r1 + 1;
        r2[r1] = r2[r3];
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(androidx.constraintlayout.solver.SolverVariable r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            int r2 = r5.l
            if (r1 >= r2) goto L_0x0026
            androidx.constraintlayout.solver.SolverVariable[] r2 = r5.j
            r2 = r2[r1]
            if (r2 != r6) goto L_0x0023
        L_0x000c:
            int r2 = r5.l
            int r3 = r2 + (-1)
            if (r1 >= r3) goto L_0x001c
            androidx.constraintlayout.solver.SolverVariable[] r2 = r5.j
            int r3 = r1 + 1
            r4 = r2[r3]
            r2[r1] = r4
            r1 = r3
            goto L_0x000c
        L_0x001c:
            int r2 = r2 + (-1)
            r5.l = r2
            r6.f424a = r0
            return
        L_0x0023:
            int r1 = r1 + 1
            goto L_0x0002
        L_0x0026:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.h.f(androidx.constraintlayout.solver.SolverVariable):void");
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.e.a
    public void clear() {
        this.l = 0;
        this.f434b = 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.e.a
    public boolean isEmpty() {
        return this.l == 0;
    }

    @Override // androidx.constraintlayout.solver.b
    public String toString() {
        String str = " goal -> (" + this.f434b + ") : ";
        for (int i = 0; i < this.l; i++) {
            this.m.b(this.j[i]);
            str = str + this.m + " ";
        }
        return str;
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.e.a
    public SolverVariable a(e eVar, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.l; i2++) {
            SolverVariable solverVariable = this.j[i2];
            if (!zArr[solverVariable.f426c]) {
                this.m.b(solverVariable);
                if (i == -1) {
                    if (!this.m.a()) {
                    }
                    i = i2;
                } else {
                    if (!this.m.c(this.j[i])) {
                    }
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.j[i];
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.e.a
    public void a(SolverVariable solverVariable) {
        this.m.b(solverVariable);
        this.m.f();
        solverVariable.i[solverVariable.e] = 1.0f;
        e(solverVariable);
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.e.a
    public void a(e eVar, androidx.constraintlayout.solver.b bVar, boolean z) {
        SolverVariable solverVariable = bVar.f433a;
        if (solverVariable != null) {
            b.a aVar = bVar.e;
            int b2 = aVar.b();
            for (int i = 0; i < b2; i++) {
                SolverVariable a2 = aVar.a(i);
                float b3 = aVar.b(i);
                this.m.b(a2);
                if (this.m.a(solverVariable, b3)) {
                    e(a2);
                }
                this.f434b += bVar.f434b * b3;
            }
            f(solverVariable);
        }
    }
}
