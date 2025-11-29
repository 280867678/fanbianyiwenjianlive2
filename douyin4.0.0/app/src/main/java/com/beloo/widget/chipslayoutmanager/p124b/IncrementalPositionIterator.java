package com.beloo.widget.chipslayoutmanager.p124b;

import androidx.annotation.IntRange;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.n */
/* loaded from: classes.dex */
class IncrementalPositionIterator extends AbstractPositionIterator {
    /* JADX INFO: Access modifiers changed from: package-private */
    public IncrementalPositionIterator(@IntRange(from = 0) int i) {
        super(i);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f11824a < this.f11825b;
    }

    /* renamed from: a */
    public Integer next() {
        if (hasNext()) {
            int i = this.f11824a;
            this.f11824a = i + 1;
            return Integer.valueOf(i);
        }
        throw new IllegalStateException("position out of bounds reached");
    }
}
