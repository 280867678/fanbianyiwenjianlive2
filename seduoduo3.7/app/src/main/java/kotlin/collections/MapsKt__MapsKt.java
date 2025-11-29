package kotlin.collections;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Tuples;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Maps.kt */
/* loaded from: classes.dex */
public class MapsKt__MapsKt extends MapsJVM {
    @NotNull
    /* renamed from: a */
    public static final <K, V> Map<K, V> m4157a() {
        Maps emptyMap = Maps.f40311a;
        if (emptyMap != null) {
            return emptyMap;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
    }

    @NotNull
    /* renamed from: b */
    public static final <K, V> Map<K, V> m4149b(@NotNull Tuples<? extends K, ? extends V>... pairs) {
        Intrinsics.m3923c(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m4160a(pairs.length));
        m4153a(linkedHashMap, pairs);
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: a */
    public static final <K, V> Map<K, V> m4152a(@NotNull Tuples<? extends K, ? extends V>... pairs) {
        Intrinsics.m3923c(pairs, "pairs");
        if (pairs.length <= 0) {
            return m4157a();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m4160a(pairs.length));
        m4151a(pairs, linkedHashMap);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public static final <K, V> Map<K, V> m4150b(@NotNull Map<K, ? extends V> optimizeReadOnlyMap) {
        Intrinsics.m3923c(optimizeReadOnlyMap, "$this$optimizeReadOnlyMap");
        int size = optimizeReadOnlyMap.size();
        if (size != 0) {
            return size != 1 ? optimizeReadOnlyMap : MapsJVM.m4159a(optimizeReadOnlyMap);
        }
        return m4157a();
    }

    /* renamed from: a */
    public static final <K, V> void m4153a(@NotNull Map<? super K, ? super V> putAll, @NotNull Tuples<? extends K, ? extends V>[] pairs) {
        Intrinsics.m3923c(putAll, "$this$putAll");
        Intrinsics.m3923c(pairs, "pairs");
        for (Tuples<? extends K, ? extends V> pair : pairs) {
            putAll.put((K) pair.m4422b(), (V) pair.m4421c());
        }
    }

    /* renamed from: a */
    public static final <K, V> void m4154a(@NotNull Map<? super K, ? super V> putAll, @NotNull Iterable<? extends Tuples<? extends K, ? extends V>> pairs) {
        Intrinsics.m3923c(putAll, "$this$putAll");
        Intrinsics.m3923c(pairs, "pairs");
        for (Tuples<? extends K, ? extends V> pair : pairs) {
            putAll.put((K) pair.m4422b(), (V) pair.m4421c());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <K, V> Map<K, V> m4156a(@NotNull Iterable<? extends Tuples<? extends K, ? extends V>> toMap) {
        Intrinsics.m3923c(toMap, "$this$toMap");
        if (toMap instanceof Collection) {
            Collection collection = (Collection) toMap;
            int size = collection.size();
            if (size == 0) {
                return m4157a();
            }
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m4160a(collection.size()));
                m4155a(toMap, linkedHashMap);
                return linkedHashMap;
            }
            return MapsJVM.m4158a(toMap instanceof List ? (Tuples<? extends K, ? extends V>) ((List) toMap).get(0) : toMap.iterator().next());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        m4155a(toMap, linkedHashMap2);
        return m4150b(linkedHashMap2);
    }

    @NotNull
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> M m4155a(@NotNull Iterable<? extends Tuples<? extends K, ? extends V>> toMap, @NotNull M destination) {
        Intrinsics.m3923c(toMap, "$this$toMap");
        Intrinsics.m3923c(destination, "destination");
        m4154a(destination, toMap);
        return destination;
    }

    @NotNull
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> M m4151a(@NotNull Tuples<? extends K, ? extends V>[] toMap, @NotNull M destination) {
        Intrinsics.m3923c(toMap, "$this$toMap");
        Intrinsics.m3923c(destination, "destination");
        m4153a(destination, toMap);
        return destination;
    }
}
