package com.fanchen.imovie.view;

import android.view.View;
import android.widget.ScrollView;

/* loaded from: classes.dex */
public class ContextMenuTitleView extends ScrollView {

    /* renamed from: a */
    public int f12890a;

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.f12890a, Integer.MIN_VALUE));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
