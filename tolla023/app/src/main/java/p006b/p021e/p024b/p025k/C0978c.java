package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import p006b.p021e.p024b.p025k.C0982e;

/* renamed from: b.e.b.k.c */
/* loaded from: classes.dex */
public class C0978c {

    /* renamed from: a */
    protected C0982e f5090a;

    /* renamed from: b */
    protected C0982e f5091b;

    /* renamed from: c */
    protected C0982e f5092c;

    /* renamed from: d */
    protected C0982e f5093d;

    /* renamed from: e */
    protected C0982e f5094e;

    /* renamed from: f */
    protected C0982e f5095f;

    /* renamed from: g */
    protected C0982e f5096g;

    /* renamed from: h */
    protected ArrayList<C0982e> f5097h;

    /* renamed from: i */
    protected int f5098i;

    /* renamed from: j */
    protected int f5099j;

    /* renamed from: k */
    protected float f5100k = 0.0f;

    /* renamed from: l */
    int f5101l;

    /* renamed from: m */
    int f5102m;

    /* renamed from: n */
    int f5103n;

    /* renamed from: o */
    boolean f5104o;

    /* renamed from: p */
    private int f5105p;

    /* renamed from: q */
    private boolean f5106q;

    /* renamed from: r */
    protected boolean f5107r;

    /* renamed from: s */
    protected boolean f5108s;

    /* renamed from: t */
    protected boolean f5109t;

    /* renamed from: u */
    protected boolean f5110u;

    /* renamed from: v */
    private boolean f5111v;

    public C0978c(C0982e c0982e, int i, boolean z) {
        this.f5106q = false;
        this.f5090a = c0982e;
        this.f5105p = i;
        this.f5106q = z;
    }

    /* renamed from: b */
    private void m23403b() {
        int i = this.f5105p * 2;
        C0982e c0982e = this.f5090a;
        boolean z = true;
        this.f5104o = true;
        C0982e c0982e2 = c0982e;
        boolean z2 = false;
        while (!z2) {
            this.f5098i++;
            C0982e[] c0982eArr = c0982e.f5140I0;
            int i2 = this.f5105p;
            C0982e c0982e3 = null;
            c0982eArr[i2] = null;
            c0982e.f5138H0[i2] = null;
            if (c0982e.m23342T() != 8) {
                this.f5101l++;
                C0982e.EnumC0984b m23295v = c0982e.m23295v(this.f5105p);
                C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (m23295v != enumC0984b) {
                    this.f5102m += c0982e.m23370F(this.f5105p);
                }
                int m23396f = this.f5102m + c0982e.f5154S[i].m23396f();
                this.f5102m = m23396f;
                int i3 = i + 1;
                this.f5102m = m23396f + c0982e.f5154S[i3].m23396f();
                int m23396f2 = this.f5103n + c0982e.f5154S[i].m23396f();
                this.f5103n = m23396f2;
                this.f5103n = m23396f2 + c0982e.f5154S[i3].m23396f();
                if (this.f5091b == null) {
                    this.f5091b = c0982e;
                }
                this.f5093d = c0982e;
                C0982e.EnumC0984b[] enumC0984bArr = c0982e.f5157V;
                int i4 = this.f5105p;
                if (enumC0984bArr[i4] == enumC0984b) {
                    int[] iArr = c0982e.f5197s;
                    if (iArr[i4] == 0 || iArr[i4] == 3 || iArr[i4] == 2) {
                        this.f5099j++;
                        float[] fArr = c0982e.f5136G0;
                        float f = fArr[i4];
                        if (f > 0.0f) {
                            this.f5100k += fArr[i4];
                        }
                        if (m23402c(c0982e, i4)) {
                            if (f < 0.0f) {
                                this.f5107r = true;
                            } else {
                                this.f5108s = true;
                            }
                            if (this.f5097h == null) {
                                this.f5097h = new ArrayList<>();
                            }
                            this.f5097h.add(c0982e);
                        }
                        if (this.f5095f == null) {
                            this.f5095f = c0982e;
                        }
                        C0982e c0982e4 = this.f5096g;
                        if (c0982e4 != null) {
                            c0982e4.f5138H0[this.f5105p] = c0982e;
                        }
                        this.f5096g = c0982e;
                    }
                    if (this.f5105p != 0 ? !(c0982e.f5195r == 0 && c0982e.f5205w == 0 && c0982e.f5207x == 0) : !(c0982e.f5193q == 0 && c0982e.f5199t == 0 && c0982e.f5201u == 0)) {
                        this.f5104o = false;
                    }
                    if (c0982e.f5161Z != 0.0f) {
                        this.f5104o = false;
                        this.f5110u = true;
                    }
                }
            }
            if (c0982e2 != c0982e) {
                c0982e2.f5140I0[this.f5105p] = c0982e;
            }
            C0979d c0979d = c0982e.f5154S[i + 1].f5117f;
            if (c0979d != null) {
                C0982e c0982e5 = c0979d.f5115d;
                C0979d[] c0979dArr = c0982e5.f5154S;
                if (c0979dArr[i].f5117f != null && c0979dArr[i].f5117f.f5115d == c0982e) {
                    c0982e3 = c0982e5;
                }
            }
            if (c0982e3 == null) {
                c0982e3 = c0982e;
                z2 = true;
            }
            c0982e2 = c0982e;
            c0982e = c0982e3;
        }
        C0982e c0982e6 = this.f5091b;
        if (c0982e6 != null) {
            this.f5102m -= c0982e6.f5154S[i].m23396f();
        }
        C0982e c0982e7 = this.f5093d;
        if (c0982e7 != null) {
            this.f5102m -= c0982e7.f5154S[i + 1].m23396f();
        }
        this.f5092c = c0982e;
        if (this.f5105p != 0 || !this.f5106q) {
            this.f5094e = this.f5090a;
        } else {
            this.f5094e = c0982e;
        }
        if (!this.f5108s || !this.f5107r) {
            z = false;
        }
        this.f5109t = z;
    }

    /* renamed from: c */
    private static boolean m23402c(C0982e c0982e, int i) {
        if (c0982e.m23342T() != 8 && c0982e.f5157V[i] == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
            int[] iArr = c0982e.f5197s;
            if (iArr[i] == 0 || iArr[i] == 3) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m23404a() {
        if (!this.f5111v) {
            m23403b();
        }
        this.f5111v = true;
    }
}
