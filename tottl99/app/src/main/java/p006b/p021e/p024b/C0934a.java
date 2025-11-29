package p006b.p021e.p024b;

import java.util.Arrays;
import p006b.p021e.p024b.C0935b;

/* renamed from: b.e.b.a */
/* loaded from: classes.dex */
public class C0934a implements C0935b.AbstractC0936a {

    /* renamed from: a */
    private static float f5002a = 0.001f;

    /* renamed from: c */
    private final C0935b f5004c;

    /* renamed from: d */
    protected final C0937c f5005d;

    /* renamed from: b */
    int f5003b = 0;

    /* renamed from: e */
    private int f5006e = 8;

    /* renamed from: f */
    private C0947i f5007f = null;

    /* renamed from: g */
    private int[] f5008g = new int[8];

    /* renamed from: h */
    private int[] f5009h = new int[8];

    /* renamed from: i */
    private float[] f5010i = new float[8];

    /* renamed from: j */
    private int f5011j = -1;

    /* renamed from: k */
    private int f5012k = -1;

    /* renamed from: l */
    private boolean f5013l = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0934a(C0935b c0935b, C0937c c0937c) {
        this.f5004c = c0935b;
        this.f5005d = c0937c;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: a */
    public int mo5450a() {
        return this.f5003b;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: b */
    public C0947i mo5451b(int i) {
        int i2 = this.f5011j;
        for (int i3 = 0; i2 != -1 && i3 < this.f5003b; i3++) {
            if (i3 == i) {
                return this.f5005d.f5023d[this.f5008g[i2]];
            }
            i2 = this.f5009h[i2];
        }
        return null;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: c */
    public void mo5452c() {
        int i = this.f5011j;
        for (int i2 = 0; i != -1 && i2 < this.f5003b; i2++) {
            float[] fArr = this.f5010i;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f5009h[i];
        }
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    public final void clear() {
        int i = this.f5011j;
        for (int i2 = 0; i != -1 && i2 < this.f5003b; i2++) {
            C0947i c0947i = this.f5005d.f5023d[this.f5008g[i]];
            if (c0947i != null) {
                c0947i.mo5529c(this.f5004c);
            }
            i = this.f5009h[i];
        }
        this.f5011j = -1;
        this.f5012k = -1;
        this.f5013l = false;
        this.f5003b = 0;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: d */
    public float mo5454d(int i) {
        int i2 = this.f5011j;
        for (int i3 = 0; i2 != -1 && i3 < this.f5003b; i3++) {
            if (i3 == i) {
                return this.f5010i[i2];
            }
            i2 = this.f5009h[i2];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: e */
    public void mo5455e(C0947i c0947i, float f, boolean z) {
        float f2 = f5002a;
        if (f <= (-f2) || f >= f2) {
            int i = this.f5011j;
            if (i == -1) {
                this.f5011j = 0;
                this.f5010i[0] = f;
                this.f5008g[0] = c0947i.f5066d;
                this.f5009h[0] = -1;
                c0947i.f5076n++;
                c0947i.mo5528a(this.f5004c);
                this.f5003b++;
                if (this.f5013l) {
                    return;
                }
                int i2 = this.f5012k + 1;
                this.f5012k = i2;
                int[] iArr = this.f5008g;
                if (i2 < iArr.length) {
                    return;
                }
                this.f5013l = true;
                this.f5012k = iArr.length - 1;
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f5003b; i4++) {
                int[] iArr2 = this.f5008g;
                int i5 = iArr2[i];
                int i6 = c0947i.f5066d;
                if (i5 == i6) {
                    float[] fArr = this.f5010i;
                    float f3 = fArr[i] + f;
                    float f4 = f5002a;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 != 0.0f) {
                        return;
                    }
                    if (i == this.f5011j) {
                        this.f5011j = this.f5009h[i];
                    } else {
                        int[] iArr3 = this.f5009h;
                        iArr3[i3] = iArr3[i];
                    }
                    if (z) {
                        c0947i.mo5529c(this.f5004c);
                    }
                    if (this.f5013l) {
                        this.f5012k = i;
                    }
                    c0947i.f5076n--;
                    this.f5003b--;
                    return;
                }
                if (iArr2[i] < i6) {
                    i3 = i;
                }
                i = this.f5009h[i];
            }
            int i7 = this.f5012k;
            int i8 = i7 + 1;
            if (this.f5013l) {
                int[] iArr4 = this.f5008g;
                if (iArr4[i7] != -1) {
                    i7 = iArr4.length;
                }
            } else {
                i7 = i8;
            }
            int[] iArr5 = this.f5008g;
            if (i7 >= iArr5.length && this.f5003b < iArr5.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr6 = this.f5008g;
                    if (i9 >= iArr6.length) {
                        break;
                    } else if (iArr6[i9] == -1) {
                        i7 = i9;
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            int[] iArr7 = this.f5008g;
            if (i7 >= iArr7.length) {
                i7 = iArr7.length;
                int i10 = this.f5006e * 2;
                this.f5006e = i10;
                this.f5013l = false;
                this.f5012k = i7 - 1;
                this.f5010i = Arrays.copyOf(this.f5010i, i10);
                this.f5008g = Arrays.copyOf(this.f5008g, this.f5006e);
                this.f5009h = Arrays.copyOf(this.f5009h, this.f5006e);
            }
            this.f5008g[i7] = c0947i.f5066d;
            this.f5010i[i7] = f;
            int[] iArr8 = this.f5009h;
            if (i3 != -1) {
                iArr8[i7] = iArr8[i3];
                iArr8[i3] = i7;
            } else {
                iArr8[i7] = this.f5011j;
                this.f5011j = i7;
            }
            c0947i.f5076n++;
            c0947i.mo5528a(this.f5004c);
            this.f5003b++;
            if (!this.f5013l) {
                this.f5012k++;
            }
            int i11 = this.f5012k;
            int[] iArr9 = this.f5008g;
            if (i11 < iArr9.length) {
                return;
            }
            this.f5013l = true;
            this.f5012k = iArr9.length - 1;
        }
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: f */
    public final float mo5456f(C0947i c0947i) {
        int i = this.f5011j;
        for (int i2 = 0; i != -1 && i2 < this.f5003b; i2++) {
            if (this.f5008g[i] == c0947i.f5066d) {
                return this.f5010i[i];
            }
            i = this.f5009h[i];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: g */
    public boolean mo5457g(C0947i c0947i) {
        int i = this.f5011j;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f5003b; i2++) {
            if (this.f5008g[i] == c0947i.f5066d) {
                return true;
            }
            i = this.f5009h[i];
        }
        return false;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: h */
    public float mo5458h(C0935b c0935b, boolean z) {
        float mo5456f = mo5456f(c0935b.f5014a);
        mo5460j(c0935b.f5014a, z);
        C0935b.AbstractC0936a abstractC0936a = c0935b.f5018e;
        int mo5450a = abstractC0936a.mo5450a();
        for (int i = 0; i < mo5450a; i++) {
            C0947i mo5451b = abstractC0936a.mo5451b(i);
            mo5455e(mo5451b, abstractC0936a.mo5456f(mo5451b) * mo5456f, z);
        }
        return mo5456f;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: i */
    public final void mo5459i(C0947i c0947i, float f) {
        if (f == 0.0f) {
            mo5460j(c0947i, true);
            return;
        }
        int i = this.f5011j;
        if (i == -1) {
            this.f5011j = 0;
            this.f5010i[0] = f;
            this.f5008g[0] = c0947i.f5066d;
            this.f5009h[0] = -1;
            c0947i.f5076n++;
            c0947i.mo5528a(this.f5004c);
            this.f5003b++;
            if (this.f5013l) {
                return;
            }
            int i2 = this.f5012k + 1;
            this.f5012k = i2;
            int[] iArr = this.f5008g;
            if (i2 < iArr.length) {
                return;
            }
            this.f5013l = true;
            this.f5012k = iArr.length - 1;
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f5003b; i4++) {
            int[] iArr2 = this.f5008g;
            int i5 = iArr2[i];
            int i6 = c0947i.f5066d;
            if (i5 == i6) {
                this.f5010i[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f5009h[i];
        }
        int i7 = this.f5012k;
        int i8 = i7 + 1;
        if (this.f5013l) {
            int[] iArr3 = this.f5008g;
            if (iArr3[i7] != -1) {
                i7 = iArr3.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr4 = this.f5008g;
        if (i7 >= iArr4.length && this.f5003b < iArr4.length) {
            int i9 = 0;
            while (true) {
                int[] iArr5 = this.f5008g;
                if (i9 >= iArr5.length) {
                    break;
                } else if (iArr5[i9] == -1) {
                    i7 = i9;
                    break;
                } else {
                    i9++;
                }
            }
        }
        int[] iArr6 = this.f5008g;
        if (i7 >= iArr6.length) {
            i7 = iArr6.length;
            int i10 = this.f5006e * 2;
            this.f5006e = i10;
            this.f5013l = false;
            this.f5012k = i7 - 1;
            this.f5010i = Arrays.copyOf(this.f5010i, i10);
            this.f5008g = Arrays.copyOf(this.f5008g, this.f5006e);
            this.f5009h = Arrays.copyOf(this.f5009h, this.f5006e);
        }
        this.f5008g[i7] = c0947i.f5066d;
        this.f5010i[i7] = f;
        int[] iArr7 = this.f5009h;
        if (i3 != -1) {
            iArr7[i7] = iArr7[i3];
            iArr7[i3] = i7;
        } else {
            iArr7[i7] = this.f5011j;
            this.f5011j = i7;
        }
        c0947i.f5076n++;
        c0947i.mo5528a(this.f5004c);
        int i11 = this.f5003b + 1;
        this.f5003b = i11;
        if (!this.f5013l) {
            this.f5012k++;
        }
        int[] iArr8 = this.f5008g;
        if (i11 >= iArr8.length) {
            this.f5013l = true;
        }
        if (this.f5012k < iArr8.length) {
            return;
        }
        this.f5013l = true;
        this.f5012k = iArr8.length - 1;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: j */
    public final float mo5460j(C0947i c0947i, boolean z) {
        if (this.f5007f == c0947i) {
            this.f5007f = null;
        }
        int i = this.f5011j;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f5003b) {
            if (this.f5008g[i] == c0947i.f5066d) {
                if (i == this.f5011j) {
                    this.f5011j = this.f5009h[i];
                } else {
                    int[] iArr = this.f5009h;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    c0947i.mo5529c(this.f5004c);
                }
                c0947i.f5076n--;
                this.f5003b--;
                this.f5008g[i] = -1;
                if (this.f5013l) {
                    this.f5012k = i;
                }
                return this.f5010i[i];
            }
            i2++;
            i3 = i;
            i = this.f5009h[i];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: k */
    public void mo5461k(float f) {
        int i = this.f5011j;
        for (int i2 = 0; i != -1 && i2 < this.f5003b; i2++) {
            float[] fArr = this.f5010i;
            fArr[i] = fArr[i] / f;
            i = this.f5009h[i];
        }
    }

    public String toString() {
        int i = this.f5011j;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f5003b; i2++) {
            str = ((str + " -> ") + this.f5010i[i] + " : ") + this.f5005d.f5023d[this.f5008g[i]];
            i = this.f5009h[i];
        }
        return str;
    }
}
