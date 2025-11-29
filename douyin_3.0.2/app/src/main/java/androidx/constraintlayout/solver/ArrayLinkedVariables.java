package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.SolverVariable;
import java.io.PrintStream;
import java.util.Arrays;

/* renamed from: androidx.constraintlayout.solver.a */
/* loaded from: classes.dex */
public class ArrayLinkedVariables {

    /* renamed from: b */
    private static final boolean f1938b = false;

    /* renamed from: c */
    private static final int f1939c = -1;

    /* renamed from: d */
    private static final boolean f1940d = false;

    /* renamed from: e */
    private final ArrayRow f1942e;

    /* renamed from: f */
    private final Cache f1943f;

    /* renamed from: i */
    private int[] f1946i;

    /* renamed from: j */
    private int[] f1947j;

    /* renamed from: k */
    private float[] f1948k;

    /* renamed from: a */
    int f1941a = 0;

    /* renamed from: g */
    private int f1944g = 8;

    /* renamed from: h */
    private SolverVariable f1945h = null;

    /* renamed from: l */
    private int f1949l = -1;

    /* renamed from: m */
    private int f1950m = -1;

    /* renamed from: n */
    private boolean f1951n = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayLinkedVariables(ArrayRow bVar, Cache cVar) {
        int i = this.f1944g;
        this.f1946i = new int[i];
        this.f1947j = new int[i];
        this.f1948k = new float[i];
        this.f1942e = bVar;
        this.f1943f = cVar;
    }

