package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import p006b.p021e.p024b.p025k.C0956e;

/* renamed from: b.e.b.k.c */
/* loaded from: classes.dex */
public class C0952c {

    /* renamed from: a */
    protected C0956e f5099a;

    /* renamed from: b */
    protected C0956e f5100b;

    /* renamed from: c */
    protected C0956e f5101c;

    /* renamed from: d */
    protected C0956e f5102d;

    /* renamed from: e */
    protected C0956e f5103e;

    /* renamed from: f */
    protected C0956e f5104f;

    /* renamed from: g */
    protected C0956e f5105g;

    /* renamed from: h */
    protected ArrayList<C0956e> f5106h;

    /* renamed from: i */
    protected int f5107i;

    /* renamed from: j */
    protected int f5108j;

    /* renamed from: k */
    protected float f5109k = 0.0f;

    /* renamed from: l */
    int f5110l;

    /* renamed from: m */
    int f5111m;

    /* renamed from: n */
    int f5112n;

    /* renamed from: o */
    boolean f5113o;

    /* renamed from: p */
    private int f5114p;

    /* renamed from: q */
    private boolean f5115q;

    /* renamed from: r */
    protected boolean f5116r;

    /* renamed from: s */
    protected boolean f5117s;

    /* renamed from: t */
    protected boolean f5118t;

    /* renamed from: u */
    protected boolean f5119u;

    /* renamed from: v */
    private boolean f5120v;

    public C0952c(C0956e c0956e, int i, boolean z) {
        this.f5115q = false;
        this.f5099a = c0956e;
        this.f5114p = i;
        this.f5115q = z;
    }

    /* renamed from: b */
    private void m5377b() {
        int i = this.f5114p * 2;
        C0956e c0956e = this.f5099a;
        boolean z = true;
        this.f5113o = true;
        C0956e c0956e2 = c0956e;
        boolean z2 = false;
        while (!z2) {
            this.f5107i++;
            C0956e[] c0956eArr = c0956e.f5149I0;
            int i2 = this.f5114p;
            C0956e c0956e3 = null;
            c0956eArr[i2] = null;
            c0956e.f5147H0[i2] = null;
            if (c0956e.mo5613T() != 8) {
                this.f5110l++;
                C0956e.EnumC0958b mo5662v = c0956e.mo5662v(this.f5114p);
                C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (mo5662v != enumC0958b) {
                    this.f5111m += c0956e.mo5585F(this.f5114p);
                }
                int mo5558f = this.f5111m + c0956e.f5163S[i].mo5558f();
                this.f5111m = mo5558f;
                int i3 = i + 1;
                this.f5111m = mo5558f + c0956e.f5163S[i3].mo5558f();
                int mo5558f2 = this.f5112n + c0956e.f5163S[i].mo5558f();
                this.f5112n = mo5558f2;
                this.f5112n = mo5558f2 + c0956e.f5163S[i3].mo5558f();
                if (this.f5100b == null) {
                    this.f5100b = c0956e;
                }
                this.f5102d = c0956e;
                C0956e.EnumC0958b[] enumC0958bArr = c0956e.f5166V;
                int i4 = this.f5114p;
                if (enumC0958bArr[i4] == enumC0958b) {
                    int[] iArr = c0956e.f5206s;
                    if (iArr[i4] == 0 || iArr[i4] == 3 || iArr[i4] == 2) {
                        this.f5108j++;
                        float[] fArr = c0956e.f5145G0;
                        float f = fArr[i4];
                        if (f > 0.0f) {
                            this.f5109k += fArr[i4];
                        }
                        if (m5378c(c0956e, i4)) {
                            if (f < 0.0f) {
                                this.f5116r = true;
                            } else {
                                this.f5117s = true;
                            }
                            if (this.f5106h == null) {
                                this.f5106h = new ArrayList<>();
                            }
                            this.f5106h.add(c0956e);
                        }
                        if (this.f5104f == null) {
                            this.f5104f = c0956e;
                        }
                        C0956e c0956e4 = this.f5105g;
                        if (c0956e4 != null) {
                            c0956e4.f5147H0[this.f5114p] = c0956e;
                        }
                        this.f5105g = c0956e;
                    }
                    if (this.f5114p != 0 ? !(c0956e.f5204r == 0 && c0956e.f5214w == 0 && c0956e.f5216x == 0) : !(c0956e.f5202q == 0 && c0956e.f5208t == 0 && c0956e.f5210u == 0)) {
                        this.f5113o = false;
                    }
                    if (c0956e.f5170Z != 0.0f) {
                        this.f5113o = false;
                        this.f5119u = true;
                    }
                }
            }
            if (c0956e2 != c0956e) {
                c0956e2.f5149I0[this.f5114p] = c0956e;
            }
            C0953d c0953d = c0956e.f5163S[i + 1].f5126f;
            if (c0953d != null) {
                C0956e c0956e5 = c0953d.f5124d;
                C0953d[] c0953dArr = c0956e5.f5163S;
                if (c0953dArr[i].f5126f != null && c0953dArr[i].f5126f.f5124d == c0956e) {
                    c0956e3 = c0956e5;
                }
            }
            if (c0956e3 == null) {
                c0956e3 = c0956e;
                z2 = true;
            }
            c0956e2 = c0956e;
            c0956e = c0956e3;
        }
        C0956e c0956e6 = this.f5100b;
        if (c0956e6 != null) {
            this.f5111m -= c0956e6.f5163S[i].mo5558f();
        }
        C0956e c0956e7 = this.f5102d;
        if (c0956e7 != null) {
            this.f5111m -= c0956e7.f5163S[i + 1].mo5558f();
        }
        this.f5101c = c0956e;
        if (this.f5114p != 0 || !this.f5115q) {
            this.f5103e = this.f5099a;
        } else {
            this.f5103e = c0956e;
        }
        if (!this.f5117s || !this.f5116r) {
            z = false;
        }
        this.f5118t = z;
    }

    /* renamed from: c */
    private static boolean m5378c(C0956e c0956e, int i) {
        if (c0956e.mo5613T() != 8 && c0956e.f5166V[i] == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
            int[] iArr = c0956e.f5206s;
            if (iArr[i] == 0 || iArr[i] == 3) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void mo5552a() {
        if (!this.f5120v) {
            m5377b();
        }
        this.f5120v = true;
    }
}
