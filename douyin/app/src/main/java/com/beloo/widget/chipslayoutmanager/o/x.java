package com.beloo.widget.chipslayoutmanager.o;

import android.graphics.Rect;

/* compiled from: LeftGravityModifier.java */
/* loaded from: classes.dex */
class x implements o {
    @Override // com.beloo.widget.chipslayoutmanager.o.o
    public Rect a(int i, int i2, Rect rect) {
        Rect rect2 = new Rect(rect);
        int i3 = rect2.left;
        if (i3 > i) {
            rect2.right -= i3 - i;
            rect2.left = i;
        }
        return rect2;
    }
}
