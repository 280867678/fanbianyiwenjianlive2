package p067e.p170j.p222b.p235s.p236b0.p237g;

import java.util.List;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.a */
/* loaded from: classes.dex */
public final class BitArrayBuilder {
    /* renamed from: a */
    public static BitArray m5583a(List<ExpandedPair> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).m5578c() == null) {
            size--;
        }
        BitArray aVar = new BitArray(size * 12);
        int b = list.get(0).m5578c().m5600b();
        int i = 0;
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & b) != 0) {
                aVar.m5825e(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            ExpandedPair bVar = list.get(i3);
            int b2 = bVar.m5579b().m5600b();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & b2) != 0) {
                    aVar.m5825e(i);
                }
                i++;
            }
            if (bVar.m5578c() != null) {
                int b3 = bVar.m5578c().m5600b();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & b3) != 0) {
                        aVar.m5825e(i);
                    }
                    i++;
                }
            }
        }
        return aVar;
    }
}
