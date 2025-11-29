package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import p006b.p021e.p024b.p025k.C0974e;

/* renamed from: b.e.b.k.c */
/* loaded from: classes.dex */
public class C0970c {

    /* renamed from: a */
    protected C0974e f5105a;

    /* renamed from: b */
    protected C0974e f5106b;

    /* renamed from: c */
    protected C0974e f5107c;

    /* renamed from: d */
    protected C0974e f5108d;

    /* renamed from: e */
    protected C0974e f5109e;

    /* renamed from: f */
    protected C0974e f5110f;

    /* renamed from: g */
    protected C0974e f5111g;

    /* renamed from: h */
    protected ArrayList<C0974e> f5112h;

    /* renamed from: i */
    protected int f5113i;

    /* renamed from: j */
    protected int f5114j;

    /* renamed from: k */
    protected float f5115k = 0.0f;

    /* renamed from: l */
    int f5116l;

    /* renamed from: m */
    int f5117m;

    /* renamed from: n */
    int f5118n;

    /* renamed from: o */
    boolean f5119o;

    /* renamed from: p */
    private int f5120p;

    /* renamed from: q */
    private boolean f5121q;

    /* renamed from: r */
    protected boolean f5122r;

    /* renamed from: s */
    protected boolean f5123s;

    /* renamed from: t */
    protected boolean f5124t;

    /* renamed from: u */
    protected boolean f5125u;

    /* renamed from: v */
    private boolean f5126v;

    public C0970c(C0974e c0974e, int i, boolean z) {
        this.f5121q = false;
        this.f5105a = c0974e;
        this.f5120p = i;
        this.f5121q = z;
    }

    /* renamed from: b */
    private void m22358b() {
        int i = this.f5120p * 2;
        C0974e c0974e = this.f5105a;
        boolean z = true;
        this.f5119o = true;
        C0974e c0974e2 = c0974e;
        boolean z2 = false;
        while (!z2) {
            this.f5113i++;
            C0974e[] c0974eArr = c0974e.f5155I0;
            int i2 = this.f5120p;
            C0974e c0974e3 = null;
            c0974eArr[i2] = null;
            c0974e.f5153H0[i2] = null;
            if (c0974e.m22297T() != 8) {
                this.f5116l++;
                C0974e.EnumC0976b m22250v = c0974e.m22250v(this.f5120p);
                C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (m22250v != enumC0976b) {
                    this.f5117m += c0974e.m22325F(this.f5120p);
                }
                int m22351f = this.f5117m + c0974e.f5169S[i].m22351f();
                this.f5117m = m22351f;
                int i3 = i + 1;
                this.f5117m = m22351f + c0974e.f5169S[i3].m22351f();
                int m22351f2 = this.f5118n + c0974e.f5169S[i].m22351f();
                this.f5118n = m22351f2;
                this.f5118n = m22351f2 + c0974e.f5169S[i3].m22351f();
                if (this.f5106b == null) {
                    this.f5106b = c0974e;
                }
                this.f5108d = c0974e;
                C0974e.EnumC0976b[] enumC0976bArr = c0974e.f5172V;
                int i4 = this.f5120p;
                if (enumC0976bArr[i4] == enumC0976b) {
                    int[] iArr = c0974e.f5212s;
                    if (iArr[i4] == 0 || iArr[i4] == 3 || iArr[i4] == 2) {
                        this.f5114j++;
                        float[] fArr = c0974e.f5151G0;
                        float f = fArr[i4];
                        if (f > 0.0f) {
                            this.f5115k += fArr[i4];
                        }
                        if (m22357c(c0974e, i4)) {
                            if (f < 0.0f) {
                                this.f5122r = true;
                            } else {
                                this.f5123s = true;
                            }
                            if (this.f5112h == null) {
                                this.f5112h = new ArrayList<>();
                            }
                            this.f5112h.add(c0974e);
                        }
                        if (this.f5110f == null) {
                            this.f5110f = c0974e;
                        }
                        C0974e c0974e4 = this.f5111g;
                        if (c0974e4 != null) {
                            c0974e4.f5153H0[this.f5120p] = c0974e;
                        }
                        this.f5111g = c0974e;
                    }
                    if (this.f5120p != 0 ? !(c0974e.f5210r == 0 && c0974e.f5220w == 0 && c0974e.f5222x == 0) : !(c0974e.f5208q == 0 && c0974e.f5214t == 0 && c0974e.f5216u == 0)) {
                        this.f5119o = false;
                    }
                    if (c0974e.f5176Z != 0.0f) {
                        this.f5119o = false;
                        this.f5125u = true;
                    }
                }
            }
            if (c0974e2 != c0974e) {
                c0974e2.f5155I0[this.f5120p] = c0974e;
            }
            C0971d c0971d = c0974e.f5169S[i + 1].f5132f;
            if (c0971d != null) {
                C0974e c0974e5 = c0971d.f5130d;
                C0971d[] c0971dArr = c0974e5.f5169S;
                if (c0971dArr[i].f5132f != null && c0971dArr[i].f5132f.f5130d == c0974e) {
                    c0974e3 = c0974e5;
                }
            }
            if (c0974e3 == null) {
                c0974e3 = c0974e;
                z2 = true;
            }
            c0974e2 = c0974e;
            c0974e = c0974e3;
        }
        C0974e c0974e6 = this.f5106b;
        if (c0974e6 != null) {
            this.f5117m -= c0974e6.f5169S[i].m22351f();
        }
        C0974e c0974e7 = this.f5108d;
        if (c0974e7 != null) {
            this.f5117m -= c0974e7.f5169S[i + 1].m22351f();
        }
        this.f5107c = c0974e;
        if (this.f5120p != 0 || !this.f5121q) {
            this.f5109e = this.f5105a;
        } else {
            this.f5109e = c0974e;
        }
        if (!this.f5123s || !this.f5122r) {
            z = false;
        }
        this.f5124t = z;
    }

    /* renamed from: c */
    private static boolean m22357c(C0974e c0974e, int i) {
        if (c0974e.m22297T() != 8 && c0974e.f5172V[i] == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
            int[] iArr = c0974e.f5212s;
            if (iArr[i] == 0 || iArr[i] == 3) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m22359a() {
        if (!this.f5126v) {
            m22358b();
        }
        this.f5126v = true;
    }
}
