package p063c.p118i.p195d.p211y.p212d;

import java.util.Formatter;

/* renamed from: c.i.d.y.d.f */
/* loaded from: classes.dex */
final class C3052f {

    /* renamed from: a */
    private final C3045a f12757a;

    /* renamed from: b */
    private final C3053g[] f12758b;

    /* renamed from: c */
    private C3047c f12759c;

    /* renamed from: d */
    private final int f12760d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3052f(C3045a c3045a, C3047c c3047c) {
        this.f12757a = c3045a;
        int m15343a = c3045a.m15343a();
        this.f12760d = m15343a;
        this.f12759c = c3047c;
        this.f12758b = new C3053g[m15343a + 2];
    }

    /* renamed from: a */
    private void m15309a(C3053g c3053g) {
        if (c3053g != null) {
            ((C3054h) c3053g).m15286g(this.f12757a);
        }
    }

    /* renamed from: b */
    private static boolean m15308b(C3048d c3048d, C3048d c3048d2) {
        if (c3048d2 != null && c3048d2.m15320g() && c3048d2.m15326a() == c3048d.m15326a()) {
            c3048d.m15318i(c3048d2.m15324c());
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private static int m15307c(int i, int i2, C3048d c3048d) {
        if (c3048d != null && !c3048d.m15320g()) {
            if (!c3048d.m15319h(i)) {
                return i2 + 1;
            }
            c3048d.m15318i(i);
            return 0;
        }
        return i2;
    }

    /* renamed from: d */
    private int m15306d() {
        int m15304f = m15304f();
        if (m15304f == 0) {
            return 0;
        }
        for (int i = 1; i < this.f12760d + 1; i++) {
            C3048d[] m15289d = this.f12758b[i].m15289d();
            for (int i2 = 0; i2 < m15289d.length; i2++) {
                if (m15289d[i2] != null && !m15289d[i2].m15320g()) {
                    m15305e(i, i2, m15289d);
                }
            }
        }
        return m15304f;
    }

    /* renamed from: e */
    private void m15305e(int i, int i2, C3048d[] c3048dArr) {
        C3048d c3048d = c3048dArr[i2];
        C3048d[] m15289d = this.f12758b[i - 1].m15289d();
        C3053g[] c3053gArr = this.f12758b;
        int i3 = i + 1;
        C3048d[] m15289d2 = c3053gArr[i3] != null ? c3053gArr[i3].m15289d() : m15289d;
        C3048d[] c3048dArr2 = new C3048d[14];
        c3048dArr2[2] = m15289d[i2];
        c3048dArr2[3] = m15289d2[i2];
        if (i2 > 0) {
            int i4 = i2 - 1;
            c3048dArr2[0] = c3048dArr[i4];
            c3048dArr2[4] = m15289d[i4];
            c3048dArr2[5] = m15289d2[i4];
        }
        if (i2 > 1) {
            int i5 = i2 - 2;
            c3048dArr2[8] = c3048dArr[i5];
            c3048dArr2[10] = m15289d[i5];
            c3048dArr2[11] = m15289d2[i5];
        }
        if (i2 < c3048dArr.length - 1) {
            int i6 = i2 + 1;
            c3048dArr2[1] = c3048dArr[i6];
            c3048dArr2[6] = m15289d[i6];
            c3048dArr2[7] = m15289d2[i6];
        }
        if (i2 < c3048dArr.length - 2) {
            int i7 = i2 + 2;
            c3048dArr2[9] = c3048dArr[i7];
            c3048dArr2[12] = m15289d[i7];
            c3048dArr2[13] = m15289d2[i7];
        }
        for (int i8 = 0; i8 < 14 && !m15308b(c3048d, c3048dArr2[i8]); i8++) {
        }
    }

    /* renamed from: f */
    private int m15304f() {
        m15303g();
        return m15302h() + m15301i();
    }

    /* renamed from: g */
    private void m15303g() {
        C3053g[] c3053gArr = this.f12758b;
        if (c3053gArr[0] == null || c3053gArr[this.f12760d + 1] == null) {
            return;
        }
        C3048d[] m15289d = c3053gArr[0].m15289d();
        C3048d[] m15289d2 = this.f12758b[this.f12760d + 1].m15289d();
        for (int i = 0; i < m15289d.length; i++) {
            if (m15289d[i] != null && m15289d2[i] != null && m15289d[i].m15324c() == m15289d2[i].m15324c()) {
                for (int i2 = 1; i2 <= this.f12760d; i2++) {
                    C3048d c3048d = this.f12758b[i2].m15289d()[i];
                    if (c3048d != null) {
                        c3048d.m15318i(m15289d[i].m15324c());
                        if (!c3048d.m15320g()) {
                            this.f12758b[i2].m15289d()[i] = null;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private int m15302h() {
        C3053g[] c3053gArr = this.f12758b;
        if (c3053gArr[0] == null) {
            return 0;
        }
        C3048d[] m15289d = c3053gArr[0].m15289d();
        int i = 0;
        for (int i2 = 0; i2 < m15289d.length; i2++) {
            if (m15289d[i2] != null) {
                int m15324c = m15289d[i2].m15324c();
                int i3 = 0;
                for (int i4 = 1; i4 < this.f12760d + 1 && i3 < 2; i4++) {
                    C3048d c3048d = this.f12758b[i4].m15289d()[i2];
                    if (c3048d != null) {
                        i3 = m15307c(m15324c, i3, c3048d);
                        if (!c3048d.m15320g()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    /* renamed from: i */
    private int m15301i() {
        C3053g[] c3053gArr = this.f12758b;
        int i = this.f12760d;
        if (c3053gArr[i + 1] == null) {
            return 0;
        }
        C3048d[] m15289d = c3053gArr[i + 1].m15289d();
        int i2 = 0;
        for (int i3 = 0; i3 < m15289d.length; i3++) {
            if (m15289d[i3] != null) {
                int m15324c = m15289d[i3].m15324c();
                int i4 = 0;
                for (int i5 = this.f12760d + 1; i5 > 0 && i4 < 2; i5--) {
                    C3048d c3048d = this.f12758b[i5].m15289d()[i3];
                    if (c3048d != null) {
                        i4 = m15307c(m15324c, i4, c3048d);
                        if (!c3048d.m15320g()) {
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
    public int m15300j() {
        return this.f12760d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m15299k() {
        return this.f12757a.m15342b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public int m15298l() {
        return this.f12757a.m15341c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public C3047c m15297m() {
        return this.f12759c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public C3053g m15296n(int i) {
        return this.f12758b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public C3053g[] m15295o() {
        m15309a(this.f12758b[0]);
        m15309a(this.f12758b[this.f12760d + 1]);
        int i = 928;
        while (true) {
            int m15306d = m15306d();
            if (m15306d <= 0 || m15306d >= i) {
                break;
            }
            i = m15306d;
        }
        return this.f12758b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m15294p(C3047c c3047c) {
        this.f12759c = c3047c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m15293q(int i, C3053g c3053g) {
        this.f12758b[i] = c3053g;
    }

    public String toString() {
        C3053g[] c3053gArr = this.f12758b;
        C3053g c3053g = c3053gArr[0];
        if (c3053g == null) {
            c3053g = c3053gArr[this.f12760d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < c3053g.m15289d().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.f12760d + 2; i2++) {
                    C3053g[] c3053gArr2 = this.f12758b;
                    if (c3053gArr2[i2] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C3048d c3048d = c3053gArr2[i2].m15289d()[i];
                        if (c3048d == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c3048d.m15324c()), Integer.valueOf(c3048d.m15322e()));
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
