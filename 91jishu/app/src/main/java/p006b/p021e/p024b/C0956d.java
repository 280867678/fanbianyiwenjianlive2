package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.C0965i;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;

/* renamed from: b.e.b.d */
/* loaded from: classes.dex */
public class C0956d {

    /* renamed from: a */
    public static boolean f5030a = false;

    /* renamed from: b */
    public static boolean f5031b = true;

    /* renamed from: c */
    public static boolean f5032c = true;

    /* renamed from: d */
    public static boolean f5033d = true;

    /* renamed from: e */
    public static boolean f5034e = false;

    /* renamed from: f */
    private static int f5035f = 1000;

    /* renamed from: g */
    public static C0959e f5036g;

    /* renamed from: h */
    public static long f5037h;

    /* renamed from: i */
    public static long f5038i;

    /* renamed from: m */
    private AbstractC0957a f5042m;

    /* renamed from: p */
    C0953b[] f5045p;

    /* renamed from: w */
    final C0955c f5052w;

    /* renamed from: z */
    private AbstractC0957a f5055z;

    /* renamed from: j */
    public boolean f5039j = false;

    /* renamed from: k */
    int f5040k = 0;

    /* renamed from: l */
    private HashMap<String, C0965i> f5041l = null;

    /* renamed from: n */
    private int f5043n = 32;

    /* renamed from: o */
    private int f5044o = 32;

    /* renamed from: q */
    public boolean f5046q = false;

    /* renamed from: r */
    public boolean f5047r = false;

    /* renamed from: s */
    private boolean[] f5048s = new boolean[32];

    /* renamed from: t */
    int f5049t = 1;

    /* renamed from: u */
    int f5050u = 0;

    /* renamed from: v */
    private int f5051v = 32;

    /* renamed from: x */
    private C0965i[] f5053x = new C0965i[f5035f];

    /* renamed from: y */
    private int f5054y = 0;

    /* renamed from: b.e.b.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC0957a {
        /* renamed from: a */
        void mo22403a(C0965i c0965i);

        /* renamed from: b */
        C0965i mo22402b(C0956d c0956d, boolean[] zArr);

        /* renamed from: c */
        void mo22411c(AbstractC0957a abstractC0957a);

        void clear();

        C0965i getKey();

