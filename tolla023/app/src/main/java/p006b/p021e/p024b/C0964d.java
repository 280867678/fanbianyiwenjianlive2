package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.C0973i;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;

/* renamed from: b.e.b.d */
/* loaded from: classes.dex */
public class C0964d {

    /* renamed from: a */
    public static boolean f5015a = false;

    /* renamed from: b */
    public static boolean f5016b = true;

    /* renamed from: c */
    public static boolean f5017c = true;

    /* renamed from: d */
    public static boolean f5018d = true;

    /* renamed from: e */
    public static boolean f5019e = false;

    /* renamed from: f */
    private static int f5020f = 1000;

    /* renamed from: g */
    public static C0967e f5021g;

    /* renamed from: h */
    public static long f5022h;

    /* renamed from: i */
    public static long f5023i;

    /* renamed from: m */
    private AbstractC0965a f5027m;

    /* renamed from: p */
    C0961b[] f5030p;

    /* renamed from: w */
    final C0963c f5037w;

    /* renamed from: z */
    private AbstractC0965a f5040z;

    /* renamed from: j */
    public boolean f5024j = false;

    /* renamed from: k */
    int f5025k = 0;

    /* renamed from: l */
    private HashMap<String, C0973i> f5026l = null;

    /* renamed from: n */
    private int f5028n = 32;

    /* renamed from: o */
    private int f5029o = 32;

    /* renamed from: q */
    public boolean f5031q = false;

    /* renamed from: r */
    public boolean f5032r = false;

    /* renamed from: s */
    private boolean[] f5033s = new boolean[32];

    /* renamed from: t */
    int f5034t = 1;

    /* renamed from: u */
    int f5035u = 0;

    /* renamed from: v */
    private int f5036v = 32;

    /* renamed from: x */
    private C0973i[] f5038x = new C0973i[f5020f];

    /* renamed from: y */
    private int f5039y = 0;

    /* renamed from: b.e.b.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC0965a {
        /* renamed from: a */
        void mo23448a(C0973i c0973i);

        /* renamed from: b */
        C0973i mo23447b(C0964d c0964d, boolean[] zArr);

        /* renamed from: c */
        void mo23456c(AbstractC0965a abstractC0965a);

        void clear();

        C0973i getKey();

