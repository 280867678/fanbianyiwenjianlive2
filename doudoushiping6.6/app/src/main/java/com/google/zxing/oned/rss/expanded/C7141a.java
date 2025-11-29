package com.google.zxing.oned.rss.expanded;

import com.google.zxing.common.C7057a;
import java.util.List;

/* renamed from: com.google.zxing.oned.rss.expanded.a */
/* loaded from: classes4.dex */
final class C7141a {
    private C7141a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7057a m46461a(List<C7142b> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).m46459b() == null) {
            size--;
        }
        C7057a aVar = new C7057a(size * 12);
        int a = list.get(0).m46459b().m46477a();
        int i = 0;
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & a) != 0) {
                aVar.m46818b(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            C7142b bVar = list.get(i3);
            int a2 = bVar.m46460a().m46477a();
            int i4 = i;
            for (int i5 = 11; i5 >= 0; i5--) {
                if (((1 << i5) & a2) != 0) {
                    aVar.m46818b(i4);
                }
                i4++;
            }
            if (bVar.m46459b() != null) {
                int a3 = bVar.m46459b().m46477a();
                for (int i6 = 11; i6 >= 0; i6--) {
                    if (((1 << i6) & a3) != 0) {
                        aVar.m46818b(i4);
                    }
                    i4++;
                }
            }
            i = i4;
        }
        return aVar;
    }
}
