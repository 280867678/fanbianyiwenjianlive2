package com.stx.xhb.xbanner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p006b.p028g.p038l.C1149v;
import p006b.p028g.p038l.C1150w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class XBannerViewPager extends ViewPager {

    /* renamed from: n0 */
    private boolean f25453n0 = true;

    /* renamed from: o0 */
    private AbstractC6318a f25454o0;

    /* renamed from: com.stx.xhb.xbanner.XBannerViewPager$a */
    /* loaded from: classes.dex */
    public interface AbstractC6318a {
        /* renamed from: b */
        void mo4841b(float f);
    }

    public XBannerViewPager(Context context) {
        super(context);
    }

    public XBannerViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private float getXVelocity() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("O");
            declaredField.setAccessible(true);
            VelocityTracker velocityTracker = (VelocityTracker) declaredField.get(this);
            Field declaredField2 = ViewPager.class.getDeclaredField("N");
            declaredField2.setAccessible(true);
            Field declaredField3 = ViewPager.class.getDeclaredField("Q");
            declaredField3.setAccessible(true);
            velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, declaredField3.getInt(this));
            return C1149v.m21602a(velocityTracker, declaredField2.getInt(this));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /* renamed from: T */
    public void m4843T(int i, boolean z) {
        try {
            Class cls = Boolean.TYPE;
            Method declaredMethod = ViewPager.class.getDeclaredMethod("O", Integer.TYPE, cls, cls);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, Integer.valueOf(i), Boolean.valueOf(z), Boolean.TRUE);
            C1150w.m21549d0(this);
        } catch (Exception unused) {
        }
    }

    /* renamed from: U */
    public void m4842U(boolean z, ViewPager.AbstractC0829k abstractC0829k) {
        boolean z2 = abstractC0829k != null;
        try {
            Field declaredField = ViewPager.class.getDeclaredField("h0");
            declaredField.setAccessible(true);
            boolean z3 = z2 != (((ViewPager.AbstractC0829k) declaredField.get(this)) != null);
            declaredField.set(this, abstractC0829k);
            Method declaredMethod = ViewPager.class.getDeclaredMethod("setChildrenDrawingOrderEnabledCompat", Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, Boolean.valueOf(z2));
            Field declaredField2 = ViewPager.class.getDeclaredField("j0");
            declaredField2.setAccessible(true);
            if (z2) {
                declaredField2.setInt(this, z ? 2 : 1);
            } else {
                declaredField2.setInt(this, 0);
            }
            if (!z3) {
                return;
            }
            Method declaredMethod2 = ViewPager.class.getDeclaredMethod("E", new Class[0]);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(this, new Object[0]);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f25453n0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f25453n0) {
            if (this.f25454o0 == null || !(motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
                return super.onTouchEvent(motionEvent);
            }
            this.f25454o0.mo4841b(getXVelocity());
            return false;
        }
        return false;
    }

    public void setAutoPlayDelegate(AbstractC6318a abstractC6318a) {
        this.f25454o0 = abstractC6318a;
    }

    public void setIsAllowUserScroll(boolean z) {
        this.f25453n0 = z;
    }

    public void setScrollDuration(int i) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("n");
            declaredField.setAccessible(true);
            declaredField.set(this, new C6324f(getContext(), i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
