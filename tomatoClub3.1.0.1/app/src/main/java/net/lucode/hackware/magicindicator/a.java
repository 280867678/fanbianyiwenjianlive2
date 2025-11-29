package net.lucode.hackware.magicindicator;

import android.annotation.TargetApi;
import java.util.List;

/* compiled from: FragmentContainerHelper.java */
@TargetApi(11)
/* loaded from: classes2.dex */
public class a {
    public static ow a(List<ow> list, int i) {
        ow owVar;
        if (i >= 0 && i <= list.size() - 1) {
            return list.get(i);
        }
        ow owVar2 = new ow();
        if (i < 0) {
            owVar = list.get(0);
        } else {
            i = (i - list.size()) + 1;
            owVar = list.get(list.size() - 1);
        }
        owVar2.a = owVar.a + (owVar.b() * i);
        owVar2.b = owVar.b;
        owVar2.c = owVar.c + (owVar.b() * i);
        owVar2.d = owVar.d;
        owVar2.e = owVar.e + (owVar.b() * i);
        owVar2.f = owVar.f;
        owVar2.g = owVar.g + (i * owVar.b());
        owVar2.h = owVar.h;
        return owVar2;
    }
}
