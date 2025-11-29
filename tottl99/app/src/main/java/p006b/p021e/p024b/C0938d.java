package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.C0947i;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;

/* renamed from: b.e.b.d */
/* loaded from: classes.dex */
public class C0938d {

    /* renamed from: a */
    public static boolean f5024a = false;

    /* renamed from: b */
    public static boolean f5025b = true;

    /* renamed from: c */
    public static boolean f5026c = true;

    /* renamed from: d */
    public static boolean f5027d = true;

    /* renamed from: e */
    public static boolean f5028e = false;

    /* renamed from: f */
    private static int f5029f = 1000;

    /* renamed from: g */
    public static C0941e f5030g;

    /* renamed from: h */
    public static long f5031h;

    /* renamed from: i */
    public static long f5032i;

    /* renamed from: m */
    private AbstractC0939a f5036m;

    /* renamed from: p */
    C0935b[] f5039p;

    /* renamed from: w */
    final C0937c f5046w;

    /* renamed from: z */
    private AbstractC0939a f5049z;

    /* renamed from: j */
    public boolean f5033j = false;

    /* renamed from: k */
    int f5034k = 0;

    /* renamed from: l */
    private HashMap<String, C0947i> f5035l = null;

    /* renamed from: n */
    private int f5037n = 32;

    /* renamed from: o */
    private int f5038o = 32;

    /* renamed from: q */
    public boolean f5040q = false;

    /* renamed from: r */
    public boolean f5041r = false;

    /* renamed from: s */
    private boolean[] f5042s = new boolean[32];

    /* renamed from: t */
    int f5043t = 1;

    /* renamed from: u */
    int f5044u = 0;

    /* renamed from: v */
    private int f5045v = 32;

    /* renamed from: x */
    private C0947i[] f5047x = new C0947i[f5029f];

    /* renamed from: y */
    private int f5048y = 0;

    /* renamed from: b.e.b.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC0939a {
        /* renamed from: a */
        void mo5467a(C0947i c0947i);

        /* renamed from: b */
        C0947i mo5468b(C0938d c0938d, boolean[] zArr);

        /* renamed from: c */
        void mo5469c(AbstractC0939a abstractC0939a);

        void clear();

        C0947i getKey();

