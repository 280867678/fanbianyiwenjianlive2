package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.b;
import java.io.PrintStream;
import java.util.Arrays;

/* compiled from: SolverVariableValues.java */
/* loaded from: classes.dex */
public class i implements b.a {
    private static final boolean n = false;
    private static final boolean o = true;
    private static float p = 0.001f;

    /* renamed from: d  reason: collision with root package name */
    int[] f455d;
    int[] e;
    int[] f;
    float[] g;
    int[] h;
    int[] i;
    private final b l;
    protected final c m;

    /* renamed from: a  reason: collision with root package name */
    private final int f452a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f453b = 16;

    /* renamed from: c  reason: collision with root package name */
    private int f454c = 16;
    int j = 0;
    int k = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(b bVar, c cVar) {
        int i = this.f453b;
        this.f455d = new int[i];
        this.e = new int[i];
        this.f = new int[i];
        this.g = new float[i];
        this.h = new int[i];
        this.i = new int[i];
        this.l = bVar;
        this.m = cVar;
        clear();
    }

    private void d(SolverVariable solverVariable) {
        int i = solverVariable.f426c;
        int i2 = i % this.f454c;
        int[] iArr = this.f455d;
        int i3 = iArr[i2];
        if (i3 != -1) {
            if (this.f[i3] == i) {
                int[] iArr2 = this.e;
                iArr[i2] = iArr2[i3];
                iArr2[i3] = -1;
                return;
            }
            while (true) {
                int[] iArr3 = this.e;
                if (iArr3[i3] == -1 || this.f[iArr3[i3]] == i) {
                    break;
                }
                i3 = iArr3[i3];
            }
            int[] iArr4 = this.e;
            int i4 = iArr4[i3];
            if (i4 != -1 && this.f[i4] == i) {
                iArr4[i3] = iArr4[i4];
                iArr4[i4] = -1;
            }
        }
    }

