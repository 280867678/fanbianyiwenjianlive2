package com.beloo.widget.chipslayoutmanager.p116a;

import android.graphics.Rect;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.c */
/* loaded from: classes.dex */
class CenterInColumnGravityModifier implements IGravityModifier {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IGravityModifier
    /* renamed from: a */
    public Rect mo28395a(int i, int i2, Rect rect) {
        Rect rect2 = new Rect(rect);
        int i3 = ((i2 - i) - (rect2.right - rect2.left)) / 2;
        rect2.left = i + i3;
        rect2.right = i2 - i3;
        return rect2;
    }
}
