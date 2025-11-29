package com.google.zxing.pdf417.p239a.p240a;

import com.google.zxing.ChecksumException;

/* compiled from: ErrorCorrection.java */
/* renamed from: com.google.zxing.pdf417.a.a.a */
/* loaded from: classes.dex */
public final class C4286a {

    /* renamed from: a */
    private final ModulusGF f24268a = ModulusGF.f24269a;

    /* renamed from: a */
    public int m12651a(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        ModulusPoly cVar = new ModulusPoly(this.f24268a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int b = cVar.m12635b(this.f24268a.m12649a(i2));
            iArr3[i - i2] = b;
            if (b != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        ModulusPoly b2 = this.f24268a.m12647b();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int a = this.f24268a.m12649a((iArr.length - 1) - i3);
                ModulusGF bVar = this.f24268a;
                b2 = b2.m12631c(new ModulusPoly(bVar, new int[]{bVar.m12642c(0, a), 1}));
            }
        }
        ModulusPoly[] a2 = m12653a(this.f24268a.m12648a(i, 1), new ModulusPoly(this.f24268a, iArr3), i);
        ModulusPoly cVar2 = a2[0];
        ModulusPoly cVar3 = a2[1];
        int[] a3 = m12654a(cVar2);
        int[] a4 = m12652a(cVar3, cVar2, a3);
        for (int i4 = 0; i4 < a3.length; i4++) {
            int length = (iArr.length - 1) - this.f24268a.m12646b(a3[i4]);
            if (length >= 0) {
                iArr[length] = this.f24268a.m12642c(iArr[length], a4[i4]);
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        return a3.length;
    }

    /* renamed from: a */
    private ModulusPoly[] m12653a(ModulusPoly cVar, ModulusPoly cVar2, int i) throws ChecksumException {
        if (cVar2.m12636b() < cVar2.m12636b()) {
            cVar2 = cVar2;
            cVar2 = cVar2;
        }
        ModulusPoly a = this.f24268a.m12650a();
        a = this.f24268a.m12647b();
        while (cVar2.m12636b() >= i / 2) {
            if (!cVar2.m12633c()) {
                ModulusPoly a2 = this.f24268a.m12650a();
                int c = this.f24268a.m12643c(cVar2.m12639a(cVar2.m12636b()));
                while (cVar2.m12636b() >= cVar2.m12636b() && !cVar2.m12633c()) {
                    int b = cVar2.m12636b() - cVar2.m12636b();
                    int d = this.f24268a.m12641d(cVar2.m12639a(cVar2.m12636b()), c);
                    a2 = a2.m12637a(this.f24268a.m12648a(b, d));
                    cVar2 = cVar2.m12634b(cVar2.m12638a(b, d));
                }
                a = a2.m12631c(a).m12634b(a).m12630d();
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        int a3 = a.m12639a(0);
        if (a3 != 0) {
            int c2 = this.f24268a.m12643c(a3);
            return new ModulusPoly[]{a.m12632c(c2), cVar2.m12632c(c2)};
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    private int[] m12654a(ModulusPoly cVar) throws ChecksumException {
        int b = cVar.m12636b();
        int[] iArr = new int[b];
        int i = 0;
        for (int i2 = 1; i2 < this.f24268a.m12644c() && i < b; i2++) {
            if (cVar.m12635b(i2) == 0) {
                iArr[i] = this.f24268a.m12643c(i2);
                i++;
            }
        }
        if (i == b) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    private int[] m12652a(ModulusPoly cVar, ModulusPoly cVar2, int[] iArr) {
        int b = cVar2.m12636b();
        int[] iArr2 = new int[b];
        for (int i = 1; i <= b; i++) {
            iArr2[b - i] = this.f24268a.m12641d(i, cVar2.m12639a(i));
        }
        ModulusPoly cVar3 = new ModulusPoly(this.f24268a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int c = this.f24268a.m12643c(iArr[i2]);
            iArr3[i2] = this.f24268a.m12641d(this.f24268a.m12642c(0, cVar.m12635b(c)), this.f24268a.m12643c(cVar3.m12635b(c)));
        }
        return iArr3;
    }
}
