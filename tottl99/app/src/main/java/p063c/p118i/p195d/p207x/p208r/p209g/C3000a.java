package p063c.p118i.p195d.p207x.p208r.p209g;

import java.util.List;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.r.g.a */
/* loaded from: classes.dex */
final class C3000a {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2939a m14305a(List<C3001b> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).mo10310d() == null) {
            size--;
        }
        C2939a c2939a = new C2939a(size * 12);
        int i = 0;
        int mo10296b = list.get(0).mo10310d().mo10296b();
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & mo10296b) != 0) {
                c2939a.mo10181q(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            C3001b c3001b = list.get(i3);
            int mo10296b2 = c3001b.mo10309c().mo10296b();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & mo10296b2) != 0) {
                    c2939a.mo10181q(i);
                }
                i++;
            }
            if (c3001b.mo10310d() != null) {
                int mo10296b3 = c3001b.mo10310d().mo10296b();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & mo10296b3) != 0) {
                        c2939a.mo10181q(i);
                    }
                    i++;
                }
            }
        }
        return c2939a;
    }
}
