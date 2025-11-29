package com.lxj.xpopup.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.customview.a.c;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.d.d;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.photoview.k;

/* loaded from: classes2.dex */
public class PhotoViewContainer extends FrameLayout {
    private static final String z0 = "PhotoViewContainer";
    private c o0;
    public ViewPager p0;
    private int q0;
    private int r0;
    private d s0;
    public boolean t0;
    boolean u0;
    boolean v0;
    private float w0;
    private float x0;
    c.AbstractC0039c y0;

    /* loaded from: classes2.dex */
    class a extends c.AbstractC0039c {
        a() {
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(@NonNull View view) {
            Log.d("onViewPositionChanged", "getViewHorizontalDragRange ");
            if (PhotoViewContainer.this.s0 != null) {
                PhotoViewContainer.this.s0.a(PhotoViewContainer.this.v0);
            }
            return super.a(view);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int b(@NonNull View view) {
            return 1;
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public boolean b(@NonNull View view, int i) {
            return !PhotoViewContainer.this.t0;
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int b(@NonNull View view, int i, int i2) {
            int top2 = PhotoViewContainer.this.p0.getTop() + (i2 / 2);
            return top2 >= 0 ? Math.min(top2, PhotoViewContainer.this.r0) : -Math.min(-top2, PhotoViewContainer.this.r0);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(@NonNull View view, int i, int i2, int i3, int i4) {
            super.a(view, i, i2, i3, i4);
            Log.d("onViewPositionChanged", "onDragChange left = " + i + ";  dx = " + i3);
            ViewPager viewPager = PhotoViewContainer.this.p0;
            if (view != viewPager) {
                viewPager.offsetTopAndBottom(i4);
            }
            float abs = (Math.abs(i2) * 1.0f) / PhotoViewContainer.this.r0;
            float f = 1.0f - (0.2f * abs);
            PhotoViewContainer.this.p0.setScaleX(f);
            PhotoViewContainer.this.p0.setScaleY(f);
            view.setScaleX(f);
            view.setScaleY(f);
            if (PhotoViewContainer.this.s0 != null) {
                PhotoViewContainer.this.s0.a(i4, f, abs);
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(@NonNull View view, float f, float f2) {
            super.a(view, f, f2);
            if (Math.abs(view.getTop()) <= PhotoViewContainer.this.q0) {
                PhotoViewContainer.this.o0.b(PhotoViewContainer.this.p0, 0, 0);
                PhotoViewContainer.this.o0.b(view, 0, 0);
                ViewCompat.x0(PhotoViewContainer.this);
            } else if (PhotoViewContainer.this.s0 != null) {
                PhotoViewContainer.this.s0.a();
            }
        }
    }

    public PhotoViewContainer(@NonNull Context context) {
        this(context, null);
    }

    private PhotoView getCurrentPhotoView() {
        ViewPager viewPager = this.p0;
        return (PhotoView) viewPager.getChildAt(viewPager.getCurrentItem());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.o0.a(false)) {
            ViewCompat.x0(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
        if (r0 != 3) goto L_0x005d;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            if (r0 == 0) goto L_0x0051
            r1 = 0
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L_0x004a
            r4 = 2
            if (r0 == r4) goto L_0x0012
            r3 = 3
            if (r0 == r3) goto L_0x004a
            goto L_0x005d
        L_0x0012:
            float r0 = r7.getX()
            float r4 = r6.w0
            float r0 = r0 - r4
            float r4 = r7.getY()
            float r5 = r6.x0
            float r4 = r4 - r5
            androidx.viewpager.widget.ViewPager r5 = r6.p0
            r5.dispatchTouchEvent(r7)
            float r4 = java.lang.Math.abs(r4)
            float r5 = java.lang.Math.abs(r0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x0033
            r4 = 1
            goto L_0x0034
        L_0x0033:
            r4 = 0
        L_0x0034:
            r6.u0 = r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x003b
            r1 = 1
        L_0x003b:
            r6.v0 = r1
            float r0 = r7.getX()
            r6.w0 = r0
            float r0 = r7.getY()
            r6.x0 = r0
            goto L_0x005d
        L_0x004a:
            r6.w0 = r2
            r6.x0 = r2
            r6.u0 = r1
            goto L_0x005d
        L_0x0051:
            float r0 = r7.getX()
            r6.w0 = r0
            float r0 = r7.getY()
            r6.x0 = r0
        L_0x005d:
            boolean r7 = super.dispatchTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PhotoViewContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t0 = false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.p0 = (ViewPager) getChildAt(0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean b2 = this.o0.b(motionEvent);
        if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2) {
            return false;
        }
        if (!b() || !this.u0) {
            return b2 && this.u0;
        }
        return true;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r0 = getHeight() / 3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        try {
            this.o0.a(motionEvent);
        } catch (Exception unused) {
        }
        return true;
    }

    public void setOnDragChangeListener(d dVar) {
        this.s0 = dVar;
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        this.q0 = a(this.q0);
        this.o0 = c.a(this, this.y0);
        setBackgroundColor(0);
    }

    private boolean b() {
        PhotoView currentPhotoView = getCurrentPhotoView();
        if (currentPhotoView != null) {
            k kVar = currentPhotoView.q0;
            if (kVar.Q0 || kVar.R0) {
                return true;
            }
        }
        return false;
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q0 = 80;
        this.t0 = false;
        this.u0 = false;
        this.v0 = false;
        this.y0 = new a();
        a();
    }

    public int a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
