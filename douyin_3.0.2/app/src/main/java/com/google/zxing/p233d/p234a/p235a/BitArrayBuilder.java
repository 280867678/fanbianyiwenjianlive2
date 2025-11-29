package com.google.zxing.p233d.p234a.p235a;

import com.google.zxing.common.BitArray;
import java.util.List;

/* renamed from: com.google.zxing.d.a.a.a */
/* loaded from: classes.dex */
final class BitArrayBuilder {
    private BitArrayBuilder() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static BitArray m12997a(List<ExpandedPair> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).m12938c() == null) {
            size--;
        }
        BitArray aVar = new BitArray(size * 12);
        int a = list.get(0).m12938c().m12913a();
        int i = 0;
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & a) != 0) {
                aVar.m13129b(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            ExpandedPair bVar = list.get(i3);
            int a2 = bVar.m12939b().m12913a();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & a2) != 0) {
                    aVar.m13129b(i);
                }
                i++;
            }
            if (bVar.m12938c() != null) {
                int a3 = bVar.m12938c().m12913a();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & a3) != 0) {
                        aVar.m13129b(i);
                    }
                    i++;
                }
            }
        }
        return aVar;
    }
}
