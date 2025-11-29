package com.ms.banner.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class BannerViewPager extends ViewPager {
    private boolean scrollable = true;

    public BannerViewPager(Context context) {
        super(context);
    }

    public BannerViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        try {
            if (this.scrollable && super.onTouchEvent(motionEvent) != null) {
                z = true;
            }
            return z;
        } catch (MotionEvent motionEvent2) {
            motionEvent2.printStackTrace();
            return false;
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        try {
            if (this.scrollable && super.onInterceptTouchEvent(motionEvent) != null) {
                z = true;
            }
            return z;
        } catch (MotionEvent motionEvent2) {
            motionEvent2.printStackTrace();
            return false;
        }
    }

    public void setScrollable(boolean z) {
        this.scrollable = z;
    }
}
