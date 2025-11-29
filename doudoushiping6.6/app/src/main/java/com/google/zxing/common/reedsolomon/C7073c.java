package com.google.zxing.common.reedsolomon;

/* renamed from: com.google.zxing.common.reedsolomon.c */
/* loaded from: classes4.dex */
public final class C7073c {

    /* renamed from: a */
    private final C7071a f23286a;

    public C7073c(C7071a aVar) {
        this.f23286a = aVar;
    }

    /* renamed from: a */
    public void m46706a(int[] iArr, int i) throws ReedSolomonException {
        C7072b bVar = new C7072b(this.f23286a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            C7071a aVar = this.f23286a;
            int b = bVar.m46714b(aVar.m46728a(aVar.m46720d() + i2));
            iArr2[(i - 1) - i2] = b;
            if (b != 0) {
                z = false;
            }
        }
        if (!z) {
            C7072b[] a = m46708a(this.f23286a.m46727a(i, 1), new C7072b(this.f23286a, iArr2), i);
            C7072b bVar2 = a[0];
            C7072b bVar3 = a[1];
            int[] a2 = m46709a(bVar2);
            int[] a3 = m46707a(bVar3, a2);
            for (int i3 = 0; i3 < a2.length; i3++) {
                int length = (iArr.length - 1) - this.f23286a.m46725b(a2[i3]);
                if (length >= 0) {
                    iArr[length] = C7071a.m46724b(iArr[length], a3[i3]);
                } else {
                    throw new ReedSolomonException("Bad error location");
                }
            }
        }
    }

    /* renamed from: a */
    private C7072b[] m46708a(C7072b bVar, C7072b bVar2, int i) throws ReedSolomonException {
        if (bVar.m46715b() < bVar2.m46715b()) {
            bVar2 = bVar;
            bVar = bVar2;
        }
        C7072b a = this.f23286a.m46729a();
        C7072b b = this.f23286a.m46726b();
        do {
            bVar = bVar2;
            bVar2 = bVar;
            a = b;
            C7072b bVar3 = a;
            if (bVar.m46715b() < i / 2) {
                int a2 = a.m46718a(0);
                if (a2 != 0) {
                    int c = this.f23286a.m46722c(a2);
                    return new C7072b[]{a.m46711c(c), bVar.m46711c(c)};
                }
                throw new ReedSolomonException("sigmaTilde(0) was zero");
            } else if (!bVar.m46712c()) {
                C7072b a3 = this.f23286a.m46729a();
                int c2 = this.f23286a.m46722c(bVar.m46718a(bVar.m46715b()));
                while (bVar2.m46715b() >= bVar.m46715b() && !bVar2.m46712c()) {
                    int b2 = bVar2.m46715b() - bVar.m46715b();
                    int c3 = this.f23286a.m46721c(bVar2.m46718a(bVar2.m46715b()), c2);
                    a3 = a3.m46716a(this.f23286a.m46727a(b2, c3));
                    bVar2 = bVar2.m46716a(bVar.m46717a(b2, c3));
                }
                b = a3.m46713b(a).m46716a(bVar3);
            } else {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
        } while (bVar2.m46715b() < bVar.m46715b());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }

    /* renamed from: a */
    private int[] m46709a(C7072b bVar) throws ReedSolomonException {
        int b = bVar.m46715b();
        int i = 0;
        if (b == 1) {
            return new int[]{bVar.m46718a(1)};
        }
        int[] iArr = new int[b];
        for (int i2 = 1; i2 < this.f23286a.m46723c() && i < b; i2++) {
            if (bVar.m46714b(i2) == 0) {
                iArr[i] = this.f23286a.m46722c(i2);
                i++;
            }
        }
        if (i == b) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    /* renamed from: a */
    private int[] m46707a(C7072b bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int c = this.f23286a.m46722c(iArr[i]);
            int i2 = 1;
            for (int i3 = 0; i3 < length; i3++) {
                if (i != i3) {
                    int c2 = this.f23286a.m46721c(iArr[i3], c);
                    i2 = this.f23286a.m46721c(i2, (c2 & 1) == 0 ? c2 | 1 : c2 & (-2));
                }
            }
            iArr2[i] = this.f23286a.m46721c(bVar.m46714b(c), this.f23286a.m46722c(i2));
            if (this.f23286a.m46720d() != 0) {
                iArr2[i] = this.f23286a.m46721c(iArr2[i], c);
            }
        }
        return iArr2;
    }
}
