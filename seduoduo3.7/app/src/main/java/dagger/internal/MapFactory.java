package dagger.internal;

import dagger.internal.AbstractMapFactory;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class MapFactory<K, V> extends AbstractMapFactory<K, V, V> {

    /* renamed from: b */
    public static final Provider<Map<Object, Object>> f35109b = InstanceFactory.m6128a(Collections.emptyMap());

    /* loaded from: classes2.dex */
    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, V> {
    }

    @Override // javax.inject.Provider
    public Map<K, V> get() {
        LinkedHashMap c = DaggerCollections.m6132c(m6135a().size());
        for (Map.Entry<K, Provider<V>> entry : m6135a().entrySet()) {
            c.put(entry.getKey(), entry.getValue().get());
        }
        return Collections.unmodifiableMap(c);
    }
}
