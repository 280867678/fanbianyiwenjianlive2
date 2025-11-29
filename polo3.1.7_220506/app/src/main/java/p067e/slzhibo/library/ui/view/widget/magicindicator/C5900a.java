package p067e.slzhibo.library.ui.view.widget.magicindicator;

import android.annotation.TargetApi;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p397b.C5912a;

/* compiled from: FragmentContainerHelper.java */
@TargetApi(11)
/* renamed from: e.t.a.h.f.k.u.a */
/* loaded from: classes2.dex */
public class C5900a {
    /* renamed from: a */
    public static C5912a m2096a(List<C5912a> list, int i) {
        C5912a aVar;
        if (i >= 0 && i <= list.size() - 1) {
            return list.get(i);
        }
        C5912a aVar2 = new C5912a();
        if (i < 0) {
            aVar = list.get(0);
        } else {
            i = (i - list.size()) + 1;
            aVar = list.get(list.size() - 1);
        }
        aVar2.f19684a = aVar.f19684a + (aVar.m2061b() * i);
        aVar2.f19685b = aVar.f19685b;
        aVar2.f19686c = aVar.f19686c + (aVar.m2061b() * i);
        aVar2.f19687d = aVar.f19687d;
        aVar2.f19688e = aVar.f19688e + (aVar.m2061b() * i);
        aVar2.f19689f = aVar.f19689f;
        aVar2.f19690g = aVar.f19690g + (i * aVar.m2061b());
        aVar2.f19691h = aVar.f19691h;
        return aVar2;
    }
}
