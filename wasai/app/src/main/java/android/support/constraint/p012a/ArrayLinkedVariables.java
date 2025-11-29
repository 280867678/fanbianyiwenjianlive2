package android.support.constraint.p012a;

import android.support.constraint.p012a.SolverVariable;
import java.util.Arrays;

/* renamed from: android.support.constraint.a.a */
/* loaded from: classes.dex */
public class ArrayLinkedVariables {

    /* renamed from: b */
    private final ArrayRow f249b;

    /* renamed from: c */
    private final Cache f250c;

    /* renamed from: f */
    private int[] f253f;

    /* renamed from: g */
    private int[] f254g;

    /* renamed from: h */
    private float[] f255h;

    /* renamed from: a */
    int f248a = 0;

    /* renamed from: d */
    private int f251d = 8;

    /* renamed from: e */
    private SolverVariable f252e = null;

    /* renamed from: i */
    private int f256i = -1;

    /* renamed from: j */
    private int f257j = -1;

    /* renamed from: k */
    private boolean f258k = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayLinkedVariables(ArrayRow bVar, Cache cVar) {
        int i = this.f251d;
        this.f253f = new int[i];
        this.f254g = new int[i];
        this.f255h = new float[i];
        this.f249b = bVar;
        this.f250c = cVar;
    }

