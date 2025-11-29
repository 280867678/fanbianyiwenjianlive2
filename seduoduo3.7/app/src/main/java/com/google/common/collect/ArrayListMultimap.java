package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ArrayListMultimap<K, V> extends ArrayListMultimapGwtSerializationDependencies<K, V> {
    @VisibleForTesting

    /* renamed from: g */
    public transient int f24813g;

    public ArrayListMultimap() {
        this(12, 3);
    }

    public ArrayListMultimap(int i, int i2) {
        super(Platform.m17838a(i));
        CollectPreconditions.m18684a(i2, "expectedValuesPerKey");
        this.f24813g = i2;
    }

    @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
    /* renamed from: h */
    public List<V> mo17631h() {
        return new ArrayList(this.f24813g);
    }
}
