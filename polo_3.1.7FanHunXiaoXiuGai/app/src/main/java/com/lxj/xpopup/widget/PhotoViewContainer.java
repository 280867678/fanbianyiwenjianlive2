package com.lxj.xpopup.widget;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.view.ViewCompat;
import android.support.p001v4.view.ViewPager;
import android.support.p001v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.lxj.xpopup.photoview.PhotoView;
import p067e.p273q.p276c.p279d.OnDragChangeListener;
import p067e.p273q.p276c.p280e.PhotoViewAttacher;

/* loaded from: classes.dex */
public class PhotoViewContainer extends FrameLayout {

    /* renamed from: b */
    public ViewDragHelper f4211b;

    /* renamed from: c */
    public ViewPager f4212c;

    /* renamed from: d */
    public int f4213d;

    /* renamed from: e */
    public int f4214e;

    /* renamed from: f */
    public OnDragChangeListener f4215f;

    /* renamed from: g */
    public boolean f4216g;

    /* renamed from: h */
    public boolean f4217h;

    /* renamed from: i */
    public float f4218i;

    /* renamed from: j */
    public float f4219j;

    /* renamed from: k */
    public ViewDragHelper.Callback f4220k;

    /* renamed from: com.lxj.xpopup.widget.PhotoViewContainer$a */
    /* loaded from: classes.dex */
    public class C1767a extends ViewDragHelper.Callback {
        public C1767a() {
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(@NonNull View view, int i, int i2) {
            int top = PhotoViewContainer.this.f4212c.getTop() + (i2 / 2);
            return top >= 0 ? Math.min(top, PhotoViewContainer.this.f4214e) : -Math.min(-top, PhotoViewContainer.this.f4214e);
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(@NonNull View view) {
            return 1;
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
            super.onViewPositionChanged(view, i, i2, i3, i4);
            ViewPager viewPager = PhotoViewContainer.this.f4212c;
            if (view != viewPager) {
                viewPager.offsetTopAndBottom(i4);
            }
            float abs = (Math.abs(i2) * 1.0f) / PhotoViewContainer.this.f4214e;
            float f = 1.0f - (0.2f * abs);
            PhotoViewContainer.this.f4212c.setScaleX(f);
            PhotoViewContainer.this.f4212c.setScaleY(f);
            view.setScaleX(f);
            view.setScaleY(f);
            if (PhotoViewContainer.this.f4215f != null) {
                PhotoViewContainer.this.f4215f.mo4873a(i4, f, abs);
            }
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public void onViewReleased(@NonNull View view, float f, float f2) {
            super.onViewReleased(view, f, f2);
            if (Math.abs(view.getTop()) <= PhotoViewContainer.this.f4213d) {
                PhotoViewContainer.this.f4211b.smoothSlideViewTo(PhotoViewContainer.this.f4212c, 0, 0);
                PhotoViewContainer.this.f4211b.smoothSlideViewTo(view, 0, 0);
                ViewCompat.postInvalidateOnAnimation(PhotoViewContainer.this);
            } else if (PhotoViewContainer.this.f4215f != null) {
                PhotoViewContainer.this.f4215f.mo4874a();
            }
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(@NonNull View view, int i) {
            return !PhotoViewContainer.this.f4216g;
        }
    }

    public PhotoViewContainer(@NonNull Context context) {
        this(context, null);
    }

    private PhotoView getCurrentPhotoView() {
        ViewPager viewPager = this.f4212c;
        return (PhotoView) viewPager.getChildAt(viewPager.getCurrentItem());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f4211b.continueSettling(false)) {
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
            float r3 = r5.f4218i
            float r0 = r0 - r3
            float r3 = r6.getY()
            float r4 = r5.f4219j
            float r3 = r3 - r4
            android.support.v4.view.ViewPager r4 = r5.f4212c
            r4.dispatchTouchEvent(r6)
            float r3 = java.lang.Math.abs(r3)
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0031
            r1 = 1
        L_0x0031:
            r5.f4217h = r1
            float r0 = r6.getX()
            r5.f4218i = r0
            float r0 = r6.getY()
            r5.f4219j = r0
            goto L_0x0054
        L_0x0040:
            r0 = 0
            r5.f4218i = r0
            r5.f4219j = r0
            r5.f4217h = r1
            goto L_0x0054
        L_0x0048:
            float r0 = r6.getX()
            r5.f4218i = r0
            float r0 = r6.getY()
            r5.f4219j = r0
        L_0x0054:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PhotoViewContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4216g = false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f4212c = (ViewPager) getChildAt(0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean shouldInterceptTouchEvent = this.f4211b.shouldInterceptTouchEvent(motionEvent);
        if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2) {
            return false;
        }
        if (!m18583b() || !this.f4217h) {
            return shouldInterceptTouchEvent && this.f4217h;
        }
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f4214e = getHeight() / 3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        try {
            this.f4211b.processTouchEvent(motionEvent);
        } catch (Exception unused) {
        }
        return true;
    }

    public void setOnDragChangeListener(OnDragChangeListener dVar) {
        this.f4215f = dVar;
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m18586a() {
        this.f4213d = m18585a(this.f4213d);
        this.f4211b = ViewDragHelper.create(this, this.f4220k);
        setBackgroundColor(0);
    }

    /* renamed from: b */
    public final boolean m18583b() {
        PhotoView currentPhotoView = getCurrentPhotoView();
        if (currentPhotoView != null) {
            PhotoViewAttacher kVar = currentPhotoView.f4183b;
            if (kVar.f17291D || kVar.f17292E) {
                return true;
            }
        }
        return false;
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4213d = 80;
        this.f4216g = false;
        this.f4217h = false;
        this.f4220k = new C1767a();
        m18586a();
    }

    /* renamed from: a */
    public int m18585a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
