package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public interface Table<R, C, V> {

    /* loaded from: classes2.dex */
    public interface Cell<R, C, V> {
        /* renamed from: b */
        R mo17657b();

        /* renamed from: c */
        C mo17656c();

        V getValue();
    }

    void clear();

    boolean containsValue(Object obj);

    boolean equals(Object obj);

    int hashCode();

    /* renamed from: n */
    Map<C, Map<R, V>> mo17648n();

    /* renamed from: o */
    Set<Cell<R, C, V>> mo17647o();

    /* renamed from: p */
    Map<R, Map<C, V>> mo17641p();

    int size();

    Collection<V> values();
}
