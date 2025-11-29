package com.google.zxing.pdf417.decoder;

import com.google.zxing.pdf417.C7172a;
import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.decoder.e */
/* loaded from: classes4.dex */
final class C7186e {

    /* renamed from: a */
    private static final int f23707a = 2;

    /* renamed from: b */
    private final C7179a f23708b;

    /* renamed from: c */
    private final C7187f[] f23709c;

    /* renamed from: d */
    private C7184c f23710d;

    /* renamed from: e */
    private final int f23711e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7186e(C7179a aVar, C7184c cVar) {
        this.f23708b = aVar;
        this.f23711e = aVar.m46303a();
        this.f23710d = cVar;
        this.f23709c = new C7187f[this.f23711e + 2];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7187f[] m46250a() {
        m46243a(this.f23709c[0]);
        m46243a(this.f23709c[this.f23711e + 1]);
        int i = C7172a.f23609b;
        while (true) {
            int f = m46238f();
            if (f <= 0 || f >= i) {
                break;
            }
            i = f;
        }
        return this.f23709c;
    }

    /* renamed from: a */
    private void m46243a(C7187f fVar) {
        if (fVar != null) {
            ((C7188g) fVar).m46227a(this.f23708b);
        }
    }

    /* renamed from: f */
    private int m46238f() {
        int g = m46237g();
        if (g == 0) {
            return 0;
        }
        for (int i = 1; i < this.f23711e + 1; i++) {
            C7185d[] b = this.f23709c[i].m46230b();
            for (int i2 = 0; i2 < b.length; i2++) {
                if (b[i2] != null && !b[i2].m46260a()) {
                    m46247a(i, i2, b);
                }
            }
        }
        return g;
    }

    /* renamed from: g */
    private int m46237g() {
        m46236h();
        return m46234j() + m46235i();
    }

    /* renamed from: h */
    private void m46236h() {
        C7187f[] fVarArr = this.f23709c;
        if (!(fVarArr[0] == null || fVarArr[this.f23711e + 1] == null)) {
            C7185d[] b = fVarArr[0].m46230b();
            C7185d[] b2 = this.f23709c[this.f23711e + 1].m46230b();
            for (int i = 0; i < b.length; i++) {
                if (!(b[i] == null || b2[i] == null || b[i].m46251h() != b2[i].m46251h())) {
                    for (int i2 = 1; i2 <= this.f23711e; i2++) {
                        C7185d dVar = this.f23709c[i2].m46230b()[i];
                        if (dVar != null) {
                            dVar.m46257b(b[i].m46251h());
                            if (!dVar.m46260a()) {
                                this.f23709c[i2].m46230b()[i] = null;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private int m46235i() {
        C7187f[] fVarArr = this.f23709c;
        int i = this.f23711e;
        if (fVarArr[i + 1] == null) {
            return 0;
        }
        C7185d[] b = fVarArr[i + 1].m46230b();
        int i2 = 0;
        for (int i3 = 0; i3 < b.length; i3++) {
            if (b[i3] != null) {
                int h = b[i3].m46251h();
                int i4 = i2;
                int i5 = 0;
                for (int i6 = this.f23711e + 1; i6 > 0 && i5 < 2; i6--) {
                    C7185d dVar = this.f23709c[i6].m46230b()[i3];
                    if (dVar != null) {
                        i5 = m46248a(h, i5, dVar);
                        if (!dVar.m46260a()) {
                            i4++;
                        }
                    }
                }
                i2 = i4;
            }
        }
        return i2;
    }

    /* renamed from: j */
    private int m46234j() {
        C7187f[] fVarArr = this.f23709c;
        if (fVarArr[0] == null) {
            return 0;
        }
        C7185d[] b = fVarArr[0].m46230b();
        int i = 0;
        for (int i2 = 0; i2 < b.length; i2++) {
            if (b[i2] != null) {
                int h = b[i2].m46251h();
                int i3 = i;
                int i4 = 0;
                for (int i5 = 1; i5 < this.f23711e + 1 && i4 < 2; i5++) {
                    C7185d dVar = this.f23709c[i5].m46230b()[i2];
                    if (dVar != null) {
                        i4 = m46248a(h, i4, dVar);
                        if (!dVar.m46260a()) {
                            i3++;
                        }
                    }
                }
                i = i3;
            }
        }
        return i;
    }

    /* renamed from: a */
    private static int m46248a(int i, int i2, C7185d dVar) {
        if (dVar == null || dVar.m46260a()) {
            return i2;
        }
        if (!dVar.m46259a(i)) {
            return i2 + 1;
        }
        dVar.m46257b(i);
        return 0;
    }

    /* renamed from: a */
    private void m46247a(int i, int i2, C7185d[] dVarArr) {
        C7185d dVar = dVarArr[i2];
        C7185d[] b = this.f23709c[i - 1].m46230b();
        C7187f[] fVarArr = this.f23709c;
        int i3 = i + 1;
        C7185d[] b2 = fVarArr[i3] != null ? fVarArr[i3].m46230b() : b;
        C7185d[] dVarArr2 = new C7185d[14];
        dVarArr2[2] = b[i2];
        dVarArr2[3] = b2[i2];
        if (i2 > 0) {
            int i4 = i2 - 1;
            dVarArr2[0] = dVarArr[i4];
            dVarArr2[4] = b[i4];
            dVarArr2[5] = b2[i4];
        }
        if (i2 > 1) {
            int i5 = i2 - 2;
            dVarArr2[8] = dVarArr[i5];
            dVarArr2[10] = b[i5];
            dVarArr2[11] = b2[i5];
        }
        if (i2 < dVarArr.length - 1) {
            int i6 = i2 + 1;
            dVarArr2[1] = dVarArr[i6];
            dVarArr2[6] = b[i6];
            dVarArr2[7] = b2[i6];
        }
        if (i2 < dVarArr.length - 2) {
            int i7 = i2 + 2;
            dVarArr2[9] = dVarArr[i7];
            dVarArr2[12] = b[i7];
            dVarArr2[13] = b2[i7];
        }
        for (int i8 = 0; i8 < 14 && !m46244a(dVar, dVarArr2[i8]); i8++) {
        }
    }

    /* renamed from: a */
    private static boolean m46244a(C7185d dVar, C7185d dVar2) {
        if (dVar2 == null || !dVar2.m46260a() || dVar2.m46253f() != dVar.m46253f()) {
            return false;
        }
        dVar.m46257b(dVar2.m46251h());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46242b() {
        return this.f23711e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46241c() {
        return this.f23708b.m46301c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m46240d() {
        return this.f23708b.m46302b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46245a(C7184c cVar) {
        this.f23710d = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C7184c m46239e() {
        return this.f23710d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46246a(int i, C7187f fVar) {
        this.f23709c[i] = fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7187f m46249a(int i) {
        return this.f23709c[i];
    }

    public String toString() {
        C7187f[] fVarArr = this.f23709c;
        C7187f fVar = fVarArr[0];
        if (fVar == null) {
            fVar = fVarArr[this.f23711e + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < fVar.m46230b().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.f23711e + 2; i2++) {
                    if (this.f23709c[i2] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C7185d dVar = this.f23709c[i2].m46230b()[i];
                        if (dVar == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(dVar.m46251h()), Integer.valueOf(dVar.m46252g()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } finally {
                try {
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }
}
