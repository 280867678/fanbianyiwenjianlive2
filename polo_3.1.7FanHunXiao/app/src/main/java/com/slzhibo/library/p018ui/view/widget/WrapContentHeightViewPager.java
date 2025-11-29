package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.support.p001v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* renamed from: com.slzhibo.library.ui.view.widget.WrapContentHeightViewPager */
/* loaded from: classes2.dex */
public class WrapContentHeightViewPager extends ViewPager {

    /* renamed from: b */
    public int f8284b;

    /* renamed from: c */
    public int f8285c = 0;

    /* renamed from: d */
    public HashMap<Integer, View> f8286d = new LinkedHashMap();

    public WrapContentHeightViewPager(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m14241a(int i) {
        this.f8284b = i;
        if (this.f8286d.size() > i) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, this.f8285c);
            } else {
                layoutParams.height = this.f8285c;
            }
            setLayoutParams(layoutParams);
        }
    }

    @Override // android.support.p001v4.view.ViewPager, android.view.View
    public void onMeasure(int i, int i2) {
        int size = this.f8286d.size();
        int i3 = this.f8284b;
        if (size > i3) {
            View view = this.f8286d.get(Integer.valueOf(i3));
            view.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
            this.f8285c = view.getMeasuredHeight();
        }
        if (this.f8286d.size() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.f8285c, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        }
        super.onMeasure(i, i2);
    }

    public void setViewForPosition(View view, int i) {
        this.f8286d.put(Integer.valueOf(i), view);
    }

    public WrapContentHeightViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
