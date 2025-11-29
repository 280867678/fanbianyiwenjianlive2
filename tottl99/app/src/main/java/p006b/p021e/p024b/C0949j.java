package p006b.p021e.p024b;

import com.efs.sdk.base.Constants;
import java.util.Arrays;
import p006b.p021e.p024b.C0935b;

/* renamed from: b.e.b.j */
/* loaded from: classes.dex */
public class C0949j implements C0935b.AbstractC0936a {

    /* renamed from: a */
    private static float f5081a = 0.001f;

    /* renamed from: b */
    private final int f5082b = -1;

    /* renamed from: c */
    private int f5083c = 16;

    /* renamed from: d */
    private int f5084d = 16;

    /* renamed from: e */
    int[] f5085e = new int[16];

    /* renamed from: f */
    int[] f5086f = new int[16];

    /* renamed from: g */
    int[] f5087g = new int[16];

    /* renamed from: h */
    float[] f5088h = new float[16];

    /* renamed from: i */
    int[] f5089i = new int[16];

    /* renamed from: j */
    int[] f5090j = new int[16];

    /* renamed from: k */
    int f5091k = 0;

    /* renamed from: l */
    int f5092l = -1;

    /* renamed from: m */
    private final C0935b f5093m;

    /* renamed from: n */
    protected final C0937c f5094n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0949j(C0935b c0935b, C0937c c0937c) {
        this.f5093m = c0935b;
        this.f5094n = c0937c;
        clear();
    }

