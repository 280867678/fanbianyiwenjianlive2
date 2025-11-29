package android.support.constraint.solver;

import android.support.constraint.solver.SolverVariable;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.PrintStream;
import java.util.Arrays;

/* renamed from: android.support.constraint.solver.a */
/* loaded from: classes2.dex */
public class C0271a {

    /* renamed from: b */
    private static final boolean f624b = false;

    /* renamed from: c */
    private static final int f625c = -1;

    /* renamed from: d */
    private static final boolean f626d = false;

    /* renamed from: e */
    private final C0272b f628e;

    /* renamed from: f */
    private final C0273c f629f;

    /* renamed from: i */
    private int[] f632i;

    /* renamed from: j */
    private int[] f633j;

    /* renamed from: k */
    private float[] f634k;

    /* renamed from: a */
    int f627a = 0;

    /* renamed from: g */
    private int f630g = 8;

    /* renamed from: h */
    private SolverVariable f631h = null;

    /* renamed from: l */
    private int f635l = -1;

    /* renamed from: m */
    private int f636m = -1;

    /* renamed from: n */
    private boolean f637n = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0271a(C0272b bVar, C0273c cVar) {
        int i = this.f630g;
        this.f632i = new int[i];
        this.f633j = new int[i];
        this.f634k = new float[i];
        this.f628e = bVar;
        this.f629f = cVar;
    }

