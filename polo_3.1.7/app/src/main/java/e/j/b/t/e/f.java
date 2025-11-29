package e.j.b.t.e;

import java.util.Formatter;

/* compiled from: DetectionResultColumn.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final c f11285a;

    /* renamed from: b  reason: collision with root package name */
    public final d[] f11286b;

    public f(c cVar) {
        this.f11285a = new c(cVar);
        this.f11286b = new d[(cVar.d() - cVar.f()) + 1];
    }

    public final void a(int i2, d dVar) {
        this.f11286b[c(i2)] = dVar;
    }

    public final d b(int i2) {
        d dVar;
        d dVar2;
        d a2 = a(i2);
        if (a2 != null) {
            return a2;
        }
        for (int i3 = 1; i3 < 5; i3++) {
            int c2 = c(i2) - i3;
            if (c2 >= 0 && (dVar2 = this.f11286b[c2]) != null) {
                return dVar2;
            }
            int c3 = c(i2) + i3;
            d[] dVarArr = this.f11286b;
            if (c3 < dVarArr.length && (dVar = dVarArr[c3]) != null) {
                return dVar;
            }
        }
        return null;
    }

    public final int c(int i2) {
        return i2 - this.f11285a.f();
    }

    public String toString() {
        d[] dVarArr;
        Formatter formatter = new Formatter();
        try {
            int i2 = 0;
            for (d dVar : this.f11286b) {
                if (dVar == null) {
                    i2++;
                    formatter.format("%3d:    |   %n", Integer.valueOf(i2));
                } else {
                    i2++;
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i2), Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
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

    public final d a(int i2) {
        return this.f11286b[c(i2)];
    }

    public final c a() {
        return this.f11285a;
    }

    public final d[] b() {
        return this.f11286b;
    }
}
