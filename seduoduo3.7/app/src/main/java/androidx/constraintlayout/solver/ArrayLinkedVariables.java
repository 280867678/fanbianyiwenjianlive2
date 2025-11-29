package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ArrayLinkedVariables implements ArrayRow.ArrayRowVariables {

    /* renamed from: a */
    public static float f2069a = 0.001f;

    /* renamed from: c */
    public final ArrayRow f2071c;

    /* renamed from: d */
    public final Cache f2072d;

    /* renamed from: g */
    public int[] f2075g;

    /* renamed from: h */
    public int[] f2076h;

    /* renamed from: i */
    public float[] f2077i;

    /* renamed from: b */
    public int f2070b = 0;

    /* renamed from: e */
    public int f2073e = 8;

    /* renamed from: f */
    public SolverVariable f2074f = null;

    /* renamed from: j */
    public int f2078j = -1;

    /* renamed from: k */
    public int f2079k = -1;

    /* renamed from: l */
    public boolean f2080l = false;

    public ArrayLinkedVariables(ArrayRow arrayRow, Cache cache) {
        int i = this.f2073e;
        this.f2075g = new int[i];
        this.f2076h = new int[i];
        this.f2077i = new float[i];
        this.f2071c = arrayRow;
        this.f2072d = cache;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public final void mo40861a(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            mo40858a(solverVariable, true);
            return;
        }
        int i = this.f2078j;
        if (i == -1) {
            this.f2078j = 0;
            float[] fArr = this.f2077i;
            int i2 = this.f2078j;
            fArr[i2] = f;
            this.f2075g[i2] = solverVariable.f2155d;
            this.f2076h[i2] = -1;
            solverVariable.f2165n++;
            solverVariable.m40873a(this.f2071c);
            this.f2070b++;
            if (!this.f2080l) {
                this.f2079k++;
                int i3 = this.f2079k;
                int[] iArr = this.f2075g;
                if (i3 >= iArr.length) {
                    this.f2080l = true;
                    this.f2079k = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.f2070b; i5++) {
            int[] iArr2 = this.f2075g;
            int i6 = iArr2[i];
            int i7 = solverVariable.f2155d;
            if (i6 == i7) {
                this.f2077i[i] = f;
                return;
            }
            if (iArr2[i] < i7) {
                i4 = i;
            }
            i = this.f2076h[i];
        }
        int i8 = this.f2079k;
        i8++;
        if (this.f2080l) {
            int[] iArr3 = this.f2075g;
            if (iArr3[i8] != -1) {
                i8 = iArr3.length;
            }
        }
        int[] iArr4 = this.f2075g;
        if (i8 >= iArr4.length && this.f2070b < iArr4.length) {
            int i9 = 0;
            while (true) {
                int[] iArr5 = this.f2075g;
                if (i9 >= iArr5.length) {
                    break;
                } else if (iArr5[i9] == -1) {
                    i8 = i9;
                    break;
                } else {
                    i9++;
                }
            }
        }
        int[] iArr6 = this.f2075g;
        if (i8 >= iArr6.length) {
            i8 = iArr6.length;
            this.f2073e *= 2;
            this.f2080l = false;
            this.f2079k = i8 - 1;
            this.f2077i = Arrays.copyOf(this.f2077i, this.f2073e);
            this.f2075g = Arrays.copyOf(this.f2075g, this.f2073e);
            this.f2076h = Arrays.copyOf(this.f2076h, this.f2073e);
        }
        this.f2075g[i8] = solverVariable.f2155d;
        this.f2077i[i8] = f;
        if (i4 != -1) {
            int[] iArr7 = this.f2076h;
            iArr7[i8] = iArr7[i4];
            iArr7[i4] = i8;
        } else {
            this.f2076h[i8] = this.f2078j;
            this.f2078j = i8;
        }
        solverVariable.f2165n++;
        solverVariable.m40873a(this.f2071c);
        this.f2070b++;
        if (!this.f2080l) {
            this.f2079k++;
        }
        if (this.f2070b >= this.f2075g.length) {
            this.f2080l = true;
        }
        int i10 = this.f2079k;
        int[] iArr8 = this.f2075g;
        if (i10 >= iArr8.length) {
            this.f2080l = true;
            this.f2079k = iArr8.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: b */
    public boolean mo40854b(SolverVariable solverVariable) {
        int i = this.f2078j;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f2070b; i2++) {
            if (this.f2075g[i] == solverVariable.f2155d) {
                return true;
            }
            i = this.f2076h[i];
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: c */
    public void mo40853c() {
        int i = this.f2078j;
        for (int i2 = 0; i != -1 && i2 < this.f2070b; i2++) {
            float[] fArr = this.f2077i;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f2076h[i];
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void clear() {
        int i = this.f2078j;
        for (int i2 = 0; i != -1 && i2 < this.f2070b; i2++) {
            SolverVariable solverVariable = this.f2072d.f2090d[this.f2075g[i]];
            if (solverVariable != null) {
                solverVariable.m40869b(this.f2071c);
            }
            i = this.f2076h[i];
        }
        this.f2078j = -1;
        this.f2079k = -1;
        this.f2080l = false;
        this.f2070b = 0;
    }

    public String toString() {
        int i = this.f2078j;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f2070b; i2++) {
            str = ((str + " -> ") + this.f2077i[i] + " : ") + this.f2072d.f2090d[this.f2075g[i]];
            i = this.f2076h[i];
        }
        return str;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: b */
    public int mo40857b() {
        return this.f2070b;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: b */
    public float mo40856b(int i) {
        int i2 = this.f2078j;
        for (int i3 = 0; i2 != -1 && i3 < this.f2070b; i3++) {
            if (i3 == i) {
                return this.f2077i[i2];
            }
            i2 = this.f2076h[i2];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public void mo40860a(SolverVariable solverVariable, float f, boolean z) {
        float f2 = f2069a;
        if (f <= (-f2) || f >= f2) {
            int i = this.f2078j;
            if (i == -1) {
                this.f2078j = 0;
                float[] fArr = this.f2077i;
                int i2 = this.f2078j;
                fArr[i2] = f;
                this.f2075g[i2] = solverVariable.f2155d;
                this.f2076h[i2] = -1;
                solverVariable.f2165n++;
                solverVariable.m40873a(this.f2071c);
                this.f2070b++;
                if (!this.f2080l) {
                    this.f2079k++;
                    int i3 = this.f2079k;
                    int[] iArr = this.f2075g;
                    if (i3 >= iArr.length) {
                        this.f2080l = true;
                        this.f2079k = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i != -1 && i5 < this.f2070b; i5++) {
                int[] iArr2 = this.f2075g;
                int i6 = iArr2[i];
                int i7 = solverVariable.f2155d;
                if (i6 == i7) {
                    float f3 = this.f2077i[i] + f;
                    float f4 = f2069a;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    this.f2077i[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.f2078j) {
                            this.f2078j = this.f2076h[i];
                        } else {
                            int[] iArr3 = this.f2076h;
                            iArr3[i4] = iArr3[i];
                        }
                        if (z) {
                            solverVariable.m40869b(this.f2071c);
                        }
                        if (this.f2080l) {
                            this.f2079k = i;
                        }
                        solverVariable.f2165n--;
                        this.f2070b--;
                        return;
                    }
                    return;
                }
                if (iArr2[i] < i7) {
                    i4 = i;
                }
                i = this.f2076h[i];
            }
            int i8 = this.f2079k;
            i8++;
            if (this.f2080l) {
                int[] iArr4 = this.f2075g;
                if (iArr4[i8] != -1) {
                    i8 = iArr4.length;
                }
            }
            int[] iArr5 = this.f2075g;
            if (i8 >= iArr5.length && this.f2070b < iArr5.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr6 = this.f2075g;
                    if (i9 >= iArr6.length) {
                        break;
                    } else if (iArr6[i9] == -1) {
                        i8 = i9;
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            int[] iArr7 = this.f2075g;
            if (i8 >= iArr7.length) {
                i8 = iArr7.length;
                this.f2073e *= 2;
                this.f2080l = false;
                this.f2079k = i8 - 1;
                this.f2077i = Arrays.copyOf(this.f2077i, this.f2073e);
                this.f2075g = Arrays.copyOf(this.f2075g, this.f2073e);
                this.f2076h = Arrays.copyOf(this.f2076h, this.f2073e);
            }
            this.f2075g[i8] = solverVariable.f2155d;
            this.f2077i[i8] = f;
            if (i4 != -1) {
                int[] iArr8 = this.f2076h;
                iArr8[i8] = iArr8[i4];
                iArr8[i4] = i8;
            } else {
                this.f2076h[i8] = this.f2078j;
                this.f2078j = i8;
            }
            solverVariable.f2165n++;
            solverVariable.m40873a(this.f2071c);
            this.f2070b++;
            if (!this.f2080l) {
                this.f2079k++;
            }
            int i10 = this.f2079k;
            int[] iArr9 = this.f2075g;
            if (i10 >= iArr9.length) {
                this.f2080l = true;
                this.f2079k = iArr9.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public float mo40863a(ArrayRow arrayRow, boolean z) {
        float a = mo40862a(arrayRow.f2081a);
        mo40858a(arrayRow.f2081a, z);
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.f2085e;
        int b = arrayRowVariables.mo40857b();
        for (int i = 0; i < b; i++) {
            SolverVariable a2 = arrayRowVariables.mo40865a(i);
            mo40860a(a2, arrayRowVariables.mo40862a(a2) * a, z);
        }
        return a;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public final float mo40858a(SolverVariable solverVariable, boolean z) {
        if (this.f2074f == solverVariable) {
            this.f2074f = null;
        }
        int i = this.f2078j;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f2070b) {
            if (this.f2075g[i] == solverVariable.f2155d) {
                if (i == this.f2078j) {
                    this.f2078j = this.f2076h[i];
                } else {
                    int[] iArr = this.f2076h;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.m40869b(this.f2071c);
                }
                solverVariable.f2165n--;
                this.f2070b--;
                this.f2075g[i] = -1;
                if (this.f2080l) {
                    this.f2079k = i;
                }
                return this.f2077i[i];
            }
            i = this.f2076h[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public void mo40866a(float f) {
        int i = this.f2078j;
        for (int i2 = 0; i != -1 && i2 < this.f2070b; i2++) {
            float[] fArr = this.f2077i;
            fArr[i] = fArr[i] / f;
            i = this.f2076h[i];
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public SolverVariable mo40865a(int i) {
        int i2 = this.f2078j;
        for (int i3 = 0; i2 != -1 && i3 < this.f2070b; i3++) {
            if (i3 == i) {
                return this.f2072d.f2090d[this.f2075g[i2]];
            }
            i2 = this.f2076h[i2];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    /* renamed from: a */
    public final float mo40862a(SolverVariable solverVariable) {
        int i = this.f2078j;
        for (int i2 = 0; i != -1 && i2 < this.f2070b; i2++) {
            if (this.f2075g[i] == solverVariable.f2155d) {
                return this.f2077i[i];
            }
            i = this.f2076h[i];
        }
        return 0.0f;
    }
}
