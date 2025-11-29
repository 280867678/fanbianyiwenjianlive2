package p006b.p021e.p024b;

import com.efs.sdk.base.Constants;
import java.util.Arrays;
import p006b.p021e.p024b.C0961b;

/* renamed from: b.e.b.j */
/* loaded from: classes.dex */
public class C0975j implements C0961b.AbstractC0962a {

    /* renamed from: a */
    private static float f5072a = 0.001f;

    /* renamed from: b */
    private final int f5073b = -1;

    /* renamed from: c */
    private int f5074c = 16;

    /* renamed from: d */
    private int f5075d = 16;

    /* renamed from: e */
    int[] f5076e = new int[16];

    /* renamed from: f */
    int[] f5077f = new int[16];

    /* renamed from: g */
    int[] f5078g = new int[16];

    /* renamed from: h */
    float[] f5079h = new float[16];

    /* renamed from: i */
    int[] f5080i = new int[16];

    /* renamed from: j */
    int[] f5081j = new int[16];

    /* renamed from: k */
    int f5082k = 0;

    /* renamed from: l */
    int f5083l = -1;

    /* renamed from: m */
    private final C0961b f5084m;

    /* renamed from: n */
    protected final C0963c f5085n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0975j(C0961b c0961b, C0963c c0963c) {
        this.f5084m = c0961b;
        this.f5085n = c0963c;
        clear();
    }

