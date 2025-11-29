package com.beloo.widget.chipslayoutmanager.p123a;

import android.graphics.Rect;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.a */
/* loaded from: classes.dex */
class BottomGravityModifier implements IGravityModifier {
    @Override // com.beloo.widget.chipslayoutmanager.p123a.IGravityModifier
    /* renamed from: a */
    public Rect mo32243a(int i, int i2, Rect rect) {
        if (rect.top < i) {
            throw new IllegalArgumentException("top point of input rect can't be lower than minTop");
        } else if (rect.bottom <= i2) {
            Rect rect2 = new Rect(rect);
            if (rect2.bottom < i2) {
                rect2.top += i2 - rect2.bottom;
                rect2.bottom = i2;
            }
            return rect2;
        } else {
            throw new IllegalArgumentException("bottom point of input rect can't be bigger than maxTop");
        }
    }
}
