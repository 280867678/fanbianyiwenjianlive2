package tencent.p736x;

import java.util.Arrays;
import tencent.p583s1.outline;
import tencent.p736x.ArrayRow;

/* renamed from: tencent.x.a */
/* loaded from: classes.dex */
public class ArrayLinkedVariables implements ArrayRow.AbstractC6316a {

    /* renamed from: b */
    public final ArrayRow f24012b;

    /* renamed from: c */
    public final C6317c f24013c;

    /* renamed from: a */
    public int f24011a = 0;

    /* renamed from: d */
    public int f24014d = 8;

    /* renamed from: e */
    public int[] f24015e = new int[8];

    /* renamed from: f */
    public int[] f24016f = new int[8];

    /* renamed from: g */
    public float[] f24017g = new float[8];

    /* renamed from: h */
    public int f24018h = -1;

    /* renamed from: i */
    public int f24019i = -1;

    /* renamed from: j */
    public boolean f24020j = false;

    public ArrayLinkedVariables(ArrayRow bVar, C6317c cVar) {
        this.f24012b = bVar;
        this.f24013c = cVar;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: a */
    public float mo1659a(int i) {
        int i2 = this.f24018h;
        for (int i3 = 0; i2 != -1 && i3 < this.f24011a; i3++) {
            if (i3 == i) {
                return this.f24017g[i2];
            }
            i2 = this.f24016f[i2];
        }
        return 0.0f;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: b */
    public void mo1658b(SolverVariable gVar, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int i = this.f24018h;
            if (i == -1) {
                this.f24018h = 0;
                this.f24017g[0] = f;
                this.f24015e[0] = gVar.f24058b;
                this.f24016f[0] = -1;
                gVar.f24068l++;
                gVar.m1664a(this.f24012b);
                this.f24011a++;
                if (!this.f24020j) {
                    int i2 = this.f24019i + 1;
                    this.f24019i = i2;
                    int[] iArr = this.f24015e;
                    if (i2 >= iArr.length) {
                        this.f24020j = true;
                        this.f24019i = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f24011a; i4++) {
                int[] iArr2 = this.f24015e;
                int i5 = iArr2[i];
                int i6 = gVar.f24058b;
                if (i5 == i6) {
                    float[] fArr = this.f24017g;
                    float f2 = fArr[i] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i] = f2;
                    if (f2 == 0.0f) {
                        if (i == this.f24018h) {
                            this.f24018h = this.f24016f[i];
                        } else {
                            int[] iArr3 = this.f24016f;
                            iArr3[i3] = iArr3[i];
                        }
                        if (z) {
                            gVar.m1663b(this.f24012b);
                        }
                        if (this.f24020j) {
                            this.f24019i = i;
                        }
                        gVar.f24068l--;
                        this.f24011a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i] < i6) {
                    i3 = i;
                }
                i = this.f24016f[i];
            }
            int i7 = this.f24019i;
            i7++;
            if (this.f24020j) {
                int[] iArr4 = this.f24015e;
                if (iArr4[i7] != -1) {
                    i7 = iArr4.length;
                }
            }
            int[] iArr5 = this.f24015e;
            if (i7 >= iArr5.length && this.f24011a < iArr5.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr6 = this.f24015e;
                    if (i8 >= iArr6.length) {
                        break;
                    } else if (iArr6[i8] == -1) {
                        i7 = i8;
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            int[] iArr7 = this.f24015e;
            if (i7 >= iArr7.length) {
                i7 = iArr7.length;
                int i9 = this.f24014d * 2;
                this.f24014d = i9;
                this.f24020j = false;
                this.f24019i = i7 - 1;
                this.f24017g = Arrays.copyOf(this.f24017g, i9);
                this.f24015e = Arrays.copyOf(this.f24015e, this.f24014d);
                this.f24016f = Arrays.copyOf(this.f24016f, this.f24014d);
            }
            this.f24015e[i7] = gVar.f24058b;
            this.f24017g[i7] = f;
            if (i3 != -1) {
                int[] iArr8 = this.f24016f;
                iArr8[i7] = iArr8[i3];
                iArr8[i3] = i7;
            } else {
                this.f24016f[i7] = this.f24018h;
                this.f24018h = i7;
            }
            gVar.f24068l++;
            gVar.m1664a(this.f24012b);
            this.f24011a++;
            if (!this.f24020j) {
                this.f24019i++;
            }
            int i10 = this.f24019i;
            int[] iArr9 = this.f24015e;
            if (i10 >= iArr9.length) {
                this.f24020j = true;
                this.f24019i = iArr9.length - 1;
            }
        }
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: c */
    public final float mo1657c(SolverVariable gVar) {
        int i = this.f24018h;
        for (int i2 = 0; i != -1 && i2 < this.f24011a; i2++) {
            if (this.f24015e[i] == gVar.f24058b) {
                return this.f24017g[i];
            }
            i = this.f24016f[i];
        }
        return 0.0f;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    public final void clear() {
        int i = this.f24018h;
        for (int i2 = 0; i != -1 && i2 < this.f24011a; i2++) {
            SolverVariable gVar = this.f24013c.f24029d[this.f24015e[i]];
            if (gVar != null) {
                gVar.m1663b(this.f24012b);
            }
            i = this.f24016f[i];
        }
        this.f24018h = -1;
        this.f24019i = -1;
        this.f24020j = false;
        this.f24011a = 0;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: d */
    public boolean mo1656d(SolverVariable gVar) {
        int i = this.f24018h;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f24011a; i2++) {
            if (this.f24015e[i] == gVar.f24058b) {
                return true;
            }
            i = this.f24016f[i];
        }
        return false;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: e */
    public int mo1655e() {
        return this.f24011a;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: f */
    public float mo1654f(ArrayRow bVar, boolean z) {
        float c = mo1657c(bVar.f24021a);
        mo1652h(bVar.f24021a, z);
        ArrayRow.AbstractC6316a aVar = bVar.f24024d;
        int e = aVar.mo1655e();
        for (int i = 0; i < e; i++) {
            SolverVariable i2 = aVar.mo1651i(i);
            mo1658b(i2, aVar.mo1657c(i2) * c, z);
        }
        return c;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: g */
    public final void mo1653g(SolverVariable gVar, float f) {
        if (f == 0.0f) {
            mo1652h(gVar, true);
            return;
        }
        int i = this.f24018h;
        if (i == -1) {
            this.f24018h = 0;
            this.f24017g[0] = f;
            this.f24015e[0] = gVar.f24058b;
            this.f24016f[0] = -1;
            gVar.f24068l++;
            gVar.m1664a(this.f24012b);
            this.f24011a++;
            if (!this.f24020j) {
                int i2 = this.f24019i + 1;
                this.f24019i = i2;
                int[] iArr = this.f24015e;
                if (i2 >= iArr.length) {
                    this.f24020j = true;
                    this.f24019i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f24011a; i4++) {
            int[] iArr2 = this.f24015e;
            int i5 = iArr2[i];
            int i6 = gVar.f24058b;
            if (i5 == i6) {
                this.f24017g[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f24016f[i];
        }
        int i7 = this.f24019i;
        i7++;
        if (this.f24020j) {
            int[] iArr3 = this.f24015e;
            if (iArr3[i7] != -1) {
                i7 = iArr3.length;
            }
        }
        int[] iArr4 = this.f24015e;
        if (i7 >= iArr4.length && this.f24011a < iArr4.length) {
            int i8 = 0;
            while (true) {
                int[] iArr5 = this.f24015e;
                if (i8 >= iArr5.length) {
                    break;
                } else if (iArr5[i8] == -1) {
                    i7 = i8;
                    break;
                } else {
                    i8++;
                }
            }
        }
        int[] iArr6 = this.f24015e;
        if (i7 >= iArr6.length) {
            i7 = iArr6.length;
            int i9 = this.f24014d * 2;
            this.f24014d = i9;
            this.f24020j = false;
            this.f24019i = i7 - 1;
            this.f24017g = Arrays.copyOf(this.f24017g, i9);
            this.f24015e = Arrays.copyOf(this.f24015e, this.f24014d);
            this.f24016f = Arrays.copyOf(this.f24016f, this.f24014d);
        }
        this.f24015e[i7] = gVar.f24058b;
        this.f24017g[i7] = f;
        if (i3 != -1) {
            int[] iArr7 = this.f24016f;
            iArr7[i7] = iArr7[i3];
            iArr7[i3] = i7;
        } else {
            this.f24016f[i7] = this.f24018h;
            this.f24018h = i7;
        }
        gVar.f24068l++;
        gVar.m1664a(this.f24012b);
        int i10 = this.f24011a + 1;
        this.f24011a = i10;
        if (!this.f24020j) {
            this.f24019i++;
        }
        int[] iArr8 = this.f24015e;
        if (i10 >= iArr8.length) {
            this.f24020j = true;
        }
        if (this.f24019i >= iArr8.length) {
            this.f24020j = true;
            this.f24019i = iArr8.length - 1;
        }
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: h */
    public final float mo1652h(SolverVariable gVar, boolean z) {
        int i = this.f24018h;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f24011a) {
            if (this.f24015e[i] == gVar.f24058b) {
                if (i == this.f24018h) {
                    this.f24018h = this.f24016f[i];
                } else {
                    int[] iArr = this.f24016f;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    gVar.m1663b(this.f24012b);
                }
                gVar.f24068l--;
                this.f24011a--;
                this.f24015e[i] = -1;
                if (this.f24020j) {
                    this.f24019i = i;
                }
                return this.f24017g[i];
            }
            i = this.f24016f[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: i */
    public SolverVariable mo1651i(int i) {
        int i2 = this.f24018h;
        for (int i3 = 0; i2 != -1 && i3 < this.f24011a; i3++) {
            if (i3 == i) {
                return this.f24013c.f24029d[this.f24015e[i2]];
            }
            i2 = this.f24016f[i2];
        }
        return null;
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: j */
    public void mo1650j(float f) {
        int i = this.f24018h;
        for (int i2 = 0; i != -1 && i2 < this.f24011a; i2++) {
            float[] fArr = this.f24017g;
            fArr[i] = fArr[i] / f;
            i = this.f24016f[i];
        }
    }

    @Override // tencent.p736x.ArrayRow.AbstractC6316a
    /* renamed from: k */
    public void mo1649k() {
        int i = this.f24018h;
        for (int i2 = 0; i != -1 && i2 < this.f24011a; i2++) {
            float[] fArr = this.f24017g;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f24016f[i];
        }
    }

    public String toString() {
        int i = this.f24018h;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f24011a; i2++) {
            StringBuilder T = outline.m3646T(outline.m3662D(str, " -> "));
            T.append(this.f24017g[i]);
            T.append(" : ");
            StringBuilder T2 = outline.m3646T(T.toString());
            T2.append(this.f24013c.f24029d[this.f24015e[i]]);
            str = T2.toString();
            i = this.f24016f[i];
        }
        return str;
    }
}
