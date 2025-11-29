package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.io.PrintStream;
import java.util.Arrays;

/* renamed from: androidx.constraintlayout.solver.i */
/* loaded from: classes.dex */
public class SolverVariableValues implements ArrayRow.AbstractC0380a {

    /* renamed from: j */
    private static final boolean f2847j = false;

    /* renamed from: k */
    private static final boolean f2848k = true;

    /* renamed from: l */
    private static float f2849l = 0.001f;

    /* renamed from: a */
    int[] f2850a;

    /* renamed from: b */
    int[] f2851b;

    /* renamed from: c */
    int[] f2852c;

    /* renamed from: d */
    float[] f2853d;

    /* renamed from: e */
    int[] f2854e;

    /* renamed from: f */
    int[] f2855f;

    /* renamed from: i */
    protected final Cache f2858i;

    /* renamed from: p */
    private final ArrayRow f2862p;

    /* renamed from: m */
    private final int f2859m = -1;

    /* renamed from: n */
    private int f2860n = 16;

    /* renamed from: o */
    private int f2861o = 16;

    /* renamed from: g */
    int f2856g = 0;

    /* renamed from: h */
    int f2857h = -1;

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: g */
    public int mo41317g() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SolverVariableValues(ArrayRow bVar, Cache cVar) {
        int i = this.f2860n;
        this.f2850a = new int[i];
        this.f2851b = new int[i];
        this.f2852c = new int[i];
        this.f2853d = new float[i];
        this.f2854e = new int[i];
        this.f2855f = new int[i];
        this.f2862p = bVar;
        this.f2858i = cVar;
        mo41337a();
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: e */
    public int mo41320e() {
        return this.f2856g;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: d */
    public SolverVariable mo41322d(int i) {
        int i2 = this.f2856g;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.f2857h;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.f2858i.f2755d[this.f2852c[i3]];
            }
            i3 = this.f2855f[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: e */
    public float mo41319e(int i) {
        int i2 = this.f2856g;
        int i3 = this.f2857h;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f2853d[i3];
            }
            i3 = this.f2855f[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public boolean mo41334a(SolverVariable solverVariable) {
        return mo41326b(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: b */
    public int mo41326b(SolverVariable solverVariable) {
        if (this.f2856g == 0 || solverVariable == null) {
            return -1;
        }
        int i = solverVariable.f2712k;
        int i2 = this.f2850a[i % this.f2861o];
        if (i2 == -1) {
            return -1;
        }
        if (this.f2852c[i2] == i) {
            return i2;
        }
        while (true) {
            int[] iArr = this.f2851b;
            if (iArr[i2] == -1 || this.f2852c[iArr[i2]] == i) {
                break;
            }
            i2 = iArr[i2];
        }
        int[] iArr2 = this.f2851b;
        if (iArr2[i2] != -1 && this.f2852c[iArr2[i2]] == i) {
            return iArr2[i2];
        }
        return -1;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: c */
    public float mo41324c(SolverVariable solverVariable) {
        int b = mo41326b(solverVariable);
        if (b != -1) {
            return this.f2853d[b];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: h */
    public void mo41316h() {
        int i = this.f2856g;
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
        String str = hashCode() + " { ";
        int i = this.f2856g;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable d = mo41322d(i2);
            if (d != null) {
                String str2 = str + d + " = " + mo41319e(i2) + " ";
                int b = mo41326b(d);
                String str3 = str2 + "[p: ";
                String str4 = (this.f2854e[b] != -1 ? str3 + this.f2858i.f2755d[this.f2852c[this.f2854e[b]]] : str3 + "none") + ", n: ";
                str = (this.f2855f[b] != -1 ? str4 + this.f2858i.f2755d[this.f2852c[this.f2855f[b]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public void mo41337a() {
        int i = this.f2856g;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable d = mo41322d(i2);
            if (d != null) {
                d.m41450b(this.f2862p);
            }
        }
        for (int i3 = 0; i3 < this.f2860n; i3++) {
            this.f2852c[i3] = -1;
            this.f2851b[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f2861o; i4++) {
            this.f2850a[i4] = -1;
        }
        this.f2856g = 0;
        this.f2857h = -1;
    }

    /* renamed from: b */
    private void m41328b() {
        int i = this.f2860n * 2;
        this.f2852c = Arrays.copyOf(this.f2852c, i);
        this.f2853d = Arrays.copyOf(this.f2853d, i);
        this.f2854e = Arrays.copyOf(this.f2854e, i);
        this.f2855f = Arrays.copyOf(this.f2855f, i);
        this.f2851b = Arrays.copyOf(this.f2851b, i);
        for (int i2 = this.f2860n; i2 < i; i2++) {
            this.f2852c[i2] = -1;
            this.f2851b[i2] = -1;
        }
        this.f2860n = i;
    }

    /* renamed from: a */
    private void m41331a(SolverVariable solverVariable, int i) {
        int[] iArr;
        int i2 = solverVariable.f2712k % this.f2861o;
        int[] iArr2 = this.f2850a;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f2851b;
                if (iArr[i3] == -1) {
                    break;
                }
                i3 = iArr[i3];
            }
            iArr[i3] = i;
        }
        this.f2851b[i] = -1;
    }

    /* renamed from: d */
    private void m41323d() {
        for (int i = 0; i < this.f2861o; i++) {
            if (this.f2850a[i] != -1) {
                String str = hashCode() + " hash [" + i + "] => ";
                int i2 = this.f2850a[i];
                boolean z = false;
                while (!z) {
                    str = str + " " + this.f2852c[i2];
                    int[] iArr = this.f2851b;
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

    /* renamed from: d */
    private void m41321d(SolverVariable solverVariable) {
        int i = solverVariable.f2712k % this.f2861o;
        int i2 = this.f2850a[i];
        if (i2 != -1) {
            int i3 = solverVariable.f2712k;
            if (this.f2852c[i2] == i3) {
                int[] iArr = this.f2850a;
                int[] iArr2 = this.f2851b;
                iArr[i] = iArr2[i2];
                iArr2[i2] = -1;
                return;
            }
            while (true) {
                int[] iArr3 = this.f2851b;
                if (iArr3[i2] == -1 || this.f2852c[iArr3[i2]] == i3) {
                    break;
                }
                i2 = iArr3[i2];
            }
            int[] iArr4 = this.f2851b;
            int i4 = iArr4[i2];
            if (i4 != -1 && this.f2852c[i4] == i3) {
                iArr4[i2] = iArr4[i4];
                iArr4[i4] = -1;
            }
        }
    }

    /* renamed from: a */
    private void m41335a(int i, SolverVariable solverVariable, float f) {
        this.f2852c[i] = solverVariable.f2712k;
        this.f2853d[i] = f;
        this.f2854e[i] = -1;
        this.f2855f[i] = -1;
        solverVariable.m41457a(this.f2862p);
        solverVariable.f2722v++;
        this.f2856g++;
    }

    /* renamed from: f */
    private int m41318f() {
        for (int i = 0; i < this.f2860n; i++) {
            if (this.f2852c[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: b */
    private void m41327b(int i, SolverVariable solverVariable, float f) {
        int f2 = m41318f();
        m41335a(f2, solverVariable, f);
        if (i != -1) {
            this.f2854e[f2] = i;
            int[] iArr = this.f2855f;
            iArr[f2] = iArr[i];
            iArr[i] = f2;
        } else {
            this.f2854e[f2] = -1;
            if (this.f2856g > 0) {
                this.f2855f[f2] = this.f2857h;
                this.f2857h = f2;
            } else {
                this.f2855f[f2] = -1;
            }
        }
        int[] iArr2 = this.f2855f;
        if (iArr2[f2] != -1) {
            this.f2854e[iArr2[f2]] = f2;
        }
        m41331a(solverVariable, f2);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public void mo41333a(SolverVariable solverVariable, float f) {
        float f2 = f2849l;
        if (f <= (-f2) || f >= f2) {
            if (this.f2856g == 0) {
                m41335a(0, solverVariable, f);
                m41331a(solverVariable, 0);
                this.f2857h = 0;
                return;
            }
            int b = mo41326b(solverVariable);
            if (b != -1) {
                this.f2853d[b] = f;
                return;
            }
            if (this.f2856g + 1 >= this.f2860n) {
                m41328b();
            }
            int i = this.f2856g;
            int i2 = this.f2857h;
            int i3 = -1;
            for (int i4 = 0; i4 < i; i4++) {
                if (this.f2852c[i2] == solverVariable.f2712k) {
                    this.f2853d[i2] = f;
                    return;
                }
                if (this.f2852c[i2] < solverVariable.f2712k) {
                    i3 = i2;
                }
                i2 = this.f2855f[i2];
                if (i2 == -1) {
                    break;
                }
            }
            m41327b(i3, solverVariable, f);
            return;
        }
        mo41330a(solverVariable, true);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public float mo41330a(SolverVariable solverVariable, boolean z) {
        int b = mo41326b(solverVariable);
        if (b == -1) {
            return 0.0f;
        }
        m41321d(solverVariable);
        float f = this.f2853d[b];
        if (this.f2857h == b) {
            this.f2857h = this.f2855f[b];
        }
        this.f2852c[b] = -1;
        int[] iArr = this.f2854e;
        if (iArr[b] != -1) {
            int[] iArr2 = this.f2855f;
            iArr2[iArr[b]] = iArr2[b];
        }
        int[] iArr3 = this.f2855f;
        if (iArr3[b] != -1) {
            int[] iArr4 = this.f2854e;
            iArr4[iArr3[b]] = iArr4[b];
        }
        this.f2856g--;
        solverVariable.f2722v--;
        if (z) {
            solverVariable.m41450b(this.f2862p);
        }
        return f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public void mo41332a(SolverVariable solverVariable, float f, boolean z) {
        float f2 = f2849l;
        if (f <= (-f2) || f >= f2) {
            int b = mo41326b(solverVariable);
            if (b == -1) {
                mo41333a(solverVariable, f);
                return;
            }
            float[] fArr = this.f2853d;
            fArr[b] = fArr[b] + f;
            float f3 = fArr[b];
            float f4 = f2849l;
            if (f3 > (-f4) && fArr[b] < f4) {
                fArr[b] = 0.0f;
                mo41330a(solverVariable, z);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public float mo41329a(ArrayRow bVar, boolean z) {
        float c = mo41324c(bVar.f2746a);
        mo41330a(bVar.f2746a, z);
        SolverVariableValues iVar = (SolverVariableValues) bVar.f2750e;
        int e = iVar.mo41320e();
        int i = iVar.f2857h;
        int i2 = 0;
        int i3 = 0;
        while (i2 < e) {
            if (iVar.f2852c[i3] != -1) {
                mo41332a(this.f2858i.f2755d[iVar.f2852c[i3]], iVar.f2853d[i3] * c, z);
                i2++;
            }
            i3++;
        }
        return c;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: c */
    public void mo41325c() {
        int i = this.f2856g;
        int i2 = this.f2857h;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f2853d;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f2855f[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.AbstractC0380a
    /* renamed from: a */
    public void mo41336a(float f) {
        int i = this.f2856g;
        int i2 = this.f2857h;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f2853d;
            fArr[i2] = fArr[i2] / f;
            i2 = this.f2855f[i2];
            if (i2 == -1) {
                return;
            }
        }
    }
}
