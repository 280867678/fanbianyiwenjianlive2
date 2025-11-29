package com.google.zxing.pdf417.p239a;

import com.google.zxing.pdf417.PDF417Common;
import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.a.f */
/* loaded from: classes.dex */
final class DetectionResult {

    /* renamed from: a */
    private static final int f24331a = 2;

    /* renamed from: b */
    private final BarcodeMetadata f24332b;

    /* renamed from: c */
    private final DetectionResultColumn[] f24333c;

    /* renamed from: d */
    private BoundingBox f24334d;

    /* renamed from: e */
    private final int f24335e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DetectionResult(BarcodeMetadata aVar, BoundingBox cVar) {
        this.f24332b = aVar;
        this.f24335e = aVar.m12659a();
        this.f24334d = cVar;
        this.f24333c = new DetectionResultColumn[this.f24335e + 2];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DetectionResultColumn[] m12599a() {
        m12592a(this.f24333c[0]);
        m12592a(this.f24333c[this.f24335e + 1]);
        int i = PDF417Common.f24254b;
        while (true) {
            int f = m12587f();
            if (f <= 0 || f >= i) {
                break;
            }
            i = f;
        }
        return this.f24333c;
    }

    /* renamed from: a */
    private void m12592a(DetectionResultColumn gVar) {
        if (gVar != null) {
            ((DetectionResultRowIndicatorColumn) gVar).m12576a(this.f24332b);
        }
    }

    /* renamed from: f */
    private int m12587f() {
        int g = m12586g();
        if (g == 0) {
            return 0;
        }
        for (int i = 1; i < this.f24335e + 1; i++) {
            Codeword[] b = this.f24333c[i].m12579b();
            for (int i2 = 0; i2 < b.length; i2++) {
                if (b[i2] != null && !b[i2].m12616a()) {
                    m12596a(i, i2, b);
                }
            }
        }
        return g;
    }

    /* renamed from: g */
    private int m12586g() {
        m12585h();
        return m12583j() + m12584i();
    }

    /* renamed from: h */
    private void m12585h() {
        DetectionResultColumn[] gVarArr = this.f24333c;
        if (!(gVarArr[0] == null || gVarArr[this.f24335e + 1] == null)) {
            Codeword[] b = gVarArr[0].m12579b();
            Codeword[] b2 = this.f24333c[this.f24335e + 1].m12579b();
            for (int i = 0; i < b.length; i++) {
                if (!(b[i] == null || b2[i] == null || b[i].m12607h() != b2[i].m12607h())) {
                    for (int i2 = 1; i2 <= this.f24335e; i2++) {
                        Codeword dVar = this.f24333c[i2].m12579b()[i];
                        if (dVar != null) {
                            dVar.m12613b(b[i].m12607h());
                            if (!dVar.m12616a()) {
                                this.f24333c[i2].m12579b()[i] = null;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private int m12584i() {
        DetectionResultColumn[] gVarArr = this.f24333c;
        int i = this.f24335e;
        if (gVarArr[i + 1] == null) {
            return 0;
        }
        Codeword[] b = gVarArr[i + 1].m12579b();
        int i2 = 0;
        for (int i3 = 0; i3 < b.length; i3++) {
            if (b[i3] != null) {
                int h = b[i3].m12607h();
                int i4 = i2;
                int i5 = 0;
                for (int i6 = this.f24335e + 1; i6 > 0 && i5 < 2; i6--) {
                    Codeword dVar = this.f24333c[i6].m12579b()[i3];
                    if (dVar != null) {
                        i5 = m12597a(h, i5, dVar);
                        if (!dVar.m12616a()) {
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
    private int m12583j() {
        DetectionResultColumn[] gVarArr = this.f24333c;
        if (gVarArr[0] == null) {
            return 0;
        }
        Codeword[] b = gVarArr[0].m12579b();
        int i = 0;
        for (int i2 = 0; i2 < b.length; i2++) {
            if (b[i2] != null) {
                int h = b[i2].m12607h();
                int i3 = i;
                int i4 = 0;
                for (int i5 = 1; i5 < this.f24335e + 1 && i4 < 2; i5++) {
                    Codeword dVar = this.f24333c[i5].m12579b()[i2];
                    if (dVar != null) {
                        i4 = m12597a(h, i4, dVar);
                        if (!dVar.m12616a()) {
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
    private static int m12597a(int i, int i2, Codeword dVar) {
        if (dVar == null || dVar.m12616a()) {
            return i2;
        }
        if (!dVar.m12615a(i)) {
            return i2 + 1;
        }
        dVar.m12613b(i);
        return 0;
    }

    /* renamed from: a */
    private void m12596a(int i, int i2, Codeword[] dVarArr) {
        Codeword dVar = dVarArr[i2];
        Codeword[] b = this.f24333c[i - 1].m12579b();
        DetectionResultColumn[] gVarArr = this.f24333c;
        int i3 = i + 1;
        Codeword[] b2 = gVarArr[i3] != null ? gVarArr[i3].m12579b() : b;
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
        for (int i8 = 0; i8 < 14 && !m12593a(dVar, dVarArr2[i8]); i8++) {
        }
    }

    /* renamed from: a */
    private static boolean m12593a(Codeword dVar, Codeword dVar2) {
        if (dVar2 == null || !dVar2.m12616a() || dVar2.m12609f() != dVar.m12609f()) {
            return false;
        }
        dVar.m12613b(dVar2.m12607h());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m12591b() {
        return this.f24335e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m12590c() {
        return this.f24332b.m12657c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m12589d() {
        return this.f24332b.m12658b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12594a(BoundingBox cVar) {
        this.f24334d = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public BoundingBox m12588e() {
        return this.f24334d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12595a(int i, DetectionResultColumn gVar) {
        this.f24333c[i] = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DetectionResultColumn m12598a(int i) {
        return this.f24333c[i];
    }

    public String toString() {
        DetectionResultColumn[] gVarArr = this.f24333c;
        DetectionResultColumn gVar = gVarArr[0];
        if (gVar == null) {
            gVar = gVarArr[this.f24335e + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < gVar.m12579b().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.f24335e + 2; i2++) {
                    if (this.f24333c[i2] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        Codeword dVar = this.f24333c[i2].m12579b()[i];
                        if (dVar == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(dVar.m12607h()), Integer.valueOf(dVar.m12608g()));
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
