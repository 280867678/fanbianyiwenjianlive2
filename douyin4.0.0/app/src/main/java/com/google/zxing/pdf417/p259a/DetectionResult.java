package com.google.zxing.pdf417.p259a;

import com.google.zxing.pdf417.PDF417Common;
import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.a.f */
/* loaded from: classes2.dex */
final class DetectionResult {

    /* renamed from: a */
    private static final int f26357a = 2;

    /* renamed from: b */
    private final BarcodeMetadata f26358b;

    /* renamed from: c */
    private final DetectionResultColumn[] f26359c;

    /* renamed from: d */
    private BoundingBox f26360d;

    /* renamed from: e */
    private final int f26361e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DetectionResult(BarcodeMetadata aVar, BoundingBox cVar) {
        this.f26358b = aVar;
        this.f26361e = aVar.m15244a();
        this.f26360d = cVar;
        this.f26359c = new DetectionResultColumn[this.f26361e + 2];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DetectionResultColumn[] m15184a() {
        m15177a(this.f26359c[0]);
        m15177a(this.f26359c[this.f26361e + 1]);
        int i = PDF417Common.f26280b;
        while (true) {
            int f = m15172f();
            if (f <= 0 || f >= i) {
                break;
            }
            i = f;
        }
        return this.f26359c;
    }

    /* renamed from: a */
    private void m15177a(DetectionResultColumn gVar) {
        if (gVar != null) {
            ((DetectionResultRowIndicatorColumn) gVar).m15161a(this.f26358b);
        }
    }

    /* renamed from: f */
    private int m15172f() {
        int g = m15171g();
        if (g == 0) {
            return 0;
        }
        for (int i = 1; i < this.f26361e + 1; i++) {
            Codeword[] b = this.f26359c[i].m15164b();
            for (int i2 = 0; i2 < b.length; i2++) {
                if (b[i2] != null && !b[i2].m15201a()) {
                    m15181a(i, i2, b);
                }
            }
        }
        return g;
    }

    /* renamed from: g */
    private int m15171g() {
        m15170h();
        return m15168j() + m15169i();
    }

    /* renamed from: h */
    private void m15170h() {
        DetectionResultColumn[] gVarArr = this.f26359c;
        if (!(gVarArr[0] == null || gVarArr[this.f26361e + 1] == null)) {
            Codeword[] b = gVarArr[0].m15164b();
            Codeword[] b2 = this.f26359c[this.f26361e + 1].m15164b();
            for (int i = 0; i < b.length; i++) {
                if (!(b[i] == null || b2[i] == null || b[i].m15192h() != b2[i].m15192h())) {
                    for (int i2 = 1; i2 <= this.f26361e; i2++) {
                        Codeword dVar = this.f26359c[i2].m15164b()[i];
                        if (dVar != null) {
                            dVar.m15198b(b[i].m15192h());
                            if (!dVar.m15201a()) {
                                this.f26359c[i2].m15164b()[i] = null;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private int m15169i() {
        DetectionResultColumn[] gVarArr = this.f26359c;
        int i = this.f26361e;
        if (gVarArr[i + 1] == null) {
            return 0;
        }
        Codeword[] b = gVarArr[i + 1].m15164b();
        int i2 = 0;
        for (int i3 = 0; i3 < b.length; i3++) {
            if (b[i3] != null) {
                int h = b[i3].m15192h();
                int i4 = i2;
                int i5 = 0;
                for (int i6 = this.f26361e + 1; i6 > 0 && i5 < 2; i6--) {
                    Codeword dVar = this.f26359c[i6].m15164b()[i3];
                    if (dVar != null) {
                        i5 = m15182a(h, i5, dVar);
                        if (!dVar.m15201a()) {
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
    private int m15168j() {
        DetectionResultColumn[] gVarArr = this.f26359c;
        if (gVarArr[0] == null) {
            return 0;
        }
        Codeword[] b = gVarArr[0].m15164b();
        int i = 0;
        for (int i2 = 0; i2 < b.length; i2++) {
            if (b[i2] != null) {
                int h = b[i2].m15192h();
                int i3 = i;
                int i4 = 0;
                for (int i5 = 1; i5 < this.f26361e + 1 && i4 < 2; i5++) {
                    Codeword dVar = this.f26359c[i5].m15164b()[i2];
                    if (dVar != null) {
                        i4 = m15182a(h, i4, dVar);
                        if (!dVar.m15201a()) {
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
    private static int m15182a(int i, int i2, Codeword dVar) {
        if (dVar == null || dVar.m15201a()) {
            return i2;
        }
        if (!dVar.m15200a(i)) {
            return i2 + 1;
        }
        dVar.m15198b(i);
        return 0;
    }

    /* renamed from: a */
    private void m15181a(int i, int i2, Codeword[] dVarArr) {
        Codeword dVar = dVarArr[i2];
        Codeword[] b = this.f26359c[i - 1].m15164b();
        DetectionResultColumn[] gVarArr = this.f26359c;
        int i3 = i + 1;
        Codeword[] b2 = gVarArr[i3] != null ? gVarArr[i3].m15164b() : b;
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
        for (int i8 = 0; i8 < 14 && !m15178a(dVar, dVarArr2[i8]); i8++) {
        }
    }

    /* renamed from: a */
    private static boolean m15178a(Codeword dVar, Codeword dVar2) {
        if (dVar2 == null || !dVar2.m15201a() || dVar2.m15194f() != dVar.m15194f()) {
            return false;
        }
        dVar.m15198b(dVar2.m15192h());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15176b() {
        return this.f26361e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15175c() {
        return this.f26358b.m15242c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15174d() {
        return this.f26358b.m15243b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15179a(BoundingBox cVar) {
        this.f26360d = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public BoundingBox m15173e() {
        return this.f26360d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15180a(int i, DetectionResultColumn gVar) {
        this.f26359c[i] = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DetectionResultColumn m15183a(int i) {
        return this.f26359c[i];
    }

    public String toString() {
        DetectionResultColumn[] gVarArr = this.f26359c;
        DetectionResultColumn gVar = gVarArr[0];
        if (gVar == null) {
            gVar = gVarArr[this.f26361e + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < gVar.m15164b().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.f26361e + 2; i2++) {
                    if (this.f26359c[i2] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        Codeword dVar = this.f26359c[i2].m15164b()[i];
                        if (dVar == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(dVar.m15192h()), Integer.valueOf(dVar.m15193g()));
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