        boolean isEmpty();
    }

    /* renamed from: b.e.b.d$b */
    /* loaded from: classes.dex */
    public class C0958b extends C0953b {
        public C0958b(C0955c c0955c) {
            C0956d.this = r1;
            this.f5024e = new C0967j(this, c0955c);
        }
    }

    public C0956d() {
        this.f5045p = null;
        this.f5045p = new C0953b[32];
        m22439C();
        C0955c c0955c = new C0955c();
        this.f5052w = c0955c;
        this.f5042m = new C0962h(c0955c);
        this.f5055z = f5034e ? new C0958b(c0955c) : new C0953b(c0955c);
    }

    /* renamed from: B */
    private final int m22440B(AbstractC0957a abstractC0957a, boolean z) {
        if (f5036g == null) {
            for (int i = 0; i < this.f5049t; i++) {
                this.f5048s[i] = false;
            }
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                if (f5036g != null) {
                    throw null;
                }
                i2++;
                if (i2 >= this.f5049t * 2) {
                    return i2;
                }
                if (abstractC0957a.getKey() != null) {
                    this.f5048s[abstractC0957a.getKey().f5072d] = true;
                }
                C0965i mo22402b = abstractC0957a.mo22402b(this, this.f5048s);
                if (mo22402b != null) {
                    boolean[] zArr = this.f5048s;
                    int i3 = mo22402b.f5072d;
                    if (zArr[i3]) {
                        return i2;
                    }
                    zArr[i3] = true;
                }
                if (mo22402b != null) {
                    float f = Float.MAX_VALUE;
                    int i4 = -1;
                    for (int i5 = 0; i5 < this.f5050u; i5++) {
                        C0953b c0953b = this.f5045p[i5];
                        if (c0953b.f5020a.f5079k != C0965i.EnumC0966a.UNRESTRICTED && !c0953b.f5025f && c0953b.m22448t(mo22402b)) {
                            float mo22383f = c0953b.f5024e.mo22383f(mo22402b);
                            if (mo22383f < 0.0f) {
                                float f2 = (-c0953b.f5021b) / mo22383f;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    if (i4 > -1) {
                        C0953b c0953b2 = this.f5045p[i4];
                        c0953b2.f5020a.f5073e = -1;
                        if (f5036g != null) {
                            throw null;
                        }
                        c0953b2.m22444x(mo22402b);
                        C0965i c0965i = c0953b2.f5020a;
                        c0965i.f5073e = i4;
                        c0965i.m22389g(this, c0953b2);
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
    private void m22439C() {
        int i = 0;
        if (f5034e) {
            while (i < this.f5050u) {
                C0953b c0953b = this.f5045p[i];
                if (c0953b != null) {
                    this.f5052w.f5026a.mo22410a(c0953b);
                }
                this.f5045p[i] = null;
                i++;
            }
            return;
        }
        while (i < this.f5050u) {
            C0953b c0953b2 = this.f5045p[i];
            if (c0953b2 != null) {
                this.f5052w.f5027b.mo22410a(c0953b2);
            }
            this.f5045p[i] = null;
            i++;
        }
    }

    /* renamed from: a */
    private C0965i m22437a(C0965i.EnumC0966a enumC0966a, String str) {
        C0965i mo22409b = this.f5052w.f5028c.mo22409b();
        if (mo22409b == null) {
            mo22409b = new C0965i(enumC0966a, str);
        } else {
            mo22409b.m22392d();
        }
        mo22409b.m22390f(enumC0966a, str);
        int i = this.f5054y;
        int i2 = f5035f;
        if (i >= i2) {
            int i3 = i2 * 2;
            f5035f = i3;
            this.f5053x = (C0965i[]) Arrays.copyOf(this.f5053x, i3);
        }
        C0965i[] c0965iArr = this.f5053x;
        int i4 = this.f5054y;
        this.f5054y = i4 + 1;
        c0965iArr[i4] = mo22409b;
        return mo22409b;
    }

    /* renamed from: l */
    private final void m22426l(C0953b c0953b) {
        int i;
        if (!f5032c || !c0953b.f5025f) {
            C0953b[] c0953bArr = this.f5045p;
            int i2 = this.f5050u;
            c0953bArr[i2] = c0953b;
            C0965i c0965i = c0953b.f5020a;
            c0965i.f5073e = i2;
            this.f5050u = i2 + 1;
            c0965i.m22389g(this, c0953b);
        } else {
            c0953b.f5020a.m22391e(this, c0953b.f5021b);
        }
        if (!f5032c || !this.f5039j) {
            return;
        }
        int i3 = 0;
        while (i3 < this.f5050u) {
            if (this.f5045p[i3] == null) {
                System.out.println("WTF");
            }
            C0953b[] c0953bArr2 = this.f5045p;
            if (c0953bArr2[i3] != null && c0953bArr2[i3].f5025f) {
                C0953b c0953b2 = c0953bArr2[i3];
                c0953b2.f5020a.m22391e(this, c0953b2.f5021b);
                (f5034e ? this.f5052w.f5026a : this.f5052w.f5027b).mo22410a(c0953b2);
                this.f5045p[i3] = null;
                int i4 = i3 + 1;
                int i5 = i4;
                while (true) {
                    i = this.f5050u;
                    if (i4 >= i) {
                        break;
                    }
                    C0953b[] c0953bArr3 = this.f5045p;
                    int i6 = i4 - 1;
                    c0953bArr3[i6] = c0953bArr3[i4];
                    if (c0953bArr3[i6].f5020a.f5073e == i4) {
                        c0953bArr3[i6].f5020a.f5073e = i6;
                    }
                    i5 = i4;
                    i4++;
                }
                if (i5 < i) {
                    this.f5045p[i5] = null;
                }
                this.f5050u = i - 1;
                i3--;
            }
            i3++;
        }
        this.f5039j = false;
    }

    /* renamed from: n */
    private void m22424n() {
        for (int i = 0; i < this.f5050u; i++) {
            C0953b c0953b = this.f5045p[i];
            c0953b.f5020a.f5075g = c0953b.f5021b;
        }
    }

    /* renamed from: s */
    public static C0953b m22419s(C0956d c0956d, C0965i c0965i, C0965i c0965i2, float f) {
        return c0956d.m22420r().m22458j(c0965i, c0965i2, f);
    }

    /* renamed from: u */
    private int m22417u(AbstractC0957a abstractC0957a) {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= this.f5050u) {
                z = false;
                break;
            }
            C0953b[] c0953bArr = this.f5045p;
            if (c0953bArr[i].f5020a.f5079k != C0965i.EnumC0966a.UNRESTRICTED && c0953bArr[i].f5021b < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                if (f5036g != null) {
                    throw null;
                }
                i2++;
                float f = Float.MAX_VALUE;
                int i3 = -1;
                int i4 = -1;
                int i5 = 0;
                for (int i6 = 0; i6 < this.f5050u; i6++) {
                    C0953b c0953b = this.f5045p[i6];
                    if (c0953b.f5020a.f5079k != C0965i.EnumC0966a.UNRESTRICTED && !c0953b.f5025f && c0953b.f5021b < 0.0f) {
                        int i7 = 9;
                        if (f5033d) {
                            int mo22388a = c0953b.f5024e.mo22388a();
                            int i8 = 0;
                            while (i8 < mo22388a) {
                                C0965i mo22387b = c0953b.f5024e.mo22387b(i8);
                                float mo22383f = c0953b.f5024e.mo22383f(mo22387b);
                                if (mo22383f > 0.0f) {
                                    int i9 = 0;
                                    while (i9 < i7) {
                                        float f2 = mo22387b.f5077i[i9] / mo22383f;
                                        if ((f2 < f && i9 == i5) || i9 > i5) {
                                            i4 = mo22387b.f5072d;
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
                            for (int i10 = 1; i10 < this.f5049t; i10++) {
                                C0965i c0965i = this.f5052w.f5029d[i10];
                                float mo22383f2 = c0953b.f5024e.mo22383f(c0965i);
                                if (mo22383f2 > 0.0f) {
                                    for (int i11 = 0; i11 < 9; i11++) {
                                        float f3 = c0965i.f5077i[i11] / mo22383f2;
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
                    C0953b c0953b2 = this.f5045p[i3];
                    c0953b2.f5020a.f5073e = -1;
                    if (f5036g != null) {
                        throw null;
                    }
                    c0953b2.m22444x(this.f5052w.f5029d[i4]);
                    C0965i c0965i2 = c0953b2.f5020a;
                    c0965i2.f5073e = i3;
                    c0965i2.m22389g(this, c0953b2);
                } else {
                    z2 = true;
                }
                if (i2 > this.f5049t / 2) {
                    z2 = true;
                }
            }
            return i2;
        }
        return 0;
    }

    /* renamed from: w */
    public static C0959e m22415w() {
        return f5036g;
    }

    /* renamed from: y */
    private void m22413y() {
        int i = this.f5043n * 2;
        this.f5043n = i;
        this.f5045p = (C0953b[]) Arrays.copyOf(this.f5045p, i);
        C0955c c0955c = this.f5052w;
        c0955c.f5029d = (C0965i[]) Arrays.copyOf(c0955c.f5029d, this.f5043n);
        int i2 = this.f5043n;
        this.f5048s = new boolean[i2];
        this.f5044o = i2;
        this.f5051v = i2;
        if (f5036g == null) {
            return;
        }
        throw null;
    }

    /* renamed from: A */
    void m22441A(AbstractC0957a abstractC0957a) {
        if (f5036g == null) {
            m22417u(abstractC0957a);
            m22440B(abstractC0957a, false);
            m22424n();
            return;
        }
        throw null;
    }

    /* renamed from: D */
    public void m22438D() {
        C0955c c0955c;
        int i = 0;
        while (true) {
            c0955c = this.f5052w;
            C0965i[] c0965iArr = c0955c.f5029d;
            if (i >= c0965iArr.length) {
                break;
            }
            C0965i c0965i = c0965iArr[i];
            if (c0965i != null) {
                c0965i.m22392d();
            }
            i++;
        }
        c0955c.f5028c.mo22408c(this.f5053x, this.f5054y);
        this.f5054y = 0;
        Arrays.fill(this.f5052w.f5029d, (Object) null);
        HashMap<String, C0965i> hashMap = this.f5041l;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f5040k = 0;
        this.f5042m.clear();
        this.f5049t = 1;
        for (int i2 = 0; i2 < this.f5050u; i2++) {
            C0953b[] c0953bArr = this.f5045p;
            if (c0953bArr[i2] != null) {
                c0953bArr[i2].f5022c = false;
            }
        }
        m22439C();
        this.f5050u = 0;
        this.f5055z = f5034e ? new C0958b(this.f5052w) : new C0953b(this.f5052w);
    }

    /* renamed from: b */
    public void m22436b(C0974e c0974e, C0974e c0974e2, float f, int i) {
        C0971d.EnumC0973b enumC0973b = C0971d.EnumC0973b.LEFT;
        C0965i m22421q = m22421q(c0974e.mo22138p(enumC0973b));
        C0971d.EnumC0973b enumC0973b2 = C0971d.EnumC0973b.TOP;
        C0965i m22421q2 = m22421q(c0974e.mo22138p(enumC0973b2));
        C0971d.EnumC0973b enumC0973b3 = C0971d.EnumC0973b.RIGHT;
        C0965i m22421q3 = m22421q(c0974e.mo22138p(enumC0973b3));
        C0971d.EnumC0973b enumC0973b4 = C0971d.EnumC0973b.BOTTOM;
        C0965i m22421q4 = m22421q(c0974e.mo22138p(enumC0973b4));
        C0965i m22421q5 = m22421q(c0974e2.mo22138p(enumC0973b));
        C0965i m22421q6 = m22421q(c0974e2.mo22138p(enumC0973b2));
        C0965i m22421q7 = m22421q(c0974e2.mo22138p(enumC0973b3));
        C0965i m22421q8 = m22421q(c0974e2.mo22138p(enumC0973b4));
        C0953b m22420r = m22420r();
        double d = f;
        double d2 = i;
        m22420r.m22451q(m22421q2, m22421q4, m22421q6, m22421q8, (float) (Math.sin(d) * d2));
        m22434d(m22420r);
        C0953b m22420r2 = m22420r();
        m22420r2.m22451q(m22421q, m22421q3, m22421q5, m22421q7, (float) (Math.cos(d) * d2));
        m22434d(m22420r2);
    }

    /* renamed from: c */
    public void m22435c(C0965i c0965i, C0965i c0965i2, int i, float f, C0965i c0965i3, C0965i c0965i4, int i2, int i3) {
        C0953b m22420r = m22420r();
        m22420r.m22460h(c0965i, c0965i2, i, f, c0965i3, c0965i4, i2);
        if (i3 != 8) {
            m22420r.m22464d(this, i3);
        }
        m22434d(m22420r);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m22434d(C0953b c0953b) {
        C0965i m22446v;
        if (c0953b == null) {
            return;
        }
        if (f5036g != null) {
            throw null;
        }
        boolean z = true;
        if (this.f5050u + 1 >= this.f5051v || this.f5049t + 1 >= this.f5044o) {
            m22413y();
        }
        boolean z2 = false;
        if (!c0953b.f5025f) {
            c0953b.m22465D(this);
            if (c0953b.isEmpty()) {
                return;
            }
            c0953b.m22450r();
            if (c0953b.m22462f(this)) {
                C0965i m22422p = m22422p();
                c0953b.f5020a = m22422p;
                int i = this.f5050u;
                m22426l(c0953b);
                if (this.f5050u == i + 1) {
                    this.f5055z.mo22411c(c0953b);
                    m22440B(this.f5055z, true);
                    if (m22422p.f5073e == -1) {
                        if (c0953b.f5020a == m22422p && (m22446v = c0953b.m22446v(m22422p)) != null) {
                            if (f5036g != null) {
                                throw null;
                            }
                            c0953b.m22444x(m22446v);
                        }
                        if (!c0953b.f5025f) {
                            c0953b.f5020a.m22389g(this, c0953b);
                        }
                        (f5034e ? this.f5052w.f5026a : this.f5052w.f5027b).mo22410a(c0953b);
                        this.f5050u--;
                    }
                    if (c0953b.m22449s()) {
                        return;
                    }
                    z2 = z;
                }
            }
            z = false;
            if (c0953b.m22449s()) {
            }
        }
        if (z2) {
            return;
        }
        m22426l(c0953b);
    }

    /* renamed from: e */
    public C0953b m22433e(C0965i c0965i, C0965i c0965i2, int i, int i2) {
        if (f5031b && i2 == 8 && c0965i2.f5076h && c0965i.f5073e == -1) {
            c0965i.m22391e(this, c0965i2.f5075g + i);
            return null;
        }
        C0953b m22420r = m22420r();
        m22420r.m22454n(c0965i, c0965i2, i);
        if (i2 != 8) {
            m22420r.m22464d(this, i2);
        }
        m22434d(m22420r);
        return m22420r;
    }

    /* renamed from: f */
    public void m22432f(C0965i c0965i, int i) {
        C0953b m22420r;
        if (f5031b && c0965i.f5073e == -1) {
            float f = i;
            c0965i.m22391e(this, f);
            for (int i2 = 0; i2 < this.f5040k + 1; i2++) {
                C0965i c0965i2 = this.f5052w.f5029d[i2];
                if (c0965i2 != null && c0965i2.f5083o && c0965i2.f5084p == c0965i.f5072d) {
                    c0965i2.m22391e(this, c0965i2.f5085q + f);
                }
            }
            return;
        }
        int i3 = c0965i.f5073e;
        if (i3 != -1) {
            C0953b c0953b = this.f5045p[i3];
            if (!c0953b.f5025f) {
                if (c0953b.f5024e.mo22388a() == 0) {
                    c0953b.f5025f = true;
                } else {
                    m22420r = m22420r();
                    m22420r.m22455m(c0965i, i);
                }
            }
            c0953b.f5021b = i;
            return;
        }
        m22420r = m22420r();
        m22420r.m22459i(c0965i, i);
        m22434d(m22420r);
    }

    /* renamed from: g */
    public void m22431g(C0965i c0965i, C0965i c0965i2, int i, boolean z) {
        C0953b m22420r = m22420r();
        C0965i m22418t = m22418t();
        m22418t.f5074f = 0;
        m22420r.m22453o(c0965i, c0965i2, m22418t, i);
        m22434d(m22420r);
    }

    /* renamed from: h */
    public void m22430h(C0965i c0965i, C0965i c0965i2, int i, int i2) {
        C0953b m22420r = m22420r();
        C0965i m22418t = m22418t();
        m22418t.f5074f = 0;
        m22420r.m22453o(c0965i, c0965i2, m22418t, i);
        if (i2 != 8) {
            m22425m(m22420r, (int) (m22420r.f5024e.mo22383f(m22418t) * (-1.0f)), i2);
        }
        m22434d(m22420r);
    }

    /* renamed from: i */
    public void m22429i(C0965i c0965i, C0965i c0965i2, int i, boolean z) {
        C0953b m22420r = m22420r();
        C0965i m22418t = m22418t();
        m22418t.f5074f = 0;
        m22420r.m22452p(c0965i, c0965i2, m22418t, i);
        m22434d(m22420r);
    }

    /* renamed from: j */
    public void m22428j(C0965i c0965i, C0965i c0965i2, int i, int i2) {
        C0953b m22420r = m22420r();
        C0965i m22418t = m22418t();
        m22418t.f5074f = 0;
        m22420r.m22452p(c0965i, c0965i2, m22418t, i);
        if (i2 != 8) {
            m22425m(m22420r, (int) (m22420r.f5024e.mo22383f(m22418t) * (-1.0f)), i2);
        }
        m22434d(m22420r);
    }

    /* renamed from: k */
    public void m22427k(C0965i c0965i, C0965i c0965i2, C0965i c0965i3, C0965i c0965i4, float f, int i) {
        C0953b m22420r = m22420r();
        m22420r.m22457k(c0965i, c0965i2, c0965i3, c0965i4, f);
        if (i != 8) {
            m22420r.m22464d(this, i);
        }
        m22434d(m22420r);
    }

    /* renamed from: m */
    void m22425m(C0953b c0953b, int i, int i2) {
        c0953b.m22463e(m22423o(i2, null), i);
    }

    /* renamed from: o */
    public C0965i m22423o(int i, String str) {
        if (f5036g == null) {
            if (this.f5049t + 1 >= this.f5044o) {
                m22413y();
            }
            C0965i m22437a = m22437a(C0965i.EnumC0966a.ERROR, str);
            int i2 = this.f5040k + 1;
            this.f5040k = i2;
            this.f5049t++;
            m22437a.f5072d = i2;
            m22437a.f5074f = i;
            this.f5052w.f5029d[i2] = m22437a;
            this.f5042m.mo22403a(m22437a);
            return m22437a;
        }
        throw null;
    }

    /* renamed from: p */
    public C0965i m22422p() {
        if (f5036g == null) {
            if (this.f5049t + 1 >= this.f5044o) {
                m22413y();
            }
            C0965i m22437a = m22437a(C0965i.EnumC0966a.SLACK, null);
            int i = this.f5040k + 1;
            this.f5040k = i;
            this.f5049t++;
            m22437a.f5072d = i;
            this.f5052w.f5029d[i] = m22437a;
            return m22437a;
        }
        throw null;
    }

    /* renamed from: q */
    public C0965i m22421q(Object obj) {
        C0965i c0965i = null;
        if (obj == null) {
            return null;
        }
        if (this.f5049t + 1 >= this.f5044o) {
            m22413y();
        }
        if (obj instanceof C0971d) {
            C0971d c0971d = (C0971d) obj;
            c0965i = c0971d.m22348i();
            if (c0965i == null) {
                c0971d.m22338s(this.f5052w);
                c0965i = c0971d.m22348i();
            }
            int i = c0965i.f5072d;
            if (i == -1 || i > this.f5040k || this.f5052w.f5029d[i] == null) {
                if (i != -1) {
                    c0965i.m22392d();
                }
                int i2 = this.f5040k + 1;
                this.f5040k = i2;
                this.f5049t++;
                c0965i.f5072d = i2;
                c0965i.f5079k = C0965i.EnumC0966a.UNRESTRICTED;
                this.f5052w.f5029d[i2] = c0965i;
            }
        }
        return c0965i;
    }

    /* renamed from: r */
    public C0953b m22420r() {
        C0953b mo22409b;
        if (f5034e) {
            mo22409b = this.f5052w.f5026a.mo22409b();
            if (mo22409b == null) {
                mo22409b = new C0958b(this.f5052w);
                f5038i++;
            }
            mo22409b.m22443y();
        } else {
            mo22409b = this.f5052w.f5027b.mo22409b();
            if (mo22409b == null) {
                mo22409b = new C0953b(this.f5052w);
                f5037h++;
            }
            mo22409b.m22443y();
        }
        C0965i.m22394b();
        return mo22409b;
    }

    /* renamed from: t */
    public C0965i m22418t() {
        if (f5036g == null) {
            if (this.f5049t + 1 >= this.f5044o) {
                m22413y();
            }
            C0965i m22437a = m22437a(C0965i.EnumC0966a.SLACK, null);
            int i = this.f5040k + 1;
            this.f5040k = i;
            this.f5049t++;
            m22437a.f5072d = i;
            this.f5052w.f5029d[i] = m22437a;
            return m22437a;
        }
        throw null;
    }

    /* renamed from: v */
    public C0955c m22416v() {
        return this.f5052w;
    }

    /* renamed from: x */
    public int m22414x(Object obj) {
        C0965i m22348i = ((C0971d) obj).m22348i();
        if (m22348i != null) {
            return (int) (m22348i.f5075g + 0.5f);
        }
        return 0;
    }

    /* renamed from: z */
    public void m22412z() {
        if (f5036g == null) {
            if (this.f5042m.isEmpty()) {
                m22424n();
                return;
            }
            if (this.f5046q || this.f5047r) {
                if (f5036g != null) {
                    throw null;
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= this.f5050u) {
                        z = true;
                        break;
                    } else if (!this.f5045p[i].f5025f) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (z) {
                    if (f5036g != null) {
                        throw null;
                    }
                    m22424n();
                    return;
                }
            }
            m22441A(this.f5042m);
            return;
        }
        throw null;
    }
}
