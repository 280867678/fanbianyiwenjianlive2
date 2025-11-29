package com.lxj.xpopup.widget;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.ViewPager;
import android.support.v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.lxj.xpopup.photoview.PhotoView;
import e.q.c.d.d;
import e.q.c.e.k;

/* loaded from: classes.dex */
public class PhotoViewContainer extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public ViewDragHelper f2919b;

    /* renamed from: c  reason: collision with root package name */
    public ViewPager f2920c;

    /* renamed from: d  reason: collision with root package name */
    public int f2921d;

    /* renamed from: e  reason: collision with root package name */
    public int f2922e;

    /* renamed from: f  reason: collision with root package name */
    public d f2923f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2924g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2925h;

    /* renamed from: i  reason: collision with root package name */
    public float f2926i;
    public float j;
    public ViewDragHelper.Callback k;

    /* loaded from: classes.dex */
    public class a extends ViewDragHelper.Callback {
        public a() {
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(@NonNull View view, int i2, int i3) {
            int top = PhotoViewContainer.this.f2920c.getTop() + (i3 / 2);
            return top >= 0 ? Math.min(top, PhotoViewContainer.this.f2922e) : -Math.min(-top, PhotoViewContainer.this.f2922e);
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(@NonNull View view) {
            return 1;
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(@NonNull View view, int i2, int i3, int i4, int i5) {
            super.onViewPositionChanged(view, i2, i3, i4, i5);
            ViewPager viewPager = PhotoViewContainer.this.f2920c;
            if (view != viewPager) {
                viewPager.offsetTopAndBottom(i5);
            }
            float abs = (Math.abs(i3) * 1.0f) / PhotoViewContainer.this.f2922e;
            float f2 = 1.0f - (0.2f * abs);
            PhotoViewContainer.this.f2920c.setScaleX(f2);
            PhotoViewContainer.this.f2920c.setScaleY(f2);
            view.setScaleX(f2);
            view.setScaleY(f2);
            if (PhotoViewContainer.this.f2923f != null) {
                PhotoViewContainer.this.f2923f.a(i5, f2, abs);
            }
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewReleased(@NonNull View view, float f2, float f3) {
            super.onViewReleased(view, f2, f3);
            if (Math.abs(view.getTop()) <= PhotoViewContainer.this.f2921d) {
                PhotoViewContainer.this.f2919b.smoothSlideViewTo(PhotoViewContainer.this.f2920c, 0, 0);
                PhotoViewContainer.this.f2919b.smoothSlideViewTo(view, 0, 0);
                ViewCompat.postInvalidateOnAnimation(PhotoViewContainer.this);
            } else if (PhotoViewContainer.this.f2923f != null) {
                PhotoViewContainer.this.f2923f.a();
            }
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(@NonNull View view, int i2) {
            return !PhotoViewContainer.this.f2924g;
        }
    }

    public PhotoViewContainer(@NonNull Context context) {
        this(context, null);
    }

    private PhotoView getCurrentPhotoView() {
        ViewPager viewPager = this.f2920c;
        return (PhotoView) viewPager.getChildAt(viewPager.getCurrentItem());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f2919b.continueSettling(false)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
        if (r0 != 3) goto L_0x0054;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getAction()
            if (r0 == 0) goto L_0x0048
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0040
            r3 = 2
            if (r0 == r3) goto L_0x0011
            r2 = 3
            if (r0 == r2) goto L_0x0040
            goto L_0x0054
        L_0x0011:
            float r0 = r6.getX()
            float r3 = r5.f2926i
            float r0 = r0 - r3
            float r3 = r6.getY()
            float r4 = r5.j
            float r3 = r3 - r4
            android.support.v4.view.ViewPager r4 = r5.f2920c
            r4.dispatchTouchEvent(r6)
            float r3 = java.lang.Math.abs(r3)
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0031
            r1 = 1
        L_0x0031:
            r5.f2925h = r1
            float r0 = r6.getX()
            r5.f2926i = r0
            float r0 = r6.getY()
            r5.j = r0
            goto L_0x0054
        L_0x0040:
            r0 = 0
            r5.f2926i = r0
            r5.j = r0
            r5.f2925h = r1
            goto L_0x0054
        L_0x0048:
            float r0 = r6.getX()
            r5.f2926i = r0
            float r0 = r6.getY()
            r5.j = r0
        L_0x0054:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PhotoViewContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2924g = false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f2920c = (ViewPager) getChildAt(0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean shouldInterceptTouchEvent = this.f2919b.shouldInterceptTouchEvent(motionEvent);
        if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2) {
            return false;
        }
        if (!b() || !this.f2925h) {
            return shouldInterceptTouchEvent && this.f2925h;
        }
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f2922e = getHeight() / 3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        try {
            this.f2919b.processTouchEvent(motionEvent);
        } catch (Exception unused) {
        }
        return true;
    }

    public void setOnDragChangeListener(d dVar) {
        this.f2923f = dVar;
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        this.f2921d = a(this.f2921d);
        this.f2919b = ViewDragHelper.create(this, this.k);
        setBackgroundColor(0);
    }

    public final boolean b() {
        PhotoView currentPhotoView = getCurrentPhotoView();
        if (currentPhotoView != null) {
            k kVar = currentPhotoView.f2896b;
            if (kVar.D || kVar.E) {
                return true;
            }
        }
        return false;
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2921d = 80;
        this.f2924g = false;
        this.f2925h = false;
        this.k = new a();
        a();
    }

    public int a(float f2) {
        return (int) ((f2 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
