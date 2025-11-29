package com.niming.weipa.widget;

import android.content.Context;
import android.support.v4.view.XViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class ControlViewPager extends XViewPager {
    private boolean o0 = true;
    private boolean p0 = true;
    private float q0;
    private float r0;

    public ControlViewPager(@NonNull Context context) {
        super(context);
    }

    @Override // android.support.v4.view.XViewPager
    protected boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            if (getCurrentItem() == 1) {
                if (!this.o0 && i < 0) {
                    return true;
                }
                if (!this.p0 && i > 0) {
                    return true;
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && childAt.getVisibility() == 0 && canScroll(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.support.v4.view.XViewPager, android.view.View
    public boolean canScrollHorizontally(int i) {
        return super.canScrollHorizontally(i);
    }

    @Override // android.support.v4.view.XViewPager
    protected int determineTargetPage(int i, float f, int i2, int i3) {
        int i4;
        if (Math.abs(i3) <= this.mFlingDistance || Math.abs(i2) <= this.mMinimumVelocity) {
            i4 = ((int) (f + (i >= this.mCurItem ? 0.4f : 0.6f))) + i;
        } else {
            i4 = i2 > 0 ? i : i + 1;
        }
        if (this.mItems.size() > 0) {
            ArrayList<XViewPager.ItemInfo> arrayList = this.mItems;
            i4 = Math.max(this.mItems.get(0).position, Math.min(i4, arrayList.get(arrayList.size() - 1).position));
        }
        return (this.o0 || i != 1) ? i4 : i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.support.v4.view.XViewPager
    protected boolean isGutterDrag(float f, float f2) {
        if (getCurrentItem() == 1) {
            if (!this.o0 && f2 < 0.0f && f > getWidth() - this.mGutterSize) {
                return false;
            }
            if (!this.p0 && f2 > 0.0f && f < this.mGutterSize) {
                return false;
            }
        }
        if (f >= this.mGutterSize || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.mGutterSize)) && f2 < 0.0f;
        }
        return true;
    }

    @Override // android.support.v4.view.XViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.o0 || this.p0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.support.v4.view.XViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o0 || this.p0) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.support.v4.view.XViewPager
    protected boolean performDrag(float f) {
        boolean z;
        boolean z2;
        float f2 = this.mLastMotionX - f;
        this.mLastMotionX = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.mFirstOffset * clientWidth;
        float f4 = this.mLastOffset * clientWidth;
        boolean z3 = false;
        XViewPager.ItemInfo itemInfo = this.mItems.get(0);
        ArrayList<XViewPager.ItemInfo> arrayList = this.mItems;
        XViewPager.ItemInfo itemInfo2 = arrayList.get(arrayList.size() - 1);
        if (itemInfo.position != 0) {
            f3 = itemInfo.offset * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (itemInfo2.position != this.mAdapter.a() - 1) {
            f4 = itemInfo2.offset * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (!this.o0 && scrollX > 0.0f) {
            scrollX = 0.0f;
        }
        if (scrollX < f3) {
            if (z) {
                this.mLeftEdge.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.mRightEdge.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.mLastMotionX += scrollX - i;
        scrollTo(i, getScrollY());
        pageScrolled(i);
        return z3;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }

    public void setCanLeftScroll(boolean z) {
        this.o0 = z;
    }

    public void setCanRightScroll(boolean z) {
        this.p0 = z;
    }

    @Override // android.support.v4.view.XViewPager
    public void setCurrentItem(int i, boolean z) {
        super.setCurrentItem(i, z);
    }

    @Override // android.support.v4.view.XViewPager
    public void setCurrentItem(int i) {
        if (this.o0 || this.p0) {
            super.setCurrentItem(i);
        } else {
            setCurrentItem(i, false);
        }
    }

    public ControlViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
