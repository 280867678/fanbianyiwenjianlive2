package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public interface BiMap<K, V> extends Map<K, V> {
    /* renamed from: h */
    BiMap<V, K> mo17668h();

    @Override // com.google.common.collect.BiMap
    Set<V> values();
}
