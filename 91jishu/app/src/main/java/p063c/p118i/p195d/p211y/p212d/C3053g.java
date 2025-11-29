package p063c.p118i.p195d.p211y.p212d;

import java.util.Formatter;

/* renamed from: c.i.d.y.d.g */
/* loaded from: classes.dex */
class C3053g {

    /* renamed from: a */
    private final C3047c f12761a;

    /* renamed from: b */
    private final C3048d[] f12762b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3053g(C3047c c3047c) {
        this.f12761a = new C3047c(c3047c);
        this.f12762b = new C3048d[(c3047c.m15332e() - c3047c.m15330g()) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C3047c m15292a() {
        return this.f12761a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C3048d m15291b(int i) {
        return this.f12762b[m15288e(i)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final C3048d m15290c(int i) {
        C3048d c3048d;
        C3048d c3048d2;
        C3048d m15291b = m15291b(i);
        if (m15291b != null) {
            return m15291b;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int m15288e = m15288e(i) - i2;
            if (m15288e >= 0 && (c3048d2 = this.f12762b[m15288e]) != null) {
                return c3048d2;
            }
            int m15288e2 = m15288e(i) + i2;
            C3048d[] c3048dArr = this.f12762b;
            if (m15288e2 < c3048dArr.length && (c3048d = c3048dArr[m15288e2]) != null) {
                return c3048d;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final C3048d[] m15289d() {
        return this.f12762b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final int m15288e(int i) {
        return i - this.f12761a.m15330g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final void m15287f(int i, C3048d c3048d) {
        this.f12762b[m15288e(i)] = c3048d;
    }

    public String toString() {
        C3048d[] c3048dArr;
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (C3048d c3048d : this.f12762b) {
                if (c3048d == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(c3048d.m15324c()), Integer.valueOf(c3048d.m15322e()));
                    i++;
                }
            }
            String formatter2 = formatter.toString();
            formatter.close();
            return formatter2;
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
}
