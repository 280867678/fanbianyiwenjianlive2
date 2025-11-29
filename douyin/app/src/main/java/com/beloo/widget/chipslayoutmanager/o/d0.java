package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;

/* compiled from: RightGravityModifier.java */
/* loaded from: classes.dex */
class d0 implements o {
    @Override // com.beloo.widget.chipslayoutmanager.o.o
    public Rect a(int i, int i2, Rect rect) {
        Rect rect2 = new Rect(rect);
        int i3 = rect2.right;
        if (i3 < i2) {
            rect2.left += i2 - i3;
            rect2.right = i2;
        }
        return rect2;
    }
}
