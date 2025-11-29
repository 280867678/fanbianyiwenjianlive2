package cd;

import android.arch.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cd.̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C23043 {

    /* renamed from: ̖̗̗  reason: not valid java name and contains not printable characters */
    final Map<C23048, Lifecycle.Event> f69761;

    /* renamed from: ̙̖̗  reason: not valid java name and contains not printable characters */
    final Map<Lifecycle.Event, List<C23048>> f69762 = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C23043(Map<C23048, Lifecycle.Event> map) {
        this.f69761 = map;
        for (Map.Entry<C23048, Lifecycle.Event> entry : map.entrySet()) {
            Lifecycle.Event value = entry.getValue();
            List<C23048> list = this.f69762.get(value);
            if (list == null) {
                list = new ArrayList<>();
                this.f69762.put(value, list);
            }
            list.add(entry.getKey());
        }
    }

    /* renamed from: ̗ */
    public void m68670(AbstractC23050 r3, Lifecycle.Event event, Object obj) {
        m68669(this.f69762.get(event), r3, event, obj);
        m68669(this.f69762.get(Lifecycle.Event.ON_ANY), r3, event, obj);
    }

    /* renamed from: ̗ */
    private static void m68669(List<C23048> list, AbstractC23050 r3, Lifecycle.Event event, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                list.get(size).m68661(r3, event, obj);
            }
        }
    }
}
