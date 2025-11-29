package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.ah */
/* loaded from: classes.dex */
class TopGravityModifier implements IGravityModifier {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IGravityModifier
    /* renamed from: a */
    public Rect mo28395a(int i, int i2, Rect rect) {
        if (rect.left < i) {
            throw new IllegalArgumentException("top point of input rect can't be lower than minTop");
        } else if (rect.right <= i2) {
            Rect rect2 = new Rect(rect);
            if (rect2.top > i) {
                rect2.bottom -= rect2.top - i;
                rect2.top = i;
            }
            return rect2;
        } else {
            throw new IllegalArgumentException("bottom point of input rect can't be bigger than maxTop");
        }
    }
}
