package tencent.p092c9;

import com.google.j2objc.annotations.Weak;
import java.util.Map;
import java.util.Objects;

/* compiled from: Maps.java */
/* renamed from: tencent.c9.c0 */
/* loaded from: classes.dex */
public class C1284c0<K, V> extends AbstractC1333v0<K> {
    @Weak

    /* renamed from: a */
    public final Map<K, V> f6667a;

    public C1284c0(Map<K, V> map) {
        Objects.requireNonNull(map);
        this.f6667a = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f6667a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f6667a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f6667a.size();
    }
}
