package com.google.android.exoplayer2.util;

import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.ht */
/* loaded from: classes5.dex */
public abstract class AbstractC1475ht implements Iterator<Boolean> {
    public abstract boolean nextBoolean();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public final Boolean next() {
        return Boolean.valueOf(nextBoolean());
    }
}