    /* renamed from: l */
    private void m23422l(C0973i c0973i, int i) {
        int[] iArr;
        int i2 = c0973i.f5057d % this.f5075d;
        int[] iArr2 = this.f5076e;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f5077f;
                if (iArr[i3] == -1) {
                    break;
                }
                i3 = iArr[i3];
            }
            iArr[i3] = i;
        }
        this.f5077f[i] = -1;
    }

    /* renamed from: m */
    private void m23421m(int i, C0973i c0973i, float f) {
        this.f5078g[i] = c0973i.f5057d;
        this.f5079h[i] = f;
        this.f5080i[i] = -1;
        this.f5081j[i] = -1;
        c0973i.m23440a(this.f5084m);
        c0973i.f5067n++;
        this.f5082k++;
    }

    /* renamed from: n */
    private int m23420n() {
        for (int i = 0; i < this.f5074c; i++) {
            if (this.f5078g[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: o */
    private void m23419o() {
        int i = this.f5074c * 2;
        this.f5078g = Arrays.copyOf(this.f5078g, i);
        this.f5079h = Arrays.copyOf(this.f5079h, i);
        this.f5080i = Arrays.copyOf(this.f5080i, i);
        this.f5081j = Arrays.copyOf(this.f5081j, i);
        this.f5077f = Arrays.copyOf(this.f5077f, i);
        for (int i2 = this.f5074c; i2 < i; i2++) {
            this.f5078g[i2] = -1;
            this.f5077f[i2] = -1;
        }
        this.f5074c = i;
    }

    /* renamed from: q */
    private void m23417q(int i, C0973i c0973i, float f) {
        int m23420n = m23420n();
        m23421m(m23420n, c0973i, f);
        if (i != -1) {
            this.f5080i[m23420n] = i;
            int[] iArr = this.f5081j;
            iArr[m23420n] = iArr[i];
            iArr[i] = m23420n;
        } else {
            this.f5080i[m23420n] = -1;
            if (this.f5082k > 0) {
                this.f5081j[m23420n] = this.f5083l;
                this.f5083l = m23420n;
            } else {
                this.f5081j[m23420n] = -1;
            }
        }
        int[] iArr2 = this.f5081j;
        if (iArr2[m23420n] != -1) {
            this.f5080i[iArr2[m23420n]] = m23420n;
        }
        m23422l(c0973i, m23420n);
    }

    /* renamed from: r */
    private void m23416r(C0973i c0973i) {
        int[] iArr;
        int i = c0973i.f5057d;
        int i2 = i % this.f5075d;
        int[] iArr2 = this.f5076e;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            return;
        }
        if (this.f5078g[i3] == i) {
            int[] iArr3 = this.f5077f;
            iArr2[i2] = iArr3[i3];
            iArr3[i3] = -1;
            return;
        }
        while (true) {
            iArr = this.f5077f;
            if (iArr[i3] == -1 || this.f5078g[iArr[i3]] == i) {
                break;
            }
            i3 = iArr[i3];
        }
        int i4 = iArr[i3];
        if (i4 == -1 || this.f5078g[i4] != i) {
            return;
        }
        iArr[i3] = iArr[i4];
        iArr[i4] = -1;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: a */
    public int mo23433a() {
        return this.f5082k;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: b */
    public C0973i mo23432b(int i) {
        int i2 = this.f5082k;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.f5083l;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.f5085n.f5014d[this.f5078g[i3]];
            }
            i3 = this.f5081j[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: c */
    public void mo23431c() {
        int i = this.f5082k;
        int i2 = this.f5083l;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f5079h;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f5081j[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    public void clear() {
        int i = this.f5082k;
        for (int i2 = 0; i2 < i; i2++) {
            C0973i mo23432b = mo23432b(i2);
            if (mo23432b != null) {
                mo23432b.m23438c(this.f5084m);
            }
        }
        for (int i3 = 0; i3 < this.f5074c; i3++) {
            this.f5078g[i3] = -1;
            this.f5077f[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f5075d; i4++) {
            this.f5076e[i4] = -1;
        }
        this.f5082k = 0;
        this.f5083l = -1;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: d */
    public float mo23430d(int i) {
        int i2 = this.f5082k;
        int i3 = this.f5083l;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f5079h[i3];
            }
            i3 = this.f5081j[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: e */
    public void mo23429e(C0973i c0973i, float f, boolean z) {
        float f2 = f5072a;
        if (f <= (-f2) || f >= f2) {
            int m23418p = m23418p(c0973i);
            if (m23418p == -1) {
                mo23425i(c0973i, f);
                return;
            }
            float[] fArr = this.f5079h;
            fArr[m23418p] = fArr[m23418p] + f;
            float f3 = fArr[m23418p];
            float f4 = f5072a;
            if (f3 <= (-f4) || fArr[m23418p] >= f4) {
                return;
            }
            fArr[m23418p] = 0.0f;
            mo23424j(c0973i, z);
        }
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: f */
    public float mo23428f(C0973i c0973i) {
        int m23418p = m23418p(c0973i);
        if (m23418p != -1) {
            return this.f5079h[m23418p];
        }
        return 0.0f;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: g */
    public boolean mo23427g(C0973i c0973i) {
        return m23418p(c0973i) != -1;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: h */
    public float mo23426h(C0961b c0961b, boolean z) {
        float mo23428f = mo23428f(c0961b.f5005a);
        mo23424j(c0961b.f5005a, z);
        C0975j c0975j = (C0975j) c0961b.f5009e;
        int mo23433a = c0975j.mo23433a();
        int i = 0;
        int i2 = 0;
        while (i < mo23433a) {
            int[] iArr = c0975j.f5078g;
            if (iArr[i2] != -1) {
                mo23429e(this.f5085n.f5014d[iArr[i2]], c0975j.f5079h[i2] * mo23428f, z);
                i++;
            }
            i2++;
        }
        return mo23428f;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: i */
    public void mo23425i(C0973i c0973i, float f) {
        float f2 = f5072a;
        if (f > (-f2) && f < f2) {
            mo23424j(c0973i, true);
            return;
        }
        if (this.f5082k == 0) {
            m23421m(0, c0973i, f);
            m23422l(c0973i, 0);
            this.f5083l = 0;
            return;
        }
        int m23418p = m23418p(c0973i);
        if (m23418p != -1) {
            this.f5079h[m23418p] = f;
            return;
        }
        if (this.f5082k + 1 >= this.f5074c) {
            m23419o();
        }
        int i = this.f5082k;
        int i2 = this.f5083l;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr = this.f5078g;
            int i5 = iArr[i2];
            int i6 = c0973i.f5057d;
            if (i5 == i6) {
                this.f5079h[i2] = f;
                return;
            }
            if (iArr[i2] < i6) {
                i3 = i2;
            }
            i2 = this.f5081j[i2];
            if (i2 == -1) {
                break;
            }
        }
        m23417q(i3, c0973i, f);
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: j */
    public float mo23424j(C0973i c0973i, boolean z) {
        int m23418p = m23418p(c0973i);
        if (m23418p == -1) {
            return 0.0f;
        }
        m23416r(c0973i);
        float f = this.f5079h[m23418p];
        if (this.f5083l == m23418p) {
            this.f5083l = this.f5081j[m23418p];
        }
        this.f5078g[m23418p] = -1;
        int[] iArr = this.f5080i;
        if (iArr[m23418p] != -1) {
            int[] iArr2 = this.f5081j;
            iArr2[iArr[m23418p]] = iArr2[m23418p];
        }
        int[] iArr3 = this.f5081j;
        if (iArr3[m23418p] != -1) {
            iArr[iArr3[m23418p]] = iArr[m23418p];
        }
        this.f5082k--;
        c0973i.f5067n--;
        if (z) {
            c0973i.m23438c(this.f5084m);
        }
        return f;
    }

    @Override // p006b.p021e.p024b.C0961b.AbstractC0962a
    /* renamed from: k */
    public void mo23423k(float f) {
        int i = this.f5082k;
        int i2 = this.f5083l;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f5079h;
            fArr[i2] = fArr[i2] / f;
            i2 = this.f5081j[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    /* renamed from: p */
    public int m23418p(C0973i c0973i) {
        int[] iArr;
        if (this.f5082k != 0 && c0973i != null) {
            int i = c0973i.f5057d;
            int i2 = this.f5076e[i % this.f5075d];
            if (i2 == -1) {
                return -1;
            }
            if (this.f5078g[i2] == i) {
                return i2;
            }
            while (true) {
                iArr = this.f5077f;
                if (iArr[i2] == -1 || this.f5078g[iArr[i2]] == i) {
                    break;
                }
                i2 = iArr[i2];
            }
            if (iArr[i2] != -1 && this.f5078g[iArr[i2]] == i) {
                return iArr[i2];
            }
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb;
        String str = hashCode() + " { ";
        int i = this.f5082k;
        for (int i2 = 0; i2 < i; i2++) {
            C0973i mo23432b = mo23432b(i2);
            if (mo23432b != null) {
                String str2 = str + mo23432b + " = " + mo23430d(i2) + " ";
                int m23418p = m23418p(mo23432b);
                String str3 = str2 + "[p: ";
                if (this.f5080i[m23418p] != -1) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(this.f5085n.f5014d[this.f5078g[this.f5080i[m23418p]]]);
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(Constants.CP_NONE);
                }
                String str4 = sb.toString() + ", n: ";
                str = (this.f5081j[m23418p] != -1 ? str4 + this.f5085n.f5014d[this.f5078g[this.f5081j[m23418p]]] : str4 + Constants.CP_NONE) + "]";
            }
        }
        return str + " }";
    }
}
