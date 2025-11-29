package kotlin.collections;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MapWithDefault.kt */
/* loaded from: classes.dex */
public final class MutableMapWithDefaultImpl<K, V> implements MutableMapWithDefault<K, V> {
    @NotNull

    /* renamed from: a */
    public final Map<K, V> f40322a;

    @NotNull
    /* renamed from: a */
    public Set<Map.Entry<K, V>> m4148a() {
        return m4146c().entrySet();
    }

    @NotNull
    /* renamed from: b */
    public Set<K> m4147b() {
        return m4146c().keySet();
    }

    @NotNull
    /* renamed from: c */
    public Map<K, V> m4146c() {
        return this.f40322a;
    }

    @Override // java.util.Map
    public void clear() {
        m4146c().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return m4146c().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return m4146c().containsValue(obj);
    }

    /* renamed from: d */
    public int m4145d() {
        return m4146c().size();
    }

    @NotNull
    /* renamed from: e */
    public Collection<V> m4144e() {
        return m4146c().values();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m4148a();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        return m4146c().equals(obj);
    }

    @Override // java.util.Map
    @Nullable
    public V get(Object obj) {
        return m4146c().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return m4146c().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return m4146c().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m4147b();
    }

    @Override // java.util.Map
    @Nullable
    public V put(K k, V v) {
        return m4146c().put(k, v);
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> from) {
        Intrinsics.m3923c(from, "from");
        m4146c().putAll(from);
    }

    @Override // java.util.Map
    @Nullable
    public V remove(Object obj) {
        return m4146c().remove(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m4145d();
    }

    @NotNull
    public String toString() {
        return m4146c().toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m4144e();
    }
}