    /* renamed from: a */
    public final void m37149a(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            m37146a(solverVariable, true);
            return;
        }
        int i = this.f1949l;
        if (i == -1) {
            this.f1949l = 0;
            float[] fArr = this.f1948k;
            int i2 = this.f1949l;
            fArr[i2] = f;
            this.f1946i[i2] = solverVariable.f1926i;
            this.f1947j[this.f1949l] = -1;
            solverVariable.f1934r++;
            solverVariable.m37162a(this.f1942e);
            this.f1941a++;
            if (!this.f1951n) {
                this.f1950m++;
                int i3 = this.f1950m;
                int[] iArr = this.f1946i;
                if (i3 >= iArr.length) {
                    this.f1951n = true;
                    this.f1950m = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.f1941a; i5++) {
            if (this.f1946i[i] == solverVariable.f1926i) {
                this.f1948k[i] = f;
                return;
            }
            if (this.f1946i[i] < solverVariable.f1926i) {
                i4 = i;
            }
            i = this.f1947j[i];
        }
        int i6 = this.f1950m;
        i6++;
        if (this.f1951n) {
            int[] iArr2 = this.f1946i;
            if (iArr2[i6] != -1) {
                i6 = iArr2.length;
            }
        }
        int[] iArr3 = this.f1946i;
        if (i6 >= iArr3.length && this.f1941a < iArr3.length) {
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f1946i;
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
        int[] iArr5 = this.f1946i;
        if (i6 >= iArr5.length) {
            i6 = iArr5.length;
            this.f1944g *= 2;
            this.f1951n = false;
            this.f1950m = i6 - 1;
            this.f1948k = Arrays.copyOf(this.f1948k, this.f1944g);
            this.f1946i = Arrays.copyOf(this.f1946i, this.f1944g);
            this.f1947j = Arrays.copyOf(this.f1947j, this.f1944g);
        }
        this.f1946i[i6] = solverVariable.f1926i;
        this.f1948k[i6] = f;
        if (i4 != -1) {
            int[] iArr6 = this.f1947j;
            iArr6[i6] = iArr6[i4];
            iArr6[i4] = i6;
        } else {
            this.f1947j[i6] = this.f1949l;
            this.f1949l = i6;
        }
        solverVariable.f1934r++;
        solverVariable.m37162a(this.f1942e);
        this.f1941a++;
        if (!this.f1951n) {
            this.f1950m++;
        }
        if (this.f1941a >= this.f1946i.length) {
            this.f1951n = true;
        }
        int i8 = this.f1950m;
        int[] iArr7 = this.f1946i;
        if (i8 >= iArr7.length) {
            this.f1951n = true;
            this.f1950m = iArr7.length - 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m37148a(SolverVariable solverVariable, float f, boolean z) {
        if (f != 0.0f) {
            int i = this.f1949l;
            if (i == -1) {
                this.f1949l = 0;
                float[] fArr = this.f1948k;
                int i2 = this.f1949l;
                fArr[i2] = f;
                this.f1946i[i2] = solverVariable.f1926i;
                this.f1947j[this.f1949l] = -1;
                solverVariable.f1934r++;
                solverVariable.m37162a(this.f1942e);
                this.f1941a++;
                if (!this.f1951n) {
                    this.f1950m++;
                    int i3 = this.f1950m;
                    int[] iArr = this.f1946i;
                    if (i3 >= iArr.length) {
                        this.f1951n = true;
                        this.f1950m = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i != -1 && i5 < this.f1941a; i5++) {
                if (this.f1946i[i] == solverVariable.f1926i) {
                    float[] fArr2 = this.f1948k;
                    fArr2[i] = fArr2[i] + f;
                    if (fArr2[i] == 0.0f) {
                        if (i == this.f1949l) {
                            this.f1949l = this.f1947j[i];
                        } else {
                            int[] iArr2 = this.f1947j;
                            iArr2[i4] = iArr2[i];
                        }
                        if (z) {
                            solverVariable.m37158b(this.f1942e);
                        }
                        if (this.f1951n) {
                            this.f1950m = i;
                        }
                        solverVariable.f1934r--;
                        this.f1941a--;
                        return;
                    }
                    return;
                }
                if (this.f1946i[i] < solverVariable.f1926i) {
                    i4 = i;
                }
                i = this.f1947j[i];
            }
            int i6 = this.f1950m;
            i6++;
            if (this.f1951n) {
                int[] iArr3 = this.f1946i;
                if (iArr3[i6] != -1) {
                    i6 = iArr3.length;
                }
            }
            int[] iArr4 = this.f1946i;
            if (i6 >= iArr4.length && this.f1941a < iArr4.length) {
                int i7 = 0;
                while (true) {
                    int[] iArr5 = this.f1946i;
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
            int[] iArr6 = this.f1946i;
            if (i6 >= iArr6.length) {
                i6 = iArr6.length;
                this.f1944g *= 2;
                this.f1951n = false;
                this.f1950m = i6 - 1;
                this.f1948k = Arrays.copyOf(this.f1948k, this.f1944g);
                this.f1946i = Arrays.copyOf(this.f1946i, this.f1944g);
                this.f1947j = Arrays.copyOf(this.f1947j, this.f1944g);
            }
            this.f1946i[i6] = solverVariable.f1926i;
            this.f1948k[i6] = f;
            if (i4 != -1) {
                int[] iArr7 = this.f1947j;
                iArr7[i6] = iArr7[i4];
                iArr7[i4] = i6;
            } else {
                this.f1947j[i6] = this.f1949l;
                this.f1949l = i6;
            }
            solverVariable.f1934r++;
            solverVariable.m37162a(this.f1942e);
            this.f1941a++;
            if (!this.f1951n) {
                this.f1950m++;
            }
            int i8 = this.f1950m;
            int[] iArr8 = this.f1946i;
            if (i8 >= iArr8.length) {
                this.f1951n = true;
                this.f1950m = iArr8.length - 1;
            }
        }
    }

    /* renamed from: a */
    public final float m37146a(SolverVariable solverVariable, boolean z) {
        if (this.f1945h == solverVariable) {
            this.f1945h = null;
        }
        int i = this.f1949l;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f1941a) {
            if (this.f1946i[i] == solverVariable.f1926i) {
                if (i == this.f1949l) {
                    this.f1949l = this.f1947j[i];
                } else {
                    int[] iArr = this.f1947j;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.m37158b(this.f1942e);
                }
                solverVariable.f1934r--;
                this.f1941a--;
                this.f1946i[i] = -1;
                if (this.f1951n) {
                    this.f1950m = i;
                }
                return this.f1948k[i];
            }
            i = this.f1947j[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    /* renamed from: a */
    public final void m37153a() {
        int i = this.f1949l;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            SolverVariable solverVariable = this.f1943f.f1961c[this.f1946i[i]];
            if (solverVariable != null) {
                solverVariable.m37158b(this.f1942e);
            }
            i = this.f1947j[i];
        }
        this.f1949l = -1;
        this.f1950m = -1;
        this.f1951n = false;
        this.f1941a = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m37150a(SolverVariable solverVariable) {
        int i = this.f1949l;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            if (this.f1946i[i] == solverVariable.f1926i) {
                return true;
            }
            i = this.f1947j[i];
        }
        return false;
    }

    /* renamed from: b */
    boolean m37141b() {
        int i = this.f1949l;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            if (this.f1948k[i] > 0.0f) {
                return true;
            }
            i = this.f1947j[i];
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m37138c() {
        int i = this.f1949l;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            float[] fArr = this.f1948k;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f1947j[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37152a(float f) {
        int i = this.f1949l;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            float[] fArr = this.f1948k;
            fArr[i] = fArr[i] / f;
            i = this.f1947j[i];
        }
    }

    /* renamed from: a */
    private boolean m37147a(SolverVariable solverVariable, LinearSystem eVar) {
        return solverVariable.f1934r <= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public SolverVariable m37143a(LinearSystem eVar) {
        int i = this.f1949l;
        SolverVariable solverVariable = null;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        boolean z = false;
        float f2 = 0.0f;
        boolean z2 = false;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            float f3 = this.f1948k[i];
            SolverVariable solverVariable3 = this.f1943f.f1961c[this.f1946i[i]];
            if (f3 < 0.0f) {
                if (f3 > -0.001f) {
                    this.f1948k[i] = 0.0f;
                    solverVariable3.m37158b(this.f1942e);
                    f3 = 0.0f;
                }
            } else if (f3 < 0.001f) {
                this.f1948k[i] = 0.0f;
                solverVariable3.m37158b(this.f1942e);
                f3 = 0.0f;
            }
            if (f3 != 0.0f) {
                if (solverVariable3.f1931o == SolverVariable.Type.UNRESTRICTED) {
                    if (solverVariable2 == null) {
                        z = m37147a(solverVariable3, eVar);
                        f = f3;
                        solverVariable2 = solverVariable3;
                    } else if (f > f3) {
                        z = m37147a(solverVariable3, eVar);
                        f = f3;
                        solverVariable2 = solverVariable3;
                    } else if (!z && m37147a(solverVariable3, eVar)) {
                        f = f3;
                        solverVariable2 = solverVariable3;
                        z = true;
                    }
                } else if (solverVariable2 == null && f3 < 0.0f) {
                    if (solverVariable == null) {
                        z2 = m37147a(solverVariable3, eVar);
                        f2 = f3;
                        solverVariable = solverVariable3;
                    } else if (f2 > f3) {
                        z2 = m37147a(solverVariable3, eVar);
                        f2 = f3;
                        solverVariable = solverVariable3;
                    } else if (!z2 && m37147a(solverVariable3, eVar)) {
                        f2 = f3;
                        solverVariable = solverVariable3;
                        z2 = true;
                    }
                }
            }
            i = this.f1947j[i];
        }
        return solverVariable2 != null ? solverVariable2 : solverVariable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m37145a(ArrayRow bVar, ArrayRow bVar2, boolean z) {
        int i = this.f1949l;
        int i2 = 0;
        while (i != -1 && i2 < this.f1941a) {
            if (this.f1946i[i] == bVar2.f1954a.f1926i) {
                float f = this.f1948k[i];
                m37146a(bVar2.f1954a, z);
                ArrayLinkedVariables aVar = bVar2.f1957d;
                int i3 = aVar.f1949l;
                for (int i4 = 0; i3 != -1 && i4 < aVar.f1941a; i4++) {
                    m37148a(this.f1943f.f1961c[aVar.f1946i[i3]], aVar.f1948k[i3] * f, z);
                    i3 = aVar.f1947j[i3];
                }
                bVar.f1955b += bVar2.f1955b * f;
                if (z) {
                    bVar2.f1954a.m37158b(bVar);
                }
                i = this.f1949l;
                i2 = 0;
            } else {
                i = this.f1947j[i];
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37144a(ArrayRow bVar, ArrayRow[] bVarArr) {
        int i = this.f1949l;
        int i2 = 0;
        while (i != -1 && i2 < this.f1941a) {
            SolverVariable solverVariable = this.f1943f.f1961c[this.f1946i[i]];
            if (solverVariable.f1927j != -1) {
                float f = this.f1948k[i];
                m37146a(solverVariable, true);
                ArrayRow bVar2 = bVarArr[solverVariable.f1927j];
                if (!bVar2.f1958e) {
                    ArrayLinkedVariables aVar = bVar2.f1957d;
                    int i3 = aVar.f1949l;
                    for (int i4 = 0; i3 != -1 && i4 < aVar.f1941a; i4++) {
                        m37148a(this.f1943f.f1961c[aVar.f1946i[i3]], aVar.f1948k[i3] * f, true);
                        i3 = aVar.f1947j[i3];
                    }
                }
                bVar.f1955b += bVar2.f1955b * f;
                bVar2.f1954a.m37158b(bVar);
                i = this.f1949l;
                i2 = 0;
            } else {
                i = this.f1947j[i];
                i2++;
            }
        }
    }

    /* renamed from: d */
    SolverVariable m37137d() {
        SolverVariable solverVariable = this.f1945h;
        if (solverVariable != null) {
            return solverVariable;
        }
        int i = this.f1949l;
        SolverVariable solverVariable2 = null;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            if (this.f1948k[i] < 0.0f) {
                SolverVariable solverVariable3 = this.f1943f.f1961c[this.f1946i[i]];
                if (solverVariable2 == null || solverVariable2.f1928k < solverVariable3.f1928k) {
                    solverVariable2 = solverVariable3;
                }
            }
            i = this.f1947j[i];
        }
        return solverVariable2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public SolverVariable m37142a(boolean[] zArr, SolverVariable solverVariable) {
        int i = this.f1949l;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            if (this.f1948k[i] < 0.0f) {
                SolverVariable solverVariable3 = this.f1943f.f1961c[this.f1946i[i]];
                if ((zArr == null || !zArr[solverVariable3.f1926i]) && solverVariable3 != solverVariable && (solverVariable3.f1931o == SolverVariable.Type.SLACK || solverVariable3.f1931o == SolverVariable.Type.ERROR)) {
                    float f2 = this.f1948k[i];
                    if (f2 < f) {
                        solverVariable2 = solverVariable3;
                        f = f2;
                    }
                }
            }
            i = this.f1947j[i];
        }
        return solverVariable2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final SolverVariable m37151a(int i) {
        int i2 = this.f1949l;
        for (int i3 = 0; i2 != -1 && i3 < this.f1941a; i3++) {
            if (i3 == i) {
                return this.f1943f.f1961c[this.f1946i[i2]];
            }
            i2 = this.f1947j[i2];
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final float m37140b(int i) {
        int i2 = this.f1949l;
        for (int i3 = 0; i2 != -1 && i3 < this.f1941a; i3++) {
            if (i3 == i) {
                return this.f1948k[i2];
            }
            i2 = this.f1947j[i2];
        }
        return 0.0f;
    }

    /* renamed from: b */
    public final float m37139b(SolverVariable solverVariable) {
        int i = this.f1949l;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            if (this.f1946i[i] == solverVariable.f1926i) {
                return this.f1948k[i];
            }
            i = this.f1947j[i];
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m37136e() {
        return (this.f1946i.length * 4 * 3) + 0 + 36;
    }

    /* renamed from: f */
    public void m37135f() {
        int i = this.f1941a;
        System.out.print("{ ");
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable a = m37151a(i2);
            if (a != null) {
                PrintStream printStream = System.out;
                printStream.print(a + " = " + m37140b(i2) + " ");
            }
        }
        System.out.println(" }");
    }

    public String toString() {
        String str = "";
        int i = this.f1949l;
        for (int i2 = 0; i != -1 && i2 < this.f1941a; i2++) {
            str = ((str + " -> ") + this.f1948k[i] + " : ") + this.f1943f.f1961c[this.f1946i[i]];
            i = this.f1947j[i];
        }
        return str;
    }
}
