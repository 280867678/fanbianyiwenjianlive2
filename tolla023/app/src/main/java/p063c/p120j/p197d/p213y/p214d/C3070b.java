package p063c.p120j.p197d.p213y.p214d;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p063c.p120j.p197d.p213y.C3066a;

/* renamed from: c.j.d.y.d.b */
/* loaded from: classes.dex */
final class C3070b {

    /* renamed from: a */
    private final Map<Integer, Integer> f12766a = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m16345a() {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (Map.Entry<Integer, Integer> entry : this.f12766a.entrySet()) {
            if (entry.getValue().intValue() > i) {
                i = entry.getValue().intValue();
                arrayList.clear();
            } else if (entry.getValue().intValue() == i) {
            }
            arrayList.add(entry.getKey());
        }
        return C3066a.m16368b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16344b(int i) {
        Integer num = this.f12766a.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        this.f12766a.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
    }
}