        boolean isEmpty();
    }

    /* renamed from: b.e.b.d$b */
    /* loaded from: classes.dex */
    public class C0966b extends C0961b {
        public C0966b(C0963c c0963c) {
            C0964d.this = r1;
            this.f5009e = new C0975j(this, c0963c);
        }
    }

    public C0964d() {
        this.f5030p = null;
        this.f5030p = new C0961b[32];
        m23484C();
        C0963c c0963c = new C0963c();
        this.f5037w = c0963c;
        this.f5027m = new C0970h(c0963c);
        this.f5040z = f5019e ? new C0966b(c0963c) : new C0961b(c0963c);
    }

    /* renamed from: B */
    private final int m23485B(AbstractC0965a abstractC0965a, boolean z) {
        if (f5021g == null) {
            for (int i = 0; i < this.f5034t; i++) {
                this.f5033s[i] = false;
            }
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                if (f5021g != null) {
                    throw null;
                }
                i2++;
                if (i2 >= this.f5034t * 2) {
                    return i2;
                }
                if (abstractC0965a.getKey() != null) {
                    this.f5033s[abstractC0965a.getKey().f5057d] = true;
                }
                C0973i mo23447b = abstractC0965a.mo23447b(this, this.f5033s);
                if (mo23447b != null) {
                    boolean[] zArr = this.f5033s;
                    int i3 = mo23447b.f5057d;
                    if (zArr[i3]) {
                        return i2;
                    }
                    zArr[i3] = true;
                }
                if (mo23447b != null) {
                    float f = Float.MAX_VALUE;
                    int i4 = -1;
                    for (int i5 = 0; i5 < this.f5035u; i5++) {
                        C0961b c0961b = this.f5030p[i5];
                        if (c0961b.f5005a.f5064k != C0973i.EnumC0974a.UNRESTRICTED && !c0961b.f5010f && c0961b.m23493t(mo23447b)) {
                            float mo23428f = c0961b.f5009e.mo23428f(mo23447b);
                            if (mo23428f < 0.0f) {
                                float f2 = (-c0961b.f5006b) / mo23428f;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    if (i4 > -1) {
                        C0961b c0961b2 = this.f5030p[i4];
                        c0961b2.f5005a.f5058e = -1;
                        if (f5021g != null) {
                            throw null;
                        }
                        c0961b2.m23489x(mo23447b);
                        C0973i c0973i = c0961b2.f5005a;
                        c0973i.f5058e = i4;
                        c0973i.m23434g(this, c0961b2);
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
    private void m23484C() {
        int i = 0;
        if (f5019e) {
            while (i < this.f5035u) {
                C0961b c0961b = this.f5030p[i];
                if (c0961b != null) {
                    this.f5037w.f5011a.mo23455a(c0961b);
                }
                this.f5030p[i] = null;
                i++;
            }
            return;
        }
        while (i < this.f5035u) {
            C0961b c0961b2 = this.f5030p[i];
            if (c0961b2 != null) {
                this.f5037w.f5012b.mo23455a(c0961b2);
            }
            this.f5030p[i] = null;
            i++;
        }
    }

    /* renamed from: a */
    private C0973i m23482a(C0973i.EnumC0974a enumC0974a, String str) {
        C0973i mo23454b = this.f5037w.f5013c.mo23454b();
        if (mo23454b == null) {
            mo23454b = new C0973i(enumC0974a, str);
        } else {
            mo23454b.m23437d();
        }
        mo23454b.m23435f(enumC0974a, str);
        int i = this.f5039y;
        int i2 = f5020f;
        if (i >= i2) {
            int i3 = i2 * 2;
            f5020f = i3;
            this.f5038x = (C0973i[]) Arrays.copyOf(this.f5038x, i3);
        }
        C0973i[] c0973iArr = this.f5038x;
        int i4 = this.f5039y;
        this.f5039y = i4 + 1;
        c0973iArr[i4] = mo23454b;
        return mo23454b;
    }

    /* renamed from: l */
    private final void m23471l(C0961b c0961b) {
        int i;
        if (!f5017c || !c0961b.f5010f) {
            C0961b[] c0961bArr = this.f5030p;
            int i2 = this.f5035u;
            c0961bArr[i2] = c0961b;
            C0973i c0973i = c0961b.f5005a;
            c0973i.f5058e = i2;
            this.f5035u = i2 + 1;
            c0973i.m23434g(this, c0961b);
        } else {
            c0961b.f5005a.m23436e(this, c0961b.f5006b);
        }
        if (!f5017c || !this.f5024j) {
            return;
        }
        int i3 = 0;
        while (i3 < this.f5035u) {
            if (this.f5030p[i3] == null) {
                System.out.println("WTF");
            }
            C0961b[] c0961bArr2 = this.f5030p;
            if (c0961bArr2[i3] != null && c0961bArr2[i3].f5010f) {
                C0961b c0961b2 = c0961bArr2[i3];
                c0961b2.f5005a.m23436e(this, c0961b2.f5006b);
                (f5019e ? this.f5037w.f5011a : this.f5037w.f5012b).mo23455a(c0961b2);
                this.f5030p[i3] = null;
                int i4 = i3 + 1;
                int i5 = i4;
                while (true) {
                    i = this.f5035u;
                    if (i4 >= i) {
                        break;
                    }
                    C0961b[] c0961bArr3 = this.f5030p;
                    int i6 = i4 - 1;
                    c0961bArr3[i6] = c0961bArr3[i4];
                    if (c0961bArr3[i6].f5005a.f5058e == i4) {
                        c0961bArr3[i6].f5005a.f5058e = i6;
                    }
                    i5 = i4;
                    i4++;
                }
                if (i5 < i) {
                    this.f5030p[i5] = null;
                }
                this.f5035u = i - 1;
                i3--;
            }
            i3++;
        }
        this.f5024j = false;
    }

    /* renamed from: n */
    private void m23469n() {
        for (int i = 0; i < this.f5035u; i++) {
            C0961b c0961b = this.f5030p[i];
            c0961b.f5005a.f5060g = c0961b.f5006b;
        }
    }

    /* renamed from: s */
    public static C0961b m23464s(C0964d c0964d, C0973i c0973i, C0973i c0973i2, float f) {
        return c0964d.m23465r().m23503j(c0973i, c0973i2, f);
    }

    /* renamed from: u */
    private int m23462u(AbstractC0965a abstractC0965a) {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= this.f5035u) {
                z = false;
                break;
            }
            C0961b[] c0961bArr = this.f5030p;
            if (c0961bArr[i].f5005a.f5064k != C0973i.EnumC0974a.UNRESTRICTED && c0961bArr[i].f5006b < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                if (f5021g != null) {
                    throw null;
                }
                i2++;
                float f = Float.MAX_VALUE;
                int i3 = -1;
                int i4 = -1;
                int i5 = 0;
                for (int i6 = 0; i6 < this.f5035u; i6++) {
                    C0961b c0961b = this.f5030p[i6];
                    if (c0961b.f5005a.f5064k != C0973i.EnumC0974a.UNRESTRICTED && !c0961b.f5010f && c0961b.f5006b < 0.0f) {
                        int i7 = 9;
                        if (f5018d) {
                            int mo23433a = c0961b.f5009e.mo23433a();
                            int i8 = 0;
                            while (i8 < mo23433a) {
                                C0973i mo23432b = c0961b.f5009e.mo23432b(i8);
                                float mo23428f = c0961b.f5009e.mo23428f(mo23432b);
                                if (mo23428f > 0.0f) {
                                    int i9 = 0;
                                    while (i9 < i7) {
                                        float f2 = mo23432b.f5062i[i9] / mo23428f;
                                        if ((f2 < f && i9 == i5) || i9 > i5) {
                                            i4 = mo23432b.f5057d;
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
                            for (int i10 = 1; i10 < this.f5034t; i10++) {
                                C0973i c0973i = this.f5037w.f5014d[i10];
                                float mo23428f2 = c0961b.f5009e.mo23428f(c0973i);
                                if (mo23428f2 > 0.0f) {
                                    for (int i11 = 0; i11 < 9; i11++) {
                                        float f3 = c0973i.f5062i[i11] / mo23428f2;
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
                    C0961b c0961b2 = this.f5030p[i3];
                    c0961b2.f5005a.f5058e = -1;
                    if (f5021g != null) {
                        throw null;
                    }
                    c0961b2.m23489x(this.f5037w.f5014d[i4]);
                    C0973i c0973i2 = c0961b2.f5005a;
                    c0973i2.f5058e = i3;
                    c0973i2.m23434g(this, c0961b2);
                } else {
                    z2 = true;
                }
                if (i2 > this.f5034t / 2) {
                    z2 = true;
                }
            }
            return i2;
        }
        return 0;
    }

    /* renamed from: w */
    public static C0967e m23460w() {
        return f5021g;
    }

    /* renamed from: y */
    private void m23458y() {
        int i = this.f5028n * 2;
        this.f5028n = i;
        this.f5030p = (C0961b[]) Arrays.copyOf(this.f5030p, i);
        C0963c c0963c = this.f5037w;
        c0963c.f5014d = (C0973i[]) Arrays.copyOf(c0963c.f5014d, this.f5028n);
        int i2 = this.f5028n;
        this.f5033s = new boolean[i2];
        this.f5029o = i2;
        this.f5036v = i2;
        if (f5021g == null) {
            return;
        }
        throw null;
    }

    /* renamed from: A */
    void m23486A(AbstractC0965a abstractC0965a) {
        if (f5021g == null) {
            m23462u(abstractC0965a);
            m23485B(abstractC0965a, false);
            m23469n();
            return;
        }
        throw null;
    }

    /* renamed from: D */
    public void m23483D() {
        C0963c c0963c;
        int i = 0;
        while (true) {
            c0963c = this.f5037w;
            C0973i[] c0973iArr = c0963c.f5014d;
            if (i >= c0973iArr.length) {
                break;
            }
            C0973i c0973i = c0973iArr[i];
            if (c0973i != null) {
                c0973i.m23437d();
            }
            i++;
        }
        c0963c.f5013c.mo23453c(this.f5038x, this.f5039y);
        this.f5039y = 0;
        Arrays.fill(this.f5037w.f5014d, (Object) null);
        HashMap<String, C0973i> hashMap = this.f5026l;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f5025k = 0;
        this.f5027m.clear();
        this.f5034t = 1;
        for (int i2 = 0; i2 < this.f5035u; i2++) {
            C0961b[] c0961bArr = this.f5030p;
            if (c0961bArr[i2] != null) {
                c0961bArr[i2].f5007c = false;
            }
        }
        m23484C();
        this.f5035u = 0;
        this.f5040z = f5019e ? new C0966b(this.f5037w) : new C0961b(this.f5037w);
    }

    /* renamed from: b */
    public void m23481b(C0982e c0982e, C0982e c0982e2, float f, int i) {
        C0979d.EnumC0981b enumC0981b = C0979d.EnumC0981b.LEFT;
        C0973i m23466q = m23466q(c0982e.mo23183p(enumC0981b));
        C0979d.EnumC0981b enumC0981b2 = C0979d.EnumC0981b.TOP;
        C0973i m23466q2 = m23466q(c0982e.mo23183p(enumC0981b2));
        C0979d.EnumC0981b enumC0981b3 = C0979d.EnumC0981b.RIGHT;
        C0973i m23466q3 = m23466q(c0982e.mo23183p(enumC0981b3));
        C0979d.EnumC0981b enumC0981b4 = C0979d.EnumC0981b.BOTTOM;
        C0973i m23466q4 = m23466q(c0982e.mo23183p(enumC0981b4));
        C0973i m23466q5 = m23466q(c0982e2.mo23183p(enumC0981b));
        C0973i m23466q6 = m23466q(c0982e2.mo23183p(enumC0981b2));
        C0973i m23466q7 = m23466q(c0982e2.mo23183p(enumC0981b3));
        C0973i m23466q8 = m23466q(c0982e2.mo23183p(enumC0981b4));
        C0961b m23465r = m23465r();
        double d = f;
        double d2 = i;
        m23465r.m23496q(m23466q2, m23466q4, m23466q6, m23466q8, (float) (Math.sin(d) * d2));
        m23479d(m23465r);
        C0961b m23465r2 = m23465r();
        m23465r2.m23496q(m23466q, m23466q3, m23466q5, m23466q7, (float) (Math.cos(d) * d2));
        m23479d(m23465r2);
    }

    /* renamed from: c */
    public void m23480c(C0973i c0973i, C0973i c0973i2, int i, float f, C0973i c0973i3, C0973i c0973i4, int i2, int i3) {
        C0961b m23465r = m23465r();
        m23465r.m23505h(c0973i, c0973i2, i, f, c0973i3, c0973i4, i2);
        if (i3 != 8) {
            m23465r.m23509d(this, i3);
        }
        m23479d(m23465r);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m23479d(C0961b c0961b) {
        C0973i m23491v;
        if (c0961b == null) {
            return;
        }
        if (f5021g != null) {
            throw null;
        }
        boolean z = true;
        if (this.f5035u + 1 >= this.f5036v || this.f5034t + 1 >= this.f5029o) {
            m23458y();
        }
        boolean z2 = false;
        if (!c0961b.f5010f) {
            c0961b.m23510D(this);
            if (c0961b.isEmpty()) {
                return;
            }
            c0961b.m23495r();
            if (c0961b.m23507f(this)) {
                C0973i m23467p = m23467p();
                c0961b.f5005a = m23467p;
                int i = this.f5035u;
                m23471l(c0961b);
                if (this.f5035u == i + 1) {
                    this.f5040z.mo23456c(c0961b);
                    m23485B(this.f5040z, true);
                    if (m23467p.f5058e == -1) {
                        if (c0961b.f5005a == m23467p && (m23491v = c0961b.m23491v(m23467p)) != null) {
                            if (f5021g != null) {
                                throw null;
                            }
                            c0961b.m23489x(m23491v);
                        }
                        if (!c0961b.f5010f) {
                            c0961b.f5005a.m23434g(this, c0961b);
                        }
                        (f5019e ? this.f5037w.f5011a : this.f5037w.f5012b).mo23455a(c0961b);
                        this.f5035u--;
                    }
                    if (c0961b.m23494s()) {
                        return;
                    }
                    z2 = z;
                }
            }
            z = false;
            if (c0961b.m23494s()) {
            }
        }
        if (z2) {
            return;
        }
        m23471l(c0961b);
    }

    /* renamed from: e */
    public C0961b m23478e(C0973i c0973i, C0973i c0973i2, int i, int i2) {
        if (f5016b && i2 == 8 && c0973i2.f5061h && c0973i.f5058e == -1) {
            c0973i.m23436e(this, c0973i2.f5060g + i);
            return null;
        }
        C0961b m23465r = m23465r();
        m23465r.m23499n(c0973i, c0973i2, i);
        if (i2 != 8) {
            m23465r.m23509d(this, i2);
        }
        m23479d(m23465r);
        return m23465r;
    }

    /* renamed from: f */
    public void m23477f(C0973i c0973i, int i) {
        C0961b m23465r;
        if (f5016b && c0973i.f5058e == -1) {
            float f = i;
            c0973i.m23436e(this, f);
            for (int i2 = 0; i2 < this.f5025k + 1; i2++) {
                C0973i c0973i2 = this.f5037w.f5014d[i2];
                if (c0973i2 != null && c0973i2.f5068o && c0973i2.f5069p == c0973i.f5057d) {
                    c0973i2.m23436e(this, c0973i2.f5070q + f);
                }
            }
            return;
        }
        int i3 = c0973i.f5058e;
        if (i3 != -1) {
            C0961b c0961b = this.f5030p[i3];
            if (!c0961b.f5010f) {
                if (c0961b.f5009e.mo23433a() == 0) {
                    c0961b.f5010f = true;
                } else {
                    m23465r = m23465r();
                    m23465r.m23500m(c0973i, i);
                }
            }
            c0961b.f5006b = i;
            return;
        }
        m23465r = m23465r();
        m23465r.m23504i(c0973i, i);
        m23479d(m23465r);
    }

    /* renamed from: g */
    public void m23476g(C0973i c0973i, C0973i c0973i2, int i, boolean z) {
        C0961b m23465r = m23465r();
        C0973i m23463t = m23463t();
        m23463t.f5059f = 0;
        m23465r.m23498o(c0973i, c0973i2, m23463t, i);
        m23479d(m23465r);
    }

    /* renamed from: h */
    public void m23475h(C0973i c0973i, C0973i c0973i2, int i, int i2) {
        C0961b m23465r = m23465r();
        C0973i m23463t = m23463t();
        m23463t.f5059f = 0;
        m23465r.m23498o(c0973i, c0973i2, m23463t, i);
        if (i2 != 8) {
            m23470m(m23465r, (int) (m23465r.f5009e.mo23428f(m23463t) * (-1.0f)), i2);
        }
        m23479d(m23465r);
    }

    /* renamed from: i */
    public void m23474i(C0973i c0973i, C0973i c0973i2, int i, boolean z) {
        C0961b m23465r = m23465r();
        C0973i m23463t = m23463t();
        m23463t.f5059f = 0;
        m23465r.m23497p(c0973i, c0973i2, m23463t, i);
        m23479d(m23465r);
    }

    /* renamed from: j */
    public void m23473j(C0973i c0973i, C0973i c0973i2, int i, int i2) {
        C0961b m23465r = m23465r();
        C0973i m23463t = m23463t();
        m23463t.f5059f = 0;
        m23465r.m23497p(c0973i, c0973i2, m23463t, i);
        if (i2 != 8) {
            m23470m(m23465r, (int) (m23465r.f5009e.mo23428f(m23463t) * (-1.0f)), i2);
        }
        m23479d(m23465r);
    }

    /* renamed from: k */
    public void m23472k(C0973i c0973i, C0973i c0973i2, C0973i c0973i3, C0973i c0973i4, float f, int i) {
        C0961b m23465r = m23465r();
        m23465r.m23502k(c0973i, c0973i2, c0973i3, c0973i4, f);
        if (i != 8) {
            m23465r.m23509d(this, i);
        }
        m23479d(m23465r);
    }

    /* renamed from: m */
    void m23470m(C0961b c0961b, int i, int i2) {
        c0961b.m23508e(m23468o(i2, null), i);
    }

    /* renamed from: o */
    public C0973i m23468o(int i, String str) {
        if (f5021g == null) {
            if (this.f5034t + 1 >= this.f5029o) {
                m23458y();
            }
            C0973i m23482a = m23482a(C0973i.EnumC0974a.ERROR, str);
            int i2 = this.f5025k + 1;
            this.f5025k = i2;
            this.f5034t++;
            m23482a.f5057d = i2;
            m23482a.f5059f = i;
            this.f5037w.f5014d[i2] = m23482a;
            this.f5027m.mo23448a(m23482a);
            return m23482a;
        }
        throw null;
    }

    /* renamed from: p */
    public C0973i m23467p() {
        if (f5021g == null) {
            if (this.f5034t + 1 >= this.f5029o) {
                m23458y();
            }
            C0973i m23482a = m23482a(C0973i.EnumC0974a.SLACK, null);
            int i = this.f5025k + 1;
            this.f5025k = i;
            this.f5034t++;
            m23482a.f5057d = i;
            this.f5037w.f5014d[i] = m23482a;
            return m23482a;
        }
        throw null;
    }

    /* renamed from: q */
    public C0973i m23466q(Object obj) {
        C0973i c0973i = null;
        if (obj == null) {
            return null;
        }
        if (this.f5034t + 1 >= this.f5029o) {
            m23458y();
        }
        if (obj instanceof C0979d) {
            C0979d c0979d = (C0979d) obj;
            c0973i = c0979d.m23393i();
            if (c0973i == null) {
                c0979d.m23383s(this.f5037w);
                c0973i = c0979d.m23393i();
            }
            int i = c0973i.f5057d;
            if (i == -1 || i > this.f5025k || this.f5037w.f5014d[i] == null) {
                if (i != -1) {
                    c0973i.m23437d();
                }
                int i2 = this.f5025k + 1;
                this.f5025k = i2;
                this.f5034t++;
                c0973i.f5057d = i2;
                c0973i.f5064k = C0973i.EnumC0974a.UNRESTRICTED;
                this.f5037w.f5014d[i2] = c0973i;
            }
        }
        return c0973i;
    }

    /* renamed from: r */
    public C0961b m23465r() {
        C0961b mo23454b;
        if (f5019e) {
            mo23454b = this.f5037w.f5011a.mo23454b();
            if (mo23454b == null) {
                mo23454b = new C0966b(this.f5037w);
                f5023i++;
            }
            mo23454b.m23488y();
        } else {
            mo23454b = this.f5037w.f5012b.mo23454b();
            if (mo23454b == null) {
                mo23454b = new C0961b(this.f5037w);
                f5022h++;
            }
            mo23454b.m23488y();
        }
        C0973i.m23439b();
        return mo23454b;
    }

    /* renamed from: t */
    public C0973i m23463t() {
        if (f5021g == null) {
            if (this.f5034t + 1 >= this.f5029o) {
                m23458y();
            }
            C0973i m23482a = m23482a(C0973i.EnumC0974a.SLACK, null);
            int i = this.f5025k + 1;
            this.f5025k = i;
            this.f5034t++;
            m23482a.f5057d = i;
            this.f5037w.f5014d[i] = m23482a;
            return m23482a;
        }
        throw null;
    }

    /* renamed from: v */
    public C0963c m23461v() {
        return this.f5037w;
    }

    /* renamed from: x */
    public int m23459x(Object obj) {
        C0973i m23393i = ((C0979d) obj).m23393i();
        if (m23393i != null) {
            return (int) (m23393i.f5060g + 0.5f);
        }
        return 0;
    }

    /* renamed from: z */
    public void m23457z() {
        if (f5021g == null) {
            if (this.f5027m.isEmpty()) {
                m23469n();
                return;
            }
            if (this.f5031q || this.f5032r) {
                if (f5021g != null) {
                    throw null;
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= this.f5035u) {
                        z = true;
                        break;
                    } else if (!this.f5030p[i].f5010f) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (z) {
                    if (f5021g != null) {
                        throw null;
                    }
                    m23469n();
                    return;
                }
            }
            m23486A(this.f5027m);
            return;
        }
        throw null;
    }
}
