package p006b.p021e.p024b;

import com.efs.sdk.base.Constants;
import java.util.Arrays;
import p006b.p021e.p024b.C0953b;

/* renamed from: b.e.b.j */
/* loaded from: classes.dex */
public class C0967j implements C0953b.AbstractC0954a {

    /* renamed from: a */
    private static float f5087a = 0.001f;

    /* renamed from: b */
    private final int f5088b = -1;

    /* renamed from: c */
    private int f5089c = 16;

    /* renamed from: d */
    private int f5090d = 16;

    /* renamed from: e */
    int[] f5091e = new int[16];

    /* renamed from: f */
    int[] f5092f = new int[16];

    /* renamed from: g */
    int[] f5093g = new int[16];

    /* renamed from: h */
    float[] f5094h = new float[16];

    /* renamed from: i */
    int[] f5095i = new int[16];

    /* renamed from: j */
    int[] f5096j = new int[16];

    /* renamed from: k */
    int f5097k = 0;

    /* renamed from: l */
    int f5098l = -1;

    /* renamed from: m */
    private final C0953b f5099m;

    /* renamed from: n */
    protected final C0955c f5100n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0967j(C0953b c0953b, C0955c c0955c) {
        this.f5099m = c0953b;
        this.f5100n = c0955c;
        clear();
    }

