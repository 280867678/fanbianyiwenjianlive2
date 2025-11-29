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

    /* renamed from: g */
    private boolean f32724g = true;

    /* renamed from: h */
    private boolean f32725h = true;

    /* renamed from: i */
    private float f32726i;

    /* renamed from: j */
    private float f32727j;

    public BanSlideViewPager(@NonNull Context context) {
        super(context);
    }

    public BanSlideViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setScrollEnable(boolean z) {
        this.f32724g = z;
        this.f32725h = z;
    }

    public void setCanLeftScroll(boolean z) {
        this.f32724g = z;
    }

    public void setCanRightScroll(boolean z) {
        this.f32725h = z;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Log.d("nnnn", "=====dispatchTouchEvent:" + motionEvent.getAction() + "  " + motionEvent.getX());
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f32724g || !this.f32725h) {
            return false;
        }
        Log.d("nnnnn", "===onInterceptTouchEvent isCanLeftScroll: " + this.f32724g + " isCanRightScroll： " + this.f32725h);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f32724g && !this.f32725h) {
            return false;
        }
        Log.d("nnnnn", "===onTouchEvent isCanLeftScroll: " + this.f32724g + " isCanRightScroll： " + this.f32725h);
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager
    /* renamed from: a */
    public void mo6375a(int i, boolean z) {
        super.mo6375a(i, z);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        if (this.f32724g || this.f32725h) {
            super.setCurrentItem(i);
        } else {
            mo6375a(i, false);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    /* renamed from: a */
    protected boolean mo6374a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            Log.d("nnnnn", "===" + view.getClass().getSimpleName() + " checkV: " + z + " dx:" + i + " x:" + i2 + " y:" + i3);
            if (!this.f32724g && i < 0) {
                return true;
            }
            if (!this.f32725h && i > 0) {
                return true;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            int childCount = viewGroup.getChildCount() - 1;
            while (childCount >= 0) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 < childAt.getLeft()) {
                    i4 = childCount;
                } else if (i5 < childAt.getRight()) {
                    int i6 = i3 + scrollY;
                    if (i6 < childAt.getTop()) {
                        i4 = childCount;
                    } else if (i6 >= childAt.getBottom()) {
                        i4 = childCount;
                    } else if (childAt.getVisibility() == 0) {
                        i4 = childCount;
                        if (mo6374a(childAt, true, i, i5 - childAt.getLeft(), i6 - childAt.getTop())) {
                            return true;
                        }
                    } else {
                        i4 = childCount;
                    }
                } else {
                    i4 = childCount;
                }
                childCount = i4 - 1;
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean canScrollHorizontally(int i) {
        Log.d("nnnn", "====canScrollHorizontally direction:" + i);
        return super.canScrollHorizontally(i);
    }
}