        boolean isEmpty();
    }

    /* renamed from: b.e.b.d$b */
    /* loaded from: classes.dex */
    public class C0940b extends C0935b {
        public C0940b(C0937c c0937c) {
            C0938d.this = r1;
            this.f5018e = new C0949j(this, c0937c);
        }
    }

    public C0938d() {
        this.f5039p = null;
        this.f5039p = new C0935b[32];
        m5286C();
        C0937c c0937c = new C0937c();
        this.f5046w = c0937c;
        this.f5036m = new C0944h(c0937c);
        this.f5049z = f5028e ? new C0940b(c0937c) : new C0935b(c0937c);
    }

    /* renamed from: B */
    private final int m5285B(AbstractC0939a abstractC0939a, boolean z) {
        if (f5030g == null) {
            for (int i = 0; i < this.f5043t; i++) {
                this.f5042s[i] = false;
            }
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                if (f5030g != null) {
                    throw null;
                }
                i2++;
                if (i2 >= this.f5043t * 2) {
                    return i2;
                }
                if (abstractC0939a.getKey() != null) {
                    this.f5042s[abstractC0939a.getKey().f5066d] = true;
                }
                C0947i mo5468b = abstractC0939a.mo5468b(this, this.f5042s);
                if (mo5468b != null) {
                    boolean[] zArr = this.f5042s;
                    int i3 = mo5468b.f5066d;
                    if (zArr[i3]) {
                        return i2;
                    }
                    zArr[i3] = true;
                }
                if (mo5468b != null) {
                    float f = Float.MAX_VALUE;
                    int i4 = -1;
                    for (int i5 = 0; i5 < this.f5044u; i5++) {
                        C0935b c0935b = this.f5039p[i5];
                        if (c0935b.f5014a.f5073k != C0947i.EnumC0948a.UNRESTRICTED && !c0935b.f5019f && c0935b.mo5489t(mo5468b)) {
                            float mo5456f = c0935b.f5018e.mo5456f(mo5468b);
                            if (mo5456f < 0.0f) {
                                float f2 = (-c0935b.f5015b) / mo5456f;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    if (i4 > -1) {
                        C0935b c0935b2 = this.f5039p[i4];
                        c0935b2.f5014a.f5067e = -1;
                        if (f5030g != null) {
                            throw null;
                        }
                        c0935b2.mo5492x(mo5468b);
                        C0947i c0947i = c0935b2.f5014a;
                        c0947i.f5067e = i4;
                        c0947i.mo5533g(this, c0935b2);
                    } else {
                        continue;
                    }
                } else {
                    z2 = true;
                }
            }
            return i2;
        }
        throw null;
    }

    /* renamed from: C */
    private void m5286C() {
        int i = 0;
        if (f5028e) {
            while (i < this.f5044u) {
                C0935b c0935b = this.f5039p[i];
                if (c0935b != null) {
                    this.f5046w.f5020a.mo5516a(c0935b);
                }
                this.f5039p[i] = null;
                i++;
            }
            return;
        }
        while (i < this.f5044u) {
            C0935b c0935b2 = this.f5039p[i];
            if (c0935b2 != null) {
                this.f5046w.f5021b.mo5516a(c0935b2);
            }
            this.f5039p[i] = null;
            i++;
        }
    }

    /* renamed from: a */
    private C0947i m5287a(C0947i.EnumC0948a enumC0948a, String str) {
        C0947i mo5517b = this.f5046w.f5022c.mo5517b();
        if (mo5517b == null) {
            mo5517b = new C0947i(enumC0948a, str);
        } else {
            mo5517b.mo5530d();
        }
        mo5517b.mo5532f(enumC0948a, str);
        int i = this.f5048y;
        int i2 = f5029f;
        if (i >= i2) {
            int i3 = i2 * 2;
            f5029f = i3;
            this.f5047x = (C0947i[]) Arrays.copyOf(this.f5047x, i3);
        }
        C0947i[] c0947iArr = this.f5047x;
        int i4 = this.f5048y;
        this.f5048y = i4 + 1;
        c0947iArr[i4] = mo5517b;
        return mo5517b;
    }

    /* renamed from: l */
    private final void m5288l(C0935b c0935b) {
        int i;
        if (!f5026c || !c0935b.f5019f) {
            C0935b[] c0935bArr = this.f5039p;
            int i2 = this.f5044u;
            c0935bArr[i2] = c0935b;
            C0947i c0947i = c0935b.f5014a;
            c0947i.f5067e = i2;
            this.f5044u = i2 + 1;
            c0947i.mo5533g(this, c0935b);
        } else {
            c0935b.f5014a.mo5531e(this, c0935b.f5015b);
        }
        if (!f5026c || !this.f5033j) {
            return;
        }
        int i3 = 0;
        while (i3 < this.f5044u) {
            if (this.f5039p[i3] == null) {
                System.out.println("WTF");
            }
            C0935b[] c0935bArr2 = this.f5039p;
            if (c0935bArr2[i3] != null && c0935bArr2[i3].f5019f) {
                C0935b c0935b2 = c0935bArr2[i3];
                c0935b2.f5014a.mo5531e(this, c0935b2.f5015b);
                (f5028e ? this.f5046w.f5020a : this.f5046w.f5021b).mo5516a(c0935b2);
                this.f5039p[i3] = null;
                int i4 = i3 + 1;
                int i5 = i4;
                while (true) {
                    i = this.f5044u;
                    if (i4 >= i) {
                        break;
                    }
                    C0935b[] c0935bArr3 = this.f5039p;
                    int i6 = i4 - 1;
                    c0935bArr3[i6] = c0935bArr3[i4];
                    if (c0935bArr3[i6].f5014a.f5067e == i4) {
                        c0935bArr3[i6].f5014a.f5067e = i6;
                    }
                    i5 = i4;
                    i4++;
                }
                if (i5 < i) {
                    this.f5039p[i5] = null;
                }
                this.f5044u = i - 1;
                i3--;
            }
            i3++;
        }
        this.f5033j = false;
    }

    /* renamed from: n */
    private void m5289n() {
        for (int i = 0; i < this.f5044u; i++) {
            C0935b c0935b = this.f5039p[i];
            c0935b.f5014a.f5069g = c0935b.f5015b;
        }
    }

    /* renamed from: s */
    public static C0935b m5290s(C0938d c0938d, C0947i c0947i, C0947i c0947i2, float f) {
        return c0938d.mo5511r().mo5479j(c0947i, c0947i2, f);
    }

    /* renamed from: u */
    private int m5291u(AbstractC0939a abstractC0939a) {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= this.f5044u) {
                z = false;
                break;
            }
            C0935b[] c0935bArr = this.f5039p;
            if (c0935bArr[i].f5014a.f5073k != C0947i.EnumC0948a.UNRESTRICTED && c0935bArr[i].f5015b < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                if (f5030g != null) {
                    throw null;
                }
                i2++;
                float f = Float.MAX_VALUE;
                int i3 = -1;
                int i4 = -1;
                int i5 = 0;
                for (int i6 = 0; i6 < this.f5044u; i6++) {
                    C0935b c0935b = this.f5039p[i6];
                    if (c0935b.f5014a.f5073k != C0947i.EnumC0948a.UNRESTRICTED && !c0935b.f5019f && c0935b.f5015b < 0.0f) {
                        int i7 = 9;
                        if (f5027d) {
                            int mo5450a = c0935b.f5018e.mo5450a();
                            int i8 = 0;
                            while (i8 < mo5450a) {
                                C0947i mo5451b = c0935b.f5018e.mo5451b(i8);
                                float mo5456f = c0935b.f5018e.mo5456f(mo5451b);
                                if (mo5456f > 0.0f) {
                                    int i9 = 0;
                                    while (i9 < i7) {
                                        float f2 = mo5451b.f5071i[i9] / mo5456f;
                                        if ((f2 < f && i9 == i5) || i9 > i5) {
                                            i4 = mo5451b.f5066d;
                                            i5 = i9;
                                            i3 = i6;
                                            f = f2;
                                        }
                                        i9++;
                                        i7 = 9;
                                    }
                                }
                                i8++;
                                i7 = 9;
                            }
                        } else {
                            for (int i10 = 1; i10 < this.f5043t; i10++) {
                                C0947i c0947i = this.f5046w.f5023d[i10];
                                float mo5456f2 = c0935b.f5018e.mo5456f(c0947i);
                                if (mo5456f2 > 0.0f) {
                                    for (int i11 = 0; i11 < 9; i11++) {
                                        float f3 = c0947i.f5071i[i11] / mo5456f2;
                                        if ((f3 < f && i11 == i5) || i11 > i5) {
                                            i4 = i10;
                                            i5 = i11;
                                            i3 = i6;
                                            f = f3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (i3 != -1) {
                    C0935b c0935b2 = this.f5039p[i3];
                    c0935b2.f5014a.f5067e = -1;
                    if (f5030g != null) {
                        throw null;
                    }
                    c0935b2.mo5492x(this.f5046w.f5023d[i4]);
                    C0947i c0947i2 = c0935b2.f5014a;
                    c0947i2.f5067e = i3;
                    c0947i2.mo5533g(this, c0935b2);
                } else {
                    z2 = true;
                }
                if (i2 > this.f5043t / 2) {
                    z2 = true;
                }
            }
            return i2;
        }
        return 0;
    }

    /* renamed from: w */
    public static C0941e m5292w() {
        return f5030g;
    }

    /* renamed from: y */
    private void m5293y() {
        int i = this.f5037n * 2;
        this.f5037n = i;
        this.f5039p = (C0935b[]) Arrays.copyOf(this.f5039p, i);
        C0937c c0937c = this.f5046w;
        c0937c.f5023d = (C0947i[]) Arrays.copyOf(c0937c.f5023d, this.f5037n);
        int i2 = this.f5037n;
        this.f5042s = new boolean[i2];
        this.f5038o = i2;
        this.f5045v = i2;
        if (f5030g == null) {
            return;
        }
        throw null;
    }

    /* renamed from: A */
    void mo5495A(AbstractC0939a abstractC0939a) {
        if (f5030g == null) {
            m5291u(abstractC0939a);
            m5285B(abstractC0939a, false);
            m5289n();
            return;
        }
        throw null;
    }

    /* renamed from: D */
    public void mo5496D() {
        C0937c c0937c;
        int i = 0;
        while (true) {
            c0937c = this.f5046w;
            C0947i[] c0947iArr = c0937c.f5023d;
            if (i >= c0947iArr.length) {
                break;
            }
            C0947i c0947i = c0947iArr[i];
            if (c0947i != null) {
                c0947i.mo5530d();
            }
            i++;
        }
        c0937c.f5022c.mo5518c(this.f5047x, this.f5048y);
        this.f5048y = 0;
        Arrays.fill(this.f5046w.f5023d, (Object) null);
        HashMap<String, C0947i> hashMap = this.f5035l;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f5034k = 0;
        this.f5036m.clear();
        this.f5043t = 1;
        for (int i2 = 0; i2 < this.f5044u; i2++) {
            C0935b[] c0935bArr = this.f5039p;
            if (c0935bArr[i2] != null) {
                c0935bArr[i2].f5016c = false;
            }
        }
        m5286C();
        this.f5044u = 0;
        this.f5049z = f5028e ? new C0940b(this.f5046w) : new C0935b(this.f5046w);
    }

    /* renamed from: b */
    public void mo5497b(C0956e c0956e, C0956e c0956e2, float f, int i) {
        C0953d.EnumC0955b enumC0955b = C0953d.EnumC0955b.LEFT;
        C0947i mo5510q = mo5510q(c0956e.mo5650p(enumC0955b));
        C0953d.EnumC0955b enumC0955b2 = C0953d.EnumC0955b.TOP;
        C0947i mo5510q2 = mo5510q(c0956e.mo5650p(enumC0955b2));
        C0953d.EnumC0955b enumC0955b3 = C0953d.EnumC0955b.RIGHT;
        C0947i mo5510q3 = mo5510q(c0956e.mo5650p(enumC0955b3));
        C0953d.EnumC0955b enumC0955b4 = C0953d.EnumC0955b.BOTTOM;
        C0947i mo5510q4 = mo5510q(c0956e.mo5650p(enumC0955b4));
        C0947i mo5510q5 = mo5510q(c0956e2.mo5650p(enumC0955b));
        C0947i mo5510q6 = mo5510q(c0956e2.mo5650p(enumC0955b2));
        C0947i mo5510q7 = mo5510q(c0956e2.mo5650p(enumC0955b3));
        C0947i mo5510q8 = mo5510q(c0956e2.mo5650p(enumC0955b4));
        C0935b mo5511r = mo5511r();
        double d = f;
        double d2 = i;
        mo5511r.mo5486q(mo5510q2, mo5510q4, mo5510q6, mo5510q8, (float) (Math.sin(d) * d2));
        mo5499d(mo5511r);
        C0935b mo5511r2 = mo5511r();
        mo5511r2.mo5486q(mo5510q, mo5510q3, mo5510q5, mo5510q7, (float) (Math.cos(d) * d2));
        mo5499d(mo5511r2);
    }

    /* renamed from: c */
    public void mo5498c(C0947i c0947i, C0947i c0947i2, int i, float f, C0947i c0947i3, C0947i c0947i4, int i2, int i3) {
        C0935b mo5511r = mo5511r();
        mo5511r.mo5476h(c0947i, c0947i2, i, f, c0947i3, c0947i4, i2);
        if (i3 != 8) {
            mo5511r.mo5471d(this, i3);
        }
        mo5499d(mo5511r);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5499d(C0935b c0935b) {
        C0947i mo5491v;
        if (c0935b == null) {
            return;
        }
        if (f5030g != null) {
            throw null;
        }
        boolean z = true;
        if (this.f5044u + 1 >= this.f5045v || this.f5043t + 1 >= this.f5038o) {
            m5293y();
        }
        boolean z2 = false;
        if (!c0935b.f5019f) {
            c0935b.mo5466D(this);
            if (c0935b.isEmpty()) {
                return;
            }
            c0935b.mo5487r();
            if (c0935b.mo5473f(this)) {
                C0947i mo5509p = mo5509p();
                c0935b.f5014a = mo5509p;
                int i = this.f5044u;
                m5288l(c0935b);
                if (this.f5044u == i + 1) {
                    this.f5049z.mo5469c(c0935b);
                    m5285B(this.f5049z, true);
                    if (mo5509p.f5067e == -1) {
                        if (c0935b.f5014a == mo5509p && (mo5491v = c0935b.mo5491v(mo5509p)) != null) {
                            if (f5030g != null) {
                                throw null;
                            }
                            c0935b.mo5492x(mo5491v);
                        }
                        if (!c0935b.f5019f) {
                            c0935b.f5014a.mo5533g(this, c0935b);
                        }
                        (f5028e ? this.f5046w.f5020a : this.f5046w.f5021b).mo5516a(c0935b);
                        this.f5044u--;
                    }
                    if (c0935b.mo5488s()) {
                        return;
                    }
                    z2 = z;
                }
            }
            z = false;
            if (c0935b.mo5488s()) {
            }
        }
        if (z2) {
            return;
        }
        m5288l(c0935b);
    }

    /* renamed from: e */
    public C0935b mo5500e(C0947i c0947i, C0947i c0947i2, int i, int i2) {
        if (f5025b && i2 == 8 && c0947i2.f5070h && c0947i.f5067e == -1) {
            c0947i.mo5531e(this, c0947i2.f5069g + i);
            return null;
        }
        C0935b mo5511r = mo5511r();
        mo5511r.mo5483n(c0947i, c0947i2, i);
        if (i2 != 8) {
            mo5511r.mo5471d(this, i2);
        }
        mo5499d(mo5511r);
        return mo5511r;
    }

    /* renamed from: f */
    public void mo5501f(C0947i c0947i, int i) {
        C0935b mo5511r;
        if (f5025b && c0947i.f5067e == -1) {
            float f = i;
            c0947i.mo5531e(this, f);
            for (int i2 = 0; i2 < this.f5034k + 1; i2++) {
                C0947i c0947i2 = this.f5046w.f5023d[i2];
                if (c0947i2 != null && c0947i2.f5077o && c0947i2.f5078p == c0947i.f5066d) {
                    c0947i2.mo5531e(this, c0947i2.f5079q + f);
                }
            }
            return;
        }
        int i3 = c0947i.f5067e;
        if (i3 != -1) {
            C0935b c0935b = this.f5039p[i3];
            if (!c0935b.f5019f) {
                if (c0935b.f5018e.mo5450a() == 0) {
                    c0935b.f5019f = true;
                } else {
                    mo5511r = mo5511r();
                    mo5511r.mo5482m(c0947i, i);
                }
            }
            c0935b.f5015b = i;
            return;
        }
        mo5511r = mo5511r();
        mo5511r.mo5477i(c0947i, i);
        mo5499d(mo5511r);
    }

    /* renamed from: g */
    public void mo5502g(C0947i c0947i, C0947i c0947i2, int i, boolean z) {
        C0935b mo5511r = mo5511r();
        C0947i mo5512t = mo5512t();
        mo5512t.f5068f = 0;
        mo5511r.mo5484o(c0947i, c0947i2, mo5512t, i);
        mo5499d(mo5511r);
    }

    /* renamed from: h */
    public void mo5503h(C0947i c0947i, C0947i c0947i2, int i, int i2) {
        C0935b mo5511r = mo5511r();
        C0947i mo5512t = mo5512t();
        mo5512t.f5068f = 0;
        mo5511r.mo5484o(c0947i, c0947i2, mo5512t, i);
        if (i2 != 8) {
            mo5507m(mo5511r, (int) (mo5511r.f5018e.mo5456f(mo5512t) * (-1.0f)), i2);
        }
        mo5499d(mo5511r);
    }

    /* renamed from: i */
    public void mo5504i(C0947i c0947i, C0947i c0947i2, int i, boolean z) {
        C0935b mo5511r = mo5511r();
        C0947i mo5512t = mo5512t();
        mo5512t.f5068f = 0;
        mo5511r.mo5485p(c0947i, c0947i2, mo5512t, i);
        mo5499d(mo5511r);
    }

    /* renamed from: j */
    public void mo5505j(C0947i c0947i, C0947i c0947i2, int i, int i2) {
        C0935b mo5511r = mo5511r();
        C0947i mo5512t = mo5512t();
        mo5512t.f5068f = 0;
        mo5511r.mo5485p(c0947i, c0947i2, mo5512t, i);
        if (i2 != 8) {
            mo5507m(mo5511r, (int) (mo5511r.f5018e.mo5456f(mo5512t) * (-1.0f)), i2);
        }
        mo5499d(mo5511r);
    }

    /* renamed from: k */
    public void mo5506k(C0947i c0947i, C0947i c0947i2, C0947i c0947i3, C0947i c0947i4, float f, int i) {
        C0935b mo5511r = mo5511r();
        mo5511r.mo5480k(c0947i, c0947i2, c0947i3, c0947i4, f);
        if (i != 8) {
            mo5511r.mo5471d(this, i);
        }
        mo5499d(mo5511r);
    }

    /* renamed from: m */
    void mo5507m(C0935b c0935b, int i, int i2) {
        c0935b.mo5472e(mo5508o(i2, null), i);
    }

    /* renamed from: o */
    public C0947i mo5508o(int i, String str) {
        if (f5030g == null) {
            if (this.f5043t + 1 >= this.f5038o) {
                m5293y();
            }
            C0947i m5287a = m5287a(C0947i.EnumC0948a.ERROR, str);
            int i2 = this.f5034k + 1;
            this.f5034k = i2;
            this.f5043t++;
            m5287a.f5066d = i2;
            m5287a.f5068f = i;
            this.f5046w.f5023d[i2] = m5287a;
            this.f5036m.mo5467a(m5287a);
            return m5287a;
        }
        throw null;
    }

    /* renamed from: p */
    public C0947i mo5509p() {
        if (f5030g == null) {
            if (this.f5043t + 1 >= this.f5038o) {
                m5293y();
            }
            C0947i m5287a = m5287a(C0947i.EnumC0948a.SLACK, null);
            int i = this.f5034k + 1;
            this.f5034k = i;
            this.f5043t++;
            m5287a.f5066d = i;
            this.f5046w.f5023d[i] = m5287a;
            return m5287a;
        }
        throw null;
    }

    /* renamed from: q */
    public C0947i mo5510q(Object obj) {
        C0947i c0947i = null;
        if (obj == null) {
            return null;
        }
        if (this.f5043t + 1 >= this.f5038o) {
            m5293y();
        }
        if (obj instanceof C0953d) {
            C0953d c0953d = (C0953d) obj;
            c0947i = c0953d.mo5561i();
            if (c0947i == null) {
                c0953d.mo5571s(this.f5046w);
                c0947i = c0953d.mo5561i();
            }
            int i = c0947i.f5066d;
            if (i == -1 || i > this.f5034k || this.f5046w.f5023d[i] == null) {
                if (i != -1) {
                    c0947i.mo5530d();
                }
                int i2 = this.f5034k + 1;
                this.f5034k = i2;
                this.f5043t++;
                c0947i.f5066d = i2;
                c0947i.f5073k = C0947i.EnumC0948a.UNRESTRICTED;
                this.f5046w.f5023d[i2] = c0947i;
            }
        }
        return c0947i;
    }

    /* renamed from: r */
    public C0935b mo5511r() {
        C0935b mo5517b;
        if (f5028e) {
            mo5517b = this.f5046w.f5020a.mo5517b();
            if (mo5517b == null) {
                mo5517b = new C0940b(this.f5046w);
                f5032i++;
            }
            mo5517b.mo5493y();
        } else {
            mo5517b = this.f5046w.f5021b.mo5517b();
            if (mo5517b == null) {
                mo5517b = new C0935b(this.f5046w);
                f5031h++;
            }
            mo5517b.mo5493y();
        }
        C0947i.m5336b();
        return mo5517b;
    }

    /* renamed from: t */
    public C0947i mo5512t() {
        if (f5030g == null) {
            if (this.f5043t + 1 >= this.f5038o) {
                m5293y();
            }
            C0947i m5287a = m5287a(C0947i.EnumC0948a.SLACK, null);
            int i = this.f5034k + 1;
            this.f5034k = i;
            this.f5043t++;
            m5287a.f5066d = i;
            this.f5046w.f5023d[i] = m5287a;
            return m5287a;
        }
        throw null;
    }

    /* renamed from: v */
    public C0937c mo5513v() {
        return this.f5046w;
    }

    /* renamed from: x */
    public int mo5514x(Object obj) {
        C0947i mo5561i = ((C0953d) obj).mo5561i();
        if (mo5561i != null) {
            return (int) (mo5561i.f5069g + 0.5f);
        }
        return 0;
    }

    /* renamed from: z */
    public void mo5515z() {
        if (f5030g == null) {
            if (this.f5036m.isEmpty()) {
                m5289n();
                return;
            }
            if (this.f5040q || this.f5041r) {
                if (f5030g != null) {
                    throw null;
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= this.f5044u) {
                        z = true;
                        break;
                    } else if (!this.f5039p[i].f5019f) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (z) {
                    if (f5030g != null) {
                        throw null;
                    }
                    m5289n();
                    return;
                }
            }
            mo5495A(this.f5036m);
            return;
        }
        throw null;
    }
}
