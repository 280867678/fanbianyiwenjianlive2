package p067e.p170j.p222b.p226o.p228m;

import java.util.ArrayList;
import java.util.List;

/* renamed from: e.j.b.o.m.d */
/* loaded from: classes.dex */
public final class ReedSolomonEncoder {

    /* renamed from: a */
    public final GenericGF f16731a;

    /* renamed from: b */
    public final List<GenericGFPoly> f16732b = new ArrayList();

    public ReedSolomonEncoder(GenericGF aVar) {
        this.f16731a = aVar;
        this.f16732b.add(new GenericGFPoly(aVar, new int[]{1}));
    }

    /* renamed from: a */
    public final GenericGFPoly m5738a(int i) {
        if (i >= this.f16732b.size()) {
            List<GenericGFPoly> list = this.f16732b;
            GenericGFPoly bVar = list.get(list.size() - 1);
            for (int size = this.f16732b.size(); size <= i; size++) {
                GenericGF aVar = this.f16731a;
                bVar = bVar.m5743c(new GenericGFPoly(aVar, new int[]{1, aVar.m5761a((size - 1) + aVar.m5762a())}));
                this.f16732b.add(bVar);
            }
        }
        return this.f16732b.get(i);
    }

    /* renamed from: a */
    public void m5737a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                GenericGFPoly a = m5738a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a2 = new GenericGFPoly(this.f16731a, iArr2).m5750a(i, 1).m5746b(a)[1].m5752a();
                int length2 = i - a2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[length + i2] = 0;
                }
                System.arraycopy(a2, 0, iArr, length + length2, a2.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
