package androidx.collection;

import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ArrayMapKt {
    public static final <K, V> ArrayMap<K, V> arrayMapOf() {
        return new ArrayMap<>();
    }

    public static final <K, V> ArrayMap<K, V> arrayMapOf(C1795qs<? extends K, ? extends V>... qsVarArr) {
        C1907tw.OooO0o(qsVarArr, "pairs");
        ArrayMap<K, V> arrayMap = new ArrayMap<>(qsVarArr.length);
        for (C1795qs<? extends K, ? extends V> qsVar : qsVarArr) {
            arrayMap.put(qsVar.OooO0OO(), qsVar.OooO0Oo());
        }
        return arrayMap;
    }
}
