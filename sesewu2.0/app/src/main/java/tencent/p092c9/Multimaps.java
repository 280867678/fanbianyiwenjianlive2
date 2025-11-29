package tencent.p092c9;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import tencent.p060b9.Supplier;
import tencent.p092c9.AbstractMapBasedMultimap;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.h0 */
/* loaded from: classes.dex */
public class Multimaps<K, V> extends AbstractListMultimap<K, V> {
    private static final long serialVersionUID = 0;

    /* renamed from: f */
    public transient Supplier<? extends List<V>> f6692f;

    public Multimaps(Map<K, Collection<V>> map, Supplier<? extends List<V>> jVar) {
        super(map);
        Objects.requireNonNull(jVar);
        this.f6692f = jVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.f6692f = (Supplier) objectInputStream.readObject();
        Map<K, Collection<V>> map = (Map) objectInputStream.readObject();
        this.f6668d = map;
        this.f6669e = 0;
        for (Collection<V> collection : map.values()) {
            AnimatorSetCompat.m2346e(!collection.isEmpty());
            this.f6669e = collection.size() + this.f6669e;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f6692f);
        objectOutputStream.writeObject(this.f6668d);
    }

    @Override // tencent.p092c9.AbstractMultimap
    /* renamed from: c */
    public Map<K, Collection<V>> mo9399c() {
        Map<K, Collection<V>> map = this.f6668d;
        if (map instanceof NavigableMap) {
            return new AbstractMapBasedMultimap.C1292e((NavigableMap) this.f6668d);
        }
        if (map instanceof SortedMap) {
            return new AbstractMapBasedMultimap.C1295h((SortedMap) this.f6668d);
        }
        return new AbstractMapBasedMultimap.C1286b(this.f6668d);
    }

    @Override // tencent.p092c9.AbstractMultimap
    /* renamed from: d */
    public Set<K> mo9398d() {
        Map<K, Collection<V>> map = this.f6668d;
        if (map instanceof NavigableMap) {
            return new AbstractMapBasedMultimap.C1293f((NavigableMap) this.f6668d);
        }
        if (map instanceof SortedMap) {
            return new AbstractMapBasedMultimap.C1296i((SortedMap) this.f6668d);
        }
        return new AbstractMapBasedMultimap.C1290d(this.f6668d);
    }

    @Override // tencent.p092c9.AbstractMapBasedMultimap
    /* renamed from: h */
    public Collection mo9453h() {
        return this.f6692f.get();
    }
}
