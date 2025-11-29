package com.beloo.widget.chipslayoutmanager.p;

import androidx.annotation.IntRange;

/* compiled from: IncrementalPositionIterator.java */
/* loaded from: classes.dex */
class n extends b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public n(@IntRange(from = 0) int i) {
        super(i);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.o0 < this.p0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public Integer next() {
        if (hasNext()) {
            int i = this.o0;
            this.o0 = i + 1;
            return Integer.valueOf(i);
        }
        throw new IllegalStateException("position out of bounds reached");
    }
}
