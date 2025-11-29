package tencent.p648u4;

import android.util.SparseArray;
import java.util.HashMap;
import tencent.p214g4.EnumC2096b;
import tencent.p583s1.outline;

/* renamed from: tencent.u4.a */
/* loaded from: classes.dex */
public final class PriorityMapping {

    /* renamed from: a */
    public static SparseArray<EnumC2096b> f21039a = new SparseArray<>();

    /* renamed from: b */
    public static HashMap<EnumC2096b, Integer> f21040b;

    static {
        HashMap<EnumC2096b, Integer> hashMap = new HashMap<>();
        f21040b = hashMap;
        hashMap.put(EnumC2096b.DEFAULT, 0);
        f21040b.put(EnumC2096b.VERY_LOW, 1);
        f21040b.put(EnumC2096b.HIGHEST, 2);
        for (EnumC2096b bVar : f21040b.keySet()) {
            f21039a.append(f21040b.get(bVar).intValue(), bVar);
        }
    }

    /* renamed from: a */
    public static int m3129a(EnumC2096b bVar) {
        Integer num = f21040b.get(bVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + bVar);
    }

    /* renamed from: b */
    public static EnumC2096b m3128b(int i) {
        EnumC2096b bVar = f21039a.get(i);
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalArgumentException(outline.m3595w("Unknown Priority for value ", i));
    }
}
