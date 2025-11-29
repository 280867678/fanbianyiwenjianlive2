package tencent.p092c9;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p092c9.AbstractMapBasedMultimap;

/* renamed from: tencent.c9.c */
/* loaded from: classes.dex */
public abstract class AbstractListMultimap<K, V> extends AbstractMapBasedMultimap<K, V> implements Object<K, V> {
    private static final long serialVersionUID = 6588350623831699109L;

    public AbstractListMultimap(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // tencent.p092c9.AbstractMultimap, tencent.p092c9.Multimap
    /* renamed from: a */
    public Map<K, Collection<V>> mo9401a() {
        Map<K, Collection<V>> map = this.f6691c;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> c = mo9399c();
        this.f6691c = c;
        return c;
    }

    @Override // tencent.p092c9.AbstractMultimap, java.lang.Object
    public boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // tencent.p092c9.AbstractMapBasedMultimap
    /* renamed from: i */
    public Collection<V> mo9471i(K k, Collection<V> collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new AbstractMapBasedMultimap.C1294g(this, k, list, null) : new AbstractMapBasedMultimap.C1299k(k, list, null);
    }
}
