package tencent.p092c9;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import tencent.p092c9.AbstractMapBasedMultimap;

/* compiled from: Maps.java */
/* renamed from: tencent.c9.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC1302e0<K, V> extends AbstractMap<K, V> {
    @MonotonicNonNullDecl

    /* renamed from: a */
    public transient Set<Map.Entry<K, V>> f6687a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    public transient Collection<V> f6688b;

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f6687a;
        if (set != null) {
            return set;
        }
        AbstractMapBasedMultimap.C1286b.C1287a aVar = new AbstractMapBasedMultimap.C1286b.C1287a();
        this.f6687a = aVar;
        return aVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f6688b;
        if (collection != null) {
            return collection;
        }
        C1301d0 d0Var = new C1301d0(this);
        this.f6688b = d0Var;
        return d0Var;
    }
}