    /* renamed from: l */
    private void m22377l(C0965i c0965i, int i) {
        int[] iArr;
        int i2 = c0965i.f5072d % this.f5090d;
        int[] iArr2 = this.f5091e;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f5092f;
                if (iArr[i3] == -1) {
                    break;
                }
                i3 = iArr[i3];
            }
            iArr[i3] = i;
        }
        this.f5092f[i] = -1;
    }

    /* renamed from: m */
    private void m22376m(int i, C0965i c0965i, float f) {
        this.f5093g[i] = c0965i.f5072d;
        this.f5094h[i] = f;
        this.f5095i[i] = -1;
        this.f5096j[i] = -1;
        c0965i.m22395a(this.f5099m);
        c0965i.f5082n++;
        this.f5097k++;
    }

    /* renamed from: n */
    private int m22375n() {
        for (int i = 0; i < this.f5089c; i++) {
            if (this.f5093g[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: o */
    private void m22374o() {
        int i = this.f5089c * 2;
        this.f5093g = Arrays.copyOf(this.f5093g, i);
        this.f5094h = Arrays.copyOf(this.f5094h, i);
        this.f5095i = Arrays.copyOf(this.f5095i, i);
        this.f5096j = Arrays.copyOf(this.f5096j, i);
        this.f5092f = Arrays.copyOf(this.f5092f, i);
        for (int i2 = this.f5089c; i2 < i; i2++) {
            this.f5093g[i2] = -1;
            this.f5092f[i2] = -1;
        }
        this.f5089c = i;
    }

    /* renamed from: q */
    private void m22372q(int i, C0965i c0965i, float f) {
        int m22375n = m22375n();
        m22376m(m22375n, c0965i, f);
        if (i != -1) {
            this.f5095i[m22375n] = i;
            int[] iArr = this.f5096j;
            iArr[m22375n] = iArr[i];
            iArr[i] = m22375n;
        } else {
            this.f5095i[m22375n] = -1;
            if (this.f5097k > 0) {
                this.f5096j[m22375n] = this.f5098l;
                this.f5098l = m22375n;
            } else {
                this.f5096j[m22375n] = -1;
            }
        }
        int[] iArr2 = this.f5096j;
        if (iArr2[m22375n] != -1) {
            this.f5095i[iArr2[m22375n]] = m22375n;
        }
        m22377l(c0965i, m22375n);
    }

    /* renamed from: r */
    private void m22371r(C0965i c0965i) {
        int[] iArr;
        int i = c0965i.f5072d;
        int i2 = i % this.f5090d;
        int[] iArr2 = this.f5091e;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            return;
        }
        if (this.f5093g[i3] == i) {
            int[] iArr3 = this.f5092f;
            iArr2[i2] = iArr3[i3];
            iArr3[i3] = -1;
            return;
        }
        while (true) {
            iArr = this.f5092f;
            if (iArr[i3] == -1 || this.f5093g[iArr[i3]] == i) {
                break;
            }
            i3 = iArr[i3];
        }
        int i4 = iArr[i3];
        if (i4 == -1 || this.f5093g[i4] != i) {
            return;
        }
        iArr[i3] = iArr[i4];
        iArr[i4] = -1;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: a */
    public int mo22388a() {
        return this.f5097k;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: b */
    public C0965i mo22387b(int i) {
        int i2 = this.f5097k;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.f5098l;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.f5100n.f5029d[this.f5093g[i3]];
            }
            i3 = this.f5096j[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: c */
    public void mo22386c() {
        int i = this.f5097k;
        int i2 = this.f5098l;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f5094h;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f5096j[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    public void clear() {
        int i = this.f5097k;
        for (int i2 = 0; i2 < i; i2++) {
            C0965i mo22387b = mo22387b(i2);
            if (mo22387b != null) {
                mo22387b.m22393c(this.f5099m);
            }
        }
        for (int i3 = 0; i3 < this.f5089c; i3++) {
            this.f5093g[i3] = -1;
            this.f5092f[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f5090d; i4++) {
            this.f5091e[i4] = -1;
        }
        this.f5097k = 0;
        this.f5098l = -1;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: d */
    public float mo22385d(int i) {
        int i2 = this.f5097k;
        int i3 = this.f5098l;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f5094h[i3];
            }
            i3 = this.f5096j[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: e */
    public void mo22384e(C0965i c0965i, float f, boolean z) {
        float f2 = f5087a;
        if (f <= (-f2) || f >= f2) {
            int m22373p = m22373p(c0965i);
            if (m22373p == -1) {
                mo22380i(c0965i, f);
                return;
            }
            float[] fArr = this.f5094h;
            fArr[m22373p] = fArr[m22373p] + f;
            float f3 = fArr[m22373p];
            float f4 = f5087a;
            if (f3 <= (-f4) || fArr[m22373p] >= f4) {
                return;
            }
            fArr[m22373p] = 0.0f;
            mo22379j(c0965i, z);
        }
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: f */
    public float mo22383f(C0965i c0965i) {
        int m22373p = m22373p(c0965i);
        if (m22373p != -1) {
            return this.f5094h[m22373p];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: g */
    public boolean mo22382g(C0965i c0965i) {
        return m22373p(c0965i) != -1;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: h */
    public float mo22381h(C0953b c0953b, boolean z) {
        float mo22383f = mo22383f(c0953b.f5020a);
        mo22379j(c0953b.f5020a, z);
        C0967j c0967j = (C0967j) c0953b.f5024e;
        int mo22388a = c0967j.mo22388a();
        int i = 0;
        int i2 = 0;
        while (i < mo22388a) {
            int[] iArr = c0967j.f5093g;
            if (iArr[i2] != -1) {
                mo22384e(this.f5100n.f5029d[iArr[i2]], c0967j.f5094h[i2] * mo22383f, z);
                i++;
            }
            i2++;
        }
        return mo22383f;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: i */
    public void mo22380i(C0965i c0965i, float f) {
        float f2 = f5087a;
        if (f > (-f2) && f < f2) {
            mo22379j(c0965i, true);
            return;
        }
        if (this.f5097k == 0) {
            m22376m(0, c0965i, f);
            m22377l(c0965i, 0);
            this.f5098l = 0;
            return;
        }
        int m22373p = m22373p(c0965i);
        if (m22373p != -1) {
            this.f5094h[m22373p] = f;
            return;
        }
        if (this.f5097k + 1 >= this.f5089c) {
            m22374o();
        }
        int i = this.f5097k;
        int i2 = this.f5098l;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr = this.f5093g;
            int i5 = iArr[i2];
            int i6 = c0965i.f5072d;
            if (i5 == i6) {
                this.f5094h[i2] = f;
                return;
            }
            if (iArr[i2] < i6) {
                i3 = i2;
            }
            i2 = this.f5096j[i2];
            if (i2 == -1) {
                break;
            }
        }
        m22372q(i3, c0965i, f);
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: j */
    public float mo22379j(C0965i c0965i, boolean z) {
        int m22373p = m22373p(c0965i);
        if (m22373p == -1) {
            return 0.0f;
        }
        m22371r(c0965i);
        float f = this.f5094h[m22373p];
        if (this.f5098l == m22373p) {
            this.f5098l = this.f5096j[m22373p];
        }
        this.f5093g[m22373p] = -1;
        int[] iArr = this.f5095i;
        if (iArr[m22373p] != -1) {
            int[] iArr2 = this.f5096j;
            iArr2[iArr[m22373p]] = iArr2[m22373p];
        }
        int[] iArr3 = this.f5096j;
        if (iArr3[m22373p] != -1) {
            iArr[iArr3[m22373p]] = iArr[m22373p];
        }
        this.f5097k--;
        c0965i.f5082n--;
        if (z) {
            c0965i.m22393c(this.f5099m);
        }
        return f;
    }

    @Override // p006b.p021e.p024b.C0953b.AbstractC0954a
    /* renamed from: k */
    public void mo22378k(float f) {
        int i = this.f5097k;
        int i2 = this.f5098l;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f5094h;
            fArr[i2] = fArr[i2] / f;
            i2 = this.f5096j[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    /* renamed from: p */
    public int m22373p(C0965i c0965i) {
        int[] iArr;
        if (this.f5097k != 0 && c0965i != null) {
            int i = c0965i.f5072d;
            int i2 = this.f5091e[i % this.f5090d];
            if (i2 == -1) {
                return -1;
            }
            if (this.f5093g[i2] == i) {
                return i2;
            }
            while (true) {
                iArr = this.f5092f;
                if (iArr[i2] == -1 || this.f5093g[iArr[i2]] == i) {
                    break;
                }
                i2 = iArr[i2];
            }
            if (iArr[i2] != -1 && this.f5093g[iArr[i2]] == i) {
                return iArr[i2];
            }
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb;
        String str = hashCode() + " { ";
        int i = this.f5097k;
        for (int i2 = 0; i2 < i; i2++) {
            C0965i mo22387b = mo22387b(i2);
            if (mo22387b != null) {
                String str2 = str + mo22387b + " = " + mo22385d(i2) + " ";
                int m22373p = m22373p(mo22387b);
                String str3 = str2 + "[p: ";
                if (this.f5095i[m22373p] != -1) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(this.f5100n.f5029d[this.f5093g[this.f5095i[m22373p]]]);
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(Constants.CP_NONE);
                }
                String str4 = sb.toString() + ", n: ";
                str = (this.f5096j[m22373p] != -1 ? str4 + this.f5100n.f5029d[this.f5093g[this.f5096j[m22373p]]] : str4 + Constants.CP_NONE) + "]";
            }
        }
        return str + " }";
    }
}
