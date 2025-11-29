package com.beloo.widget.chipslayoutmanager.p124b;

import androidx.annotation.IntRange;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b */
/* loaded from: classes.dex */
public abstract class AbstractPositionIterator implements Iterator<Integer> {

    /* renamed from: a */
    int f11824a;

    /* renamed from: b */
    int f11825b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractPositionIterator(@IntRange(from = 0) int i) {
        if (i >= 0) {
            this.f11825b = i;
            return;
        }
        throw new IllegalArgumentException("item count couldn't be negative");
    }

    /* renamed from: a */
    public void m32175a(@IntRange(from = 0) int i) {
        if (i >= this.f11825b) {
            throw new IllegalArgumentException("you can't move above of maxItemCount");
        } else if (i >= 0) {
            this.f11824a = i;
        } else {
            throw new IllegalArgumentException("can't move to negative position");
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("removing not supported in position iterator");
    }
}
