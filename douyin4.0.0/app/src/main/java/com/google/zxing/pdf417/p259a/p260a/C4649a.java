package com.google.zxing.pdf417.p259a.p260a;

import com.google.zxing.ChecksumException;

/* compiled from: ErrorCorrection.java */
/* renamed from: com.google.zxing.pdf417.a.a.a */
/* loaded from: classes2.dex */
public final class C4649a {

    /* renamed from: a */
    private final ModulusGF f26294a = ModulusGF.f26295a;

    /* renamed from: a */
    public int m15236a(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        ModulusPoly cVar = new ModulusPoly(this.f26294a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int b = cVar.m15220b(this.f26294a.m15234a(i2));
            iArr3[i - i2] = b;
            if (b != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        ModulusPoly b2 = this.f26294a.m15232b();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int a = this.f26294a.m15234a((iArr.length - 1) - i3);
                ModulusGF bVar = this.f26294a;
                b2 = b2.m15216c(new ModulusPoly(bVar, new int[]{bVar.m15227c(0, a), 1}));
            }
        }
        ModulusPoly[] a2 = m15238a(this.f26294a.m15233a(i, 1), new ModulusPoly(this.f26294a, iArr3), i);
        ModulusPoly cVar2 = a2[0];
        ModulusPoly cVar3 = a2[1];
        int[] a3 = m15239a(cVar2);
        int[] a4 = m15237a(cVar3, cVar2, a3);
        for (int i4 = 0; i4 < a3.length; i4++) {
            int length = (iArr.length - 1) - this.f26294a.m15231b(a3[i4]);
            if (length >= 0) {
                iArr[length] = this.f26294a.m15227c(iArr[length], a4[i4]);
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        return a3.length;
    }

    /* renamed from: a */
    private ModulusPoly[] m15238a(ModulusPoly cVar, ModulusPoly cVar2, int i) throws ChecksumException {
        if (cVar2.m15221b() < cVar2.m15221b()) {
            cVar2 = cVar2;
            cVar2 = cVar2;
        }
        ModulusPoly a = this.f26294a.m15235a();
        a = this.f26294a.m15232b();
        while (cVar2.m15221b() >= i / 2) {
            if (!cVar2.m15218c()) {
                ModulusPoly a2 = this.f26294a.m15235a();
                int c = this.f26294a.m15228c(cVar2.m15224a(cVar2.m15221b()));
                while (cVar2.m15221b() >= cVar2.m15221b() && !cVar2.m15218c()) {
                    int b = cVar2.m15221b() - cVar2.m15221b();
                    int d = this.f26294a.m15226d(cVar2.m15224a(cVar2.m15221b()), c);
                    a2 = a2.m15222a(this.f26294a.m15233a(b, d));
                    cVar2 = cVar2.m15219b(cVar2.m15223a(b, d));
                }
                a = a2.m15216c(a).m15219b(a).m15215d();
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        int a3 = a.m15224a(0);
        if (a3 != 0) {
            int c2 = this.f26294a.m15228c(a3);
            return new ModulusPoly[]{a.m15217c(c2), cVar2.m15217c(c2)};
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    private int[] m15239a(ModulusPoly cVar) throws ChecksumException {
        int b = cVar.m15221b();
        int[] iArr = new int[b];
        int i = 0;
        for (int i2 = 1; i2 < this.f26294a.m15229c() && i < b; i2++) {
            if (cVar.m15220b(i2) == 0) {
                iArr[i] = this.f26294a.m15228c(i2);
                i++;
            }
        }
        if (i == b) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    private int[] m15237a(ModulusPoly cVar, ModulusPoly cVar2, int[] iArr) {
        int b = cVar2.m15221b();
        int[] iArr2 = new int[b];
        for (int i = 1; i <= b; i++) {
            iArr2[b - i] = this.f26294a.m15226d(i, cVar2.m15224a(i));
        }
        ModulusPoly cVar3 = new ModulusPoly(this.f26294a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int c = this.f26294a.m15228c(iArr[i2]);
            iArr3[i2] = this.f26294a.m15226d(this.f26294a.m15227c(0, cVar.m15220b(c)), this.f26294a.m15228c(cVar3.m15220b(c)));
        }
        return iArr3;
    }
}
