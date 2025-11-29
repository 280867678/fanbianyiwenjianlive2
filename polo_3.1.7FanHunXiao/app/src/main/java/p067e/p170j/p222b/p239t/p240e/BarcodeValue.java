package p067e.p170j.p222b.p239t.p240e;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p067e.p170j.p222b.p239t.PDF417Common;

/* renamed from: e.j.b.t.e.b */
/* loaded from: classes.dex */
public final class BarcodeValue {

    /* renamed from: a */
    public final Map<Integer, Integer> f16910a = new HashMap();

    /* renamed from: a */
    public void m5424a(int i) {
        Integer num = this.f16910a.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        this.f16910a.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
    }

    /* renamed from: a */
    public int[] m5425a() {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (Map.Entry<Integer, Integer> entry : this.f16910a.entrySet()) {
            if (entry.getValue().intValue() > i) {
                i = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == i) {
                arrayList.add(entry.getKey());
            }
        }
        return PDF417Common.m5451a(arrayList);
    }
}
