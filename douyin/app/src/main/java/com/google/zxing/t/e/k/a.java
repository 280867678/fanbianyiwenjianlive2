package com.google.zxing.t.e.k;

import com.google.zxing.ChecksumException;

/* compiled from: ErrorCorrection.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f7687a = b.f;

    public int a(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        c cVar = new c(this.f7687a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int a2 = cVar.a(this.f7687a.a(i2));
            iArr3[i - i2] = a2;
            if (a2 != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        c a3 = this.f7687a.a();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int a4 = this.f7687a.a((iArr.length - 1) - i3);
                b bVar = this.f7687a;
                a3 = a3.b(new c(bVar, new int[]{bVar.d(0, a4), 1}));
            }
        }
        c[] a5 = a(this.f7687a.b(i, 1), new c(this.f7687a, iArr3), i);
        c cVar2 = a5[0];
        c cVar3 = a5[1];
        int[] a6 = a(cVar2);
        int[] a7 = a(cVar3, cVar2, a6);
        for (int i4 = 0; i4 < a6.length; i4++) {
            int length = (iArr.length - 1) - this.f7687a.c(a6[i4]);
            if (length >= 0) {
                iArr[length] = this.f7687a.d(iArr[length], a7[i4]);
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        return a6.length;
    }

    private c[] a(c cVar, c cVar2, int i) throws ChecksumException {
        if (cVar2.b() < cVar2.b()) {
            cVar2 = cVar2;
            cVar2 = cVar2;
        }
        c c2 = this.f7687a.c();
        c2 = this.f7687a.a();
        while (cVar2.b() >= i / 2) {
            if (!cVar2.c()) {
                c c3 = this.f7687a.c();
                int b2 = this.f7687a.b(cVar2.b(cVar2.b()));
                while (cVar2.b() >= cVar2.b() && !cVar2.c()) {
                    int b3 = cVar2.b() - cVar2.b();
                    int c4 = this.f7687a.c(cVar2.b(cVar2.b()), b2);
                    c3 = c3.a(this.f7687a.b(b3, c4));
                    cVar2 = cVar2.c(cVar2.a(b3, c4));
                }
                c2 = c3.b(c2).c(c2).d();
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        int b4 = c2.b(0);
        if (b4 != 0) {
            int b5 = this.f7687a.b(b4);
            return new c[]{c2.c(b5), cVar2.c(b5)};
        }
        throw ChecksumException.getChecksumInstance();
    }

    private int[] a(c cVar) throws ChecksumException {
        int b2 = cVar.b();
        int[] iArr = new int[b2];
        int i = 0;
        for (int i2 = 1; i2 < this.f7687a.b() && i < b2; i2++) {
            if (cVar.a(i2) == 0) {
                iArr[i] = this.f7687a.b(i2);
                i++;
            }
        }
        if (i == b2) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    private int[] a(c cVar, c cVar2, int[] iArr) {
        int b2 = cVar2.b();
        int[] iArr2 = new int[b2];
        for (int i = 1; i <= b2; i++) {
            iArr2[b2 - i] = this.f7687a.c(i, cVar2.b(i));
        }
        c cVar3 = new c(this.f7687a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int b3 = this.f7687a.b(iArr[i2]);
            iArr3[i2] = this.f7687a.c(this.f7687a.d(0, cVar.a(b3)), this.f7687a.b(cVar3.a(b3)));
        }
        return iArr3;
    }
}
