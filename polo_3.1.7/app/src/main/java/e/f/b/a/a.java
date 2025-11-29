package e.f.b.a;

import android.annotation.TargetApi;
import java.util.List;

/* compiled from: FragmentContainerHelper.java */
@TargetApi(11)
/* loaded from: classes.dex */
public class a {
    public static e.f.b.a.e.c.b.a a(List<e.f.b.a.e.c.b.a> list, int i2) {
        e.f.b.a.e.c.b.a aVar;
        if (i2 >= 0 && i2 <= list.size() - 1) {
            return list.get(i2);
        }
        e.f.b.a.e.c.b.a aVar2 = new e.f.b.a.e.c.b.a();
        if (i2 < 0) {
            aVar = list.get(0);
        } else {
            i2 = (i2 - list.size()) + 1;
            aVar = list.get(list.size() - 1);
        }
        aVar2.f8777a = aVar.f8777a + (aVar.b() * i2);
        aVar2.f8778b = aVar.f8778b;
        aVar2.f8779c = aVar.f8779c + (aVar.b() * i2);
        aVar2.f8780d = aVar.f8780d;
        aVar2.f8781e = aVar.f8781e + (aVar.b() * i2);
        aVar2.f8782f = aVar.f8782f;
        aVar2.f8783g = aVar.f8783g + (i2 * aVar.b());
        aVar2.f8784h = aVar.f8784h;
        return aVar2;
    }
}
