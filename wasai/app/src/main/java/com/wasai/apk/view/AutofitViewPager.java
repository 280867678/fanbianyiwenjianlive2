package com.wasai.apk.view;

import android.content.Context;
import android.support.p025v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public class AutofitViewPager extends ViewPager {
    public AutofitViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        addOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: com.wasai.apk.view.AutofitViewPager.1
            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageSelected(int i) {
                AutofitViewPager.this.requestLayout();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View childAt = getChildAt(getCurrentItem());
        if (childAt != null) {
            childAt.measure(i, i2);
        }
        setMeasuredDimension(getMeasuredWidth(), m3659a(i2, childAt));
    }

    /* renamed from: a */
    private int m3659a(int i, View view) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
        return mode == Integer.MIN_VALUE ? Math.min(measuredHeight, size) : measuredHeight;
    }
}
