package p006b.p021e.p024b;

import java.util.Arrays;
import p006b.p021e.p024b.C0953b;

/* renamed from: b.e.b.a */
/* loaded from: classes.dex */
public class C0952a implements C0953b.AbstractC0954a {

    /* renamed from: a */
    private static float f5008a = 0.001f;

    /* renamed from: c */
    private final C0953b f5010c;

    /* renamed from: d */
    protected final C0955c f5011d;

    /* renamed from: b */
    int f5009b = 0;

    /* renamed from: e */
    private int f5012e = 8;

    /* renamed from: f */
    private C0965i f5013f = null;

    /* renamed from: g */
    private int[] f5014g = new int[8];

    /* renamed from: h */
    private int[] f5015h = new int[8];

    /* renamed from: i */
    private float[] f5016i = new float[8];

    /* renamed from: j */
    private int f5017j = -1;

    /* renamed from: k */
    private int f5018k = -1;

    /* renamed from: l */
    private boolean f5019l = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0952a(C0953b c0953b, C0955c c0955c) {
        this.f5010c = c0953b;
        this.f5011d = c0955c;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: a */
    public int mo22388a() {
        return this.f5009b;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: b */
    public C0965i mo22387b(int i) {
        int i2 = this.f5017j;
        for (int i3 = 0; i2 != -1 && i3 < this.f5009b; i3++) {
            if (i3 == i) {
                return this.f5011d.f5029d[this.f5014g[i2]];
            }
            i2 = this.f5015h[i2];
        }
        return null;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: c */
    public void mo22386c() {
        int i = this.f5017j;
        for (int i2 = 0; i != -1 && i2 < this.f5009b; i2++) {
            float[] fArr = this.f5016i;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f5015h[i];
        }
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    public final void clear() {
        int i = this.f5017j;
        for (int i2 = 0; i != -1 && i2 < this.f5009b; i2++) {
            C0965i c0965i = this.f5011d.f5029d[this.f5014g[i]];
            if (c0965i != null) {
                c0965i.m22393c(this.f5010c);
            }
            i = this.f5015h[i];
        }
        this.f5017j = -1;
        this.f5018k = -1;
        this.f5019l = false;
        this.f5009b = 0;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: d */
    public float mo22385d(int i) {
        int i2 = this.f5017j;
        for (int i3 = 0; i2 != -1 && i3 < this.f5009b; i3++) {
            if (i3 == i) {
                return this.f5016i[i2];
            }
            i2 = this.f5015h[i2];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: e */
    public void mo22384e(C0965i c0965i, float f, boolean z) {
        float f2 = f5008a;
        if (f <= (-f2) || f >= f2) {
            int i = this.f5017j;
            if (i == -1) {
                this.f5017j = 0;
                this.f5016i[0] = f;
                this.f5014g[0] = c0965i.f5072d;
                this.f5015h[0] = -1;
                c0965i.f5082n++;
                c0965i.m22395a(this.f5010c);
                this.f5009b++;
                if (this.f5019l) {
                    return;
                }
                int i2 = this.f5018k + 1;
                this.f5018k = i2;
                int[] iArr = this.f5014g;
                if (i2 < iArr.length) {
                    return;
                }
                this.f5019l = true;
                this.f5018k = iArr.length - 1;
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f5009b; i4++) {
                int[] iArr2 = this.f5014g;
                int i5 = iArr2[i];
                int i6 = c0965i.f5072d;
                if (i5 == i6) {
                    float[] fArr = this.f5016i;
                    float f3 = fArr[i] + f;
                    float f4 = f5008a;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 != 0.0f) {
                        return;
                    }
                    if (i == this.f5017j) {
                        this.f5017j = this.f5015h[i];
                    } else {
                        int[] iArr3 = this.f5015h;
                        iArr3[i3] = iArr3[i];
                    }
                    if (z) {
                        c0965i.m22393c(this.f5010c);
                    }
                    if (this.f5019l) {
                        this.f5018k = i;
                    }
                    c0965i.f5082n--;
                    this.f5009b--;
                    return;
                }
                if (iArr2[i] < i6) {
                    i3 = i;
                }
                i = this.f5015h[i];
            }
            int i7 = this.f5018k;
            int i8 = i7 + 1;
            if (this.f5019l) {
                int[] iArr4 = this.f5014g;
                if (iArr4[i7] != -1) {
                    i7 = iArr4.length;
                }
            } else {
                i7 = i8;
            }
            int[] iArr5 = this.f5014g;
            if (i7 >= iArr5.length && this.f5009b < iArr5.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr6 = this.f5014g;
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
            int[] iArr7 = this.f5014g;
            if (i7 >= iArr7.length) {
                i7 = iArr7.length;
                int i10 = this.f5012e * 2;
                this.f5012e = i10;
                this.f5019l = false;
                this.f5018k = i7 - 1;
                this.f5016i = Arrays.copyOf(this.f5016i, i10);
                this.f5014g = Arrays.copyOf(this.f5014g, this.f5012e);
                this.f5015h = Arrays.copyOf(this.f5015h, this.f5012e);
            }
            this.f5014g[i7] = c0965i.f5072d;
            this.f5016i[i7] = f;
            int[] iArr8 = this.f5015h;
            if (i3 != -1) {
                iArr8[i7] = iArr8[i3];
                iArr8[i3] = i7;
            } else {
                iArr8[i7] = this.f5017j;
                this.f5017j = i7;
            }
            c0965i.f5082n++;
            c0965i.m22395a(this.f5010c);
            this.f5009b++;
            if (!this.f5019l) {
                this.f5018k++;
            }
            int i11 = this.f5018k;
            int[] iArr9 = this.f5014g;
            if (i11 < iArr9.length) {
                return;
            }
            this.f5019l = true;
            this.f5018k = iArr9.length - 1;
        }
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: f */
    public final float mo22383f(C0965i c0965i) {
        int i = this.f5017j;
        for (int i2 = 0; i != -1 && i2 < this.f5009b; i2++) {
            if (this.f5014g[i] == c0965i.f5072d) {
                return this.f5016i[i];
            }
            i = this.f5015h[i];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: g */
    public boolean mo22382g(C0965i c0965i) {
        int i = this.f5017j;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f5009b; i2++) {
            if (this.f5014g[i] == c0965i.f5072d) {
                return true;
            }
            i = this.f5015h[i];
        }
        return false;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: h */
    public float mo22381h(C0953b c0953b, boolean z) {
        float mo22383f = mo22383f(c0953b.f5020a);
        mo22379j(c0953b.f5020a, z);
        C0953b.AbstractC0954a abstractC0954a = c0953b.f5024e;
        int mo22388a = abstractC0954a.mo22388a();
        for (int i = 0; i < mo22388a; i++) {
            C0965i mo22387b = abstractC0954a.mo22387b(i);
            mo22384e(mo22387b, abstractC0954a.mo22383f(mo22387b) * mo22383f, z);
        }
        return mo22383f;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: i */
    public final void mo22380i(C0965i c0965i, float f) {
        if (f == 0.0f) {
            mo22379j(c0965i, true);
            return;
        }
        int i = this.f5017j;
        if (i == -1) {
            this.f5017j = 0;
            this.f5016i[0] = f;
            this.f5014g[0] = c0965i.f5072d;
            this.f5015h[0] = -1;
            c0965i.f5082n++;
            c0965i.m22395a(this.f5010c);
            this.f5009b++;
            if (this.f5019l) {
                return;
            }
            int i2 = this.f5018k + 1;
            this.f5018k = i2;
            int[] iArr = this.f5014g;
            if (i2 < iArr.length) {
                return;
            }
            this.f5019l = true;
            this.f5018k = iArr.length - 1;
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f5009b; i4++) {
            int[] iArr2 = this.f5014g;
            int i5 = iArr2[i];
            int i6 = c0965i.f5072d;
            if (i5 == i6) {
                this.f5016i[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f5015h[i];
        }
        int i7 = this.f5018k;
        int i8 = i7 + 1;
        if (this.f5019l) {
            int[] iArr3 = this.f5014g;
            if (iArr3[i7] != -1) {
                i7 = iArr3.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr4 = this.f5014g;
        if (i7 >= iArr4.length && this.f5009b < iArr4.length) {
            int i9 = 0;
            while (true) {
                int[] iArr5 = this.f5014g;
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
        int[] iArr6 = this.f5014g;
        if (i7 >= iArr6.length) {
            i7 = iArr6.length;
            int i10 = this.f5012e * 2;
            this.f5012e = i10;
            this.f5019l = false;
            this.f5018k = i7 - 1;
            this.f5016i = Arrays.copyOf(this.f5016i, i10);
            this.f5014g = Arrays.copyOf(this.f5014g, this.f5012e);
            this.f5015h = Arrays.copyOf(this.f5015h, this.f5012e);
        }
        this.f5014g[i7] = c0965i.f5072d;
        this.f5016i[i7] = f;
        int[] iArr7 = this.f5015h;
        if (i3 != -1) {
            iArr7[i7] = iArr7[i3];
            iArr7[i3] = i7;
        } else {
            iArr7[i7] = this.f5017j;
            this.f5017j = i7;
        }
        c0965i.f5082n++;
        c0965i.m22395a(this.f5010c);
        int i11 = this.f5009b + 1;
        this.f5009b = i11;
        if (!this.f5019l) {
            this.f5018k++;
        }
        int[] iArr8 = this.f5014g;
        if (i11 >= iArr8.length) {
            this.f5019l = true;
        }
        if (this.f5018k < iArr8.length) {
            return;
        }
        this.f5019l = true;
        this.f5018k = iArr8.length - 1;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: j */
    public final float mo22379j(C0965i c0965i, boolean z) {
        if (this.f5013f == c0965i) {
            this.f5013f = null;
        }
        int i = this.f5017j;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f5009b) {
            if (this.f5014g[i] == c0965i.f5072d) {
                if (i == this.f5017j) {
                    this.f5017j = this.f5015h[i];
                } else {
                    int[] iArr = this.f5015h;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    c0965i.m22393c(this.f5010c);
                }
                c0965i.f5082n--;
                this.f5009b--;
                this.f5014g[i] = -1;
                if (this.f5019l) {
                    this.f5018k = i;
                }
                return this.f5016i[i];
            }
            i2++;
            i3 = i;
            i = this.f5015h[i];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: k */
    public void mo22378k(float f) {
        int i = this.f5017j;
        for (int i2 = 0; i != -1 && i2 < this.f5009b; i2++) {
            float[] fArr = this.f5016i;
            fArr[i] = fArr[i] / f;
            i = this.f5015h[i];
        }
    }

    public String toString() {
        int i = this.f5017j;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f5009b; i2++) {
            str = ((str + " -> ") + this.f5016i[i] + " : ") + this.f5011d.f5029d[this.f5014g[i]];
            i = this.f5015h[i];
        }
        return str;
    }
}