    /* renamed from: a */
    public final void m72075a(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            m72072a(solverVariable, true);
            return;
        }
        int i = this.f635l;
        if (i == -1) {
            this.f635l = 0;
            float[] fArr = this.f634k;
            int i2 = this.f635l;
            fArr[i2] = f;
            this.f632i[i2] = solverVariable.f612i;
            this.f633j[this.f635l] = -1;
            solverVariable.f620r++;
            solverVariable.m72088a(this.f628e);
            this.f627a++;
            if (!this.f637n) {
                this.f636m++;
                int i3 = this.f636m;
                int[] iArr = this.f632i;
                if (i3 >= iArr.length) {
                    this.f637n = true;
                    this.f636m = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.f627a; i5++) {
            if (this.f632i[i] == solverVariable.f612i) {
                this.f634k[i] = f;
                return;
            }
            if (this.f632i[i] < solverVariable.f612i) {
                i4 = i;
            }
            i = this.f633j[i];
        }
        int i6 = this.f636m;
        i6++;
        if (this.f637n) {
            int[] iArr2 = this.f632i;
            if (iArr2[i6] != -1) {
                i6 = iArr2.length;
            }
        }
        int[] iArr3 = this.f632i;
        if (i6 >= iArr3.length && this.f627a < iArr3.length) {
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f632i;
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
        int[] iArr5 = this.f632i;
        if (i6 >= iArr5.length) {
            i6 = iArr5.length;
            this.f630g *= 2;
            this.f637n = false;
            this.f636m = i6 - 1;
            this.f634k = Arrays.copyOf(this.f634k, this.f630g);
            this.f632i = Arrays.copyOf(this.f632i, this.f630g);
            this.f633j = Arrays.copyOf(this.f633j, this.f630g);
        }
        this.f632i[i6] = solverVariable.f612i;
        this.f634k[i6] = f;
        if (i4 != -1) {
            int[] iArr6 = this.f633j;
            iArr6[i6] = iArr6[i4];
            iArr6[i4] = i6;
        } else {
            this.f633j[i6] = this.f635l;
            this.f635l = i6;
        }
        solverVariable.f620r++;
        solverVariable.m72088a(this.f628e);
        this.f627a++;
        if (!this.f637n) {
            this.f636m++;
        }
        if (this.f627a >= this.f632i.length) {
            this.f637n = true;
        }
        int i8 = this.f636m;
        int[] iArr7 = this.f632i;
        if (i8 >= iArr7.length) {
            this.f637n = true;
            this.f636m = iArr7.length - 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m72074a(SolverVariable solverVariable, float f, boolean z) {
        if (f != 0.0f) {
            int i = this.f635l;
            if (i == -1) {
                this.f635l = 0;
                float[] fArr = this.f634k;
                int i2 = this.f635l;
                fArr[i2] = f;
                this.f632i[i2] = solverVariable.f612i;
                this.f633j[this.f635l] = -1;
                solverVariable.f620r++;
                solverVariable.m72088a(this.f628e);
                this.f627a++;
                if (!this.f637n) {
                    this.f636m++;
                    int i3 = this.f636m;
                    int[] iArr = this.f632i;
                    if (i3 >= iArr.length) {
                        this.f637n = true;
                        this.f636m = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i != -1 && i5 < this.f627a; i5++) {
                if (this.f632i[i] == solverVariable.f612i) {
                    float[] fArr2 = this.f634k;
                    fArr2[i] = fArr2[i] + f;
                    if (fArr2[i] == 0.0f) {
                        if (i == this.f635l) {
                            this.f635l = this.f633j[i];
                        } else {
                            int[] iArr2 = this.f633j;
                            iArr2[i4] = iArr2[i];
                        }
                        if (z) {
                            solverVariable.m72084b(this.f628e);
                        }
                        if (this.f637n) {
                            this.f636m = i;
                        }
                        solverVariable.f620r--;
                        this.f627a--;
                        return;
                    }
                    return;
                }
                if (this.f632i[i] < solverVariable.f612i) {
                    i4 = i;
                }
                i = this.f633j[i];
            }
            int i6 = this.f636m;
            i6++;
            if (this.f637n) {
                int[] iArr3 = this.f632i;
                if (iArr3[i6] != -1) {
                    i6 = iArr3.length;
                }
            }
            int[] iArr4 = this.f632i;
            if (i6 >= iArr4.length && this.f627a < iArr4.length) {
                int i7 = 0;
                while (true) {
                    int[] iArr5 = this.f632i;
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
            int[] iArr6 = this.f632i;
            if (i6 >= iArr6.length) {
                i6 = iArr6.length;
                this.f630g *= 2;
                this.f637n = false;
                this.f636m = i6 - 1;
                this.f634k = Arrays.copyOf(this.f634k, this.f630g);
                this.f632i = Arrays.copyOf(this.f632i, this.f630g);
                this.f633j = Arrays.copyOf(this.f633j, this.f630g);
            }
            this.f632i[i6] = solverVariable.f612i;
            this.f634k[i6] = f;
            if (i4 != -1) {
                int[] iArr7 = this.f633j;
                iArr7[i6] = iArr7[i4];
                iArr7[i4] = i6;
            } else {
                this.f633j[i6] = this.f635l;
                this.f635l = i6;
            }
            solverVariable.f620r++;
            solverVariable.m72088a(this.f628e);
            this.f627a++;
            if (!this.f637n) {
                this.f636m++;
            }
            int i8 = this.f636m;
            int[] iArr8 = this.f632i;
            if (i8 >= iArr8.length) {
                this.f637n = true;
                this.f636m = iArr8.length - 1;
            }
        }
    }

    /* renamed from: a */
    public final float m72072a(SolverVariable solverVariable, boolean z) {
        if (this.f631h == solverVariable) {
            this.f631h = null;
        }
        int i = this.f635l;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f627a) {
            if (this.f632i[i] == solverVariable.f612i) {
                if (i == this.f635l) {
                    this.f635l = this.f633j[i];
                } else {
                    int[] iArr = this.f633j;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.m72084b(this.f628e);
                }
                solverVariable.f620r--;
                this.f627a--;
                this.f632i[i] = -1;
                if (this.f637n) {
                    this.f636m = i;
                }
                return this.f634k[i];
            }
            i = this.f633j[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    /* renamed from: a */
    public final void m72079a() {
        int i = this.f635l;
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            SolverVariable solverVariable = this.f629f.f647c[this.f632i[i]];
            if (solverVariable != null) {
                solverVariable.m72084b(this.f628e);
            }
            i = this.f633j[i];
        }
        this.f635l = -1;
        this.f636m = -1;
        this.f637n = false;
        this.f627a = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m72076a(SolverVariable solverVariable) {
        int i = this.f635l;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            if (this.f632i[i] == solverVariable.f612i) {
                return true;
            }
            i = this.f633j[i];
        }
        return false;
    }

    /* renamed from: b */
    boolean m72067b() {
        int i = this.f635l;
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            if (this.f634k[i] > 0.0f) {
                return true;
            }
            i = this.f633j[i];
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m72064c() {
        int i = this.f635l;
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            float[] fArr = this.f634k;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f633j[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m72078a(float f) {
        int i = this.f635l;
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            float[] fArr = this.f634k;
            fArr[i] = fArr[i] / f;
            i = this.f633j[i];
        }
    }

    /* renamed from: a */
    private boolean m72073a(SolverVariable solverVariable, C0275e eVar) {
        return solverVariable.f620r <= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.support.constraint.solver.SolverVariable m72069a(android.support.constraint.solver.C0275e r15) {
        /*
            r14 = this;
            int r0 = r14.f635l
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r1
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
        La:
            r9 = -1
            if (r0 == r9) goto L9b
            int r9 = r14.f627a
            if (r2 >= r9) goto L9b
            float[] r9 = r14.f634k
            r9 = r9[r0]
            r10 = 981668463(0x3a83126f, float:0.001)
            android.support.constraint.solver.c r11 = r14.f629f
            android.support.constraint.solver.SolverVariable[] r11 = r11.f647c
            int[] r12 = r14.f632i
            r12 = r12[r0]
            r11 = r11[r12]
            int r12 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r12 >= 0) goto L37
            r10 = -1165815185(0xffffffffba83126f, float:-0.001)
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 <= 0) goto L45
            float[] r9 = r14.f634k
            r9[r0] = r3
            android.support.constraint.solver.b r9 = r14.f628e
            r11.m72084b(r9)
            goto L44
        L37:
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 >= 0) goto L45
            float[] r9 = r14.f634k
            r9[r0] = r3
            android.support.constraint.solver.b r9 = r14.f628e
            r11.m72084b(r9)
        L44:
            r9 = 0
        L45:
            r10 = 1
            int r12 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r12 == 0) goto L93
            android.support.constraint.solver.SolverVariable$Type r12 = r11.f617o
            android.support.constraint.solver.SolverVariable$Type r13 = android.support.constraint.solver.SolverVariable.Type.UNRESTRICTED
            if (r12 != r13) goto L6f
            if (r4 != 0) goto L5a
            boolean r4 = r14.m72073a(r11, r15)
        L56:
            r6 = r4
            r5 = r9
            r4 = r11
            goto L93
        L5a:
            int r12 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r12 <= 0) goto L63
            boolean r4 = r14.m72073a(r11, r15)
            goto L56
        L63:
            if (r6 != 0) goto L93
            boolean r12 = r14.m72073a(r11, r15)
            if (r12 == 0) goto L93
            r5 = r9
            r4 = r11
            r6 = 1
            goto L93
        L6f:
            if (r4 != 0) goto L93
            int r12 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r12 >= 0) goto L93
            if (r1 != 0) goto L7f
            boolean r1 = r14.m72073a(r11, r15)
        L7b:
            r8 = r1
            r7 = r9
            r1 = r11
            goto L93
        L7f:
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 <= 0) goto L88
            boolean r1 = r14.m72073a(r11, r15)
            goto L7b
        L88:
            if (r8 != 0) goto L93
            boolean r12 = r14.m72073a(r11, r15)
            if (r12 == 0) goto L93
            r7 = r9
            r1 = r11
            r8 = 1
        L93:
            int[] r9 = r14.f633j
            r0 = r9[r0]
            int r2 = r2 + 1
            goto La
        L9b:
            if (r4 == 0) goto L9e
            return r4
        L9e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.C0271a.m72069a(android.support.constraint.solver.e):android.support.constraint.solver.SolverVariable");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m72071a(C0272b bVar, C0272b bVar2, boolean z) {
        int i = this.f635l;
        while (true) {
            for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
                if (this.f632i[i] == bVar2.f640a.f612i) {
                    float f = this.f634k[i];
                    m72072a(bVar2.f640a, z);
                    C0271a aVar = bVar2.f643d;
                    int i3 = aVar.f635l;
                    for (int i4 = 0; i3 != -1 && i4 < aVar.f627a; i4++) {
                        m72074a(this.f629f.f647c[aVar.f632i[i3]], aVar.f634k[i3] * f, z);
                        i3 = aVar.f633j[i3];
                    }
                    bVar.f641b += bVar2.f641b * f;
                    if (z) {
                        bVar2.f640a.m72084b(bVar);
                    }
                    i = this.f635l;
                } else {
                    i = this.f633j[i];
                }
            }
            return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m72070a(C0272b bVar, C0272b[] bVarArr) {
        int i = this.f635l;
        while (true) {
            for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
                SolverVariable solverVariable = this.f629f.f647c[this.f632i[i]];
                if (solverVariable.f613j != -1) {
                    float f = this.f634k[i];
                    m72072a(solverVariable, true);
                    C0272b bVar2 = bVarArr[solverVariable.f613j];
                    if (!bVar2.f644e) {
                        C0271a aVar = bVar2.f643d;
                        int i3 = aVar.f635l;
                        for (int i4 = 0; i3 != -1 && i4 < aVar.f627a; i4++) {
                            m72074a(this.f629f.f647c[aVar.f632i[i3]], aVar.f634k[i3] * f, true);
                            i3 = aVar.f633j[i3];
                        }
                    }
                    bVar.f641b += bVar2.f641b * f;
                    bVar2.f640a.m72084b(bVar);
                    i = this.f635l;
                } else {
                    i = this.f633j[i];
                }
            }
            return;
        }
    }

    /* renamed from: d */
    SolverVariable m72063d() {
        SolverVariable solverVariable = this.f631h;
        if (solverVariable != null) {
            return solverVariable;
        }
        int i = this.f635l;
        SolverVariable solverVariable2 = null;
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            if (this.f634k[i] < 0.0f) {
                SolverVariable solverVariable3 = this.f629f.f647c[this.f632i[i]];
                if (solverVariable2 == null || solverVariable2.f614k < solverVariable3.f614k) {
                    solverVariable2 = solverVariable3;
                }
            }
            i = this.f633j[i];
        }
        return solverVariable2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public SolverVariable m72068a(boolean[] zArr, SolverVariable solverVariable) {
        int i = this.f635l;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            if (this.f634k[i] < 0.0f) {
                SolverVariable solverVariable3 = this.f629f.f647c[this.f632i[i]];
                if ((zArr == null || !zArr[solverVariable3.f612i]) && solverVariable3 != solverVariable && (solverVariable3.f617o == SolverVariable.Type.SLACK || solverVariable3.f617o == SolverVariable.Type.ERROR)) {
                    float f2 = this.f634k[i];
                    if (f2 < f) {
                        solverVariable2 = solverVariable3;
                        f = f2;
                    }
                }
            }
            i = this.f633j[i];
        }
        return solverVariable2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final SolverVariable m72077a(int i) {
        int i2 = this.f635l;
        for (int i3 = 0; i2 != -1 && i3 < this.f627a; i3++) {
            if (i3 == i) {
                return this.f629f.f647c[this.f632i[i2]];
            }
            i2 = this.f633j[i2];
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final float m72066b(int i) {
        int i2 = this.f635l;
        for (int i3 = 0; i2 != -1 && i3 < this.f627a; i3++) {
            if (i3 == i) {
                return this.f634k[i2];
            }
            i2 = this.f633j[i2];
        }
        return 0.0f;
    }

    /* renamed from: b */
    public final float m72065b(SolverVariable solverVariable) {
        int i = this.f635l;
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            if (this.f632i[i] == solverVariable.f612i) {
                return this.f634k[i];
            }
            i = this.f633j[i];
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m72062e() {
        return (this.f632i.length * 4 * 3) + 0 + 36;
    }

    /* renamed from: f */
    public void m72061f() {
        int i = this.f627a;
        System.out.print("{ ");
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable a = m72077a(i2);
            if (a != null) {
                PrintStream printStream = System.out;
                printStream.print(a + " = " + m72066b(i2) + ConstantUtils.PLACEHOLDER_STR_ONE);
            }
        }
        System.out.println(" }");
    }

    public String toString() {
        int i = this.f635l;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f627a; i2++) {
            str = ((str + " -> ") + this.f634k[i] + " : ") + this.f629f.f647c[this.f632i[i]];
            i = this.f633j[i];
        }
        return str;
    }
}