    /* renamed from: l */
    private void m5343l(C0947i c0947i, int i) {
        int[] iArr;
        int i2 = c0947i.f5066d % this.f5084d;
        int[] iArr2 = this.f5085e;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f5086f;
                if (iArr[i3] == -1) {
                    break;
                }
                i3 = iArr[i3];
            }
            iArr[i3] = i;
        }
        this.f5086f[i] = -1;
    }

    /* renamed from: m */
    private void m5344m(int i, C0947i c0947i, float f) {
        this.f5087g[i] = c0947i.f5066d;
        this.f5088h[i] = f;
        this.f5089i[i] = -1;
        this.f5090j[i] = -1;
        c0947i.mo5528a(this.f5093m);
        c0947i.f5076n++;
        this.f5091k++;
    }

    /* renamed from: n */
    private int m5345n() {
        for (int i = 0; i < this.f5083c; i++) {
            if (this.f5087g[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: o */
    private void m5346o() {
        int i = this.f5083c * 2;
        this.f5087g = Arrays.copyOf(this.f5087g, i);
        this.f5088h = Arrays.copyOf(this.f5088h, i);
        this.f5089i = Arrays.copyOf(this.f5089i, i);
        this.f5090j = Arrays.copyOf(this.f5090j, i);
        this.f5086f = Arrays.copyOf(this.f5086f, i);
        for (int i2 = this.f5083c; i2 < i; i2++) {
            this.f5087g[i2] = -1;
            this.f5086f[i2] = -1;
        }
        this.f5083c = i;
    }

    /* renamed from: q */
    private void m5347q(int i, C0947i c0947i, float f) {
        int m5345n = m5345n();
        m5344m(m5345n, c0947i, f);
        if (i != -1) {
            this.f5089i[m5345n] = i;
            int[] iArr = this.f5090j;
            iArr[m5345n] = iArr[i];
            iArr[i] = m5345n;
        } else {
            this.f5089i[m5345n] = -1;
            if (this.f5091k > 0) {
                this.f5090j[m5345n] = this.f5092l;
                this.f5092l = m5345n;
            } else {
                this.f5090j[m5345n] = -1;
            }
        }
        int[] iArr2 = this.f5090j;
        if (iArr2[m5345n] != -1) {
            this.f5089i[iArr2[m5345n]] = m5345n;
        }
        m5343l(c0947i, m5345n);
    }

    /* renamed from: r */
    private void m5348r(C0947i c0947i) {
        int[] iArr;
        int i = c0947i.f5066d;
        int i2 = i % this.f5084d;
        int[] iArr2 = this.f5085e;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            return;
        }
        if (this.f5087g[i3] == i) {
            int[] iArr3 = this.f5086f;
            iArr2[i2] = iArr3[i3];
            iArr3[i3] = -1;
            return;
        }
        while (true) {
            iArr = this.f5086f;
            if (iArr[i3] == -1 || this.f5087g[iArr[i3]] == i) {
                break;
            }
            i3 = iArr[i3];
        }
        int i4 = iArr[i3];
        if (i4 == -1 || this.f5087g[i4] != i) {
            return;
        }
        iArr[i3] = iArr[i4];
        iArr[i4] = -1;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: a */
    public int mo5450a() {
        return this.f5091k;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: b */
    public C0947i mo5451b(int i) {
        int i2 = this.f5091k;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.f5092l;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.f5094n.f5023d[this.f5087g[i3]];
            }
            i3 = this.f5090j[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: c */
    public void mo5452c() {
        int i = this.f5091k;
        int i2 = this.f5092l;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f5088h;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f5090j[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    public void clear() {
        int i = this.f5091k;
        for (int i2 = 0; i2 < i; i2++) {
            C0947i mo5451b = mo5451b(i2);
            if (mo5451b != null) {
                mo5451b.mo5529c(this.f5093m);
            }
        }
        for (int i3 = 0; i3 < this.f5083c; i3++) {
            this.f5087g[i3] = -1;
            this.f5086f[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f5084d; i4++) {
            this.f5085e[i4] = -1;
        }
        this.f5091k = 0;
        this.f5092l = -1;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: d */
    public float mo5454d(int i) {
        int i2 = this.f5091k;
        int i3 = this.f5092l;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f5088h[i3];
            }
            i3 = this.f5090j[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: e */
    public void mo5455e(C0947i c0947i, float f, boolean z) {
        float f2 = f5081a;
        if (f <= (-f2) || f >= f2) {
            int mo5535p = mo5535p(c0947i);
            if (mo5535p == -1) {
                mo5459i(c0947i, f);
                return;
            }
            float[] fArr = this.f5088h;
            fArr[mo5535p] = fArr[mo5535p] + f;
            float f3 = fArr[mo5535p];
            float f4 = f5081a;
            if (f3 <= (-f4) || fArr[mo5535p] >= f4) {
                return;
            }
            fArr[mo5535p] = 0.0f;
            mo5460j(c0947i, z);
        }
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: f */
    public float mo5456f(C0947i c0947i) {
        int mo5535p = mo5535p(c0947i);
        if (mo5535p != -1) {
            return this.f5088h[mo5535p];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: g */
    public boolean mo5457g(C0947i c0947i) {
        return mo5535p(c0947i) != -1;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: h */
    public float mo5458h(C0935b c0935b, boolean z) {
        float mo5456f = mo5456f(c0935b.f5014a);
        mo5460j(c0935b.f5014a, z);
        C0949j c0949j = (C0949j) c0935b.f5018e;
        int mo5450a = c0949j.mo5450a();
        int i = 0;
        int i2 = 0;
        while (i < mo5450a) {
            int[] iArr = c0949j.f5087g;
            if (iArr[i2] != -1) {
                mo5455e(this.f5094n.f5023d[iArr[i2]], c0949j.f5088h[i2] * mo5456f, z);
                i++;
            }
            i2++;
        }
        return mo5456f;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: i */
    public void mo5459i(C0947i c0947i, float f) {
        float f2 = f5081a;
        if (f > (-f2) && f < f2) {
            mo5460j(c0947i, true);
            return;
        }
        if (this.f5091k == 0) {
            m5344m(0, c0947i, f);
            m5343l(c0947i, 0);
            this.f5092l = 0;
            return;
        }
        int mo5535p = mo5535p(c0947i);
        if (mo5535p != -1) {
            this.f5088h[mo5535p] = f;
            return;
        }
        if (this.f5091k + 1 >= this.f5083c) {
            m5346o();
        }
        int i = this.f5091k;
        int i2 = this.f5092l;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr = this.f5087g;
            int i5 = iArr[i2];
            int i6 = c0947i.f5066d;
            if (i5 == i6) {
                this.f5088h[i2] = f;
                return;
            }
            if (iArr[i2] < i6) {
                i3 = i2;
            }
            i2 = this.f5090j[i2];
            if (i2 == -1) {
                break;
            }
        }
        m5347q(i3, c0947i, f);
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: j */
    public float mo5460j(C0947i c0947i, boolean z) {
        int mo5535p = mo5535p(c0947i);
        if (mo5535p == -1) {
            return 0.0f;
        }
        m5348r(c0947i);
        float f = this.f5088h[mo5535p];
        if (this.f5092l == mo5535p) {
            this.f5092l = this.f5090j[mo5535p];
        }
        this.f5087g[mo5535p] = -1;
        int[] iArr = this.f5089i;
        if (iArr[mo5535p] != -1) {
            int[] iArr2 = this.f5090j;
            iArr2[iArr[mo5535p]] = iArr2[mo5535p];
        }
        int[] iArr3 = this.f5090j;
        if (iArr3[mo5535p] != -1) {
            iArr[iArr3[mo5535p]] = iArr[mo5535p];
        }
        this.f5091k--;
        c0947i.f5076n--;
        if (z) {
            c0947i.mo5529c(this.f5093m);
        }
        return f;
    }

    @Override // p006b.p021e.p024b.C0935b.AbstractC0936a
    /* renamed from: k */
    public void mo5461k(float f) {
        int i = this.f5091k;
        int i2 = this.f5092l;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f5088h;
            fArr[i2] = fArr[i2] / f;
            i2 = this.f5090j[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    /* renamed from: p */
    public int mo5535p(C0947i c0947i) {
        int[] iArr;
        if (this.f5091k != 0 && c0947i != null) {
            int i = c0947i.f5066d;
            int i2 = this.f5085e[i % this.f5084d];
            if (i2 == -1) {
                return -1;
            }
            if (this.f5087g[i2] == i) {
                return i2;
            }
            while (true) {
                iArr = this.f5086f;
                if (iArr[i2] == -1 || this.f5087g[iArr[i2]] == i) {
                    break;
                }
                i2 = iArr[i2];
            }
            if (iArr[i2] != -1 && this.f5087g[iArr[i2]] == i) {
                return iArr[i2];
            }
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb;
        String str = hashCode() + " { ";
        int i = this.f5091k;
        for (int i2 = 0; i2 < i; i2++) {
            C0947i mo5451b = mo5451b(i2);
            if (mo5451b != null) {
                String str2 = str + mo5451b + " = " + mo5454d(i2) + " ";
                int mo5535p = mo5535p(mo5451b);
                String str3 = str2 + "[p: ";
                if (this.f5089i[mo5535p] != -1) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(this.f5094n.f5023d[this.f5087g[this.f5089i[mo5535p]]]);
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(Constants.CP_NONE);
                }
                String str4 = sb.toString() + ", n: ";
                str = (this.f5090j[mo5535p] != -1 ? str4 + this.f5094n.f5023d[this.f5087g[this.f5090j[mo5535p]]] : str4 + Constants.CP_NONE) + "]";
            }
        }
        return str + " }";
    }
}
