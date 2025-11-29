package com.beloo.widget.chipslayoutmanager.p123a;

import android.graphics.Rect;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.x */
/* loaded from: classes.dex */
class LeftGravityModifier implements IGravityModifier {
    @Override // com.beloo.widget.chipslayoutmanager.p123a.IGravityModifier
    /* renamed from: a */
    public Rect mo32243a(int i, int i2, Rect rect) {
        Rect rect2 = new Rect(rect);
        if (rect2.left > i) {
            rect2.right -= rect2.left - i;
            rect2.left = i;
        }
        return rect2;
    }
}
