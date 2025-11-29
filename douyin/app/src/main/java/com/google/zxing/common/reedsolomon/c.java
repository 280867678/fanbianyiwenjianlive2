package com.google.zxing.common.reedsolomon;

/* compiled from: ReedSolomonDecoder.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final a f7383a;

    public c(a aVar) {
        this.f7383a = aVar;
    }

    public void a(int[] iArr, int i) throws ReedSolomonException {
        b bVar = new b(this.f7383a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            a aVar = this.f7383a;
            int a2 = bVar.a(aVar.a(aVar.a() + i2));
            iArr2[(i - 1) - i2] = a2;
            if (a2 != 0) {
                z = false;
            }
        }
        if (!z) {
            b[] a3 = a(this.f7383a.a(i, 1), new b(this.f7383a, iArr2), i);
            b bVar2 = a3[0];
            b bVar3 = a3[1];
            int[] a4 = a(bVar2);
            int[] a5 = a(bVar3, a4);
            for (int i3 = 0; i3 < a4.length; i3++) {
                int length = (iArr.length - 1) - this.f7383a.c(a4[i3]);
                if (length >= 0) {
                    iArr[length] = a.c(iArr[length], a5[i3]);
                } else {
                    throw new ReedSolomonException("Bad error location");
                }
            }
        }
    }

    private b[] a(b bVar, b bVar2, int i) throws ReedSolomonException {
        if (bVar2.b() < bVar2.b()) {
            bVar2 = bVar2;
            bVar2 = bVar2;
        }
        b d2 = this.f7383a.d();
        d2 = this.f7383a.b();
        while (bVar2.b() >= i / 2) {
            if (!bVar2.c()) {
                b d3 = this.f7383a.d();
                int b2 = this.f7383a.b(bVar2.b(bVar2.b()));
                while (bVar2.b() >= bVar2.b() && !bVar2.c()) {
                    int b3 = bVar2.b() - bVar2.b();
                    int b4 = this.f7383a.b(bVar2.b(bVar2.b()), b2);
                    d3 = d3.a(this.f7383a.a(b3, b4));
                    bVar2 = bVar2.a(bVar2.a(b3, b4));
                }
                d2 = d3.c(d2).a(d2);
                if (bVar2.b() >= bVar2.b()) {
                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                }
            } else {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
        }
        int b5 = d2.b(0);
        if (b5 != 0) {
            int b6 = this.f7383a.b(b5);
            return new b[]{d2.c(b6), bVar2.c(b6)};
        }
        throw new ReedSolomonException("sigmaTilde(0) was zero");
    }

    private int[] a(b bVar) throws ReedSolomonException {
        int b2 = bVar.b();
        int i = 0;
        if (b2 == 1) {
            return new int[]{bVar.b(1)};
        }
        int[] iArr = new int[b2];
        for (int i2 = 1; i2 < this.f7383a.c() && i < b2; i2++) {
            if (bVar.a(i2) == 0) {
                iArr[i] = this.f7383a.b(i2);
                i++;
            }
        }
        if (i == b2) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    private int[] a(b bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int b2 = this.f7383a.b(iArr[i]);
            int i2 = 1;
            for (int i3 = 0; i3 < length; i3++) {
                if (i != i3) {
                    int b3 = this.f7383a.b(iArr[i3], b2);
                    i2 = this.f7383a.b(i2, (b3 & 1) == 0 ? b3 | 1 : b3 & (-2));
                }
            }
            iArr2[i] = this.f7383a.b(bVar.a(b2), this.f7383a.b(i2));
            if (this.f7383a.a() != 0) {
                iArr2[i] = this.f7383a.b(iArr2[i], b2);
            }
        }
        return iArr2;
    }
}
