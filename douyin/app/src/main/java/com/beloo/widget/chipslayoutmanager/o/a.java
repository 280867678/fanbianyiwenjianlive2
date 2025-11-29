package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;

/* compiled from: BottomGravityModifier.java */
/* loaded from: classes.dex */
class a implements o {
    @Override // com.beloo.widget.chipslayoutmanager.o.o
    public Rect a(int i, int i2, Rect rect) {
        if (rect.top < i) {
            throw new IllegalArgumentException("top point of input rect can't be lower than minTop");
        } else if (rect.bottom <= i2) {
            Rect rect2 = new Rect(rect);
            int i3 = rect2.bottom;
            if (i3 < i2) {
                rect2.top += i2 - i3;
                rect2.bottom = i2;
            }
            return rect2;
        } else {
            throw new IllegalArgumentException("bottom point of input rect can't be bigger than maxTop");
        }
    }
}
