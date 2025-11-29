package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Predicate;
import java.util.Map;

@GwtCompatible
/* loaded from: classes2.dex */
public interface FilteredMultimap<K, V> extends Multimap<K, V> {
    /* renamed from: j */
    Predicate<? super Map.Entry<K, V>> mo18506j();

    /* renamed from: m */
    Multimap<K, V> mo18505m();
}
