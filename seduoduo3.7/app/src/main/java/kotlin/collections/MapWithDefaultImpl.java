package kotlin.collections;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MapWithDefault.kt */
/* loaded from: classes.dex */
public final class MapWithDefaultImpl<K, V> implements MapWithDefault<K, V> {
    @NotNull

    /* renamed from: a */
    public final Map<K, V> f40318a;

    @NotNull
    /* renamed from: a */
    public Set<Map.Entry<K, V>> m4165a() {
        return m4163c().entrySet();
    }

    @NotNull
    /* renamed from: b */
    public Set<K> m4164b() {
        return m4163c().keySet();
    }

    @NotNull
    /* renamed from: c */
    public Map<K, V> m4163c() {
        return this.f40318a;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return m4163c().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return m4163c().containsValue(obj);
    }

    /* renamed from: d */
    public int m4162d() {
        return m4163c().size();
    }

    @NotNull
    /* renamed from: e */
    public Collection<V> m4161e() {
        return m4163c().values();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m4165a();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        return m4163c().equals(obj);
    }

    @Override // java.util.Map
    @Nullable
    public V get(Object obj) {
        return m4163c().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return m4163c().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return m4163c().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m4164b();
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m4162d();
    }

    @NotNull
    public String toString() {
        return m4163c().toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m4161e();
    }
}
