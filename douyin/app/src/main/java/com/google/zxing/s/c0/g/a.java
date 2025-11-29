package com.google.zxing.s.c0.g;

import java.util.List;

/* compiled from: BitArrayBuilder.java */
/* loaded from: classes2.dex */
final class a {
    private a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.google.zxing.common.a a(List<b> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).c() == null) {
            size--;
        }
        com.google.zxing.common.a aVar = new com.google.zxing.common.a(size * 12);
        int b2 = list.get(0).c().b();
        int i = 0;
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & b2) != 0) {
                aVar.e(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            b bVar = list.get(i3);
            int b3 = bVar.b().b();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & b3) != 0) {
                    aVar.e(i);
                }
                i++;
            }
            if (bVar.c() != null) {
                int b4 = bVar.c().b();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & b4) != 0) {
                        aVar.e(i);
                    }
                    i++;
                }
            }
        }
        return aVar;
    }
}
