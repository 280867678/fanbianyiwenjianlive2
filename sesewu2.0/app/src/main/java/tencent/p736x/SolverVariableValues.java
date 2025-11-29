package tencent.p736x;

import java.util.Arrays;
import tencent.p583s1.outline;
import tencent.p736x.ArrayRow;

/* renamed from: tencent.x.h */
/* loaded from: classes.dex */
public class SolverVariableValues implements ArrayRow.AbstractC6316a {

    /* renamed from: a */
    public int f24075a = 16;

    /* renamed from: b */
    public int[] f24076b = new int[16];

    /* renamed from: c */
    public int[] f24077c = new int[16];

    /* renamed from: d */
    public int[] f24078d = new int[16];

    /* renamed from: e */
    public float[] f24079e = new float[16];

    /* renamed from: f */
    public int[] f24080f = new int[16];

    /* renamed from: g */
    public int[] f24081g = new int[16];

    /* renamed from: h */
    public int f24082h = 0;

    /* renamed from: i */
    public int f24083i = -1;

    /* renamed from: j */
    public final ArrayRow f24084j;

    /* renamed from: k */
    public final C6317c f24085k;

    public SolverVariableValues(ArrayRow bVar, C6317c cVar) {
        this.f24084j = bVar;
        this.f24085k = cVar;
        clear();
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: a */
    public float mo1659a(int i) {
        int i2 = this.f24082h;
        int i3 = this.f24083i;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f24079e[i3];
            }
            i3 = this.f24081g[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: b */
    public void mo1658b(SolverVariable gVar, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int n = m1646n(gVar);
            if (n == -1) {
                mo1653g(gVar, f);
                return;
            }
            float[] fArr = this.f24079e;
            fArr[n] = fArr[n] + f;
            if (fArr[n] > -0.001f && fArr[n] < 0.001f) {
                fArr[n] = 0.0f;
                mo1652h(gVar, z);
            }
        }
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: c */
    public float mo1657c(SolverVariable gVar) {
        int n = m1646n(gVar);
        if (n != -1) {
            return this.f24079e[n];
        }
        return 0.0f;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    public void clear() {
        int i = this.f24082h;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable i3 = mo1651i(i2);
            if (i3 != null) {
                i3.m1663b(this.f24084j);
            }
        }
        for (int i4 = 0; i4 < this.f24075a; i4++) {
            this.f24078d[i4] = -1;
            this.f24077c[i4] = -1;
        }
        for (int i5 = 0; i5 < 16; i5++) {
            this.f24076b[i5] = -1;
        }
        this.f24082h = 0;
        this.f24083i = -1;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: d */
    public boolean mo1656d(SolverVariable gVar) {
        return m1646n(gVar) != -1;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: e */
    public int mo1655e() {
        return this.f24082h;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: f */
    public float mo1654f(ArrayRow bVar, boolean z) {
        float c = mo1657c(bVar.f24021a);
        mo1652h(bVar.f24021a, z);
        SolverVariableValues hVar = (SolverVariableValues) bVar.f24024d;
        int i = hVar.f24082h;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int[] iArr = hVar.f24078d;
            if (iArr[i3] != -1) {
                mo1658b(this.f24085k.f24029d[iArr[i3]], hVar.f24079e[i3] * c, z);
                i2++;
            }
            i3++;
        }
        return c;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: g */
    public void mo1653g(SolverVariable gVar, float f) {
        if (f <= -0.001f || f >= 0.001f) {
            int i = 0;
            if (this.f24082h == 0) {
                m1647m(0, gVar, f);
                m1648l(gVar, 0);
                this.f24083i = 0;
                return;
            }
            int n = m1646n(gVar);
            if (n != -1) {
                this.f24079e[n] = f;
                return;
            }
            int i2 = this.f24082h + 1;
            int i3 = this.f24075a;
            if (i2 >= i3) {
                int i4 = i3 * 2;
                this.f24078d = Arrays.copyOf(this.f24078d, i4);
                this.f24079e = Arrays.copyOf(this.f24079e, i4);
                this.f24080f = Arrays.copyOf(this.f24080f, i4);
                this.f24081g = Arrays.copyOf(this.f24081g, i4);
                this.f24077c = Arrays.copyOf(this.f24077c, i4);
                for (int i5 = this.f24075a; i5 < i4; i5++) {
                    this.f24078d[i5] = -1;
                    this.f24077c[i5] = -1;
                }
                this.f24075a = i4;
            }
            int i6 = this.f24082h;
            int i7 = this.f24083i;
            int i8 = -1;
            for (int i9 = 0; i9 < i6; i9++) {
                int[] iArr = this.f24078d;
                int i10 = iArr[i7];
                int i11 = gVar.f24058b;
                if (i10 == i11) {
                    this.f24079e[i7] = f;
                    return;
                }
                if (iArr[i7] < i11) {
                    i8 = i7;
                }
                i7 = this.f24081g[i7];
                if (i7 == -1) {
                    break;
                }
            }
            while (true) {
                if (i >= this.f24075a) {
                    i = -1;
                    break;
                } else if (this.f24078d[i] == -1) {
                    break;
                } else {
                    i++;
                }
            }
            m1647m(i, gVar, f);
            if (i8 != -1) {
                this.f24080f[i] = i8;
                int[] iArr2 = this.f24081g;
                iArr2[i] = iArr2[i8];
                iArr2[i8] = i;
            } else {
                this.f24080f[i] = -1;
                if (this.f24082h > 0) {
                    this.f24081g[i] = this.f24083i;
                    this.f24083i = i;
                } else {
                    this.f24081g[i] = -1;
                }
            }
            int[] iArr3 = this.f24081g;
            if (iArr3[i] != -1) {
                this.f24080f[iArr3[i]] = i;
            }
            m1648l(gVar, i);
            return;
        }
        mo1652h(gVar, true);
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: h */
    public float mo1652h(SolverVariable gVar, boolean z) {
        int[] iArr;
        int n = m1646n(gVar);
        if (n == -1) {
            return 0.0f;
        }
        int i = gVar.f24058b;
        int i2 = i % 16;
        int[] iArr2 = this.f24076b;
        int i3 = iArr2[i2];
        if (i3 != -1) {
            if (this.f24078d[i3] == i) {
                int[] iArr3 = this.f24077c;
                iArr2[i2] = iArr3[i3];
                iArr3[i3] = -1;
            } else {
                while (true) {
                    iArr = this.f24077c;
                    if (iArr[i3] == -1 || this.f24078d[iArr[i3]] == i) {
                        break;
                    }
                    i3 = iArr[i3];
                }
                int i4 = iArr[i3];
                if (i4 != -1 && this.f24078d[i4] == i) {
                    iArr[i3] = iArr[i4];
                    iArr[i4] = -1;
                }
            }
        }
        float f = this.f24079e[n];
        if (this.f24083i == n) {
            this.f24083i = this.f24081g[n];
        }
        this.f24078d[n] = -1;
        int[] iArr4 = this.f24080f;
        if (iArr4[n] != -1) {
            int[] iArr5 = this.f24081g;
            iArr5[iArr4[n]] = iArr5[n];
        }
        int[] iArr6 = this.f24081g;
        if (iArr6[n] != -1) {
            iArr4[iArr6[n]] = iArr4[n];
        }
        this.f24082h--;
        gVar.f24068l--;
        if (z) {
            gVar.m1663b(this.f24084j);
        }
        return f;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: i */
    public SolverVariable mo1651i(int i) {
        int i2 = this.f24082h;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.f24083i;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.f24085k.f24029d[this.f24078d[i3]];
            }
            i3 = this.f24081g[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: j */
    public void mo1650j(float f) {
        int i = this.f24082h;
        int i2 = this.f24083i;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f24079e;
            fArr[i2] = fArr[i2] / f;
            i2 = this.f24081g[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: k */
    public void mo1649k() {
        int i = this.f24082h;
        int i2 = this.f24083i;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f24079e;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f24081g[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    /* renamed from: l */
    public final void m1648l(SolverVariable gVar, int i) {
        int[] iArr;
        int i2 = gVar.f24058b % 16;
        int[] iArr2 = this.f24076b;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f24077c;
                if (iArr[i3] == -1) {
                    break;
                }
                i3 = iArr[i3];
            }
            iArr[i3] = i;
        }
        this.f24077c[i] = -1;
    }

    /* renamed from: m */
    public final void m1647m(int i, SolverVariable gVar, float f) {
        this.f24078d[i] = gVar.f24058b;
        this.f24079e[i] = f;
        this.f24080f[i] = -1;
        this.f24081g[i] = -1;
        gVar.m1664a(this.f24084j);
        gVar.f24068l++;
        this.f24082h++;
    }

    /* renamed from: n */
    public int m1646n(SolverVariable gVar) {
        int[] iArr;
        if (this.f24082h == 0) {
            return -1;
        }
        int i = gVar.f24058b;
        int i2 = this.f24076b[i % 16];
        if (i2 == -1) {
            return -1;
        }
        if (this.f24078d[i2] == i) {
            return i2;
        }
        while (true) {
            iArr = this.f24077c;
            if (iArr[i2] == -1 || this.f24078d[iArr[i2]] == i) {
                break;
            }
            i2 = iArr[i2];
        }
        if (iArr[i2] != -1 && this.f24078d[iArr[i2]] == i) {
            return iArr[i2];
        }
        return -1;
    }

    public String toString() {
        String str;
        String str2;
        String str3 = hashCode() + " { ";
        int i = this.f24082h;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable i3 = mo1651i(i2);
            if (i3 != null) {
                String str4 = str3 + i3 + " = " + mo1659a(i2) + " ";
                int n = m1646n(i3);
                String D = outline.m3662D(str4, "[p: ");
                if (this.f24080f[n] != -1) {
                    StringBuilder T = outline.m3646T(D);
                    T.append(this.f24085k.f24029d[this.f24078d[this.f24080f[n]]]);
                    str = T.toString();
                } else {
                    str = outline.m3662D(D, "none");
                }
                String D2 = outline.m3662D(str, ", n: ");
                if (this.f24081g[n] != -1) {
                    StringBuilder T2 = outline.m3646T(D2);
                    T2.append(this.f24085k.f24029d[this.f24078d[this.f24081g[n]]]);
                    str2 = T2.toString();
                } else {
                    str2 = outline.m3662D(D2, "none");
                }
                str3 = outline.m3662D(str2, "]");
            }
        }
        return outline.m3662D(str3, " }");
    }
}
