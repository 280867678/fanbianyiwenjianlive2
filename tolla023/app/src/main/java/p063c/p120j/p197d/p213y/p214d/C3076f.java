package p063c.p120j.p197d.p213y.p214d;

import java.util.Formatter;

/* renamed from: c.j.d.y.d.f */
/* loaded from: classes.dex */
final class C3076f {

    /* renamed from: a */
    private final C3069a f12785a;

    /* renamed from: b */
    private final C3077g[] f12786b;

    /* renamed from: c */
    private C3071c f12787c;

    /* renamed from: d */
    private final int f12788d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3076f(C3069a c3069a, C3071c c3071c) {
        this.f12785a = c3069a;
        int m16350a = c3069a.m16350a();
        this.f12788d = m16350a;
        this.f12787c = c3071c;
        this.f12786b = new C3077g[m16350a + 2];
    }

    /* renamed from: a */
    private void m16316a(C3077g c3077g) {
        if (c3077g != null) {
            ((C3078h) c3077g).m16293g(this.f12785a);
        }
    }

    /* renamed from: b */
    private static boolean m16315b(C3072d c3072d, C3072d c3072d2) {
        if (c3072d2 != null && c3072d2.m16327g() && c3072d2.m16333a() == c3072d.m16333a()) {
            c3072d.m16325i(c3072d2.m16331c());
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private static int m16314c(int i, int i2, C3072d c3072d) {
        if (c3072d != null && !c3072d.m16327g()) {
            if (!c3072d.m16326h(i)) {
                return i2 + 1;
            }
            c3072d.m16325i(i);
            return 0;
        }
        return i2;
    }

    /* renamed from: d */
    private int m16313d() {
        int m16311f = m16311f();
        if (m16311f == 0) {
            return 0;
        }
        for (int i = 1; i < this.f12788d + 1; i++) {
            C3072d[] m16296d = this.f12786b[i].m16296d();
            for (int i2 = 0; i2 < m16296d.length; i2++) {
                if (m16296d[i2] != null && !m16296d[i2].m16327g()) {
                    m16312e(i, i2, m16296d);
                }
            }
        }
        return m16311f;
    }

    /* renamed from: e */
    private void m16312e(int i, int i2, C3072d[] c3072dArr) {
        C3072d c3072d = c3072dArr[i2];
        C3072d[] m16296d = this.f12786b[i - 1].m16296d();
        C3077g[] c3077gArr = this.f12786b;
        int i3 = i + 1;
        C3072d[] m16296d2 = c3077gArr[i3] != null ? c3077gArr[i3].m16296d() : m16296d;
        C3072d[] c3072dArr2 = new C3072d[14];
        c3072dArr2[2] = m16296d[i2];
        c3072dArr2[3] = m16296d2[i2];
        if (i2 > 0) {
            int i4 = i2 - 1;
            c3072dArr2[0] = c3072dArr[i4];
            c3072dArr2[4] = m16296d[i4];
            c3072dArr2[5] = m16296d2[i4];
        }
        if (i2 > 1) {
            int i5 = i2 - 2;
            c3072dArr2[8] = c3072dArr[i5];
            c3072dArr2[10] = m16296d[i5];
            c3072dArr2[11] = m16296d2[i5];
        }
        if (i2 < c3072dArr.length - 1) {
            int i6 = i2 + 1;
            c3072dArr2[1] = c3072dArr[i6];
            c3072dArr2[6] = m16296d[i6];
            c3072dArr2[7] = m16296d2[i6];
        }
        if (i2 < c3072dArr.length - 2) {
            int i7 = i2 + 2;
            c3072dArr2[9] = c3072dArr[i7];
            c3072dArr2[12] = m16296d[i7];
            c3072dArr2[13] = m16296d2[i7];
        }
        for (int i8 = 0; i8 < 14 && !m16315b(c3072d, c3072dArr2[i8]); i8++) {
        }
    }

    /* renamed from: f */
    private int m16311f() {
        m16310g();
        return m16309h() + m16308i();
    }

    /* renamed from: g */
    private void m16310g() {
        C3077g[] c3077gArr = this.f12786b;
        if (c3077gArr[0] == null || c3077gArr[this.f12788d + 1] == null) {
            return;
        }
        C3072d[] m16296d = c3077gArr[0].m16296d();
        C3072d[] m16296d2 = this.f12786b[this.f12788d + 1].m16296d();
        for (int i = 0; i < m16296d.length; i++) {
            if (m16296d[i] != null && m16296d2[i] != null && m16296d[i].m16331c() == m16296d2[i].m16331c()) {
                for (int i2 = 1; i2 <= this.f12788d; i2++) {
                    C3072d c3072d = this.f12786b[i2].m16296d()[i];
                    if (c3072d != null) {
                        c3072d.m16325i(m16296d[i].m16331c());
                        if (!c3072d.m16327g()) {
                            this.f12786b[i2].m16296d()[i] = null;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private int m16309h() {
        C3077g[] c3077gArr = this.f12786b;
        if (c3077gArr[0] == null) {
            return 0;
        }
        C3072d[] m16296d = c3077gArr[0].m16296d();
        int i = 0;
        for (int i2 = 0; i2 < m16296d.length; i2++) {
            if (m16296d[i2] != null) {
                int m16331c = m16296d[i2].m16331c();
                int i3 = 0;
                for (int i4 = 1; i4 < this.f12788d + 1 && i3 < 2; i4++) {
                    C3072d c3072d = this.f12786b[i4].m16296d()[i2];
                    if (c3072d != null) {
                        i3 = m16314c(m16331c, i3, c3072d);
                        if (!c3072d.m16327g()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    /* renamed from: i */
    private int m16308i() {
        C3077g[] c3077gArr = this.f12786b;
        int i = this.f12788d;
        if (c3077gArr[i + 1] == null) {
            return 0;
        }
        C3072d[] m16296d = c3077gArr[i + 1].m16296d();
        int i2 = 0;
        for (int i3 = 0; i3 < m16296d.length; i3++) {
            if (m16296d[i3] != null) {
                int m16331c = m16296d[i3].m16331c();
                int i4 = 0;
                for (int i5 = this.f12788d + 1; i5 > 0 && i4 < 2; i5--) {
                    C3072d c3072d = this.f12786b[i5].m16296d()[i3];
                    if (c3072d != null) {
                        i4 = m16314c(m16331c, i4, c3072d);
                        if (!c3072d.m16327g()) {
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
    public int m16307j() {
        return this.f12788d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m16306k() {
        return this.f12785a.m16349b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public int m16305l() {
        return this.f12785a.m16348c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public C3071c m16304m() {
        return this.f12787c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public C3077g m16303n(int i) {
        return this.f12786b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public C3077g[] m16302o() {
        m16316a(this.f12786b[0]);
        m16316a(this.f12786b[this.f12788d + 1]);
        int i = 928;
        while (true) {
            int m16313d = m16313d();
            if (m16313d <= 0 || m16313d >= i) {
                break;
            }
            i = m16313d;
        }
        return this.f12786b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m16301p(C3071c c3071c) {
        this.f12787c = c3071c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m16300q(int i, C3077g c3077g) {
        this.f12786b[i] = c3077g;
    }

    public String toString() {
        C3077g[] c3077gArr = this.f12786b;
        C3077g c3077g = c3077gArr[0];
        if (c3077g == null) {
            c3077g = c3077gArr[this.f12788d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < c3077g.m16296d().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.f12788d + 2; i2++) {
                    C3077g[] c3077gArr2 = this.f12786b;
                    if (c3077gArr2[i2] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C3072d c3072d = c3077gArr2[i2].m16296d()[i];
                        if (c3072d == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c3072d.m16331c()), Integer.valueOf(c3072d.m16329e()));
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
