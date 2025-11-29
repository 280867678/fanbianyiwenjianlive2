package com.google.zxing.p253d.p254a.p255a;

import com.google.zxing.common.BitArray;
import java.util.List;

/* renamed from: com.google.zxing.d.a.a.a */
/* loaded from: classes2.dex */
final class BitArrayBuilder {
    private BitArrayBuilder() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static BitArray m15582a(List<ExpandedPair> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).m15523c() == null) {
            size--;
        }
        BitArray aVar = new BitArray(size * 12);
        int a = list.get(0).m15523c().m15498a();
        int i = 0;
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & a) != 0) {
                aVar.m15714b(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            ExpandedPair bVar = list.get(i3);
            int a2 = bVar.m15524b().m15498a();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & a2) != 0) {
                    aVar.m15714b(i);
                }
                i++;
            }
            if (bVar.m15523c() != null) {
                int a3 = bVar.m15523c().m15498a();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & a3) != 0) {
                        aVar.m15714b(i);
                    }
                    i++;
                }
            }
        }
        return aVar;
    }
}
