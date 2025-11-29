package com.google.android.exoplayer2.util;

import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.wt */
/* loaded from: classes5.dex */
public abstract class AbstractC2013wt implements Iterator<Integer> {
    public abstract int nextInt();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public final Integer next() {
        return Integer.valueOf(nextInt());
    }
}
