package com.google.zxing.pdf417.decoder.p226a;

import com.google.zxing.ChecksumException;

/* renamed from: com.google.zxing.pdf417.decoder.a.a */
/* loaded from: classes4.dex */
public final class C7180a {

    /* renamed from: a */
    private final C7181b f23682a = C7181b.f23683a;

    /* renamed from: a */
    public int m46295a(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        C7182c cVar = new C7182c(this.f23682a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int b = cVar.m46279b(this.f23682a.m46293a(i2));
            iArr3[i - i2] = b;
            if (b != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        C7182c b2 = this.f23682a.m46291b();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int a = this.f23682a.m46293a((iArr.length - 1) - i3);
                C7181b bVar = this.f23682a;
                b2 = b2.m46275c(new C7182c(bVar, new int[]{bVar.m46286c(0, a), 1}));
            }
        }
        C7182c[] a2 = m46297a(this.f23682a.m46292a(i, 1), new C7182c(this.f23682a, iArr3), i);
        C7182c cVar2 = a2[0];
        C7182c cVar3 = a2[1];
        int[] a3 = m46298a(cVar2);
        int[] a4 = m46296a(cVar3, cVar2, a3);
        for (int i4 = 0; i4 < a3.length; i4++) {
            int length = (iArr.length - 1) - this.f23682a.m46290b(a3[i4]);
            if (length >= 0) {
                iArr[length] = this.f23682a.m46286c(iArr[length], a4[i4]);
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        return a3.length;
    }

    /* renamed from: a */
    private C7182c[] m46297a(C7182c cVar, C7182c cVar2, int i) throws ChecksumException {
        if (cVar.m46280b() < cVar2.m46280b()) {
            cVar2 = cVar;
            cVar = cVar2;
        }
        C7182c a = this.f23682a.m46294a();
        C7182c b = this.f23682a.m46291b();
        while (true) {
            cVar = cVar2;
            cVar2 = cVar;
            a = b;
            C7182c cVar3 = a;
            if (cVar.m46280b() < i / 2) {
                int a2 = a.m46283a(0);
                if (a2 != 0) {
                    int c = this.f23682a.m46287c(a2);
                    return new C7182c[]{a.m46276c(c), cVar.m46276c(c)};
                }
                throw ChecksumException.getChecksumInstance();
            } else if (!cVar.m46277c()) {
                C7182c a3 = this.f23682a.m46294a();
                int c2 = this.f23682a.m46287c(cVar.m46283a(cVar.m46280b()));
                while (cVar2.m46280b() >= cVar.m46280b() && !cVar2.m46277c()) {
                    int b2 = cVar2.m46280b() - cVar.m46280b();
                    int d = this.f23682a.m46285d(cVar2.m46283a(cVar2.m46280b()), c2);
                    a3 = a3.m46281a(this.f23682a.m46292a(b2, d));
                    cVar2 = cVar2.m46278b(cVar.m46282a(b2, d));
                }
                b = a3.m46275c(a).m46278b(cVar3).m46274d();
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
    }

    /* renamed from: a */
    private int[] m46298a(C7182c cVar) throws ChecksumException {
        int b = cVar.m46280b();
        int[] iArr = new int[b];
        int i = 0;
        for (int i2 = 1; i2 < this.f23682a.m46288c() && i < b; i2++) {
            if (cVar.m46279b(i2) == 0) {
                iArr[i] = this.f23682a.m46287c(i2);
                i++;
            }
        }
        if (i == b) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    private int[] m46296a(C7182c cVar, C7182c cVar2, int[] iArr) {
        int b = cVar2.m46280b();
        int[] iArr2 = new int[b];
        for (int i = 1; i <= b; i++) {
            iArr2[b - i] = this.f23682a.m46285d(i, cVar2.m46283a(i));
        }
        C7182c cVar3 = new C7182c(this.f23682a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int c = this.f23682a.m46287c(iArr[i2]);
            iArr3[i2] = this.f23682a.m46285d(this.f23682a.m46286c(0, cVar.m46279b(c)), this.f23682a.m46287c(cVar3.m46279b(c)));
        }
        return iArr3;
    }
}