    /* renamed from: a */
    public final void m26106a(SolverVariable hVar, float f) {
        if (f == 0.0f) {
            m26103a(hVar, true);
            return;
        }
        int i = this.f256i;
        if (i == -1) {
            this.f256i = 0;
            float[] fArr = this.f255h;
            int i2 = this.f256i;
            fArr[i2] = f;
            this.f253f[i2] = hVar.f523a;
            this.f254g[this.f256i] = -1;
            hVar.f531i++;
            hVar.m25849a(this.f249b);
            this.f248a++;
            if (!this.f258k) {
                this.f257j++;
                int i3 = this.f257j;
                int[] iArr = this.f253f;
                if (i3 >= iArr.length) {
                    this.f258k = true;
                    this.f257j = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.f248a; i5++) {
            if (this.f253f[i] == hVar.f523a) {
                this.f255h[i] = f;
                return;
            }
            if (this.f253f[i] < hVar.f523a) {
                i4 = i;
            }
            i = this.f254g[i];
        }
        int i6 = this.f257j;
        i6++;
        if (this.f258k) {
            int[] iArr2 = this.f253f;
            if (iArr2[i6] != -1) {
                i6 = iArr2.length;
            }
        }
        int[] iArr3 = this.f253f;
        if (i6 >= iArr3.length && this.f248a < iArr3.length) {
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f253f;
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
        int[] iArr5 = this.f253f;
        if (i6 >= iArr5.length) {
            i6 = iArr5.length;
            this.f251d *= 2;
            this.f258k = false;
            this.f257j = i6 - 1;
            this.f255h = Arrays.copyOf(this.f255h, this.f251d);
            this.f253f = Arrays.copyOf(this.f253f, this.f251d);
            this.f254g = Arrays.copyOf(this.f254g, this.f251d);
        }
        this.f253f[i6] = hVar.f523a;
        this.f255h[i6] = f;
        if (i4 != -1) {
            int[] iArr6 = this.f254g;
            iArr6[i6] = iArr6[i4];
            iArr6[i4] = i6;
        } else {
            this.f254g[i6] = this.f256i;
            this.f256i = i6;
        }
        hVar.f531i++;
        hVar.m25849a(this.f249b);
        this.f248a++;
        if (!this.f258k) {
            this.f257j++;
        }
        if (this.f248a >= this.f253f.length) {
            this.f258k = true;
        }
        int i8 = this.f257j;
        int[] iArr7 = this.f253f;
        if (i8 >= iArr7.length) {
            this.f258k = true;
            this.f257j = iArr7.length - 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m26105a(SolverVariable hVar, float f, boolean z) {
        if (f != 0.0f) {
            int i = this.f256i;
            if (i == -1) {
                this.f256i = 0;
                float[] fArr = this.f255h;
                int i2 = this.f256i;
                fArr[i2] = f;
                this.f253f[i2] = hVar.f523a;
                this.f254g[this.f256i] = -1;
                hVar.f531i++;
                hVar.m25849a(this.f249b);
                this.f248a++;
                if (!this.f258k) {
                    this.f257j++;
                    int i3 = this.f257j;
                    int[] iArr = this.f253f;
                    if (i3 >= iArr.length) {
                        this.f258k = true;
                        this.f257j = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i != -1 && i5 < this.f248a; i5++) {
                if (this.f253f[i] == hVar.f523a) {
                    float[] fArr2 = this.f255h;
                    fArr2[i] = fArr2[i] + f;
                    if (fArr2[i] == 0.0f) {
                        if (i == this.f256i) {
                            this.f256i = this.f254g[i];
                        } else {
                            int[] iArr2 = this.f254g;
                            iArr2[i4] = iArr2[i];
                        }
                        if (z) {
                            hVar.m25846b(this.f249b);
                        }
                        if (this.f258k) {
                            this.f257j = i;
                        }
                        hVar.f531i--;
                        this.f248a--;
                        return;
                    }
                    return;
                }
                if (this.f253f[i] < hVar.f523a) {
                    i4 = i;
                }
                i = this.f254g[i];
            }
            int i6 = this.f257j;
            i6++;
            if (this.f258k) {
                int[] iArr3 = this.f253f;
                if (iArr3[i6] != -1) {
                    i6 = iArr3.length;
                }
            }
            int[] iArr4 = this.f253f;
            if (i6 >= iArr4.length && this.f248a < iArr4.length) {
                int i7 = 0;
                while (true) {
                    int[] iArr5 = this.f253f;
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
            int[] iArr6 = this.f253f;
            if (i6 >= iArr6.length) {
                i6 = iArr6.length;
                this.f251d *= 2;
                this.f258k = false;
                this.f257j = i6 - 1;
                this.f255h = Arrays.copyOf(this.f255h, this.f251d);
                this.f253f = Arrays.copyOf(this.f253f, this.f251d);
                this.f254g = Arrays.copyOf(this.f254g, this.f251d);
            }
            this.f253f[i6] = hVar.f523a;
            this.f255h[i6] = f;
            if (i4 != -1) {
                int[] iArr7 = this.f254g;
                iArr7[i6] = iArr7[i4];
                iArr7[i4] = i6;
            } else {
                this.f254g[i6] = this.f256i;
                this.f256i = i6;
            }
            hVar.f531i++;
            hVar.m25849a(this.f249b);
            this.f248a++;
            if (!this.f258k) {
                this.f257j++;
            }
            int i8 = this.f257j;
            int[] iArr8 = this.f253f;
            if (i8 >= iArr8.length) {
                this.f258k = true;
                this.f257j = iArr8.length - 1;
            }
        }
    }

    /* renamed from: a */
    public final float m26103a(SolverVariable hVar, boolean z) {
        if (this.f252e == hVar) {
            this.f252e = null;
        }
        int i = this.f256i;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f248a) {
            if (this.f253f[i] == hVar.f523a) {
                if (i == this.f256i) {
                    this.f256i = this.f254g[i];
                } else {
                    int[] iArr = this.f254g;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    hVar.m25846b(this.f249b);
                }
                hVar.f531i--;
                this.f248a--;
                this.f253f[i] = -1;
                if (this.f258k) {
                    this.f257j = i;
                }
                return this.f255h[i];
            }
            i = this.f254g[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    /* renamed from: a */
    public final void m26113a() {
        int i = this.f256i;
        for (int i2 = 0; i != -1 && i2 < this.f248a; i2++) {
            SolverVariable hVar = this.f250c.f467c[this.f253f[i]];
            if (hVar != null) {
                hVar.m25846b(this.f249b);
            }
            i = this.f254g[i];
        }
        this.f256i = -1;
        this.f257j = -1;
        this.f258k = false;
        this.f248a = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m26107a(SolverVariable hVar) {
        int i = this.f256i;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f248a; i2++) {
            if (this.f253f[i] == hVar.f523a) {
                return true;
            }
            i = this.f254g[i];
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m26101b() {
        int i = this.f256i;
        for (int i2 = 0; i != -1 && i2 < this.f248a; i2++) {
            float[] fArr = this.f255h;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f254g[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26112a(float f) {
        int i = this.f256i;
        for (int i2 = 0; i != -1 && i2 < this.f248a; i2++) {
            float[] fArr = this.f255h;
            fArr[i] = fArr[i] / f;
            i = this.f254g[i];
        }
    }

    /* renamed from: a */
    private boolean m26104a(SolverVariable hVar, LinearSystem eVar) {
        return hVar.f531i <= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public SolverVariable m26108a(LinearSystem eVar) {
        int i = this.f256i;
        SolverVariable hVar = null;
        SolverVariable hVar2 = null;
        float f = 0.0f;
        boolean z = false;
        float f2 = 0.0f;
        boolean z2 = false;
        for (int i2 = 0; i != -1 && i2 < this.f248a; i2++) {
            float f3 = this.f255h[i];
            SolverVariable hVar3 = this.f250c.f467c[this.f253f[i]];
            if (f3 < 0.0f) {
                if (f3 > -0.001f) {
                    this.f255h[i] = 0.0f;
                    hVar3.m25846b(this.f249b);
                    f3 = 0.0f;
                }
            } else if (f3 < 0.001f) {
                this.f255h[i] = 0.0f;
                hVar3.m25846b(this.f249b);
                f3 = 0.0f;
            }
            if (f3 != 0.0f) {
                if (hVar3.f528f == SolverVariable.EnumC0056a.UNRESTRICTED) {
                    if (hVar2 == null) {
                        z = m26104a(hVar3, eVar);
                        f = f3;
                        hVar2 = hVar3;
                    } else if (f > f3) {
                        z = m26104a(hVar3, eVar);
                        f = f3;
                        hVar2 = hVar3;
                    } else if (!z && m26104a(hVar3, eVar)) {
                        f = f3;
                        hVar2 = hVar3;
                        z = true;
                    }
                } else if (hVar2 == null && f3 < 0.0f) {
                    if (hVar == null) {
                        z2 = m26104a(hVar3, eVar);
                        f2 = f3;
                        hVar = hVar3;
                    } else if (f2 > f3) {
                        z2 = m26104a(hVar3, eVar);
                        f2 = f3;
                        hVar = hVar3;
                    } else if (!z2 && m26104a(hVar3, eVar)) {
                        f2 = f3;
                        hVar = hVar3;
                        z2 = true;
                    }
                }
            }
            i = this.f254g[i];
        }
        return hVar2 != null ? hVar2 : hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m26110a(ArrayRow bVar, ArrayRow bVar2, boolean z) {
        int i = this.f256i;
        int i2 = 0;
        while (i != -1 && i2 < this.f248a) {
            if (this.f253f[i] == bVar2.f460a.f523a) {
                float f = this.f255h[i];
                m26103a(bVar2.f460a, z);
                ArrayLinkedVariables aVar = bVar2.f463d;
                int i3 = aVar.f256i;
                for (int i4 = 0; i3 != -1 && i4 < aVar.f248a; i4++) {
                    m26105a(this.f250c.f467c[aVar.f253f[i3]], aVar.f255h[i3] * f, z);
                    i3 = aVar.f254g[i3];
                }
                bVar.f461b += bVar2.f461b * f;
                if (z) {
                    bVar2.f460a.m25846b(bVar);
                }
                i = this.f256i;
                i2 = 0;
            } else {
                i = this.f254g[i];
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26109a(ArrayRow bVar, ArrayRow[] bVarArr) {
        int i = this.f256i;
        int i2 = 0;
        while (i != -1 && i2 < this.f248a) {
            SolverVariable hVar = this.f250c.f467c[this.f253f[i]];
            if (hVar.f524b != -1) {
                float f = this.f255h[i];
                m26103a(hVar, true);
                ArrayRow bVar2 = bVarArr[hVar.f524b];
                if (!bVar2.f464e) {
                    ArrayLinkedVariables aVar = bVar2.f463d;
                    int i3 = aVar.f256i;
                    for (int i4 = 0; i3 != -1 && i4 < aVar.f248a; i4++) {
                        m26105a(this.f250c.f467c[aVar.f253f[i3]], aVar.f255h[i3] * f, true);
                        i3 = aVar.f254g[i3];
                    }
                }
                bVar.f461b += bVar2.f461b * f;
                bVar2.f460a.m25846b(bVar);
                i = this.f256i;
                i2 = 0;
            } else {
                i = this.f254g[i];
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public SolverVariable m26102a(boolean[] zArr, SolverVariable hVar) {
        int i = this.f256i;
        SolverVariable hVar2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.f248a; i2++) {
            if (this.f255h[i] < 0.0f) {
                SolverVariable hVar3 = this.f250c.f467c[this.f253f[i]];
                if ((zArr == null || !zArr[hVar3.f523a]) && hVar3 != hVar && (hVar3.f528f == SolverVariable.EnumC0056a.SLACK || hVar3.f528f == SolverVariable.EnumC0056a.ERROR)) {
                    float f2 = this.f255h[i];
                    if (f2 < f) {
                        hVar2 = hVar3;
                        f = f2;
                    }
                }
            }
            i = this.f254g[i];
        }
        return hVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final SolverVariable m26111a(int i) {
        int i2 = this.f256i;
        for (int i3 = 0; i2 != -1 && i3 < this.f248a; i3++) {
            if (i3 == i) {
                return this.f250c.f467c[this.f253f[i2]];
            }
            i2 = this.f254g[i2];
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final float m26100b(int i) {
        int i2 = this.f256i;
        for (int i3 = 0; i2 != -1 && i3 < this.f248a; i3++) {
            if (i3 == i) {
                return this.f255h[i2];
            }
            i2 = this.f254g[i2];
        }
        return 0.0f;
    }

    /* renamed from: b */
    public final float m26099b(SolverVariable hVar) {
        int i = this.f256i;
        for (int i2 = 0; i != -1 && i2 < this.f248a; i2++) {
            if (this.f253f[i] == hVar.f523a) {
                return this.f255h[i];
            }
            i = this.f254g[i];
        }
        return 0.0f;
    }

    public String toString() {
        String str = "";
        int i = this.f256i;
        for (int i2 = 0; i != -1 && i2 < this.f248a; i2++) {
            str = ((str + " -> ") + this.f255h[i] + " : ") + this.f250c.f467c[this.f253f[i]];
            i = this.f254g[i];
        }
        return str;
    }
}
