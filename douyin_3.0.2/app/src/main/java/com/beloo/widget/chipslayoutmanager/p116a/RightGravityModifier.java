package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.ad */
/* loaded from: classes.dex */
class RightGravityModifier implements IGravityModifier {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IGravityModifier
    /* renamed from: a */
    public Rect mo28395a(int i, int i2, Rect rect) {
        Rect rect2 = new Rect(rect);
        if (rect2.right < i2) {
            rect2.left += i2 - rect2.right;
            rect2.right = i2;
        }
        return rect2;
    }
}
