package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.util.Arrays;

/* loaded from: classes.dex */
public class SolverVariableValues implements ArrayRow.ArrayRowVariables {

    /* renamed from: a */
    public static float f2174a = 0.001f;

    /* renamed from: e */
    public int[] f2178e;

    /* renamed from: f */
    public int[] f2179f;

    /* renamed from: g */
    public int[] f2180g;

    /* renamed from: h */
    public float[] f2181h;

    /* renamed from: i */
    public int[] f2182i;

    /* renamed from: j */
    public int[] f2183j;

    /* renamed from: m */
    public final ArrayRow f2186m;

    /* renamed from: n */
    public final Cache f2187n;

    /* renamed from: b */
    public final int f2175b = -1;

    /* renamed from: c */
    public int f2176c = 16;

    /* renamed from: d */
    public int f2177d = 16;

    /* renamed from: k */
    public int f2184k = 0;

    /* renamed from: l */
    public int f2185l = -1;

    public SolverVariableValues(ArrayRow arrayRow, Cache cache) {
        int i = this.f2176c;
        this.f2178e = new int[i];
        this.f2179f = new int[i];
        this.f2180g = new int[i];
        this.f2181h = new float[i];
        this.f2182i = new int[i];
        this.f2183j = new int[i];
        this.f2186m = arrayRow;
        this.f2187n = cache;
        clear();
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public SolverVariable mo40865a(int i) {
        int i2 = this.f2184k;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.f2185l;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.f2187n.f2090d[this.f2180g[i3]];
            }
            i3 = this.f2183j[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: b */
    public int mo40857b() {
        return this.f2184k;
    }

    /* renamed from: c */
    public int m40852c(SolverVariable solverVariable) {
        if (this.f2184k == 0) {
            return -1;
        }
        int i = solverVariable.f2155d;
        int i2 = this.f2178e[i % this.f2177d];
        if (i2 == -1) {
            return -1;
        }
        if (this.f2180g[i2] == i) {
            return i2;
        }
        while (true) {
            int[] iArr = this.f2179f;
            if (iArr[i2] == -1 || this.f2180g[iArr[i2]] == i) {
                break;
            }
            i2 = iArr[i2];
        }
        int[] iArr2 = this.f2179f;
        if (iArr2[i2] != -1 && this.f2180g[iArr2[i2]] == i) {
            return iArr2[i2];
        }
        return -1;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public void clear() {
        int i = this.f2184k;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable a = mo40865a(i2);
            if (a != null) {
                a.m40869b(this.f2186m);
            }
        }
        for (int i3 = 0; i3 < this.f2176c; i3++) {
            this.f2180g[i3] = -1;
            this.f2179f[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f2177d; i4++) {
            this.f2178e[i4] = -1;
        }
        this.f2184k = 0;
        this.f2185l = -1;
    }

    /* renamed from: d */
    public final void m40851d() {
        int i = this.f2176c * 2;
        this.f2180g = Arrays.copyOf(this.f2180g, i);
        this.f2181h = Arrays.copyOf(this.f2181h, i);
        this.f2182i = Arrays.copyOf(this.f2182i, i);
        this.f2183j = Arrays.copyOf(this.f2183j, i);
        this.f2179f = Arrays.copyOf(this.f2179f, i);
        for (int i2 = this.f2176c; i2 < i; i2++) {
            this.f2180g[i2] = -1;
            this.f2179f[i2] = -1;
        }
        this.f2176c = i;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i = this.f2184k;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable a = mo40865a(i2);
            if (a != null) {
                String str2 = str + a + " = " + mo40856b(i2) + " ";
                int c = m40852c(a);
                String str3 = str2 + "[p: ";
                String str4 = (this.f2182i[c] != -1 ? str3 + this.f2187n.f2090d[this.f2180g[this.f2182i[c]]] : str3 + "none") + ", n: ";
                str = (this.f2183j[c] != -1 ? str4 + this.f2187n.f2090d[this.f2180g[this.f2183j[c]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: b */
    public float mo40856b(int i) {
        int i2 = this.f2184k;
        int i3 = this.f2185l;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f2181h[i3];
            }
            i3 = this.f2183j[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public float mo40862a(SolverVariable solverVariable) {
        int c = m40852c(solverVariable);
        if (c != -1) {
            return this.f2181h[c];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: b */
    public boolean mo40854b(SolverVariable solverVariable) {
        return m40852c(solverVariable) != -1;
    }

    /* renamed from: a */
    public final void m40859a(SolverVariable solverVariable, int i) {
        int[] iArr;
        int i2 = solverVariable.f2155d % this.f2177d;
        int[] iArr2 = this.f2178e;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f2179f;
                if (iArr[i3] == -1) {
                    break;
                }
                i3 = iArr[i3];
            }
            iArr[i3] = i;
        }
        this.f2179f[i] = -1;
    }

    /* renamed from: b */
    public final void m40855b(int i, SolverVariable solverVariable, float f) {
        int a = m40867a();
        m40864a(a, solverVariable, f);
        if (i != -1) {
            this.f2182i[a] = i;
            int[] iArr = this.f2183j;
            iArr[a] = iArr[i];
            iArr[i] = a;
        } else {
            this.f2182i[a] = -1;
            if (this.f2184k > 0) {
                this.f2183j[a] = this.f2185l;
                this.f2185l = a;
            } else {
                this.f2183j[a] = -1;
            }
        }
        int[] iArr2 = this.f2183j;
        if (iArr2[a] != -1) {
            this.f2182i[iArr2[a]] = a;
        }
        m40859a(solverVariable, a);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: c */
    public void mo40853c() {
        int i = this.f2184k;
        int i2 = this.f2185l;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f2181h;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f2183j[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    /* renamed from: d */
    public final void m40850d(SolverVariable solverVariable) {
        int i = solverVariable.f2155d;
        int i2 = i % this.f2177d;
        int[] iArr = this.f2178e;
        int i3 = iArr[i2];
        if (i3 != -1) {
            if (this.f2180g[i3] == i) {
                int[] iArr2 = this.f2179f;
                iArr[i2] = iArr2[i3];
                iArr2[i3] = -1;
                return;
            }
            while (true) {
                int[] iArr3 = this.f2179f;
                if (iArr3[i3] == -1 || this.f2180g[iArr3[i3]] == i) {
                    break;
                }
                i3 = iArr3[i3];
            }
            int[] iArr4 = this.f2179f;
            int i4 = iArr4[i3];
            if (i4 != -1 && this.f2180g[i4] == i) {
                iArr4[i3] = iArr4[i4];
                iArr4[i4] = -1;
            }
        }
    }

    /* renamed from: a */
    public final void m40864a(int i, SolverVariable solverVariable, float f) {
        this.f2180g[i] = solverVariable.f2155d;
        this.f2181h[i] = f;
        this.f2182i[i] = -1;
        this.f2183j[i] = -1;
        solverVariable.m40873a(this.f2186m);
        solverVariable.f2165n++;
        this.f2184k++;
    }

    /* renamed from: a */
    public final int m40867a() {
        for (int i = 0; i < this.f2176c; i++) {
            if (this.f2180g[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public void mo40861a(SolverVariable solverVariable, float f) {
        float f2 = f2174a;
        if (f <= (-f2) || f >= f2) {
            if (this.f2184k == 0) {
                m40864a(0, solverVariable, f);
                m40859a(solverVariable, 0);
                this.f2185l = 0;
                return;
            }
            int c = m40852c(solverVariable);
            if (c != -1) {
                this.f2181h[c] = f;
                return;
            }
            if (this.f2184k + 1 >= this.f2176c) {
                m40851d();
            }
            int i = this.f2184k;
            int i2 = this.f2185l;
            int i3 = -1;
            for (int i4 = 0; i4 < i; i4++) {
                int[] iArr = this.f2180g;
                int i5 = iArr[i2];
                int i6 = solverVariable.f2155d;
                if (i5 == i6) {
                    this.f2181h[i2] = f;
                    return;
                }
                if (iArr[i2] < i6) {
                    i3 = i2;
                }
                i2 = this.f2183j[i2];
                if (i2 == -1) {
                    break;
                }
            }
            m40855b(i3, solverVariable, f);
            return;
        }
        mo40858a(solverVariable, true);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public float mo40858a(SolverVariable solverVariable, boolean z) {
        int c = m40852c(solverVariable);
        if (c == -1) {
            return 0.0f;
        }
        m40850d(solverVariable);
        float f = this.f2181h[c];
        if (this.f2185l == c) {
            this.f2185l = this.f2183j[c];
        }
        this.f2180g[c] = -1;
        int[] iArr = this.f2182i;
        if (iArr[c] != -1) {
            int[] iArr2 = this.f2183j;
            iArr2[iArr[c]] = iArr2[c];
        }
        int[] iArr3 = this.f2183j;
        if (iArr3[c] != -1) {
            int[] iArr4 = this.f2182i;
            iArr4[iArr3[c]] = iArr4[c];
        }
        this.f2184k--;
        solverVariable.f2165n--;
        if (z) {
            solverVariable.m40869b(this.f2186m);
        }
        return f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public void mo40860a(SolverVariable solverVariable, float f, boolean z) {
        float f2 = f2174a;
        if (f <= (-f2) || f >= f2) {
            int c = m40852c(solverVariable);
            if (c == -1) {
                mo40861a(solverVariable, f);
                return;
            }
            float[] fArr = this.f2181h;
            fArr[c] = fArr[c] + f;
            float f3 = fArr[c];
            float f4 = f2174a;
            if (f3 > (-f4) && fArr[c] < f4) {
                fArr[c] = 0.0f;
                mo40858a(solverVariable, z);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public float mo40863a(ArrayRow arrayRow, boolean z) {
        float a = mo40862a(arrayRow.f2081a);
        mo40858a(arrayRow.f2081a, z);
        SolverVariableValues solverVariableValues = (SolverVariableValues) arrayRow.f2085e;
        int b = solverVariableValues.mo40857b();
        int i = solverVariableValues.f2185l;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b) {
            int[] iArr = solverVariableValues.f2180g;
            if (iArr[i3] != -1) {
                mo40860a(this.f2187n.f2090d[iArr[i3]], solverVariableValues.f2181h[i3] * a, z);
                i2++;
            }
            i3++;
        }
        return a;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public void mo40866a(float f) {
        int i = this.f2184k;
        int i2 = this.f2185l;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f2181h;
            fArr[i2] = fArr[i2] / f;
            i2 = this.f2183j[i2];
            if (i2 == -1) {
                return;
            }
        }
    }
}