    private int f() {
        for (int i = 0; i < this.f453b; i++) {
            if (this.f[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    private void g() {
        int i = this.f453b * 2;
        this.f = Arrays.copyOf(this.f, i);
        this.g = Arrays.copyOf(this.g, i);
        this.h = Arrays.copyOf(this.h, i);
        this.i = Arrays.copyOf(this.i, i);
        this.e = Arrays.copyOf(this.e, i);
        for (int i2 = this.f453b; i2 < i; i2++) {
            this.f[i2] = -1;
            this.e[i2] = -1;
        }
        this.f453b = i;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public SolverVariable a(int i) {
        int i2 = this.j;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.k;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.m.f440d[this.f[i3]];
            }
            i3 = this.i[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public int b() {
        return this.j;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public int c(SolverVariable solverVariable) {
        if (!(this.j == 0 || solverVariable == null)) {
            int i = solverVariable.f426c;
            int i2 = this.f455d[i % this.f454c];
            if (i2 == -1) {
                return -1;
            }
            if (this.f[i2] == i) {
                return i2;
            }
            while (true) {
                int[] iArr = this.e;
                if (iArr[i2] == -1 || this.f[iArr[i2]] == i) {
                    break;
                }
                i2 = iArr[i2];
            }
            int[] iArr2 = this.e;
            if (iArr2[i2] != -1 && this.f[iArr2[i2]] == i) {
                return iArr2[i2];
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void clear() {
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable a2 = a(i2);
            if (a2 != null) {
                a2.b(this.l);
            }
        }
        for (int i3 = 0; i3 < this.f453b; i3++) {
            this.f[i3] = -1;
            this.e[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f454c; i4++) {
            this.f455d[i4] = -1;
        }
        this.j = 0;
        this.k = -1;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public int e() {
        return 0;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable a2 = a(i2);
            if (a2 != null) {
                String str2 = str + a2 + " = " + b(i2) + " ";
                int c2 = c(a2);
                String str3 = str2 + "[p: ";
                String str4 = (this.h[c2] != -1 ? str3 + this.m.f440d[this.f[this.h[c2]]] : str3 + "none") + ", n: ";
                str = (this.i[c2] != -1 ? str4 + this.m.f440d[this.f[this.i[c2]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float b(int i) {
        int i2 = this.j;
        int i3 = this.k;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.g[i3];
            }
            i3 = this.i[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float a(SolverVariable solverVariable) {
        int c2 = c(solverVariable);
        if (c2 != -1) {
            return this.g[c2];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public boolean b(SolverVariable solverVariable) {
        return c(solverVariable) != -1;
    }

    private void a(SolverVariable solverVariable, int i) {
        int[] iArr;
        int i2 = solverVariable.f426c % this.f454c;
        int[] iArr2 = this.f455d;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.e;
                if (iArr[i3] == -1) {
                    break;
                }
                i3 = iArr[i3];
            }
            iArr[i3] = i;
        }
        this.e[i] = -1;
    }

    private void b(int i, SolverVariable solverVariable, float f) {
        int f2 = f();
        a(f2, solverVariable, f);
        if (i != -1) {
            this.h[f2] = i;
            int[] iArr = this.i;
            iArr[f2] = iArr[i];
            iArr[i] = f2;
        } else {
            this.h[f2] = -1;
            if (this.j > 0) {
                this.i[f2] = this.k;
                this.k = f2;
            } else {
                this.i[f2] = -1;
            }
        }
        int[] iArr2 = this.i;
        if (iArr2[f2] != -1) {
            this.h[iArr2[f2]] = f2;
        }
        a(solverVariable, f2);
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void c() {
        int i = this.j;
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
    public void d() {
        int i = this.j;
        int i2 = this.k;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.i[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    private void a() {
        for (int i = 0; i < this.f454c; i++) {
            if (this.f455d[i] != -1) {
                String str = hashCode() + " hash [" + i + "] => ";
                int i2 = this.f455d[i];
                boolean z = false;
                while (!z) {
                    str = str + " " + this.f[i2];
                    int[] iArr = this.e;
                    if (iArr[i2] != -1) {
                        i2 = iArr[i2];
                    } else {
                        z = true;
                    }
                }
                System.out.println(str);
            }
        }
    }

    private void a(int i, SolverVariable solverVariable, float f) {
        this.f[i] = solverVariable.f426c;
        this.g[i] = f;
        this.h[i] = -1;
        this.i[i] = -1;
        solverVariable.a(this.l);
        solverVariable.m++;
        this.j++;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void a(SolverVariable solverVariable, float f) {
        float f2 = p;
        if (f <= (-f2) || f >= f2) {
            if (this.j == 0) {
                a(0, solverVariable, f);
                a(solverVariable, 0);
                this.k = 0;
                return;
            }
            int c2 = c(solverVariable);
            if (c2 != -1) {
                this.g[c2] = f;
                return;
            }
            if (this.j + 1 >= this.f453b) {
                g();
            }
            int i = this.j;
            int i2 = this.k;
            int i3 = -1;
            for (int i4 = 0; i4 < i; i4++) {
                int[] iArr = this.f;
                int i5 = iArr[i2];
                int i6 = solverVariable.f426c;
                if (i5 == i6) {
                    this.g[i2] = f;
                    return;
                }
                if (iArr[i2] < i6) {
                    i3 = i2;
                }
                i2 = this.i[i2];
                if (i2 == -1) {
                    break;
                }
            }
            b(i3, solverVariable, f);
            return;
        }
        a(solverVariable, true);
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float a(SolverVariable solverVariable, boolean z) {
        int c2 = c(solverVariable);
        if (c2 == -1) {
            return 0.0f;
        }
        d(solverVariable);
        float f = this.g[c2];
        if (this.k == c2) {
            this.k = this.i[c2];
        }
        this.f[c2] = -1;
        int[] iArr = this.h;
        if (iArr[c2] != -1) {
            int[] iArr2 = this.i;
            iArr2[iArr[c2]] = iArr2[c2];
        }
        int[] iArr3 = this.i;
        if (iArr3[c2] != -1) {
            int[] iArr4 = this.h;
            iArr4[iArr3[c2]] = iArr4[c2];
        }
        this.j--;
        solverVariable.m--;
        if (z) {
            solverVariable.b(this.l);
        }
        return f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void a(SolverVariable solverVariable, float f, boolean z) {
        float f2 = p;
        if (f <= (-f2) || f >= f2) {
            int c2 = c(solverVariable);
            if (c2 == -1) {
                a(solverVariable, f);
                return;
            }
            float[] fArr = this.g;
            fArr[c2] = fArr[c2] + f;
            float f3 = fArr[c2];
            float f4 = p;
            if (f3 > (-f4) && fArr[c2] < f4) {
                fArr[c2] = 0.0f;
                a(solverVariable, z);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float a(b bVar, boolean z) {
        float a2 = a(bVar.f433a);
        a(bVar.f433a, z);
        i iVar = (i) bVar.e;
        int b2 = iVar.b();
        int i = iVar.k;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b2) {
            int[] iArr = iVar.f;
            if (iArr[i3] != -1) {
                a(this.m.f440d[iArr[i3]], iVar.g[i3] * a2, z);
                i2++;
            }
            i3++;
        }
        return a2;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void a(float f) {
        int i = this.j;
        int i2 = this.k;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] / f;
            i2 = this.i[i2];
            if (i2 == -1) {
                return;
            }
        }
    }
}
