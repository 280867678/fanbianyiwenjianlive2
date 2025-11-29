package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;

/* compiled from: TopGravityModifier.java */
/* loaded from: classes.dex */
class h0 implements o {
    @Override // com.beloo.widget.chipslayoutmanager.o.o
    public Rect a(int i, int i2, Rect rect) {
        if (rect.left < i) {
            throw new IllegalArgumentException("top point of input rect can't be lower than minTop");
        } else if (rect.right <= i2) {
            Rect rect2 = new Rect(rect);
            int i3 = rect2.top;
            if (i3 > i) {
                rect2.bottom -= i3 - i;
                rect2.top = i;
            }
            return rect2;
        } else {
            throw new IllegalArgumentException("bottom point of input rect can't be bigger than maxTop");
        }
    }
}
