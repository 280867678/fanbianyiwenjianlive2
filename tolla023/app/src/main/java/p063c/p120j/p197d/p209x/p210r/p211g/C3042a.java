package p063c.p120j.p197d.p209x.p210r.p211g;

import java.util.List;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.r.g.a */
/* loaded from: classes.dex */
final class C3042a {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2981a m16448a(List<C3043b> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).m16444d() == null) {
            size--;
        }
        C2981a c2981a = new C2981a(size * 12);
        int i = 0;
        int m16465b = list.get(0).m16444d().m16465b();
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & m16465b) != 0) {
                c2981a.m16689q(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            C3043b c3043b = list.get(i3);
            int m16465b2 = c3043b.m16445c().m16465b();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & m16465b2) != 0) {
                    c2981a.m16689q(i);
                }
                i++;
            }
            if (c3043b.m16444d() != null) {
                int m16465b3 = c3043b.m16444d().m16465b();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & m16465b3) != 0) {
                        c2981a.m16689q(i);
                    }
                    i++;
                }
            }
        }
        return c2981a;
    }
}
