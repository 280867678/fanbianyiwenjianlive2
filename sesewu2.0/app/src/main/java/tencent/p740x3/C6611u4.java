package tencent.p740x3;

import android.os.Bundle;
import java.util.ArrayList;
import tencent.p740x3.C6535p;

/* renamed from: tencent.x3.u4 */
/* loaded from: classes.dex */
public final class C6611u4 implements AbstractC6480k7<C6535p> {
    @Override // tencent.p740x3.AbstractC6480k7
    /* renamed from: a */
    public final void mo1472a(C6535p pVar) {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        C6535p pVar2 = pVar;
        if (C6535p.EnumC6536a.APP_ORIENTATION_CHANGE.equals(pVar2.f24500a) && (bundle3 = pVar2.f24501b) != null && bundle3.containsKey("orientation_name")) {
            C6450i5.m1592h(bundle3.getInt("orientation_name"));
            pVar2.f24500a.name();
        }
        if (!(!C6535p.EnumC6536a.CREATED.equals(pVar2.f24500a) || (bundle = pVar2.f24501b) == null || (bundle2 = bundle.getBundle("launch_options")) == null)) {
            bundle2.toString();
            for (String str : bundle2.keySet()) {
                if (str != null) {
                    Object obj = bundle2.get(str);
                    String obj2 = obj != null ? obj.toString() : "null";
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(obj2);
                    if (!str.isEmpty() && arrayList.size() != 0) {
                        C6555q2.m1529a().m1528b(new C6669y5(new C6681z5(str, arrayList)));
                    }
                }
            }
        }
    }
}
