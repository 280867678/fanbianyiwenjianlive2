package com.beloo.widget.chipslayoutmanager.p;

import androidx.annotation.IntRange;
import java.util.Iterator;

/* compiled from: AbstractPositionIterator.java */
/* loaded from: classes.dex */
public abstract class b implements Iterator<Integer> {
    int o0;
    int p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(@IntRange(from = 0) int i) {
        if (i >= 0) {
            this.p0 = i;
            return;
        }
        throw new IllegalArgumentException("item count couldn't be negative");
    }

    public void a(@IntRange(from = 0) int i) {
        if (i >= this.p0) {
            throw new IllegalArgumentException("you can't move above of maxItemCount");
        } else if (i >= 0) {
            this.o0 = i;
        } else {
            throw new IllegalArgumentException("can't move to negative position");
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("removing not supported in position iterator");
    }
}
