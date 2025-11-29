package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.b;
import java.io.PrintStream;
import java.util.Arrays;

/* compiled from: ArrayLinkedVariables.java */
/* loaded from: classes.dex */
public class a implements b.a {
    private static final boolean l = false;
    static final int m = -1;
    private static final boolean n = false;
    private static float o = 0.001f;

    /* renamed from: b  reason: collision with root package name */
    private final b f430b;

    /* renamed from: c  reason: collision with root package name */
    protected final c f431c;
    private int[] f;
    private int[] g;
    private float[] h;

    /* renamed from: a  reason: collision with root package name */
    int f429a = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f432d = 8;
    private SolverVariable e = null;
    private int i = -1;
    private int j = -1;
    private boolean k = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar, c cVar) {
        int i = this.f432d;
        this.f = new int[i];
        this.g = new int[i];
        this.h = new float[i];
        this.f430b = bVar;
        this.f431c = cVar;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void a(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            a(solverVariable, true);
            return;
        }
        int i = this.i;
        if (i == -1) {
            this.i = 0;
            float[] fArr = this.h;
            int i2 = this.i;
            fArr[i2] = f;
            this.f[i2] = solverVariable.f426c;
            this.g[i2] = -1;
            solverVariable.m++;
            solverVariable.a(this.f430b);
            this.f429a++;
            if (!this.k) {
                this.j++;
                int i3 = this.j;
                int[] iArr = this.f;
                if (i3 >= iArr.length) {
                    this.k = true;
                    this.j = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.f429a; i5++) {
            int[] iArr2 = this.f;
            int i6 = iArr2[i];
            int i7 = solverVariable.f426c;
            if (i6 == i7) {
                this.h[i] = f;
                return;
            }
            if (iArr2[i] < i7) {
                i4 = i;
            }
            i = this.g[i];
        }
        int i8 = this.j;
        i8++;
        if (this.k) {
            int[] iArr3 = this.f;
            if (iArr3[i8] != -1) {
                i8 = iArr3.length;
            }
        }
        int[] iArr4 = this.f;
        if (i8 >= iArr4.length && this.f429a < iArr4.length) {
            int i9 = 0;
            while (true) {
                int[] iArr5 = this.f;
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
        int[] iArr6 = this.f;
        if (i8 >= iArr6.length) {
            i8 = iArr6.length;
            this.f432d *= 2;
            this.k = false;
            this.j = i8 - 1;
            this.h = Arrays.copyOf(this.h, this.f432d);
            this.f = Arrays.copyOf(this.f, this.f432d);
            this.g = Arrays.copyOf(this.g, this.f432d);
        }
        this.f[i8] = solverVariable.f426c;
        this.h[i8] = f;
        if (i4 != -1) {
            int[] iArr7 = this.g;
            iArr7[i8] = iArr7[i4];
            iArr7[i4] = i8;
        } else {
            this.g[i8] = this.i;
            this.i = i8;
        }
        solverVariable.m++;
        solverVariable.a(this.f430b);
        this.f429a++;
        if (!this.k) {
            this.j++;
        }
        if (this.f429a >= this.f.length) {
            this.k = true;
        }
        int i10 = this.j;
        int[] iArr8 = this.f;
        if (i10 >= iArr8.length) {
            this.k = true;
            this.j = iArr8.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public boolean b(SolverVariable solverVariable) {
        int i = this.i;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            if (this.f[i] == solverVariable.f426c) {
                return true;
            }
            i = this.g[i];
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public int c(SolverVariable solverVariable) {
        int i = this.i;
        if (i == -1) {
            return -1;
        }
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            if (this.f[i] == solverVariable.f426c) {
                return i;
            }
            i = this.g[i];
        }
        return -1;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void clear() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            SolverVariable solverVariable = this.f431c.f440d[this.f[i]];
            if (solverVariable != null) {
                solverVariable.b(this.f430b);
            }
            i = this.g[i];
        }
        this.i = -1;
        this.j = -1;
        this.k = false;
        this.f429a = 0;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void d() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            float[] fArr = this.h;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.g[i];
        }
    }

    public final float e(int i) {
        return this.h[i];
    }

    SolverVariable f() {
        SolverVariable solverVariable = this.e;
        if (solverVariable != null) {
            return solverVariable;
        }
        int i = this.i;
        SolverVariable solverVariable2 = null;
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            if (this.h[i] < 0.0f) {
                SolverVariable solverVariable3 = this.f431c.f440d[this.f[i]];
                if (solverVariable2 == null || solverVariable2.e < solverVariable3.e) {
                    solverVariable2 = solverVariable3;
                }
            }
            i = this.g[i];
        }
        return solverVariable2;
    }

    boolean g() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            if (this.h[i] > 0.0f) {
                return true;
            }
            i = this.g[i];
        }
        return false;
    }

    public String toString() {
        int i = this.i;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            str = ((str + " -> ") + this.h[i] + " : ") + this.f431c.f440d[this.f[i]];
            i = this.g[i];
        }
        return str;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public int e() {
        return (this.f.length * 4 * 3) + 0 + 36;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public int b() {
        return this.f429a;
    }

    public final int c(int i) {
        return this.f[i];
    }

    public final int d(int i) {
        return this.g[i];
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float b(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.f429a; i3++) {
            if (i3 == i) {
                return this.h[i2];
            }
            i2 = this.g[i2];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void c() {
        int i = this.f429a;
        System.out.print("{ ");
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable a2 = a(i2);
            if (a2 != null) {
                PrintStream printStream = System.out;
                printStream.print(a2 + " = " + b(i2) + " ");
            }
        }
        System.out.println(" }");
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void a(SolverVariable solverVariable, float f, boolean z) {
        float f2 = o;
        if (f <= (-f2) || f >= f2) {
            int i = this.i;
            if (i == -1) {
                this.i = 0;
                float[] fArr = this.h;
                int i2 = this.i;
                fArr[i2] = f;
                this.f[i2] = solverVariable.f426c;
                this.g[i2] = -1;
                solverVariable.m++;
                solverVariable.a(this.f430b);
                this.f429a++;
                if (!this.k) {
                    this.j++;
                    int i3 = this.j;
                    int[] iArr = this.f;
                    if (i3 >= iArr.length) {
                        this.k = true;
                        this.j = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i != -1 && i5 < this.f429a; i5++) {
                int[] iArr2 = this.f;
                int i6 = iArr2[i];
                int i7 = solverVariable.f426c;
                if (i6 == i7) {
                    float f3 = this.h[i] + f;
                    float f4 = o;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    this.h[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.i) {
                            this.i = this.g[i];
                        } else {
                            int[] iArr3 = this.g;
                            iArr3[i4] = iArr3[i];
                        }
                        if (z) {
                            solverVariable.b(this.f430b);
                        }
                        if (this.k) {
                            this.j = i;
                        }
                        solverVariable.m--;
                        this.f429a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i] < i7) {
                    i4 = i;
                }
                i = this.g[i];
            }
            int i8 = this.j;
            i8++;
            if (this.k) {
                int[] iArr4 = this.f;
                if (iArr4[i8] != -1) {
                    i8 = iArr4.length;
                }
            }
            int[] iArr5 = this.f;
            if (i8 >= iArr5.length && this.f429a < iArr5.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr6 = this.f;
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
            int[] iArr7 = this.f;
            if (i8 >= iArr7.length) {
                i8 = iArr7.length;
                this.f432d *= 2;
                this.k = false;
                this.j = i8 - 1;
                this.h = Arrays.copyOf(this.h, this.f432d);
                this.f = Arrays.copyOf(this.f, this.f432d);
                this.g = Arrays.copyOf(this.g, this.f432d);
            }
            this.f[i8] = solverVariable.f426c;
            this.h[i8] = f;
            if (i4 != -1) {
                int[] iArr8 = this.g;
                iArr8[i8] = iArr8[i4];
                iArr8[i4] = i8;
            } else {
                this.g[i8] = this.i;
                this.i = i8;
            }
            solverVariable.m++;
            solverVariable.a(this.f430b);
            this.f429a++;
            if (!this.k) {
                this.j++;
            }
            int i10 = this.j;
            int[] iArr9 = this.f;
            if (i10 >= iArr9.length) {
                this.k = true;
                this.j = iArr9.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float a(b bVar, boolean z) {
        float a2 = a(bVar.f433a);
        a(bVar.f433a, z);
        b.a aVar = bVar.e;
        int b2 = aVar.b();
        for (int i = 0; i < b2; i++) {
            SolverVariable a3 = aVar.a(i);
            a(a3, aVar.a(a3) * a2, z);
        }
        return a2;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float a(SolverVariable solverVariable, boolean z) {
        if (this.e == solverVariable) {
            this.e = null;
        }
        int i = this.i;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f429a) {
            if (this.f[i] == solverVariable.f426c) {
                if (i == this.i) {
                    this.i = this.g[i];
                } else {
                    int[] iArr = this.g;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.b(this.f430b);
                }
                solverVariable.m--;
                this.f429a--;
                this.f[i] = -1;
                if (this.k) {
                    this.j = i;
                }
                return this.h[i];
            }
            i = this.g[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void a(float f) {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            float[] fArr = this.h;
            fArr[i] = fArr[i] / f;
            i = this.g[i];
        }
    }

    public int a() {
        return this.i;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public SolverVariable a(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.f429a; i3++) {
            if (i3 == i) {
                return this.f431c.f440d[this.f[i2]];
            }
            i2 = this.g[i2];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float a(SolverVariable solverVariable) {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f429a; i2++) {
            if (this.f[i] == solverVariable.f426c) {
                return this.h[i];
            }
            i = this.g[i];
        }
        return 0.0f;
    }
}
