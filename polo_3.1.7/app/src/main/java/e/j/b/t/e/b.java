package e.j.b.t.e;

import e.j.b.t.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BarcodeValue.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Map<Integer, Integer> f11266a = new HashMap();

    public void a(int i2) {
        Integer num = this.f11266a.get(Integer.valueOf(i2));
        if (num == null) {
            num = 0;
        }
        this.f11266a.put(Integer.valueOf(i2), Integer.valueOf(num.intValue() + 1));
    }

    public int[] a() {
        ArrayList arrayList = new ArrayList();
        int i2 = -1;
        for (Map.Entry<Integer, Integer> entry : this.f11266a.entrySet()) {
            if (entry.getValue().intValue() > i2) {
                i2 = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == i2) {
                arrayList.add(entry.getKey());
            }
        }
        return a.a(arrayList);
    }
}
