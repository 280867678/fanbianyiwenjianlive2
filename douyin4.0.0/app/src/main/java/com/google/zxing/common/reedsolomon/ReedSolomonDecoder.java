package com.google.zxing.common.reedsolomon;

/* renamed from: com.google.zxing.common.reedsolomon.c */
/* loaded from: classes2.dex */
public final class ReedSolomonDecoder {

    /* renamed from: a */
    private final GenericGF f25958a;

    public ReedSolomonDecoder(GenericGF aVar) {
        this.f25958a = aVar;
    }

    /* renamed from: a */
    public void m15602a(int[] iArr, int i) throws ReedSolomonException {
        GenericGFPoly bVar = new GenericGFPoly(this.f25958a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            GenericGF aVar = this.f25958a;
            int b = bVar.m15610b(aVar.m15624a(aVar.m15616d() + i2));
            iArr2[(i - 1) - i2] = b;
            if (b != 0) {
                z = false;
            }
        }
        if (!z) {
            GenericGFPoly[] a = m15604a(this.f25958a.m15623a(i, 1), new GenericGFPoly(this.f25958a, iArr2), i);
            GenericGFPoly bVar2 = a[0];
            GenericGFPoly bVar3 = a[1];
            int[] a2 = m15605a(bVar2);
            int[] a3 = m15603a(bVar3, a2);
            for (int i3 = 0; i3 < a2.length; i3++) {
                int length = (iArr.length - 1) - this.f25958a.m15621b(a2[i3]);
                if (length >= 0) {
                    iArr[length] = GenericGF.m15620b(iArr[length], a3[i3]);
                } else {
                    throw new ReedSolomonException("Bad error location");
                }
            }
        }
    }

    /* renamed from: a */
    private GenericGFPoly[] m15604a(GenericGFPoly bVar, GenericGFPoly bVar2, int i) throws ReedSolomonException {
        if (bVar2.m15611b() < bVar2.m15611b()) {
            bVar2 = bVar2;
            bVar2 = bVar2;
        }
        GenericGFPoly a = this.f25958a.m15625a();
        a = this.f25958a.m15622b();
        while (bVar2.m15611b() >= i / 2) {
            if (!bVar2.m15608c()) {
                GenericGFPoly a2 = this.f25958a.m15625a();
                int c = this.f25958a.m15618c(bVar2.m15614a(bVar2.m15611b()));
                while (bVar2.m15611b() >= bVar2.m15611b() && !bVar2.m15608c()) {
                    int b = bVar2.m15611b() - bVar2.m15611b();
                    int c2 = this.f25958a.m15617c(bVar2.m15614a(bVar2.m15611b()), c);
                    a2 = a2.m15612a(this.f25958a.m15623a(b, c2));
                    bVar2 = bVar2.m15612a(bVar2.m15613a(b, c2));
                }
                a = a2.m15609b(a).m15612a(a);
                if (bVar2.m15611b() >= bVar2.m15611b()) {
                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                }
            } else {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
        }
        int a3 = a.m15614a(0);
        if (a3 != 0) {
            int c3 = this.f25958a.m15618c(a3);
            return new GenericGFPoly[]{a.m15607c(c3), bVar2.m15607c(c3)};
        }
        throw new ReedSolomonException("sigmaTilde(0) was zero");
    }

    /* renamed from: a */
    private int[] m15605a(GenericGFPoly bVar) throws ReedSolomonException {
        int b = bVar.m15611b();
        int i = 0;
        if (b == 1) {
            return new int[]{bVar.m15614a(1)};
        }
        int[] iArr = new int[b];
        for (int i2 = 1; i2 < this.f25958a.m15619c() && i < b; i2++) {
            if (bVar.m15610b(i2) == 0) {
                iArr[i] = this.f25958a.m15618c(i2);
                i++;
            }
        }
        if (i == b) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    /* renamed from: a */
    private int[] m15603a(GenericGFPoly bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int c = this.f25958a.m15618c(iArr[i]);
            int i2 = 1;
            for (int i3 = 0; i3 < length; i3++) {
                if (i != i3) {
                    int c2 = this.f25958a.m15617c(iArr[i3], c);
                    i2 = this.f25958a.m15617c(i2, (c2 & 1) == 0 ? c2 | 1 : c2 & (-2));
                }
            }
            iArr2[i] = this.f25958a.m15617c(bVar.m15610b(c), this.f25958a.m15618c(i2));
            if (this.f25958a.m15616d() != 0) {
                iArr2[i] = this.f25958a.m15617c(iArr2[i], c);
            }
        }
        return iArr2;
    }
}
