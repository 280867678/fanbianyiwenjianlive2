package p063c.p120j.p197d.p213y.p214d;

import java.util.Formatter;

/* renamed from: c.j.d.y.d.g */
/* loaded from: classes.dex */
class C3077g {

    /* renamed from: a */
    private final C3071c f12789a;

    /* renamed from: b */
    private final C3072d[] f12790b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3077g(C3071c c3071c) {
        this.f12789a = new C3071c(c3071c);
        this.f12790b = new C3072d[(c3071c.m16339e() - c3071c.m16337g()) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C3071c m16299a() {
        return this.f12789a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C3072d m16298b(int i) {
        return this.f12790b[m16295e(i)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final C3072d m16297c(int i) {
        C3072d c3072d;
        C3072d c3072d2;
        C3072d m16298b = m16298b(i);
        if (m16298b != null) {
            return m16298b;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int m16295e = m16295e(i) - i2;
            if (m16295e >= 0 && (c3072d2 = this.f12790b[m16295e]) != null) {
                return c3072d2;
            }
            int m16295e2 = m16295e(i) + i2;
            C3072d[] c3072dArr = this.f12790b;
            if (m16295e2 < c3072dArr.length && (c3072d = c3072dArr[m16295e2]) != null) {
                return c3072d;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final C3072d[] m16296d() {
        return this.f12790b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final int m16295e(int i) {
        return i - this.f12789a.m16337g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final void m16294f(int i, C3072d c3072d) {
        this.f12790b[m16295e(i)] = c3072d;
    }

    public String toString() {
        C3072d[] c3072dArr;
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (C3072d c3072d : this.f12790b) {
                if (c3072d == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(c3072d.m16331c()), Integer.valueOf(c3072d.m16329e()));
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
