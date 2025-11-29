package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.List;

@GwtCompatible
/* loaded from: classes2.dex */
public interface ListMultimap<K, V> extends Multimap<K, V> {
    @Override // 
    /* renamed from: b */
    List<V> mo17666b(Object obj);

    @Override // 
    List<V> get(K k);
}
