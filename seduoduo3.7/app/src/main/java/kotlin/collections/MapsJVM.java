package kotlin.collections;

import java.util.Collections;
import java.util.Map;
import kotlin.PublishedApi;
import kotlin.Tuples;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.collections.MapsKt__MapsJVMKt */
/* loaded from: classes.dex */
public class MapsJVM extends MapsKt__MapWithDefaultKt {
    @PublishedApi
    /* renamed from: a */
    public static final int m4160a(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    @NotNull
    /* renamed from: a */
    public static final <K, V> Map<K, V> m4158a(@NotNull Tuples<? extends K, ? extends V> pair) {
        Intrinsics.m3923c(pair, "pair");
        Map<K, V> singletonMap = Collections.singletonMap(pair.m4420d(), pair.m4419e());
        Intrinsics.m3926b(singletonMap, "java.util.Collections.si…(pair.first, pair.second)");
        return singletonMap;
    }

    @NotNull
    /* renamed from: a */
    public static final <K, V> Map<K, V> m4159a(@NotNull Map<? extends K, ? extends V> toSingletonMap) {
        Intrinsics.m3923c(toSingletonMap, "$this$toSingletonMap");
        Map.Entry<? extends K, ? extends V> next = toSingletonMap.entrySet().iterator().next();
        Map<K, V> singletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        Intrinsics.m3926b(singletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return singletonMap;
    }
}
