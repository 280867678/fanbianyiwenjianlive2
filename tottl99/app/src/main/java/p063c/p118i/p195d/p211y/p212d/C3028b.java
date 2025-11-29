package p063c.p118i.p195d.p211y.p212d;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p195d.p211y.C3024a;

/* renamed from: c.i.d.y.d.b */
/* loaded from: classes.dex */
final class C3028b {

    /* renamed from: a */
    private final Map<Integer, Integer> f12732a = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] mo10372a() {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (Map.Entry<Integer, Integer> entry : this.f12732a.entrySet()) {
            if (entry.getValue().intValue() > i) {
                i = entry.getValue().intValue();
                arrayList.clear();
            } else if (entry.getValue().intValue() == i) {
            }
            arrayList.add(entry.getKey());
        }
        return C3024a.m14397b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo10373b(int i) {
        Integer num = this.f12732a.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        this.f12732a.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
    }
}
