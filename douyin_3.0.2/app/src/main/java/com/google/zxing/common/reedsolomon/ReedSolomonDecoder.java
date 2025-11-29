package com.google.zxing.common.reedsolomon;

/* renamed from: com.google.zxing.common.reedsolomon.c */
/* loaded from: classes.dex */
public final class ReedSolomonDecoder {

    /* renamed from: a */
    private final GenericGF f23932a;

    public ReedSolomonDecoder(GenericGF aVar) {
        this.f23932a = aVar;
    }

    /* renamed from: a */
    public void m13017a(int[] iArr, int i) throws ReedSolomonException {
        GenericGFPoly bVar = new GenericGFPoly(this.f23932a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            GenericGF aVar = this.f23932a;
            int b = bVar.m13025b(aVar.m13039a(aVar.m13031d() + i2));
            iArr2[(i - 1) - i2] = b;
            if (b != 0) {
                z = false;
            }
        }
        if (!z) {
            GenericGFPoly[] a = m13019a(this.f23932a.m13038a(i, 1), new GenericGFPoly(this.f23932a, iArr2), i);
            GenericGFPoly bVar2 = a[0];
            GenericGFPoly bVar3 = a[1];
            int[] a2 = m13020a(bVar2);
            int[] a3 = m13018a(bVar3, a2);
            for (int i3 = 0; i3 < a2.length; i3++) {
                int length = (iArr.length - 1) - this.f23932a.m13036b(a2[i3]);
                if (length >= 0) {
                    iArr[length] = GenericGF.m13035b(iArr[length], a3[i3]);
                } else {
                    throw new ReedSolomonException("Bad error location");
                }
            }
        }
    }

    /* renamed from: a */
    private GenericGFPoly[] m13019a(GenericGFPoly bVar, GenericGFPoly bVar2, int i) throws ReedSolomonException {
        if (bVar2.m13026b() < bVar2.m13026b()) {
            bVar2 = bVar2;
            bVar2 = bVar2;
        }
        GenericGFPoly a = this.f23932a.m13040a();
        a = this.f23932a.m13037b();
        while (bVar2.m13026b() >= i / 2) {
            if (!bVar2.m13023c()) {
                GenericGFPoly a2 = this.f23932a.m13040a();
                int c = this.f23932a.m13033c(bVar2.m13029a(bVar2.m13026b()));
                while (bVar2.m13026b() >= bVar2.m13026b() && !bVar2.m13023c()) {
                    int b = bVar2.m13026b() - bVar2.m13026b();
                    int c2 = this.f23932a.m13032c(bVar2.m13029a(bVar2.m13026b()), c);
                    a2 = a2.m13027a(this.f23932a.m13038a(b, c2));
                    bVar2 = bVar2.m13027a(bVar2.m13028a(b, c2));
                }
                a = a2.m13024b(a).m13027a(a);
                if (bVar2.m13026b() >= bVar2.m13026b()) {
                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                }
            } else {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
        }
        int a3 = a.m13029a(0);
        if (a3 != 0) {
            int c3 = this.f23932a.m13033c(a3);
            return new GenericGFPoly[]{a.m13022c(c3), bVar2.m13022c(c3)};
        }
        throw new ReedSolomonException("sigmaTilde(0) was zero");
    }

    /* renamed from: a */
    private int[] m13020a(GenericGFPoly bVar) throws ReedSolomonException {
        int b = bVar.m13026b();
        int i = 0;
        if (b == 1) {
            return new int[]{bVar.m13029a(1)};
        }
        int[] iArr = new int[b];
        for (int i2 = 1; i2 < this.f23932a.m13034c() && i < b; i2++) {
            if (bVar.m13025b(i2) == 0) {
                iArr[i] = this.f23932a.m13033c(i2);
                i++;
            }
        }
        if (i == b) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    /* renamed from: a */
    private int[] m13018a(GenericGFPoly bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int c = this.f23932a.m13033c(iArr[i]);
            int i2 = 1;
            for (int i3 = 0; i3 < length; i3++) {
                if (i != i3) {
                    int c2 = this.f23932a.m13032c(iArr[i3], c);
                    i2 = this.f23932a.m13032c(i2, (c2 & 1) == 0 ? c2 | 1 : c2 & (-2));
                }
            }
            iArr2[i] = this.f23932a.m13032c(bVar.m13025b(c), this.f23932a.m13033c(i2));
            if (this.f23932a.m13031d() != 0) {
                iArr2[i] = this.f23932a.m13032c(iArr2[i], c);
            }
        }
        return iArr2;
    }
}
