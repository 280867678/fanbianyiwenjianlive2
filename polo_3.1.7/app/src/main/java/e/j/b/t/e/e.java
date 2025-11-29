package e.j.b.t.e;

import java.util.Formatter;

/* compiled from: DetectionResult.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final a f11281a;

    /* renamed from: b  reason: collision with root package name */
    public final f[] f11282b;

    /* renamed from: c  reason: collision with root package name */
    public c f11283c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11284d;

    public e(a aVar, c cVar) {
        this.f11281a = aVar;
        this.f11284d = aVar.a();
        this.f11283c = cVar;
        this.f11282b = new f[this.f11284d + 2];
    }

    public final void a(f fVar) {
        if (fVar != null) {
            ((g) fVar).a(this.f11281a);
        }
    }

    public final int b() {
        c();
        return d() + e();
    }

    public final void c() {
        f[] fVarArr = this.f11282b;
        if (!(fVarArr[0] == null || fVarArr[this.f11284d + 1] == null)) {
            d[] b2 = fVarArr[0].b();
            d[] b3 = this.f11282b[this.f11284d + 1].b();
            for (int i2 = 0; i2 < b2.length; i2++) {
                if (!(b2[i2] == null || b3[i2] == null || b2[i2].c() != b3[i2].c())) {
                    for (int i3 = 1; i3 <= this.f11284d; i3++) {
                        d dVar = this.f11282b[i3].b()[i2];
                        if (dVar != null) {
                            dVar.b(b2[i2].c());
                            if (!dVar.g()) {
                                this.f11282b[i3].b()[i2] = null;
                            }
                        }
                    }
                }
            }
        }
    }

    public final int d() {
        f[] fVarArr = this.f11282b;
        if (fVarArr[0] == null) {
            return 0;
        }
        d[] b2 = fVarArr[0].b();
        int i2 = 0;
        for (int i3 = 0; i3 < b2.length; i3++) {
            if (b2[i3] != null) {
                int c2 = b2[i3].c();
                int i4 = i2;
                int i5 = 0;
                for (int i6 = 1; i6 < this.f11284d + 1 && i5 < 2; i6++) {
                    d dVar = this.f11282b[i6].b()[i3];
                    if (dVar != null) {
                        i5 = a(c2, i5, dVar);
                        if (!dVar.g()) {
                            i4++;
                        }
                    }
                }
                i2 = i4;
            }
        }
        return i2;
    }

    public final int e() {
        f[] fVarArr = this.f11282b;
        int i2 = this.f11284d;
        if (fVarArr[i2 + 1] == null) {
            return 0;
        }
        d[] b2 = fVarArr[i2 + 1].b();
        int i3 = 0;
        for (int i4 = 0; i4 < b2.length; i4++) {
            if (b2[i4] != null) {
                int c2 = b2[i4].c();
                int i5 = i3;
                int i6 = 0;
                for (int i7 = this.f11284d + 1; i7 > 0 && i6 < 2; i7--) {
                    d dVar = this.f11282b[i7].b()[i4];
                    if (dVar != null) {
                        i6 = a(c2, i6, dVar);
                        if (!dVar.g()) {
                            i5++;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return i3;
    }

    public int f() {
        return this.f11284d;
    }

    public int g() {
        return this.f11281a.b();
    }

    public int h() {
        return this.f11281a.c();
    }

    public c i() {
        return this.f11283c;
    }

    public f[] j() {
        a(this.f11282b[0]);
        a(this.f11282b[this.f11284d + 1]);
        int i2 = 928;
        while (true) {
            int a2 = a();
            if (a2 <= 0 || a2 >= i2) {
                break;
            }
            i2 = a2;
        }
        return this.f11282b;
    }

    public String toString() {
        f[] fVarArr = this.f11282b;
        f fVar = fVarArr[0];
        if (fVar == null) {
            fVar = fVarArr[this.f11284d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i2 = 0; i2 < fVar.b().length; i2++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i2));
                for (int i3 = 0; i3 < this.f11284d + 2; i3++) {
                    if (this.f11282b[i3] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        d dVar = this.f11282b[i3].b()[i2];
                        if (dVar == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }

    public final int a() {
        int b2 = b();
        if (b2 == 0) {
            return 0;
        }
        for (int i2 = 1; i2 < this.f11284d + 1; i2++) {
            d[] b3 = this.f11282b[i2].b();
            for (int i3 = 0; i3 < b3.length; i3++) {
                if (b3[i3] != null && !b3[i3].g()) {
                    a(i2, i3, b3);
                }
            }
        }
        return b2;
    }

    public static int a(int i2, int i3, d dVar) {
        if (dVar == null || dVar.g()) {
            return i3;
        }
        if (!dVar.a(i2)) {
            return i3 + 1;
        }
        dVar.b(i2);
        return 0;
    }

    public final void a(int i2, int i3, d[] dVarArr) {
        d dVar = dVarArr[i3];
        d[] b2 = this.f11282b[i2 - 1].b();
        f[] fVarArr = this.f11282b;
        int i4 = i2 + 1;
        d[] b3 = fVarArr[i4] != null ? fVarArr[i4].b() : b2;
        d[] dVarArr2 = new d[14];
        dVarArr2[2] = b2[i3];
        dVarArr2[3] = b3[i3];
        if (i3 > 0) {
            int i5 = i3 - 1;
            dVarArr2[0] = dVarArr[i5];
            dVarArr2[4] = b2[i5];
            dVarArr2[5] = b3[i5];
        }
        if (i3 > 1) {
            int i6 = i3 - 2;
            dVarArr2[8] = dVarArr[i6];
            dVarArr2[10] = b2[i6];
            dVarArr2[11] = b3[i6];
        }
        if (i3 < dVarArr.length - 1) {
            int i7 = i3 + 1;
            dVarArr2[1] = dVarArr[i7];
            dVarArr2[6] = b2[i7];
            dVarArr2[7] = b3[i7];
        }
        if (i3 < dVarArr.length - 2) {
            int i8 = i3 + 2;
            dVarArr2[9] = dVarArr[i8];
            dVarArr2[12] = b2[i8];
            dVarArr2[13] = b3[i8];
        }
        for (int i9 = 0; i9 < 14 && !a(dVar, dVarArr2[i9]); i9++) {
        }
    }

    public static boolean a(d dVar, d dVar2) {
        if (dVar2 == null || !dVar2.g() || dVar2.a() != dVar.a()) {
            return false;
        }
        dVar.b(dVar2.c());
        return true;
    }

    public void a(c cVar) {
        this.f11283c = cVar;
    }

    public void a(int i2, f fVar) {
        this.f11282b[i2] = fVar;
    }

    public f a(int i2) {
        return this.f11282b[i2];
    }
}
