package p063c.p118i.p195d.p207x.p208r.p209g;

import java.util.List;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.r.g.a */
/* loaded from: classes.dex */
final class C3018a {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2957a m15441a(List<C3019b> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).m15437d() == null) {
            size--;
        }
        C2957a c2957a = new C2957a(size * 12);
        int i = 0;
        int m15458b = list.get(0).m15437d().m15458b();
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & m15458b) != 0) {
                c2957a.m15682q(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            C3019b c3019b = list.get(i3);
            int m15458b2 = c3019b.m15438c().m15458b();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & m15458b2) != 0) {
                    c2957a.m15682q(i);
                }
                i++;
            }
            if (c3019b.m15437d() != null) {
                int m15458b3 = c3019b.m15437d().m15458b();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & m15458b3) != 0) {
                        c2957a.m15682q(i);
                    }
                    i++;
                }
            }
        }
        return c2957a;
    }
}
