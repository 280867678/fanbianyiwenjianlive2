package cd;

import android.support.constraint.solver.SolverVariable;
import java.io.PrintStream;
import java.util.Arrays;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22838 {
    private static final boolean DEBUG = false;
    private static final int NONE = -1;

    /* renamed from: ̙̗̙̖̖  reason: not valid java name and contains not printable characters */
    private static final boolean f69288 = false;

    /* renamed from: ̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private int[] f69289;

    /* renamed from: ̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private final C22855 f69292;

    /* renamed from: ̙̗̙̗̗  reason: not valid java name and contains not printable characters */
    private float[] f69295;

    /* renamed from: ̙̗̙̗̙  reason: not valid java name and contains not printable characters */
    private int[] f69296;

    /* renamed from: ̙̗̙̙̗  reason: not valid java name and contains not printable characters */
    private final C22859 f69298;

    /* renamed from: ̙̗̗̗̗  reason: not valid java name and contains not printable characters */
    int f69293 = 0;

    /* renamed from: ̙̗̙̙̖  reason: not valid java name and contains not printable characters */
    private int f69297 = 8;

    /* renamed from: ̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    private SolverVariable f69290 = null;
    private int mHead = -1;

    /* renamed from: ̙̗̗̙̙  reason: not valid java name and contains not printable characters */
    private int f69294 = -1;

    /* renamed from: ̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private boolean f69291 = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22838(C22859 r4, C22855 r5) {
        int i = this.f69297;
        this.f69289 = new int[i];
        this.f69296 = new int[i];
        this.f69295 = new float[i];
        this.f69298 = r4;
        this.f69292 = r5;
    }

    /* renamed from: ̗ */
    public final void m68963(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            m68960(solverVariable, true);
            return;
        }
        int i = this.mHead;
        if (i == -1) {
            this.mHead = 0;
            float[] fArr = this.f69295;
            int i2 = this.mHead;
            fArr[i2] = f;
            this.f69289[i2] = solverVariable.id;
            this.f69296[this.mHead] = -1;
            solverVariable.̗̖̖̙̗̖++;
            solverVariable.̗̖(this.f69298);
            this.f69293++;
            if (!this.f69291) {
                this.f69294++;
                int i3 = this.f69294;
                int[] iArr = this.f69289;
                if (i3 >= iArr.length) {
                    this.f69291 = true;
                    this.f69294 = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.f69293; i5++) {
            if (this.f69289[i] == solverVariable.id) {
                this.f69295[i] = f;
                return;
            }
            if (this.f69289[i] < solverVariable.id) {
                i4 = i;
            }
            i = this.f69296[i];
        }
        int i6 = this.f69294;
        i6++;
        if (this.f69291) {
            int[] iArr2 = this.f69289;
            if (iArr2[i6] != -1) {
                i6 = iArr2.length;
            }
        }
        int[] iArr3 = this.f69289;
        if (i6 >= iArr3.length && this.f69293 < iArr3.length) {
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f69289;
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
        int[] iArr5 = this.f69289;
        if (i6 >= iArr5.length) {
            i6 = iArr5.length;
            this.f69297 *= 2;
            this.f69291 = false;
            this.f69294 = i6 - 1;
            this.f69295 = Arrays.copyOf(this.f69295, this.f69297);
            this.f69289 = Arrays.copyOf(this.f69289, this.f69297);
            this.f69296 = Arrays.copyOf(this.f69296, this.f69297);
        }
        this.f69289[i6] = solverVariable.id;
        this.f69295[i6] = f;
        if (i4 != -1) {
            int[] iArr6 = this.f69296;
            iArr6[i6] = iArr6[i4];
            iArr6[i4] = i6;
        } else {
            this.f69296[i6] = this.mHead;
            this.mHead = i6;
        }
        solverVariable.̗̖̖̙̗̖++;
        solverVariable.̗̖(this.f69298);
        this.f69293++;
        if (!this.f69291) {
            this.f69294++;
        }
        if (this.f69293 >= this.f69289.length) {
            this.f69291 = true;
        }
        int i8 = this.f69294;
        int[] iArr7 = this.f69289;
        if (i8 >= iArr7.length) {
            this.f69291 = true;
            this.f69294 = iArr7.length - 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public final void m68962(SolverVariable solverVariable, float f, boolean z) {
        if (f != 0.0f) {
            int i = this.mHead;
            if (i == -1) {
                this.mHead = 0;
                float[] fArr = this.f69295;
                int i2 = this.mHead;
                fArr[i2] = f;
                this.f69289[i2] = solverVariable.id;
                this.f69296[this.mHead] = -1;
                solverVariable.̗̖̖̙̗̖++;
                solverVariable.̗̖(this.f69298);
                this.f69293++;
                if (!this.f69291) {
                    this.f69294++;
                    int i3 = this.f69294;
                    int[] iArr = this.f69289;
                    if (i3 >= iArr.length) {
                        this.f69291 = true;
                        this.f69294 = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i != -1 && i5 < this.f69293; i5++) {
                if (this.f69289[i] == solverVariable.id) {
                    float[] fArr2 = this.f69295;
                    fArr2[i] = fArr2[i] + f;
                    if (fArr2[i] == 0.0f) {
                        if (i == this.mHead) {
                            this.mHead = this.f69296[i];
                        } else {
                            int[] iArr2 = this.f69296;
                            iArr2[i4] = iArr2[i];
                        }
                        if (z) {
                            solverVariable.̖̙(this.f69298);
                        }
                        if (this.f69291) {
                            this.f69294 = i;
                        }
                        solverVariable.̗̖̖̙̗̖--;
                        this.f69293--;
                        return;
                    }
                    return;
                }
                if (this.f69289[i] < solverVariable.id) {
                    i4 = i;
                }
                i = this.f69296[i];
            }
            int i6 = this.f69294;
            i6++;
            if (this.f69291) {
                int[] iArr3 = this.f69289;
                if (iArr3[i6] != -1) {
                    i6 = iArr3.length;
                }
            }
            int[] iArr4 = this.f69289;
            if (i6 >= iArr4.length && this.f69293 < iArr4.length) {
                int i7 = 0;
                while (true) {
                    int[] iArr5 = this.f69289;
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
            int[] iArr6 = this.f69289;
            if (i6 >= iArr6.length) {
                i6 = iArr6.length;
                this.f69297 *= 2;
                this.f69291 = false;
                this.f69294 = i6 - 1;
                this.f69295 = Arrays.copyOf(this.f69295, this.f69297);
                this.f69289 = Arrays.copyOf(this.f69289, this.f69297);
                this.f69296 = Arrays.copyOf(this.f69296, this.f69297);
            }
            this.f69289[i6] = solverVariable.id;
            this.f69295[i6] = f;
            if (i4 != -1) {
                int[] iArr7 = this.f69296;
                iArr7[i6] = iArr7[i4];
                iArr7[i4] = i6;
            } else {
                this.f69296[i6] = this.mHead;
                this.mHead = i6;
            }
            solverVariable.̗̖̖̙̗̖++;
            solverVariable.̗̖(this.f69298);
            this.f69293++;
            if (!this.f69291) {
                this.f69294++;
            }
            int i8 = this.f69294;
            int[] iArr8 = this.f69289;
            if (i8 >= iArr8.length) {
                this.f69291 = true;
                this.f69294 = iArr8.length - 1;
            }
        }
    }

    /* renamed from: ̗ */
    public final float m68960(SolverVariable solverVariable, boolean z) {
        if (this.f69290 == solverVariable) {
            this.f69290 = null;
        }
        int i = this.mHead;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f69293) {
            if (this.f69289[i] == solverVariable.id) {
                if (i == this.mHead) {
                    this.mHead = this.f69296[i];
                } else {
                    int[] iArr = this.f69296;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.̖̙(this.f69298);
                }
                solverVariable.̗̖̖̙̗̖--;
                this.f69293--;
                this.f69289[i] = -1;
                if (this.f69291) {
                    this.f69294 = i;
                }
                return this.f69295[i];
            }
            i = this.f69296[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    public final void clear() {
        int i = this.mHead;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            SolverVariable solverVariable = this.f69292.f69331[this.f69289[i]];
            if (solverVariable != null) {
                solverVariable.̖̙(this.f69298);
            }
            i = this.f69296[i];
        }
        this.mHead = -1;
        this.f69294 = -1;
        this.f69291 = false;
        this.f69293 = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public final boolean m68964(SolverVariable solverVariable) {
        int i = this.mHead;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            if (this.f69289[i] == solverVariable.id) {
                return true;
            }
            i = this.f69296[i];
        }
        return false;
    }

    /* renamed from: ̗̖̙̖  reason: not valid java name and contains not printable characters */
    boolean m73274() {
        int i = this.mHead;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            if (this.f69295[i] > 0.0f) {
                return true;
            }
            i = this.f69296[i];
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̗̗  reason: not valid java name and contains not printable characters */
    public void m73273() {
        int i = this.mHead;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            float[] fArr = this.f69295;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f69296[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public void m68965(float f) {
        int i = this.mHead;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            float[] fArr = this.f69295;
            fArr[i] = fArr[i] / f;
            i = this.f69296[i];
        }
    }

    /* renamed from: ̗ */
    private boolean m68961(SolverVariable solverVariable, C22873 r2) {
        return solverVariable.̗̖̖̙̗̖ <= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public SolverVariable m68957(C22873 r15) {
        int i = this.mHead;
        SolverVariable solverVariable = null;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        boolean z = false;
        float f2 = 0.0f;
        boolean z2 = false;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            float f3 = this.f69295[i];
            SolverVariable solverVariable3 = this.f69292.f69331[this.f69289[i]];
            if (f3 < 0.0f) {
                if (f3 > -0.001f) {
                    this.f69295[i] = 0.0f;
                    solverVariable3.̖̙(this.f69298);
                    f3 = 0.0f;
                }
            } else if (f3 < 0.001f) {
                this.f69295[i] = 0.0f;
                solverVariable3.̖̙(this.f69298);
                f3 = 0.0f;
            }
            if (f3 != 0.0f) {
                if (solverVariable3.̗̙̙̗̖̖ == SolverVariable.Type.UNRESTRICTED) {
                    if (solverVariable2 == null) {
                        z = m68961(solverVariable3, r15);
                        f = f3;
                        solverVariable2 = solverVariable3;
                    } else if (f > f3) {
                        z = m68961(solverVariable3, r15);
                        f = f3;
                        solverVariable2 = solverVariable3;
                    } else if (!z && m68961(solverVariable3, r15)) {
                        f = f3;
                        solverVariable2 = solverVariable3;
                        z = true;
                    }
                } else if (solverVariable2 == null && f3 < 0.0f) {
                    if (solverVariable == null) {
                        z2 = m68961(solverVariable3, r15);
                        f2 = f3;
                        solverVariable = solverVariable3;
                    } else if (f2 > f3) {
                        z2 = m68961(solverVariable3, r15);
                        f2 = f3;
                        solverVariable = solverVariable3;
                    } else if (!z2 && m68961(solverVariable3, r15)) {
                        f2 = f3;
                        solverVariable = solverVariable3;
                        z2 = true;
                    }
                }
            }
            i = this.f69296[i];
        }
        return solverVariable2 != null ? solverVariable2 : solverVariable;
    }

    /* renamed from: ̗ */
    public final void m68959(C22859 r9, C22859 r10, boolean z) {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.f69293) {
            if (this.f69289[i] == r10.f69351.id) {
                float f = this.f69295[i];
                m68960(r10.f69351, z);
                C22838 r2 = r10.f69347;
                int i3 = r2.mHead;
                for (int i4 = 0; i3 != -1 && i4 < r2.f69293; i4++) {
                    m68962(this.f69292.f69331[r2.f69289[i3]], r2.f69295[i3] * f, z);
                    i3 = r2.f69296[i3];
                }
                r9.f69348 += r10.f69348 * f;
                if (z) {
                    r10.f69351.̖̙(r9);
                }
                i = this.mHead;
                i2 = 0;
            } else {
                i = this.f69296[i];
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public void m68958(C22859 r11, C22859[] r12) {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.f69293) {
            SolverVariable solverVariable = this.f69292.f69331[this.f69289[i]];
            if (solverVariable.̗̖̖̙̙̖ != -1) {
                float f = this.f69295[i];
                m68960(solverVariable, true);
                C22859 r4 = r12[solverVariable.̗̖̖̙̙̖];
                if (!r4.f69350) {
                    C22838 r5 = r4.f69347;
                    int i3 = r5.mHead;
                    for (int i4 = 0; i3 != -1 && i4 < r5.f69293; i4++) {
                        m68962(this.f69292.f69331[r5.f69289[i3]], r5.f69295[i3] * f, true);
                        i3 = r5.f69296[i3];
                    }
                }
                r11.f69348 += r4.f69348 * f;
                r4.f69351.̖̙(r11);
                i = this.mHead;
                i2 = 0;
            } else {
                i = this.f69296[i];
                i2++;
            }
        }
    }

    /* renamed from: ̗̙̗̗  reason: not valid java name and contains not printable characters */
    SolverVariable m73276() {
        SolverVariable solverVariable = this.f69290;
        if (solverVariable != null) {
            return solverVariable;
        }
        int i = this.mHead;
        SolverVariable solverVariable2 = null;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            if (this.f69295[i] < 0.0f) {
                SolverVariable solverVariable3 = this.f69292.f69331[this.f69289[i]];
                if (solverVariable2 == null || solverVariable2.̗̙̖̙̗̗ < solverVariable3.̗̙̖̙̗̗) {
                    solverVariable2 = solverVariable3;
                }
            }
            i = this.f69296[i];
        }
        return solverVariable2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public SolverVariable m68956(boolean[] zArr, SolverVariable solverVariable) {
        int i = this.mHead;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            if (this.f69295[i] < 0.0f) {
                SolverVariable solverVariable3 = this.f69292.f69331[this.f69289[i]];
                if ((zArr == null || !zArr[solverVariable3.id]) && solverVariable3 != solverVariable && (solverVariable3.̗̙̙̗̖̖ == SolverVariable.Type.SLACK || solverVariable3.̗̙̙̗̖̖ == SolverVariable.Type.ERROR)) {
                    float f2 = this.f69295[i];
                    if (f2 < f) {
                        solverVariable2 = solverVariable3;
                        f = f2;
                    }
                }
            }
            i = this.f69296[i];
        }
        return solverVariable2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̙̗ */
    public final SolverVariable m68955(int i) {
        int i2 = this.mHead;
        for (int i3 = 0; i2 != -1 && i3 < this.f69293; i3++) {
            if (i3 == i) {
                return this.f69292.f69331[this.f69289[i2]];
            }
            i2 = this.f69296[i2];
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̖ */
    public final float m68966(int i) {
        int i2 = this.mHead;
        for (int i3 = 0; i2 != -1 && i3 < this.f69293; i3++) {
            if (i3 == i) {
                return this.f69295[i2];
            }
            i2 = this.f69296[i2];
        }
        return 0.0f;
    }

    /* renamed from: ̖ */
    public final float m68967(SolverVariable solverVariable) {
        int i = this.mHead;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            if (this.f69289[i] == solverVariable.id) {
                return this.f69295[i];
            }
            i = this.f69296[i];
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̗̖  reason: not valid java name and contains not printable characters */
    public int m73272() {
        return (this.f69289.length * 4 * 3) + 0 + 36;
    }

    /* renamed from: ̗̗̖̙  reason: not valid java name and contains not printable characters */
    public void m73275() {
        int i = this.f69293;
        System.out.print(CryptoBox.decrypt("7F28C35360C1735A"));
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable solverVariable = m68955(i2);
            if (solverVariable != null) {
                PrintStream printStream = System.out;
                printStream.print(solverVariable + CryptoBox.decrypt("3890A8545E262A01") + m68966(i2) + CryptoBox.decrypt("9E98F6E3B41B05D2"));
            }
        }
        System.out.println(CryptoBox.decrypt("DE3C8C63656321B8"));
    }

    public String toString() {
        String str = "";
        int i = this.mHead;
        for (int i2 = 0; i != -1 && i2 < this.f69293; i2++) {
            str = ((str + CryptoBox.decrypt("CDACBF9FA695BFAE")) + this.f69295[i] + CryptoBox.decrypt("9DD9B30228819EEA")) + this.f69292.f69331[this.f69289[i]];
            i = this.f69296[i];
        }
        return str;
    }
}
