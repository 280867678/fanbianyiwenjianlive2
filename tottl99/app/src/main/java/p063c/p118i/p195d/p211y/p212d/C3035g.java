package p063c.p118i.p195d.p211y.p212d;

import java.util.Formatter;

/* renamed from: c.i.d.y.d.g */
/* loaded from: classes.dex */
class C3035g {

    /* renamed from: a */
    private final C3029c f12755a;

    /* renamed from: b */
    private final C3030d[] f12756b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3035g(C3029c c3029c) {
        this.f12755a = new C3029c(c3029c);
        this.f12756b = new C3030d[(c3029c.mo10378e() - c3029c.mo10380g()) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C3029c mo10403a() {
        return this.f12755a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C3030d mo10404b(int i) {
        return this.f12756b[mo10407e(i)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final C3030d mo10405c(int i) {
        C3030d c3030d;
        C3030d c3030d2;
        C3030d mo10404b = mo10404b(i);
        if (mo10404b != null) {
            return mo10404b;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int mo10407e = mo10407e(i) - i2;
            if (mo10407e >= 0 && (c3030d2 = this.f12756b[mo10407e]) != null) {
                return c3030d2;
            }
            int mo10407e2 = mo10407e(i) + i2;
            C3030d[] c3030dArr = this.f12756b;
            if (mo10407e2 < c3030dArr.length && (c3030d = c3030dArr[mo10407e2]) != null) {
                return c3030d;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final C3030d[] mo10406d() {
        return this.f12756b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final int mo10407e(int i) {
        return i - this.f12755a.mo10380g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final void mo10408f(int i, C3030d c3030d) {
        this.f12756b[mo10407e(i)] = c3030d;
    }

    public String toString() {
        C3030d[] c3030dArr;
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (C3030d c3030d : this.f12756b) {
                if (c3030d == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(c3030d.mo10385c()), Integer.valueOf(c3030d.mo10387e()));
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
