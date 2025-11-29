package p067e.p170j.p222b.p226o.p228m;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* renamed from: e.j.b.o.m.c */
/* loaded from: classes.dex */
public final class ReedSolomonDecoder {

    /* renamed from: a */
    public final GenericGF f16730a;

    public ReedSolomonDecoder(GenericGF aVar) {
        this.f16730a = aVar;
    }

    /* renamed from: a */
    public void m5739a(int[] iArr, int i) throws ReedSolomonException {
        GenericGFPoly bVar = new GenericGFPoly(this.f16730a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            GenericGF aVar = this.f16730a;
            int a = bVar.m5751a(aVar.m5761a(aVar.m5762a() + i2));
            iArr2[(i - 1) - i2] = a;
            if (a != 0) {
                z = false;
            }
        }
        if (!z) {
            GenericGFPoly[] a2 = m5741a(this.f16730a.m5760a(i, 1), new GenericGFPoly(this.f16730a, iArr2), i);
            GenericGFPoly bVar2 = a2[0];
            GenericGFPoly bVar3 = a2[1];
            int[] a3 = m5742a(bVar2);
            int[] a4 = m5740a(bVar3, a3);
            for (int i3 = 0; i3 < a3.length; i3++) {
                int length = (iArr.length - 1) - this.f16730a.m5755c(a3[i3]);
                if (length >= 0) {
                    iArr[length] = GenericGF.m5754c(iArr[length], a4[i3]);
                } else {
                    throw new ReedSolomonException("Bad error location");
                }
            }
        }
    }

    /* renamed from: a */
    public final GenericGFPoly[] m5741a(GenericGFPoly bVar, GenericGFPoly bVar2, int i) throws ReedSolomonException {
        if (bVar2.m5748b() < bVar2.m5748b()) {
            bVar2 = bVar2;
            bVar2 = bVar2;
        }
        GenericGFPoly d = this.f16730a.m5753d();
        d = this.f16730a.m5759b();
        while (bVar2.m5748b() >= i / 2) {
            if (!bVar2.m5745c()) {
                GenericGFPoly d2 = this.f16730a.m5753d();
                int b = this.f16730a.m5758b(bVar2.m5747b(bVar2.m5748b()));
                while (bVar2.m5748b() >= bVar2.m5748b() && !bVar2.m5745c()) {
                    int b2 = bVar2.m5748b() - bVar2.m5748b();
                    int b3 = this.f16730a.m5757b(bVar2.m5747b(bVar2.m5748b()), b);
                    d2 = d2.m5749a(this.f16730a.m5760a(b2, b3));
                    bVar2 = bVar2.m5749a(bVar2.m5750a(b2, b3));
                }
                d = d2.m5743c(d).m5749a(d);
                if (bVar2.m5748b() >= bVar2.m5748b()) {
                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                }
            } else {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
        }
        int b4 = d.m5747b(0);
        if (b4 != 0) {
            int b5 = this.f16730a.m5758b(b4);
            return new GenericGFPoly[]{d.m5744c(b5), bVar2.m5744c(b5)};
        }
        throw new ReedSolomonException("sigmaTilde(0) was zero");
    }

    /* renamed from: a */
    public final int[] m5742a(GenericGFPoly bVar) throws ReedSolomonException {
        int b = bVar.m5748b();
        int i = 0;
        if (b == 1) {
            return new int[]{bVar.m5747b(1)};
        }
        int[] iArr = new int[b];
        for (int i2 = 1; i2 < this.f16730a.m5756c() && i < b; i2++) {
            if (bVar.m5751a(i2) == 0) {
                iArr[i] = this.f16730a.m5758b(i2);
                i++;
            }
        }
        if (i == b) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    /* renamed from: a */
    public final int[] m5740a(GenericGFPoly bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int b = this.f16730a.m5758b(iArr[i]);
            int i2 = 1;
            for (int i3 = 0; i3 < length; i3++) {
                if (i != i3) {
                    int b2 = this.f16730a.m5757b(iArr[i3], b);
                    i2 = this.f16730a.m5757b(i2, (b2 & 1) == 0 ? b2 | 1 : b2 & (-2));
                }
            }
            iArr2[i] = this.f16730a.m5757b(bVar.m5751a(b), this.f16730a.m5758b(i2));
            if (this.f16730a.m5762a() != 0) {
                iArr2[i] = this.f16730a.m5757b(iArr2[i], b);
            }
        }
        return iArr2;
    }
}
