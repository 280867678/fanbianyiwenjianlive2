package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.AbstractMap;

@GwtCompatible
/* loaded from: classes.dex */
public final class RemovalNotification<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {

    /* renamed from: a */
    public final RemovalCause f24745a;

    public RemovalNotification(K k, V v, RemovalCause removalCause) {
        super(k, v);
        Preconditions.m19035a(removalCause);
        this.f24745a = removalCause;
    }

    /* renamed from: a */
    public static <K, V> RemovalNotification<K, V> m18764a(K k, V v, RemovalCause removalCause) {
        return new RemovalNotification<>(k, v, removalCause);
    }
}
