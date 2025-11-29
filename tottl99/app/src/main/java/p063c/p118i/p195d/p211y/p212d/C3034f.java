package p063c.p118i.p195d.p211y.p212d;

import java.util.Formatter;

/* renamed from: c.i.d.y.d.f */
/* loaded from: classes.dex */
final class C3034f {

    /* renamed from: a */
    private final C3027a f12751a;

    /* renamed from: b */
    private final C3035g[] f12752b;

    /* renamed from: c */
    private C3029c f12753c;

    /* renamed from: d */
    private final int f12754d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3034f(C3027a c3027a, C3029c c3029c) {
        this.f12751a = c3027a;
        int mo10367a = c3027a.mo10367a();
        this.f12754d = mo10367a;
        this.f12753c = c3029c;
        this.f12752b = new C3035g[mo10367a + 2];
    }

    /* renamed from: a */
    private void m14450a(C3035g c3035g) {
        if (c3035g != null) {
            ((C3036h) c3035g).mo10410g(this.f12751a);
        }
    }

    /* renamed from: b */
    private static boolean m14451b(C3030d c3030d, C3030d c3030d2) {
        if (c3030d2 != null && c3030d2.mo10389g() && c3030d2.mo10383a() == c3030d.mo10383a()) {
            c3030d.mo10391i(c3030d2.mo10385c());
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private static int m14452c(int i, int i2, C3030d c3030d) {
        if (c3030d != null && !c3030d.mo10389g()) {
            if (!c3030d.mo10390h(i)) {
                return i2 + 1;
            }
            c3030d.mo10391i(i);
            return 0;
        }
        return i2;
    }

    /* renamed from: d */
    private int m14453d() {
        int m14455f = m14455f();
        if (m14455f == 0) {
            return 0;
        }
        for (int i = 1; i < this.f12754d + 1; i++) {
            C3030d[] mo10406d = this.f12752b[i].mo10406d();
            for (int i2 = 0; i2 < mo10406d.length; i2++) {
                if (mo10406d[i2] != null && !mo10406d[i2].mo10389g()) {
                    m14454e(i, i2, mo10406d);
                }
            }
        }
        return m14455f;
    }

    /* renamed from: e */
    private void m14454e(int i, int i2, C3030d[] c3030dArr) {
        C3030d c3030d = c3030dArr[i2];
        C3030d[] mo10406d = this.f12752b[i - 1].mo10406d();
        C3035g[] c3035gArr = this.f12752b;
        int i3 = i + 1;
        C3030d[] mo10406d2 = c3035gArr[i3] != null ? c3035gArr[i3].mo10406d() : mo10406d;
        C3030d[] c3030dArr2 = new C3030d[14];
        c3030dArr2[2] = mo10406d[i2];
        c3030dArr2[3] = mo10406d2[i2];
        if (i2 > 0) {
            int i4 = i2 - 1;
            c3030dArr2[0] = c3030dArr[i4];
            c3030dArr2[4] = mo10406d[i4];
            c3030dArr2[5] = mo10406d2[i4];
        }
        if (i2 > 1) {
            int i5 = i2 - 2;
            c3030dArr2[8] = c3030dArr[i5];
            c3030dArr2[10] = mo10406d[i5];
            c3030dArr2[11] = mo10406d2[i5];
        }
        if (i2 < c3030dArr.length - 1) {
            int i6 = i2 + 1;
            c3030dArr2[1] = c3030dArr[i6];
            c3030dArr2[6] = mo10406d[i6];
            c3030dArr2[7] = mo10406d2[i6];
        }
        if (i2 < c3030dArr.length - 2) {
            int i7 = i2 + 2;
            c3030dArr2[9] = c3030dArr[i7];
            c3030dArr2[12] = mo10406d[i7];
            c3030dArr2[13] = mo10406d2[i7];
        }
        for (int i8 = 0; i8 < 14 && !m14451b(c3030d, c3030dArr2[i8]); i8++) {
        }
    }

    /* renamed from: f */
    private int m14455f() {
        m14456g();
        return m14457h() + m14458i();
    }

    /* renamed from: g */
    private void m14456g() {
        C3035g[] c3035gArr = this.f12752b;
        if (c3035gArr[0] == null || c3035gArr[this.f12754d + 1] == null) {
            return;
        }
        C3030d[] mo10406d = c3035gArr[0].mo10406d();
        C3030d[] mo10406d2 = this.f12752b[this.f12754d + 1].mo10406d();
        for (int i = 0; i < mo10406d.length; i++) {
            if (mo10406d[i] != null && mo10406d2[i] != null && mo10406d[i].mo10385c() == mo10406d2[i].mo10385c()) {
                for (int i2 = 1; i2 <= this.f12754d; i2++) {
                    C3030d c3030d = this.f12752b[i2].mo10406d()[i];
                    if (c3030d != null) {
                        c3030d.mo10391i(mo10406d[i].mo10385c());
                        if (!c3030d.mo10389g()) {
                            this.f12752b[i2].mo10406d()[i] = null;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private int m14457h() {
        C3035g[] c3035gArr = this.f12752b;
        if (c3035gArr[0] == null) {
            return 0;
        }
        C3030d[] mo10406d = c3035gArr[0].mo10406d();
        int i = 0;
        for (int i2 = 0; i2 < mo10406d.length; i2++) {
            if (mo10406d[i2] != null) {
                int mo10385c = mo10406d[i2].mo10385c();
                int i3 = 0;
                for (int i4 = 1; i4 < this.f12754d + 1 && i3 < 2; i4++) {
                    C3030d c3030d = this.f12752b[i4].mo10406d()[i2];
                    if (c3030d != null) {
                        i3 = m14452c(mo10385c, i3, c3030d);
                        if (!c3030d.mo10389g()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    /* renamed from: i */
    private int m14458i() {
        C3035g[] c3035gArr = this.f12752b;
        int i = this.f12754d;
        if (c3035gArr[i + 1] == null) {
            return 0;
        }
        C3030d[] mo10406d = c3035gArr[i + 1].mo10406d();
        int i2 = 0;
        for (int i3 = 0; i3 < mo10406d.length; i3++) {
            if (mo10406d[i3] != null) {
                int mo10385c = mo10406d[i3].mo10385c();
                int i4 = 0;
                for (int i5 = this.f12754d + 1; i5 > 0 && i4 < 2; i5--) {
                    C3030d c3030d = this.f12752b[i5].mo10406d()[i3];
                    if (c3030d != null) {
                        i4 = m14452c(mo10385c, i4, c3030d);
                        if (!c3030d.mo10389g()) {
                            i2++;
                        }
                    }
                }
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int mo10394j() {
        return this.f12754d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int mo10395k() {
        return this.f12751a.mo10368b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public int mo10396l() {
        return this.f12751a.mo10369c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public C3029c mo10397m() {
        return this.f12753c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public C3035g mo10398n(int i) {
        return this.f12752b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public C3035g[] mo10399o() {
        m14450a(this.f12752b[0]);
        m14450a(this.f12752b[this.f12754d + 1]);
        int i = 928;
        while (true) {
            int m14453d = m14453d();
            if (m14453d <= 0 || m14453d >= i) {
                break;
            }
            i = m14453d;
        }
        return this.f12752b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void mo10400p(C3029c c3029c) {
        this.f12753c = c3029c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void mo10401q(int i, C3035g c3035g) {
        this.f12752b[i] = c3035g;
    }

    public String toString() {
        C3035g[] c3035gArr = this.f12752b;
        C3035g c3035g = c3035gArr[0];
        if (c3035g == null) {
            c3035g = c3035gArr[this.f12754d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < c3035g.mo10406d().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.f12754d + 2; i2++) {
                    C3035g[] c3035gArr2 = this.f12752b;
                    if (c3035gArr2[i2] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C3030d c3030d = c3035gArr2[i2].mo10406d()[i];
                        if (c3030d == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c3030d.mo10385c()), Integer.valueOf(c3030d.mo10387e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }
}
