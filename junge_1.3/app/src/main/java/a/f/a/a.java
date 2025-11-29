package a.f.a;

import a.f.a.g;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    public final b f608b;

    /* renamed from: c  reason: collision with root package name */
    public final c f609c;

    /* renamed from: a  reason: collision with root package name */
    public int f607a = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f610d = 8;

    /* renamed from: e  reason: collision with root package name */
    public int[] f611e = new int[8];

    /* renamed from: f  reason: collision with root package name */
    public int[] f612f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    public float[] f613g = new float[8];
    public int h = -1;
    public int i = -1;
    public boolean j = false;

    public a(b bVar, c cVar) {
        this.f608b = bVar;
        this.f609c = cVar;
    }

    public final void a(g gVar, float f2, boolean z) {
        if (f2 != 0.0f) {
            int i = this.h;
            if (i == -1) {
                this.h = 0;
                this.f613g[0] = f2;
                this.f611e[0] = gVar.f630a;
                this.f612f[0] = -1;
                gVar.i++;
                gVar.a(this.f608b);
                this.f607a++;
                if (!this.j) {
                    int i2 = this.i + 1;
                    this.i = i2;
                    int[] iArr = this.f611e;
                    if (i2 >= iArr.length) {
                        this.j = true;
                        this.i = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f607a; i4++) {
                int[] iArr2 = this.f611e;
                int i5 = iArr2[i];
                int i6 = gVar.f630a;
                if (i5 == i6) {
                    float[] fArr = this.f613g;
                    fArr[i] = fArr[i] + f2;
                    if (fArr[i] == 0.0f) {
                        if (i == this.h) {
                            this.h = this.f612f[i];
                        } else {
                            int[] iArr3 = this.f612f;
                            iArr3[i3] = iArr3[i];
                        }
                        if (z) {
                            gVar.b(this.f608b);
                        }
                        if (this.j) {
                            this.i = i;
                        }
                        gVar.i--;
                        this.f607a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i] < i6) {
                    i3 = i;
                }
                i = this.f612f[i];
            }
            int i7 = this.i;
            i7++;
            if (this.j) {
                int[] iArr4 = this.f611e;
                if (iArr4[i7] != -1) {
                    i7 = iArr4.length;
                }
            }
            int[] iArr5 = this.f611e;
            if (i7 >= iArr5.length && this.f607a < iArr5.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr6 = this.f611e;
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
            int[] iArr7 = this.f611e;
            if (i7 >= iArr7.length) {
                i7 = iArr7.length;
                int i9 = this.f610d * 2;
                this.f610d = i9;
                this.j = false;
                this.i = i7 - 1;
                this.f613g = Arrays.copyOf(this.f613g, i9);
                this.f611e = Arrays.copyOf(this.f611e, this.f610d);
                this.f612f = Arrays.copyOf(this.f612f, this.f610d);
            }
            this.f611e[i7] = gVar.f630a;
            this.f613g[i7] = f2;
            int[] iArr8 = this.f612f;
            if (i3 != -1) {
                iArr8[i7] = iArr8[i3];
                iArr8[i3] = i7;
            } else {
                iArr8[i7] = this.h;
                this.h = i7;
            }
            gVar.i++;
            gVar.a(this.f608b);
            this.f607a++;
            if (!this.j) {
                this.i++;
            }
            int i10 = this.i;
            int[] iArr9 = this.f611e;
            if (i10 >= iArr9.length) {
                this.j = true;
                this.i = iArr9.length - 1;
            }
        }
    }

    public final void b() {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f607a; i2++) {
            g gVar = this.f609c.f620c[this.f611e[i]];
            if (gVar != null) {
                gVar.b(this.f608b);
            }
            i = this.f612f[i];
        }
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.f607a = 0;
    }

    public final float c(g gVar) {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f607a; i2++) {
            if (this.f611e[i] == gVar.f630a) {
                return this.f613g[i];
            }
            i = this.f612f[i];
        }
        return 0.0f;
    }

    public g d(boolean[] zArr, g gVar) {
        g.a aVar;
        int i = this.h;
        g gVar2 = null;
        float f2 = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.f607a; i2++) {
            float[] fArr = this.f613g;
            if (fArr[i] < 0.0f) {
                g gVar3 = this.f609c.f620c[this.f611e[i]];
                if ((zArr == null || !zArr[gVar3.f630a]) && gVar3 != gVar && ((aVar = gVar3.f635f) == g.a.SLACK || aVar == g.a.ERROR)) {
                    float f3 = fArr[i];
                    if (f3 < f2) {
                        f2 = f3;
                        gVar2 = gVar3;
                    }
                }
            }
            i = this.f612f[i];
        }
        return gVar2;
    }

    public final g e(int i) {
        int i2 = this.h;
        for (int i3 = 0; i2 != -1 && i3 < this.f607a; i3++) {
            if (i3 == i) {
                return this.f609c.f620c[this.f611e[i2]];
            }
            i2 = this.f612f[i2];
        }
        return null;
    }

    public final float f(int i) {
        int i2 = this.h;
        for (int i3 = 0; i2 != -1 && i3 < this.f607a; i3++) {
            if (i3 == i) {
                return this.f613g[i2];
            }
            i2 = this.f612f[i2];
        }
        return 0.0f;
    }

    public final boolean g(g gVar) {
        return gVar.i <= 1;
    }

    public final void h(g gVar, float f2) {
        if (f2 == 0.0f) {
            i(gVar, true);
            return;
        }
        int i = this.h;
        if (i == -1) {
            this.h = 0;
            this.f613g[0] = f2;
            this.f611e[0] = gVar.f630a;
            this.f612f[0] = -1;
            gVar.i++;
            gVar.a(this.f608b);
            this.f607a++;
            if (!this.j) {
                int i2 = this.i + 1;
                this.i = i2;
                int[] iArr = this.f611e;
                if (i2 >= iArr.length) {
                    this.j = true;
                    this.i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f607a; i4++) {
            int[] iArr2 = this.f611e;
            int i5 = iArr2[i];
            int i6 = gVar.f630a;
            if (i5 == i6) {
                this.f613g[i] = f2;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f612f[i];
        }
        int i7 = this.i;
        i7++;
        if (this.j) {
            int[] iArr3 = this.f611e;
            if (iArr3[i7] != -1) {
                i7 = iArr3.length;
            }
        }
        int[] iArr4 = this.f611e;
        if (i7 >= iArr4.length && this.f607a < iArr4.length) {
            int i8 = 0;
            while (true) {
                int[] iArr5 = this.f611e;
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
        int[] iArr6 = this.f611e;
        if (i7 >= iArr6.length) {
            i7 = iArr6.length;
            int i9 = this.f610d * 2;
            this.f610d = i9;
            this.j = false;
            this.i = i7 - 1;
            this.f613g = Arrays.copyOf(this.f613g, i9);
            this.f611e = Arrays.copyOf(this.f611e, this.f610d);
            this.f612f = Arrays.copyOf(this.f612f, this.f610d);
        }
        this.f611e[i7] = gVar.f630a;
        this.f613g[i7] = f2;
        int[] iArr7 = this.f612f;
        if (i3 != -1) {
            iArr7[i7] = iArr7[i3];
            iArr7[i3] = i7;
        } else {
            iArr7[i7] = this.h;
            this.h = i7;
        }
        gVar.i++;
        gVar.a(this.f608b);
        int i10 = this.f607a + 1;
        this.f607a = i10;
        if (!this.j) {
            this.i++;
        }
        int[] iArr8 = this.f611e;
        if (i10 >= iArr8.length) {
            this.j = true;
        }
        if (this.i >= iArr8.length) {
            this.j = true;
            this.i = iArr8.length - 1;
        }
    }

    public final float i(g gVar, boolean z) {
        int i = this.h;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f607a) {
            if (this.f611e[i] == gVar.f630a) {
                if (i == this.h) {
                    this.h = this.f612f[i];
                } else {
                    int[] iArr = this.f612f;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    gVar.b(this.f608b);
                }
                gVar.i--;
                this.f607a--;
                this.f611e[i] = -1;
                if (this.j) {
                    this.i = i;
                }
                return this.f613g[i];
            }
            i = this.f612f[i];
            i2++;
            i3 = i;
        }
        return 0.0f;
    }

    public String toString() {
        int i = this.h;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f607a; i2++) {
            StringBuilder i3 = b.a.a.a.a.i(b.a.a.a.a.e(str, " -> "));
            i3.append(this.f613g[i]);
            i3.append(" : ");
            StringBuilder i4 = b.a.a.a.a.i(i3.toString());
            i4.append(this.f609c.f620c[this.f611e[i]]);
            str = i4.toString();
            i = this.f612f[i];
        }
        return str;
    }
}
