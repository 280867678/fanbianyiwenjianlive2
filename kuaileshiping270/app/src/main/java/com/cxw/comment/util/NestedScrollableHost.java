package com.cxw.comment.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class NestedScrollableHost extends FrameLayout {
    public int OooO0Oo;
    public float OooO0o;
    public float OooO0o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollableHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1907tw.OooO0o0(context, "context");
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        C1907tw.OooO0Oo(viewConfiguration, "ViewConfiguration.get(context)");
        this.OooO0Oo = viewConfiguration.getScaledTouchSlop();
    }

    private final View getChild() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    private final ViewPager2 getParentViewPager() {
        ViewParent parent = getParent();
        ViewPager2 viewPager2 = null;
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        while (view != null && !(view instanceof ViewPager2)) {
            ViewParent parent2 = view.getParent();
            if (!(parent2 instanceof View)) {
                parent2 = null;
            }
            view = (View) parent2;
        }
        if (view instanceof ViewPager2) {
            viewPager2 = view;
        }
        return viewPager2;
    }

    public final boolean OooO00o(int i, float f) {
        int i2 = -((int) Math.signum(f));
        if (i == 0) {
            View child = getChild();
            if (child != null) {
                return child.canScrollHorizontally(i2);
            }
            return false;
        } else if (i == 1) {
            View child2 = getChild();
            if (child2 != null) {
                return child2.canScrollVertically(i2);
            }
            return false;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final void OooO0O0(MotionEvent motionEvent) {
        ViewPager2 parentViewPager = getParentViewPager();
        if (parentViewPager != null) {
            int orientation = parentViewPager.getOrientation();
            float f = 1.0f;
            if (!OooO00o(orientation, -1.0f) && !OooO00o(orientation, 1.0f)) {
                return;
            }
            if (motionEvent.getAction() == 0) {
                this.OooO0o0 = motionEvent.getX();
                this.OooO0o = motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (motionEvent.getAction() == 2) {
                float x = motionEvent.getX() - this.OooO0o0;
                float y = motionEvent.getY() - this.OooO0o;
                boolean z = orientation == 0;
                float abs = Math.abs(x) * (z ? 0.5f : 1.0f);
                float abs2 = Math.abs(y);
                if (!z) {
                    f = 0.5f;
                }
                float f2 = abs2 * f;
                int i = this.OooO0Oo;
                if (abs > i || f2 > i) {
                    if (z == (f2 > abs)) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        return;
                    }
                    if (!z) {
                        x = y;
                    }
                    if (OooO00o(orientation, x)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C1907tw.OooO0o0(motionEvent, "e");
        OooO0O0(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
