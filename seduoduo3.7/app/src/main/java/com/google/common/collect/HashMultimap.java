package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.util.Set;

/* loaded from: classes2.dex */
public final class HashMultimap<K, V> extends HashMultimapGwtSerializationDependencies<K, V> {
    @VisibleForTesting

    /* renamed from: g */
    public transient int f24994g;

    public HashMultimap() {
        this(12, 2);
    }

    public HashMultimap(int i, int i2) {
        super(Platform.m17838a(i));
        this.f24994g = 2;
        Preconditions.m19032a(i2 >= 0);
        this.f24994g = i2;
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    /* renamed from: h */
    public Set<V> mo17631h() {
        return Platform.m17833b(this.f24994g);
    }
}
