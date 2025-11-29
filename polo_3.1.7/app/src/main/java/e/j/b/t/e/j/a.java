package e.j.b.t.e.j;

import com.google.zxing.ChecksumException;

/* compiled from: ErrorCorrection.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final b f11290a = b.f11291f;

    public int a(int[] iArr, int i2, int[] iArr2) throws ChecksumException {
        c cVar = new c(this.f11290a, iArr);
        int[] iArr3 = new int[i2];
        boolean z = false;
        for (int i3 = i2; i3 > 0; i3--) {
            int a2 = cVar.a(this.f11290a.a(i3));
            iArr3[i2 - i3] = a2;
            if (a2 != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        c a3 = this.f11290a.a();
        if (iArr2 != null) {
            for (int i4 : iArr2) {
                int a4 = this.f11290a.a((iArr.length - 1) - i4);
                b bVar = this.f11290a;
                a3 = a3.b(new c(bVar, new int[]{bVar.d(0, a4), 1}));
            }
        }
        c[] a5 = a(this.f11290a.b(i2, 1), new c(this.f11290a, iArr3), i2);
        c cVar2 = a5[0];
        c cVar3 = a5[1];
        int[] a6 = a(cVar2);
        int[] a7 = a(cVar3, cVar2, a6);
        for (int i5 = 0; i5 < a6.length; i5++) {
            int length = (iArr.length - 1) - this.f11290a.c(a6[i5]);
            if (length >= 0) {
                iArr[length] = this.f11290a.d(iArr[length], a7[i5]);
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        return a6.length;
    }

    public final c[] a(c cVar, c cVar2, int i2) throws ChecksumException {
        if (cVar2.a() < cVar2.a()) {
            cVar2 = cVar2;
            cVar2 = cVar2;
        }
        c c2 = this.f11290a.c();
        c2 = this.f11290a.a();
        while (cVar2.a() >= i2 / 2) {
            if (!cVar2.b()) {
                c c3 = this.f11290a.c();
                int b2 = this.f11290a.b(cVar2.b(cVar2.a()));
                while (cVar2.a() >= cVar2.a() && !cVar2.b()) {
                    int a2 = cVar2.a() - cVar2.a();
                    int c4 = this.f11290a.c(cVar2.b(cVar2.a()), b2);
                    c3 = c3.a(this.f11290a.b(a2, c4));
                    cVar2 = cVar2.c(cVar2.a(a2, c4));
                }
                c2 = c3.b(c2).c(c2).c();
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        int b3 = c2.b(0);
        if (b3 != 0) {
            int b4 = this.f11290a.b(b3);
            return new c[]{c2.c(b4), cVar2.c(b4)};
        }
        throw ChecksumException.getChecksumInstance();
    }

    public final int[] a(c cVar) throws ChecksumException {
        int a2 = cVar.a();
        int[] iArr = new int[a2];
        int i2 = 0;
        for (int i3 = 1; i3 < this.f11290a.b() && i2 < a2; i3++) {
            if (cVar.a(i3) == 0) {
                iArr[i2] = this.f11290a.b(i3);
                i2++;
            }
        }
        if (i2 == a2) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    public final int[] a(c cVar, c cVar2, int[] iArr) {
        int a2 = cVar2.a();
        int[] iArr2 = new int[a2];
        for (int i2 = 1; i2 <= a2; i2++) {
            iArr2[a2 - i2] = this.f11290a.c(i2, cVar2.b(i2));
        }
        c cVar3 = new c(this.f11290a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            int b2 = this.f11290a.b(iArr[i3]);
            iArr3[i3] = this.f11290a.c(this.f11290a.d(0, cVar.a(b2)), this.f11290a.b(cVar3.a(b2)));
        }
        return iArr3;
    }
}
