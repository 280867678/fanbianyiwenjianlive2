package com.beloo.widget.chipslayoutmanager.p117b;

import androidx.annotation.IntRange;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b */
/* loaded from: classes.dex */
public abstract class AbstractPositionIterator implements Iterator<Integer> {

    /* renamed from: a */
    int f10294a;

    /* renamed from: b */
    int f10295b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractPositionIterator(@IntRange(from = 0) int i) {
        if (i >= 0) {
            this.f10295b = i;
            return;
        }
        throw new IllegalArgumentException("item count couldn't be negative");
    }

    /* renamed from: a */
    public void m28327a(@IntRange(from = 0) int i) {
        if (i >= this.f10295b) {
            throw new IllegalArgumentException("you can't move above of maxItemCount");
        } else if (i >= 0) {
            this.f10294a = i;
        } else {
            throw new IllegalArgumentException("can't move to negative position");
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("removing not supported in position iterator");
    }
}
