package p006b.p021e.p024b;

import java.util.Arrays;
import p006b.p021e.p024b.C0961b;

/* renamed from: b.e.b.a */
/* loaded from: classes.dex */
public class C0960a implements C0961b.AbstractC0962a {

    /* renamed from: a */
    private static float f4993a = 0.001f;

    /* renamed from: c */
    private final C0961b f4995c;

    /* renamed from: d */
    protected final C0963c f4996d;

    /* renamed from: b */
    int f4994b = 0;

    /* renamed from: e */
    private int f4997e = 8;

    /* renamed from: f */
    private C0973i f4998f = null;

    /* renamed from: g */
    private int[] f4999g = new int[8];

    /* renamed from: h */
    private int[] f5000h = new int[8];

    /* renamed from: i */
    private float[] f5001i = new float[8];

    /* renamed from: j */
    private int f5002j = -1;

    /* renamed from: k */
    private int f5003k = -1;

    /* renamed from: l */
    private boolean f5004l = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0960a(C0961b c0961b, C0963c c0963c) {
        this.f4995c = c0961b;
        this.f4996d = c0963c;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: a */
    public int mo23433a() {
        return this.f4994b;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: b */
    public C0973i mo23432b(int i) {
        int i2 = this.f5002j;
        for (int i3 = 0; i2 != -1 && i3 < this.f4994b; i3++) {
            if (i3 == i) {
                return this.f4996d.f5014d[this.f4999g[i2]];
            }
            i2 = this.f5000h[i2];
        }
        return null;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: c */
    public void mo23431c() {
        int i = this.f5002j;
        for (int i2 = 0; i != -1 && i2 < this.f4994b; i2++) {
            float[] fArr = this.f5001i;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f5000h[i];
        }
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    public final void clear() {
        int i = this.f5002j;
        for (int i2 = 0; i != -1 && i2 < this.f4994b; i2++) {
            C0973i c0973i = this.f4996d.f5014d[this.f4999g[i]];
            if (c0973i != null) {
                c0973i.m23438c(this.f4995c);
            }
            i = this.f5000h[i];
        }
        this.f5002j = -1;
        this.f5003k = -1;
        this.f5004l = false;
        this.f4994b = 0;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: d */
    public float mo23430d(int i) {
        int i2 = this.f5002j;
        for (int i3 = 0; i2 != -1 && i3 < this.f4994b; i3++) {
            if (i3 == i) {
                return this.f5001i[i2];
            }
            i2 = this.f5000h[i2];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: e */
    public void mo23429e(C0973i c0973i, float f, boolean z) {
        float f2 = f4993a;
        if (f <= (-f2) || f >= f2) {
            int i = this.f5002j;
            if (i == -1) {
                this.f5002j = 0;
                this.f5001i[0] = f;
                this.f4999g[0] = c0973i.f5057d;
                this.f5000h[0] = -1;
                c0973i.f5067n++;
                c0973i.m23440a(this.f4995c);
                this.f4994b++;
                if (this.f5004l) {
                    return;
                }
                int i2 = this.f5003k + 1;
                this.f5003k = i2;
                int[] iArr = this.f4999g;
                if (i2 < iArr.length) {
                    return;
                }
                this.f5004l = true;
                this.f5003k = iArr.length - 1;
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f4994b; i4++) {
                int[] iArr2 = this.f4999g;
                int i5 = iArr2[i];
                int i6 = c0973i.f5057d;
                if (i5 == i6) {
                    float[] fArr = this.f5001i;
                    float f3 = fArr[i] + f;
                    float f4 = f4993a;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 != 0.0f) {
                        return;
                    }
                    if (i == this.f5002j) {
                        this.f5002j = this.f5000h[i];
                    } else {
                        int[] iArr3 = this.f5000h;
                        iArr3[i3] = iArr3[i];
                    }
                    if (z) {
                        c0973i.m23438c(this.f4995c);
                    }
                    if (this.f5004l) {
                        this.f5003k = i;
                    }
                    c0973i.f5067n--;
                    this.f4994b--;
                    return;
                }
                if (iArr2[i] < i6) {
                    i3 = i;
                }
                i = this.f5000h[i];
            }
            int i7 = this.f5003k;
            int i8 = i7 + 1;
            if (this.f5004l) {
                int[] iArr4 = this.f4999g;
                if (iArr4[i7] != -1) {
                    i7 = iArr4.length;
                }
            } else {
                i7 = i8;
            }
            int[] iArr5 = this.f4999g;
            if (i7 >= iArr5.length && this.f4994b < iArr5.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr6 = this.f4999g;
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
            int[] iArr7 = this.f4999g;
            if (i7 >= iArr7.length) {
                i7 = iArr7.length;
                int i10 = this.f4997e * 2;
                this.f4997e = i10;
                this.f5004l = false;
                this.f5003k = i7 - 1;
                this.f5001i = Arrays.copyOf(this.f5001i, i10);
                this.f4999g = Arrays.copyOf(this.f4999g, this.f4997e);
                this.f5000h = Arrays.copyOf(this.f5000h, this.f4997e);
            }
            this.f4999g[i7] = c0973i.f5057d;
            this.f5001i[i7] = f;
            int[] iArr8 = this.f5000h;
            if (i3 != -1) {
                iArr8[i7] = iArr8[i3];
                iArr8[i3] = i7;
            } else {
                iArr8[i7] = this.f5002j;
                this.f5002j = i7;
            }
            c0973i.f5067n++;
            c0973i.m23440a(this.f4995c);
            this.f4994b++;
            if (!this.f5004l) {
                this.f5003k++;
            }
            int i11 = this.f5003k;
            int[] iArr9 = this.f4999g;
            if (i11 < iArr9.length) {
                return;
            }
            this.f5004l = true;
            this.f5003k = iArr9.length - 1;
        }
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: f */
    public final float mo23428f(C0973i c0973i) {
        int i = this.f5002j;
        for (int i2 = 0; i != -1 && i2 < this.f4994b; i2++) {
            if (this.f4999g[i] == c0973i.f5057d) {
                return this.f5001i[i];
            }
            i = this.f5000h[i];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: g */
    public boolean mo23427g(C0973i c0973i) {
        int i = this.f5002j;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f4994b; i2++) {
            if (this.f4999g[i] == c0973i.f5057d) {
                return true;
            }
            i = this.f5000h[i];
        }
        return false;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: h */
    public float mo23426h(C0961b c0961b, boolean z) {
        float mo23428f = mo23428f(c0961b.f5005a);
        mo23424j(c0961b.f5005a, z);
        C0961b.AbstractC0962a abstractC0962a = c0961b.f5009e;
        int mo23433a = abstractC0962a.mo23433a();
        for (int i = 0; i < mo23433a; i++) {
            C0973i mo23432b = abstractC0962a.mo23432b(i);
            mo23429e(mo23432b, abstractC0962a.mo23428f(mo23432b) * mo23428f, z);
        }
        return mo23428f;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: i */
    public final void mo23425i(C0973i c0973i, float f) {
        if (f == 0.0f) {
            mo23424j(c0973i, true);
            return;
        }
        int i = this.f5002j;
        if (i == -1) {
            this.f5002j = 0;
            this.f5001i[0] = f;
            this.f4999g[0] = c0973i.f5057d;
            this.f5000h[0] = -1;
            c0973i.f5067n++;
            c0973i.m23440a(this.f4995c);
            this.f4994b++;
            if (this.f5004l) {
                return;
            }
            int i2 = this.f5003k + 1;
            this.f5003k = i2;
            int[] iArr = this.f4999g;
            if (i2 < iArr.length) {
                return;
            }
            this.f5004l = true;
            this.f5003k = iArr.length - 1;
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f4994b; i4++) {
            int[] iArr2 = this.f4999g;
            int i5 = iArr2[i];
            int i6 = c0973i.f5057d;
            if (i5 == i6) {
                this.f5001i[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f5000h[i];
        }
        int i7 = this.f5003k;
        int i8 = i7 + 1;
        if (this.f5004l) {
            int[] iArr3 = this.f4999g;
            if (iArr3[i7] != -1) {
                i7 = iArr3.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr4 = this.f4999g;
        if (i7 >= iArr4.length && this.f4994b < iArr4.length) {
            int i9 = 0;
            while (true) {
                int[] iArr5 = this.f4999g;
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
        int[] iArr6 = this.f4999g;
        if (i7 >= iArr6.length) {
            i7 = iArr6.length;
            int i10 = this.f4997e * 2;
            this.f4997e = i10;
            this.f5004l = false;
            this.f5003k = i7 - 1;
            this.f5001i = Arrays.copyOf(this.f5001i, i10);
            this.f4999g = Arrays.copyOf(this.f4999g, this.f4997e);
            this.f5000h = Arrays.copyOf(this.f5000h, this.f4997e);
        }
        this.f4999g[i7] = c0973i.f5057d;
        this.f5001i[i7] = f;
        int[] iArr7 = this.f5000h;
        if (i3 != -1) {
            iArr7[i7] = iArr7[i3];
            iArr7[i3] = i7;
        } else {
            iArr7[i7] = this.f5002j;
            this.f5002j = i7;
        }
        c0973i.f5067n++;
        c0973i.m23440a(this.f4995c);
        int i11 = this.f4994b + 1;
        this.f4994b = i11;
        if (!this.f5004l) {
            this.f5003k++;
        }
        int[] iArr8 = this.f4999g;
        if (i11 >= iArr8.length) {
            this.f5004l = true;
        }
        if (this.f5003k < iArr8.length) {
            return;
        }
        this.f5004l = true;
        this.f5003k = iArr8.length - 1;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: j */
    public final float mo23424j(C0973i c0973i, boolean z) {
        if (this.f4998f == c0973i) {
            this.f4998f = null;
        }
        int i = this.f5002j;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f4994b) {
            if (this.f4999g[i] == c0973i.f5057d) {
                if (i == this.f5002j) {
                    this.f5002j = this.f5000h[i];
                } else {
                    int[] iArr = this.f5000h;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    c0973i.m23438c(this.f4995c);
                }
                c0973i.f5067n--;
                this.f4994b--;
                this.f4999g[i] = -1;
                if (this.f5004l) {
                    this.f5003k = i;
                }
                return this.f5001i[i];
            }
            i2++;
            i3 = i;
            i = this.f5000h[i];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: k */
    public void mo23423k(float f) {
        int i = this.f5002j;
        for (int i2 = 0; i != -1 && i2 < this.f4994b; i2++) {
            float[] fArr = this.f5001i;
            fArr[i] = fArr[i] / f;
            i = this.f5000h[i];
        }
    }

    public String toString() {
        int i = this.f5002j;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f4994b; i2++) {
            str = ((str + " -> ") + this.f5001i[i] + " : ") + this.f4996d.f5014d[this.f4999g[i]];
            i = this.f5000h[i];
        }
        return str;
    }
}
