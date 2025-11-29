package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.io.PrintStream;
import java.util.Arrays;

/* renamed from: androidx.constraintlayout.solver.a */
/* loaded from: classes.dex */
public class ArrayLinkedVariables implements ArrayRow.AbstractC0380a {

    /* renamed from: a */
    static final int f2729a = -1;

    /* renamed from: d */
    private static final boolean f2730d = false;

    /* renamed from: e */
    private static final boolean f2731e = false;

    /* renamed from: o */
    private static float f2732o = 0.001f;

    /* renamed from: c */
    protected final Cache f2734c;

    /* renamed from: f */
    private final ArrayRow f2735f;

    /* renamed from: i */
    private int[] f2738i;

    /* renamed from: j */
    private int[] f2739j;

    /* renamed from: k */
    private float[] f2740k;

    /* renamed from: b */
    int f2733b = 0;

    /* renamed from: g */
    private int f2736g = 8;

    /* renamed from: h */
    private SolverVariable f2737h = null;

    /* renamed from: l */
    private int f2741l = -1;

    /* renamed from: m */
    private int f2742m = -1;

    /* renamed from: n */
    private boolean f2743n = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayLinkedVariables(ArrayRow bVar, Cache cVar) {
        int i = this.f2736g;
        this.f2738i = new int[i];
        this.f2739j = new int[i];
        this.f2740k = new float[i];
        this.f2735f = bVar;
        this.f2734c = cVar;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public final void mo41333a(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            mo41330a(solverVariable, true);
            return;
        }
        int i = this.f2741l;
        if (i == -1) {
            this.f2741l = 0;
            float[] fArr = this.f2740k;
            int i2 = this.f2741l;
            fArr[i2] = f;
            this.f2738i[i2] = solverVariable.f2712k;
            this.f2739j[this.f2741l] = -1;
            solverVariable.f2722v++;
            solverVariable.m41457a(this.f2735f);
            this.f2733b++;
            if (!this.f2743n) {
                this.f2742m++;
                int i3 = this.f2742m;
                int[] iArr = this.f2738i;
                if (i3 >= iArr.length) {
                    this.f2743n = true;
                    this.f2742m = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.f2733b; i5++) {
            if (this.f2738i[i] == solverVariable.f2712k) {
                this.f2740k[i] = f;
                return;
            }
            if (this.f2738i[i] < solverVariable.f2712k) {
                i4 = i;
            }
            i = this.f2739j[i];
        }
        int i6 = this.f2742m;
        i6++;
        if (this.f2743n) {
            int[] iArr2 = this.f2738i;
            if (iArr2[i6] != -1) {
                i6 = iArr2.length;
            }
        }
        int[] iArr3 = this.f2738i;
        if (i6 >= iArr3.length && this.f2733b < iArr3.length) {
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f2738i;
                if (i7 >= iArr4.length) {
                    break;
                } else if (iArr4[i7] == -1) {
                    i6 = i7;
                    break;
                } else {
                    i7++;
                }
            }
        }
        int[] iArr5 = this.f2738i;
        if (i6 >= iArr5.length) {
            i6 = iArr5.length;
            this.f2736g *= 2;
            this.f2743n = false;
            this.f2742m = i6 - 1;
            this.f2740k = Arrays.copyOf(this.f2740k, this.f2736g);
            this.f2738i = Arrays.copyOf(this.f2738i, this.f2736g);
            this.f2739j = Arrays.copyOf(this.f2739j, this.f2736g);
        }
        this.f2738i[i6] = solverVariable.f2712k;
        this.f2740k[i6] = f;
        if (i4 != -1) {
            int[] iArr6 = this.f2739j;
            iArr6[i6] = iArr6[i4];
            iArr6[i4] = i6;
        } else {
            this.f2739j[i6] = this.f2741l;
            this.f2741l = i6;
        }
        solverVariable.f2722v++;
        solverVariable.m41457a(this.f2735f);
        this.f2733b++;
        if (!this.f2743n) {
            this.f2742m++;
        }
        if (this.f2733b >= this.f2738i.length) {
            this.f2743n = true;
        }
        int i8 = this.f2742m;
        int[] iArr7 = this.f2738i;
        if (i8 >= iArr7.length) {
            this.f2743n = true;
            this.f2742m = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public void mo41332a(SolverVariable solverVariable, float f, boolean z) {
        float f2 = f2732o;
        if (f <= (-f2) || f >= f2) {
            int i = this.f2741l;
            if (i == -1) {
                this.f2741l = 0;
                float[] fArr = this.f2740k;
                int i2 = this.f2741l;
                fArr[i2] = f;
                this.f2738i[i2] = solverVariable.f2712k;
                this.f2739j[this.f2741l] = -1;
                solverVariable.f2722v++;
                solverVariable.m41457a(this.f2735f);
                this.f2733b++;
                if (!this.f2743n) {
                    this.f2742m++;
                    int i3 = this.f2742m;
                    int[] iArr = this.f2738i;
                    if (i3 >= iArr.length) {
                        this.f2743n = true;
                        this.f2742m = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i != -1 && i5 < this.f2733b; i5++) {
                if (this.f2738i[i] == solverVariable.f2712k) {
                    float f3 = this.f2740k[i] + f;
                    float f4 = f2732o;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    this.f2740k[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.f2741l) {
                            this.f2741l = this.f2739j[i];
                        } else {
                            int[] iArr2 = this.f2739j;
                            iArr2[i4] = iArr2[i];
                        }
                        if (z) {
                            solverVariable.m41450b(this.f2735f);
                        }
                        if (this.f2743n) {
                            this.f2742m = i;
                        }
                        solverVariable.f2722v--;
                        this.f2733b--;
                        return;
                    }
                    return;
                }
                if (this.f2738i[i] < solverVariable.f2712k) {
                    i4 = i;
                }
                i = this.f2739j[i];
            }
            int i6 = this.f2742m;
            i6++;
            if (this.f2743n) {
                int[] iArr3 = this.f2738i;
                if (iArr3[i6] != -1) {
                    i6 = iArr3.length;
                }
            }
            int[] iArr4 = this.f2738i;
            if (i6 >= iArr4.length && this.f2733b < iArr4.length) {
                int i7 = 0;
                while (true) {
                    int[] iArr5 = this.f2738i;
                    if (i7 >= iArr5.length) {
                        break;
                    } else if (iArr5[i7] == -1) {
                        i6 = i7;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            int[] iArr6 = this.f2738i;
            if (i6 >= iArr6.length) {
                i6 = iArr6.length;
                this.f2736g *= 2;
                this.f2743n = false;
                this.f2742m = i6 - 1;
                this.f2740k = Arrays.copyOf(this.f2740k, this.f2736g);
                this.f2738i = Arrays.copyOf(this.f2738i, this.f2736g);
                this.f2739j = Arrays.copyOf(this.f2739j, this.f2736g);
            }
            this.f2738i[i6] = solverVariable.f2712k;
            this.f2740k[i6] = f;
            if (i4 != -1) {
                int[] iArr7 = this.f2739j;
                iArr7[i6] = iArr7[i4];
                iArr7[i4] = i6;
            } else {
                this.f2739j[i6] = this.f2741l;
                this.f2741l = i6;
            }
            solverVariable.f2722v++;
            solverVariable.m41457a(this.f2735f);
            this.f2733b++;
            if (!this.f2743n) {
                this.f2742m++;
            }
            int i8 = this.f2742m;
            int[] iArr8 = this.f2738i;
            if (i8 >= iArr8.length) {
                this.f2743n = true;
                this.f2742m = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public float mo41329a(ArrayRow bVar, boolean z) {
        float c = mo41324c(bVar.f2746a);
        mo41330a(bVar.f2746a, z);
        ArrayRow.AbstractC0380a aVar = bVar.f2750e;
        int e = aVar.mo41320e();
        for (int i = 0; i < e; i++) {
            SolverVariable d = aVar.mo41322d(i);
            mo41332a(d, aVar.mo41324c(d) * c, z);
        }
        return c;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public final float mo41330a(SolverVariable solverVariable, boolean z) {
        if (this.f2737h == solverVariable) {
            this.f2737h = null;
        }
        int i = this.f2741l;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f2733b) {
            if (this.f2738i[i] == solverVariable.f2712k) {
                if (i == this.f2741l) {
                    this.f2741l = this.f2739j[i];
                } else {
                    int[] iArr = this.f2739j;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.m41450b(this.f2735f);
                }
                solverVariable.f2722v--;
                this.f2733b--;
                this.f2738i[i] = -1;
                if (this.f2743n) {
                    this.f2742m = i;
                }
                return this.f2740k[i];
            }
            i = this.f2739j[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public final void mo41337a() {
        int i = this.f2741l;
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            SolverVariable solverVariable = this.f2734c.f2755d[this.f2738i[i]];
            if (solverVariable != null) {
                solverVariable.m41450b(this.f2735f);
            }
            i = this.f2739j[i];
        }
        this.f2741l = -1;
        this.f2742m = -1;
        this.f2743n = false;
        this.f2733b = 0;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public boolean mo41334a(SolverVariable solverVariable) {
        int i = this.f2741l;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            if (this.f2738i[i] == solverVariable.f2712k) {
                return true;
            }
            i = this.f2739j[i];
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: b */
    public int mo41326b(SolverVariable solverVariable) {
        int i = this.f2741l;
        if (i == -1) {
            return -1;
        }
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            if (this.f2738i[i] == solverVariable.f2712k) {
                return i;
            }
            i = this.f2739j[i];
        }
        return -1;
    }

    /* renamed from: b */
    boolean m41445b() {
        int i = this.f2741l;
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            if (this.f2740k[i] > 0.0f) {
                return true;
            }
            i = this.f2739j[i];
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: c */
    public void mo41325c() {
        int i = this.f2741l;
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            float[] fArr = this.f2740k;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f2739j[i];
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public void mo41336a(float f) {
        int i = this.f2741l;
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            float[] fArr = this.f2740k;
            fArr[i] = fArr[i] / f;
            i = this.f2739j[i];
        }
    }

    /* renamed from: d */
    public int m41442d() {
        return this.f2741l;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: e */
    public int mo41320e() {
        return this.f2733b;
    }

    /* renamed from: a */
    public final int m41446a(int i) {
        return this.f2738i[i];
    }

    /* renamed from: b */
    public final float m41444b(int i) {
        return this.f2740k[i];
    }

    /* renamed from: c */
    public final int m41443c(int i) {
        return this.f2739j[i];
    }

    /* renamed from: f */
    SolverVariable m41441f() {
        SolverVariable solverVariable = this.f2737h;
        if (solverVariable != null) {
            return solverVariable;
        }
        int i = this.f2741l;
        SolverVariable solverVariable2 = null;
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            if (this.f2740k[i] < 0.0f) {
                SolverVariable solverVariable3 = this.f2734c.f2755d[this.f2738i[i]];
                if (solverVariable2 == null || solverVariable2.f2714m < solverVariable3.f2714m) {
                    solverVariable2 = solverVariable3;
                }
            }
            i = this.f2739j[i];
        }
        return solverVariable2;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: d */
    public SolverVariable mo41322d(int i) {
        int i2 = this.f2741l;
        for (int i3 = 0; i2 != -1 && i3 < this.f2733b; i3++) {
            if (i3 == i) {
                return this.f2734c.f2755d[this.f2738i[i2]];
            }
            i2 = this.f2739j[i2];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: e */
    public float mo41319e(int i) {
        int i2 = this.f2741l;
        for (int i3 = 0; i2 != -1 && i3 < this.f2733b; i3++) {
            if (i3 == i) {
                return this.f2740k[i2];
            }
            i2 = this.f2739j[i2];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: c */
    public final float mo41324c(SolverVariable solverVariable) {
        int i = this.f2741l;
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            if (this.f2738i[i] == solverVariable.f2712k) {
                return this.f2740k[i];
            }
            i = this.f2739j[i];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: g */
    public int mo41317g() {
        return (this.f2738i.length * 4 * 3) + 0 + 36;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: h */
    public void mo41316h() {
        int i = this.f2733b;
        System.out.print("{ ");
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable d = mo41322d(i2);
            if (d != null) {
                PrintStream printStream = System.out;
                printStream.print(d + " = " + mo41319e(i2) + " ");
            }
        }
        System.out.println(" }");
    }

    public String toString() {
        String str = "";
        int i = this.f2741l;
        for (int i2 = 0; i != -1 && i2 < this.f2733b; i2++) {
            str = ((str + " -> ") + this.f2740k[i] + " : ") + this.f2734c.f2755d[this.f2738i[i]];
            i = this.f2739j[i];
        }
        return str;
    }
}
