package com.slzhibo.library.ui.view.widget.bgabanner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class BGAViewPager extends ViewPager {
    private boolean mAllowUserScrollable = true;
    private AutoPlayDelegate mAutoPlayDelegate;

    public interface AutoPlayDelegate {
        void handleAutoPlayActionUpOrCancel(float f);

        void onTouchListener(MotionEvent motionEvent);
    }

    public BGAViewPager(Context context) {
        super(context);
    }

    public BGAViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setPageTransformer(boolean r8, androidx.viewpager.widget.ViewPager.PageTransformer r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = androidx.viewpager.widget.ViewPager.class;
        r1 = 0;
        r2 = 1;
        if (r9 == 0) goto L_0x0008;
    L_0x0006:
        r3 = 1;
        goto L_0x0009;
    L_0x0008:
        r3 = 0;
    L_0x0009:
        r4 = "mPageTransformer";	 Catch:{ Exception -> 0x0068 }
        r4 = r0.getDeclaredField(r4);	 Catch:{ Exception -> 0x0068 }
        r4.setAccessible(r2);	 Catch:{ Exception -> 0x0068 }
        r5 = r4.get(r7);	 Catch:{ Exception -> 0x0068 }
        r5 = (androidx.viewpager.widget.ViewPager.PageTransformer) r5;	 Catch:{ Exception -> 0x0068 }
        if (r5 == 0) goto L_0x001c;	 Catch:{ Exception -> 0x0068 }
    L_0x001a:
        r5 = 1;	 Catch:{ Exception -> 0x0068 }
        goto L_0x001d;	 Catch:{ Exception -> 0x0068 }
    L_0x001c:
        r5 = 0;	 Catch:{ Exception -> 0x0068 }
    L_0x001d:
        if (r3 == r5) goto L_0x0021;	 Catch:{ Exception -> 0x0068 }
    L_0x001f:
        r5 = 1;	 Catch:{ Exception -> 0x0068 }
        goto L_0x0022;	 Catch:{ Exception -> 0x0068 }
    L_0x0021:
        r5 = 0;	 Catch:{ Exception -> 0x0068 }
    L_0x0022:
        r4.set(r7, r9);	 Catch:{ Exception -> 0x0068 }
        r9 = "setChildrenDrawingOrderEnabledCompat";	 Catch:{ Exception -> 0x0068 }
        r4 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x0068 }
        r6 = java.lang.Boolean.TYPE;	 Catch:{ Exception -> 0x0068 }
        r4[r1] = r6;	 Catch:{ Exception -> 0x0068 }
        r9 = r0.getDeclaredMethod(r9, r4);	 Catch:{ Exception -> 0x0068 }
        r9.setAccessible(r2);	 Catch:{ Exception -> 0x0068 }
        r4 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0068 }
        r6 = java.lang.Boolean.valueOf(r3);	 Catch:{ Exception -> 0x0068 }
        r4[r1] = r6;	 Catch:{ Exception -> 0x0068 }
        r9.invoke(r7, r4);	 Catch:{ Exception -> 0x0068 }
        r9 = "mDrawingOrder";	 Catch:{ Exception -> 0x0068 }
        r9 = r0.getDeclaredField(r9);	 Catch:{ Exception -> 0x0068 }
        r9.setAccessible(r2);	 Catch:{ Exception -> 0x0068 }
        if (r3 == 0) goto L_0x0053;	 Catch:{ Exception -> 0x0068 }
    L_0x004a:
        if (r8 == 0) goto L_0x004e;	 Catch:{ Exception -> 0x0068 }
    L_0x004c:
        r8 = 2;	 Catch:{ Exception -> 0x0068 }
        goto L_0x004f;	 Catch:{ Exception -> 0x0068 }
    L_0x004e:
        r8 = 1;	 Catch:{ Exception -> 0x0068 }
    L_0x004f:
        r9.setInt(r7, r8);	 Catch:{ Exception -> 0x0068 }
        goto L_0x0056;	 Catch:{ Exception -> 0x0068 }
    L_0x0053:
        r9.setInt(r7, r1);	 Catch:{ Exception -> 0x0068 }
    L_0x0056:
        if (r5 == 0) goto L_0x0068;	 Catch:{ Exception -> 0x0068 }
    L_0x0058:
        r8 = "populate";	 Catch:{ Exception -> 0x0068 }
        r9 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x0068 }
        r8 = r0.getDeclaredMethod(r8, r9);	 Catch:{ Exception -> 0x0068 }
        r8.setAccessible(r2);	 Catch:{ Exception -> 0x0068 }
        r9 = new java.lang.Object[r1];	 Catch:{ Exception -> 0x0068 }
        r8.invoke(r7, r9);	 Catch:{ Exception -> 0x0068 }
    L_0x0068:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager.setPageTransformer(boolean, androidx.viewpager.widget.ViewPager$PageTransformer):void");
    }

    public void setPageChangeDuration(int i) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this, new BGABannerScroller(getContext(), i));
        } catch (int i2) {
            i2.printStackTrace();
        }
    }

    public void setBannerCurrentItemInternal(int i, boolean z) {
        try {
            Method declaredMethod = ViewPager.class.getDeclaredMethod("setCurrentItemInternal", new Class[]{Integer.TYPE, Boolean.TYPE, Boolean.TYPE});
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, new Object[]{Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(true)});
            ViewCompat.postInvalidateOnAnimation(this);
        } catch (int i2) {
            i2.printStackTrace();
        }
    }

    public void setAllowUserScrollable(boolean z) {
        this.mAllowUserScrollable = z;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (!this.mAllowUserScrollable || getAdapter() == null || getAdapter().getCount() <= 0) ? null : super.onInterceptTouchEvent(motionEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        AutoPlayDelegate autoPlayDelegate = this.mAutoPlayDelegate;
        if (autoPlayDelegate != null) {
            autoPlayDelegate.onTouchListener(motionEvent);
        }
        if (!this.mAllowUserScrollable || getAdapter() == null || getAdapter().getCount() <= 0) {
            return false;
        }
        if (this.mAutoPlayDelegate == null || (motionEvent.getAction() != 3 && motionEvent.getAction() != 1)) {
            return super.onTouchEvent(motionEvent);
        }
        this.mAutoPlayDelegate.handleAutoPlayActionUpOrCancel(getXVelocity());
        return false;
    }

    private float getXVelocity() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = androidx.viewpager.widget.ViewPager.class;
        r1 = "mVelocityTracker";	 Catch:{ Exception -> 0x0037 }
        r1 = r0.getDeclaredField(r1);	 Catch:{ Exception -> 0x0037 }
        r2 = 1;	 Catch:{ Exception -> 0x0037 }
        r1.setAccessible(r2);	 Catch:{ Exception -> 0x0037 }
        r1 = r1.get(r5);	 Catch:{ Exception -> 0x0037 }
        r1 = (android.view.VelocityTracker) r1;	 Catch:{ Exception -> 0x0037 }
        r3 = "mActivePointerId";	 Catch:{ Exception -> 0x0037 }
        r3 = r0.getDeclaredField(r3);	 Catch:{ Exception -> 0x0037 }
        r3.setAccessible(r2);	 Catch:{ Exception -> 0x0037 }
        r4 = "mMaximumVelocity";	 Catch:{ Exception -> 0x0037 }
        r0 = r0.getDeclaredField(r4);	 Catch:{ Exception -> 0x0037 }
        r0.setAccessible(r2);	 Catch:{ Exception -> 0x0037 }
        r0 = r0.getInt(r5);	 Catch:{ Exception -> 0x0037 }
        r2 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;	 Catch:{ Exception -> 0x0037 }
        r0 = (float) r0;	 Catch:{ Exception -> 0x0037 }
        r1.computeCurrentVelocity(r2, r0);	 Catch:{ Exception -> 0x0037 }
        r0 = r3.getInt(r5);	 Catch:{ Exception -> 0x0037 }
        r0 = androidx.core.view.VelocityTrackerCompat.getXVelocity(r1, r0);	 Catch:{ Exception -> 0x0037 }
        goto L_0x0038;
    L_0x0037:
        r0 = 0;
    L_0x0038:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager.getXVelocity():float");
    }

    public void setAutoPlayDelegate(AutoPlayDelegate autoPlayDelegate) {
        this.mAutoPlayDelegate = autoPlayDelegate;
    }
}
