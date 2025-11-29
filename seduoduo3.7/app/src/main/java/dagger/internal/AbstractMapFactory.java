package dagger.internal;

import java.util.Map;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {

    /* renamed from: a */
    public final Map<K, Provider<V>> f35102a;

    /* loaded from: classes2.dex */
    public static abstract class Builder<K, V, V2> {
    }

    /* renamed from: a */
    public final Map<K, Provider<V>> m6135a() {
        return this.f35102a;
    }
}
