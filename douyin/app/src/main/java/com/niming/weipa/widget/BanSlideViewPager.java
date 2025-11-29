package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes2.dex */
public class BanSlideViewPager extends ViewPager {
    private boolean N1 = true;
    private boolean O1 = true;
    private float P1;
    private float Q1;

    public BanSlideViewPager(@NonNull Context context) {
        super(context);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void a(int i, boolean z) {
        super.a(i, z);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean canScrollHorizontally(int i) {
        Log.d("nnnn", "====canScrollHorizontally direction:" + i);
        return super.canScrollHorizontally(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Log.d("nnnn", "=====dispatchTouchEvent:" + motionEvent.getAction() + "  " + motionEvent.getX());
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.N1 || !this.O1) {
            return false;
        }
        Log.d("nnnnn", "===onInterceptTouchEvent isCanLeftScroll: " + this.N1 + " isCanRightScroll： " + this.O1);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.N1 && !this.O1) {
            return false;
        }
        Log.d("nnnnn", "===onTouchEvent isCanLeftScroll: " + this.N1 + " isCanRightScroll： " + this.O1);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }

    public void setCanLeftScroll(boolean z) {
        this.N1 = z;
    }

    public void setCanRightScroll(boolean z) {
        this.O1 = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        if (this.N1 || this.O1) {
            super.setCurrentItem(i);
        } else {
            a(i, false);
        }
    }

    public void setScrollEnable(boolean z) {
        this.N1 = z;
        this.O1 = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    protected boolean a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        int i5;
        if (view instanceof ViewGroup) {
            Log.d("nnnnn", "===" + view.getClass().getSimpleName() + " checkV: " + z + " dx:" + i + " x:" + i2 + " y:" + i3);
            if (!this.N1 && i < 0) {
                return true;
            }
            if (!this.O1 && i > 0) {
                return true;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            int childCount = viewGroup.getChildCount() - 1;
            while (childCount >= 0) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i2 + scrollX;
                if (i6 < childAt.getLeft() || i6 >= childAt.getRight() || (i5 = i3 + scrollY) < childAt.getTop() || i5 >= childAt.getBottom() || childAt.getVisibility() != 0) {
                    i4 = childCount;
                } else {
                    i4 = childCount;
                    if (a(childAt, true, i, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                        return true;
                    }
                }
                childCount = i4 - 1;
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public BanSlideViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
