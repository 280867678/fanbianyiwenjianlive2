package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Map;

@GwtCompatible
/* loaded from: classes2.dex */
public interface MapDifference<K, V> {

    /* loaded from: classes2.dex */
    public interface ValueDifference<V> {
        /* renamed from: a */
        V mo17992a();

        /* renamed from: b */
        V mo17991b();
    }

    /* renamed from: a */
    Map<K, V> mo17998a();

    /* renamed from: b */
    Map<K, V> mo17997b();

    /* renamed from: c */
    Map<K, ValueDifference<V>> mo17996c();

    /* renamed from: d */
    Map<K, V> mo17995d();
}
