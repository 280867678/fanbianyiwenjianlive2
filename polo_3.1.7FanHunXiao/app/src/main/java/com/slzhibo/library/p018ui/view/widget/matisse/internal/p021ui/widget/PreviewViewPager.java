package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget;

import android.content.Context;
import android.support.p001v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.p018ui.view.widget.imagezoom.ImageViewTouch;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.PreviewViewPager */
/* loaded from: classes2.dex */
public class PreviewViewPager extends ViewPager {
    public PreviewViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.p001v4.view.ViewPager
    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (view instanceof ImageViewTouch) {
            return ((ImageViewTouch) view).m13896a(i) || super.canScroll(view, z, i, i2, i3);
        }
        return super.canScroll(view, z, i, i2, i3);
    }
}
