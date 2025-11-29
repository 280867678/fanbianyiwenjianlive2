package cd;

import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: cd.̖̖̙̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22427 {
    /* renamed from: ̙̙ */
    public static <K, V> List<Pair<K, V>> m69444(Map<K, V> map) {
        ArrayList arrayList = new ArrayList();
        if (!C22415.m69530((Map<?, ?>) map)) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                arrayList.add(Pair.create(entry.getKey(), entry.getValue()));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    public static <K extends Comparable<K>, V> Map<K, V> m72744(List<Pair<K, V>> list) {
        TreeMap treeMap = new TreeMap();
        if (!C22415.m69498(list)) {
            for (Pair<K, V> pair : list) {
                treeMap.put(pair.first, pair.second);
            }
        }
        return treeMap;
    }

    /* renamed from: ̙̗ */
    public static <V> Map<Integer, V> m69445(SparseArray<V> sparseArray) {
        TreeMap treeMap = new TreeMap();
        if (!C22415.m69464((SparseArray<?>) sparseArray)) {
            for (int i = 0; i < sparseArray.size(); i++) {
                treeMap.put(Integer.valueOf(sparseArray.keyAt(i)), sparseArray.valueAt(i));
            }
        }
        return treeMap;
    }

    /* renamed from: ̖̗ */
    public static <V> List<V> m69446(SparseArray<V> sparseArray) {
        ArrayList arrayList = new ArrayList();
        int i = C22415.m69485((SparseArray<?>) sparseArray);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(sparseArray.valueAt(i2));
        }
        return arrayList;
    }
}
