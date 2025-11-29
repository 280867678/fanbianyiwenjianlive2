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
    private boolean f29207g = true;

    /* renamed from: h */
    private boolean f29208h = true;

    /* renamed from: i */
    private float f29209i;

    /* renamed from: j */
    private float f29210j;

    public BanSlideViewPager(@NonNull Context context) {
        super(context);
    }

    public BanSlideViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setCanLeftScroll(boolean z) {
        this.f29207g = z;
    }

    public void setCanRightScroll(boolean z) {
        this.f29208h = z;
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
        if (!this.f29207g || !this.f29208h) {
            return false;
        }
        Log.d("nnnnn", "===onInterceptTouchEvent isCanLeftScroll: " + this.f29207g + " isCanRightScroll： " + this.f29208h);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f29207g && !this.f29208h) {
            return false;
        }
        Log.d("nnnnn", "===onTouchEvent isCanLeftScroll: " + this.f29207g + " isCanRightScroll： " + this.f29208h);
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager
    /* renamed from: a */
    public void mo6326a(int i, boolean z) {
        super.mo6326a(i, z);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        if (this.f29207g || this.f29208h) {
            super.setCurrentItem(i);
        } else {
            mo6326a(i, false);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    /* renamed from: a */
    protected boolean mo6325a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            Log.d("nnnnn", "===" + view.getClass().getSimpleName() + " checkV: " + z + " dx:" + i + " x:" + i2 + " y:" + i3);
            if (!this.f29207g && i < 0) {
                return true;
            }
            if (!this.f29208h && i > 0) {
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
                        if (mo6325a(childAt, true, i, i5 - childAt.getLeft(), i6 - childAt.getTop())) {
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
