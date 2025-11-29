package e.t.a.h.f.k.u;

import android.annotation.TargetApi;
import java.util.List;

/* compiled from: FragmentContainerHelper.java */
@TargetApi(11)
/* loaded from: classes2.dex */
public class a {
    public static e.t.a.h.f.k.u.e.c.b.a a(List<e.t.a.h.f.k.u.e.c.b.a> list, int i2) {
        e.t.a.h.f.k.u.e.c.b.a aVar;
        if (i2 >= 0 && i2 <= list.size() - 1) {
            return list.get(i2);
        }
        e.t.a.h.f.k.u.e.c.b.a aVar2 = new e.t.a.h.f.k.u.e.c.b.a();
        if (i2 < 0) {
            aVar = list.get(0);
        } else {
            i2 = (i2 - list.size()) + 1;
            aVar = list.get(list.size() - 1);
        }
        aVar2.f13616a = aVar.f13616a + (aVar.b() * i2);
        aVar2.f13617b = aVar.f13617b;
        aVar2.f13618c = aVar.f13618c + (aVar.b() * i2);
        aVar2.f13619d = aVar.f13619d;
        aVar2.f13620e = aVar.f13620e + (aVar.b() * i2);
        aVar2.f13621f = aVar.f13621f;
        aVar2.f13622g = aVar.f13622g + (i2 * aVar.b());
        aVar2.f13623h = aVar.f13623h;
        return aVar2;
    }
}
