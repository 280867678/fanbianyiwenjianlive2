package cd;

import android.content.ComponentName;
import android.content.Intent;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cd.̗̖̗̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C22729 implements AbstractC22723 {

    /* renamed from: ̗̖̗̖̗̙̖  reason: not valid java name and contains not printable characters */
    private static final float f68816 = 0.95f;

    /* renamed from: ̗̖̗̙̗̗̙  reason: not valid java name and contains not printable characters */
    private final Map<ComponentName, C22724> f68817 = new HashMap();

    @Override // cd.AbstractC22723
    /* renamed from: ̗ */
    public void mo69147(Intent intent, List<C22724> list, List<C22728> list2) {
        Map<ComponentName, C22724> map = this.f68817;
        map.clear();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C22724 r2 = list.get(i);
            r2.weight = 0.0f;
            map.put(new ComponentName(r2.resolveInfo.activityInfo.packageName, r2.resolveInfo.activityInfo.name), r2);
        }
        float f = 1.0f;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            C22728 r22 = list2.get(size2);
            C22724 r3 = map.get(r22.f68815);
            if (r3 != null) {
                r3.weight += r22.weight * f;
                f *= f68816;
            }
        }
        Collections.sort(list);
    }
}
