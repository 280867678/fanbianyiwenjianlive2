package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ForwardingObject;

@GwtIncompatible
/* loaded from: classes.dex */
public abstract class ForwardingCache<K, V> extends ForwardingObject implements Cache<K, V> {

    /* loaded from: classes.dex */
    public static abstract class SimpleForwardingCache<K, V> extends ForwardingCache<K, V> {

        /* renamed from: a */
        public final Cache<K, V> f24613a;

        @Override // com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public final Cache<K, V> mo16793q() {
            return this.f24613a;
        }
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Cache<K, V> mo16793q();
}
