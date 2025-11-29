package com.stx.xhb.xbanner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p006b.p028g.p038l.C1157v;
import p006b.p028g.p038l.C1158w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class XBannerViewPager extends ViewPager {

    /* renamed from: a */
    private boolean f26211a = true;

    /* renamed from: b */
    private AbstractC6660a f26212b;

    /* renamed from: com.stx.xhb.xbanner.XBannerViewPager$a */
    /* loaded from: classes.dex */
    public interface AbstractC6660a {
        /* renamed from: a */
        void mo4970a(float f);
    }

    public XBannerViewPager(Context context) {
        super(context);
    }

    public XBannerViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private float getXVelocity() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mVelocityTracker");
            declaredField.setAccessible(true);
            VelocityTracker velocityTracker = (VelocityTracker) declaredField.get(this);
            Field declaredField2 = ViewPager.class.getDeclaredField("mActivePointerId");
            declaredField2.setAccessible(true);
            Field declaredField3 = ViewPager.class.getDeclaredField("mMaximumVelocity");
            declaredField3.setAccessible(true);
            velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, declaredField3.getInt(this));
            return C1157v.m22647a(velocityTracker, declaredField2.getInt(this));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f26211a && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f26211a) {
            if (this.f26212b == null || !(motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
                return super.onTouchEvent(motionEvent);
            }
            this.f26212b.mo4970a(getXVelocity());
            return false;
        }
        return false;
    }

    public void setAutoPlayDelegate(AbstractC6660a abstractC6660a) {
        this.f26212b = abstractC6660a;
    }

    public void setBannerCurrentItemInternal(int i, boolean z) {
        try {
            Class cls = Boolean.TYPE;
            Method declaredMethod = ViewPager.class.getDeclaredMethod("setCurrentItemInternal", Integer.TYPE, cls, cls);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, Integer.valueOf(i), Boolean.valueOf(z), Boolean.TRUE);
            C1158w.m22594d0(this);
        } catch (Exception unused) {
        }
    }

    public void setIsAllowUserScroll(boolean z) {
        this.f26211a = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setPageTransformer(boolean z, ViewPager.AbstractC0836k abstractC0836k) {
        boolean z2 = abstractC0836k != null;
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mPageTransformer");
            declaredField.setAccessible(true);
            boolean z3 = z2 != (((ViewPager.AbstractC0836k) declaredField.get(this)) != null);
            declaredField.set(this, abstractC0836k);
            Method declaredMethod = ViewPager.class.getDeclaredMethod("setChildrenDrawingOrderEnabledCompat", Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, Boolean.valueOf(z2));
            Field declaredField2 = ViewPager.class.getDeclaredField("mDrawingOrder");
            declaredField2.setAccessible(true);
            if (z2) {
                declaredField2.setInt(this, z ? 2 : 1);
            } else {
                declaredField2.setInt(this, 0);
            }
            if (!z3) {
                return;
            }
            Method declaredMethod2 = ViewPager.class.getDeclaredMethod("populate", new Class[0]);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(this, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public void setScrollDuration(int i) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this, new C6666f(getContext(), i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
