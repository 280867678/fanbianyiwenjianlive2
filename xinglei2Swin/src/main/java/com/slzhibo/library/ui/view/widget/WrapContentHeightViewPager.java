package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.LinearLayout.LayoutParams;
import androidx.viewpager.widget.ViewPager;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class WrapContentHeightViewPager extends ViewPager {
    private int currentIndex;
    private int height = null;
    private HashMap<Integer, View> mChildrenViews = new LinkedHashMap();

    public WrapContentHeightViewPager(Context context) {
        super(context);
    }

    public WrapContentHeightViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    protected void onMeasure(int i, int i2) {
        int size = this.mChildrenViews.size();
        int i3 = this.currentIndex;
        if (size > i3) {
            View view = (View) this.mChildrenViews.get(Integer.valueOf(i3));
            view.measure(i, MeasureSpec.makeMeasureSpec(0, 0));
            this.height = view.getMeasuredHeight();
        }
        if (this.mChildrenViews.size() != 0) {
            i2 = MeasureSpec.makeMeasureSpec(this.height, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public void resetHeight(int i) {
        this.currentIndex = i;
        if (this.mChildrenViews.size() > i) {
            i = (LayoutParams) getLayoutParams();
            if (i == null) {
                i = new LayoutParams(-1, this.height);
            } else {
                i.height = this.height;
            }
            setLayoutParams(i);
        }
    }

    public void setViewForPosition(View view, int i) {
        this.mChildrenViews.put(Integer.valueOf(i), view);
    }
}
