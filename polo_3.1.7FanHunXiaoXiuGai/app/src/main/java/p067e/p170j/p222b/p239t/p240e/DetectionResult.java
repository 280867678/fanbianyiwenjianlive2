package p067e.p170j.p222b.p239t.p240e;

import java.util.Formatter;

/* renamed from: e.j.b.t.e.e */
/* loaded from: classes.dex */
public final class DetectionResult {

    /* renamed from: a */
    public final BarcodeMetadata f16925a;

    /* renamed from: b */
    public final DetectionResultColumn[] f16926b;

    /* renamed from: c */
    public BoundingBox f16927c;

    /* renamed from: d */
    public final int f16928d;

    public DetectionResult(BarcodeMetadata aVar, BoundingBox cVar) {
        this.f16925a = aVar;
        this.f16928d = aVar.m5430a();
        this.f16927c = cVar;
        this.f16926b = new DetectionResultColumn[this.f16928d + 2];
    }

    /* renamed from: a */
    public final void m5396a(DetectionResultColumn fVar) {
        if (fVar != null) {
            ((DetectionResultRowIndicatorColumn) fVar).m5380a(this.f16925a);
        }
    }

    /* renamed from: b */
    public final int m5395b() {
        m5394c();
        return m5393d() + m5392e();
    }

    /* renamed from: c */
    public final void m5394c() {
        DetectionResultColumn[] fVarArr = this.f16926b;
        if (!(fVarArr[0] == null || fVarArr[this.f16928d + 1] == null)) {
            Codeword[] b = fVarArr[0].m5383b();
            Codeword[] b2 = this.f16926b[this.f16928d + 1].m5383b();
            for (int i = 0; i < b.length; i++) {
                if (!(b[i] == null || b2[i] == null || b[i].m5409c() != b2[i].m5409c())) {
                    for (int i2 = 1; i2 <= this.f16928d; i2++) {
                        Codeword dVar = this.f16926b[i2].m5383b()[i];
                        if (dVar != null) {
                            dVar.m5410b(b[i].m5409c());
                            if (!dVar.m5405g()) {
                                this.f16926b[i2].m5383b()[i] = null;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public final int m5393d() {
        DetectionResultColumn[] fVarArr = this.f16926b;
        if (fVarArr[0] == null) {
            return 0;
        }
        Codeword[] b = fVarArr[0].m5383b();
        int i = 0;
        for (int i2 = 0; i2 < b.length; i2++) {
            if (b[i2] != null) {
                int c = b[i2].m5409c();
                int i3 = i;
                int i4 = 0;
                for (int i5 = 1; i5 < this.f16928d + 1 && i4 < 2; i5++) {
                    Codeword dVar = this.f16926b[i5].m5383b()[i2];
                    if (dVar != null) {
                        i4 = m5401a(c, i4, dVar);
                        if (!dVar.m5405g()) {
                            i3++;
                        }
                    }
                }
                i = i3;
            }
        }
        return i;
    }

    /* renamed from: e */
    public final int m5392e() {
        DetectionResultColumn[] fVarArr = this.f16926b;
        int i = this.f16928d;
        if (fVarArr[i + 1] == null) {
            return 0;
        }
        Codeword[] b = fVarArr[i + 1].m5383b();
        int i2 = 0;
        for (int i3 = 0; i3 < b.length; i3++) {
            if (b[i3] != null) {
                int c = b[i3].m5409c();
                int i4 = i2;
                int i5 = 0;
                for (int i6 = this.f16928d + 1; i6 > 0 && i5 < 2; i6--) {
                    Codeword dVar = this.f16926b[i6].m5383b()[i3];
                    if (dVar != null) {
                        i5 = m5401a(c, i5, dVar);
                        if (!dVar.m5405g()) {
                            i4++;
                        }
                    }
                }
                i2 = i4;
            }
        }
        return i2;
    }

    /* renamed from: f */
    public int m5391f() {
        return this.f16928d;
    }

    /* renamed from: g */
    public int m5390g() {
        return this.f16925a.m5429b();
    }

    /* renamed from: h */
    public int m5389h() {
        return this.f16925a.m5428c();
    }

    /* renamed from: i */
    public BoundingBox m5388i() {
        return this.f16927c;
    }

    /* renamed from: j */
    public DetectionResultColumn[] m5387j() {
        m5396a(this.f16926b[0]);
        m5396a(this.f16926b[this.f16928d + 1]);
        int i = 928;
        while (true) {
            int a = m5403a();
            if (a <= 0 || a >= i) {
                break;
            }
            i = a;
        }
        return this.f16926b;
    }

    public String toString() {
        DetectionResultColumn[] fVarArr = this.f16926b;
        DetectionResultColumn fVar = fVarArr[0];
        if (fVar == null) {
            fVar = fVarArr[this.f16928d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < fVar.m5383b().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.f16928d + 2; i2++) {
                    if (this.f16926b[i2] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        Codeword dVar = this.f16926b[i2].m5383b()[i];
                        if (dVar == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(dVar.m5409c()), Integer.valueOf(dVar.m5407e()));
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

    /* renamed from: a */
    public final int m5403a() {
        int b = m5395b();
        if (b == 0) {
            return 0;
        }
        for (int i = 1; i < this.f16928d + 1; i++) {
            Codeword[] b2 = this.f16926b[i].m5383b();
            for (int i2 = 0; i2 < b2.length; i2++) {
                if (b2[i2] != null && !b2[i2].m5405g()) {
                    m5400a(i, i2, b2);
                }
            }
        }
        return b;
    }

    /* renamed from: a */
    public static int m5401a(int i, int i2, Codeword dVar) {
        if (dVar == null || dVar.m5405g()) {
            return i2;
        }
        if (!dVar.m5412a(i)) {
            return i2 + 1;
        }
        dVar.m5410b(i);
        return 0;
    }

    /* renamed from: a */
    public final void m5400a(int i, int i2, Codeword[] dVarArr) {
        Codeword dVar = dVarArr[i2];
        Codeword[] b = this.f16926b[i - 1].m5383b();
        DetectionResultColumn[] fVarArr = this.f16926b;
        int i3 = i + 1;
        Codeword[] b2 = fVarArr[i3] != null ? fVarArr[i3].m5383b() : b;
        Codeword[] dVarArr2 = new Codeword[14];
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
        for (int i8 = 0; i8 < 14 && !m5397a(dVar, dVarArr2[i8]); i8++) {
        }
    }

    /* renamed from: a */
    public static boolean m5397a(Codeword dVar, Codeword dVar2) {
        if (dVar2 == null || !dVar2.m5405g() || dVar2.m5413a() != dVar.m5413a()) {
            return false;
        }
        dVar.m5410b(dVar2.m5409c());
        return true;
    }

    /* renamed from: a */
    public void m5398a(BoundingBox cVar) {
        this.f16927c = cVar;
    }

    /* renamed from: a */
    public void m5399a(int i, DetectionResultColumn fVar) {
        this.f16926b[i] = fVar;
    }

    /* renamed from: a */
    public DetectionResultColumn m5402a(int i) {
        return this.f16926b[i];
    }
}
