package tencent.p092c9;

import java.util.Collection;
import java.util.Map;

/* renamed from: tencent.c9.f0 */
/* loaded from: classes.dex */
public interface Multimap<K, V> {
    /* renamed from: a */
    Map<K, Collection<V>> mo9401a();

    void clear();

    int size();
}
