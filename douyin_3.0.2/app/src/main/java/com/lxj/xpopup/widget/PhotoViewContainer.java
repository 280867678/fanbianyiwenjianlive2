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
import androidx.customview.p034a.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.p252b.OnDragChangeListener;
import com.lxj.xpopup.photoview.PhotoView;

/* loaded from: classes2.dex */
public class PhotoViewContainer extends FrameLayout {

    /* renamed from: f */
    private static final String f25992f = "PhotoViewContainer";

    /* renamed from: a */
    public ViewPager f25993a;

    /* renamed from: b */
    public boolean f25994b;

    /* renamed from: c */
    boolean f25995c;

    /* renamed from: d */
    boolean f25996d;

    /* renamed from: e */
    ViewDragHelper.AbstractC0530a f25997e;

    /* renamed from: g */
    private ViewDragHelper f25998g;

    /* renamed from: h */
    private int f25999h;

    /* renamed from: i */
    private int f26000i;

    /* renamed from: j */
    private OnDragChangeListener f26001j;

    /* renamed from: k */
    private float f26002k;

    /* renamed from: l */
    private float f26003l;

    public PhotoViewContainer(@NonNull Context context) {
        this(context, null);
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25999h = 80;
        this.f25994b = false;
        this.f25995c = false;
        this.f25996d = false;
        this.f25997e = new ViewDragHelper.AbstractC0530a() { // from class: com.lxj.xpopup.widget.PhotoViewContainer.1
            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: b */
            public int mo10414b(@NonNull View view) {
                return 1;
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: b */
            public boolean mo10401b(@NonNull View view, int i2) {
                return !PhotoViewContainer.this.f25994b;
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: a */
            public int mo10405a(@NonNull View view) {
                Log.d("onViewPositionChanged", "getViewHorizontalDragRange ");
                if (PhotoViewContainer.this.f26001j != null) {
                    PhotoViewContainer.this.f26001j.mo10593g(PhotoViewContainer.this.f25996d);
                }
                return super.mo10405a(view);
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: b */
            public int mo10413b(@NonNull View view, int i2, int i3) {
                int top2 = PhotoViewContainer.this.f25993a.getTop() + (i3 / 2);
                return top2 >= 0 ? Math.min(top2, PhotoViewContainer.this.f26000i) : -Math.min(-top2, PhotoViewContainer.this.f26000i);
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: a */
            public void mo10402a(@NonNull View view, int i2, int i3, int i4, int i5) {
                super.mo10402a(view, i2, i3, i4, i5);
                Log.d("onViewPositionChanged", "onDragChange left = " + i2 + ";  dx = " + i4);
                if (view != PhotoViewContainer.this.f25993a) {
                    PhotoViewContainer.this.f25993a.offsetTopAndBottom(i5);
                }
                float abs = (Math.abs(i3) * 1.0f) / PhotoViewContainer.this.f26000i;
                float f = 1.0f - (0.2f * abs);
                PhotoViewContainer.this.f25993a.setScaleX(f);
                PhotoViewContainer.this.f25993a.setScaleY(f);
                view.setScaleX(f);
                view.setScaleY(f);
                if (PhotoViewContainer.this.f26001j != null) {
                    PhotoViewContainer.this.f26001j.mo10616a(i5, f, abs);
                }
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: a */
            public void mo10404a(@NonNull View view, float f, float f2) {
                super.mo10404a(view, f, f2);
                if (Math.abs(view.getTop()) <= PhotoViewContainer.this.f25999h) {
                    PhotoViewContainer.this.f25998g.m34369a((View) PhotoViewContainer.this.f25993a, 0, 0);
                    PhotoViewContainer.this.f25998g.m34369a(view, 0, 0);
                    ViewCompat.m35217h(PhotoViewContainer.this);
                } else if (PhotoViewContainer.this.f26001j != null) {
                    PhotoViewContainer.this.f26001j.mo10607b();
                }
            }
        };
        m10421a();
    }

    /* renamed from: a */
    private void m10421a() {
        this.f25999h = m10420a(this.f25999h);
        this.f25998g = ViewDragHelper.m34365a(this, this.f25997e);
        setBackgroundColor(0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f25993a = (ViewPager) getChildAt(0);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f26000i = getHeight() / 3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        switch (motionEvent.getAction()) {
            case 0:
                this.f26002k = motionEvent.getX();
                this.f26003l = motionEvent.getY();
                break;
            case 1:
            case 3:
                this.f26002k = 0.0f;
                this.f26003l = 0.0f;
                this.f25995c = false;
                break;
            case 2:
                float x = motionEvent.getX() - this.f26002k;
                float y = motionEvent.getY() - this.f26003l;
                this.f25993a.dispatchTouchEvent(motionEvent);
                this.f25995c = Math.abs(y) > Math.abs(x);
                if (x > 0.0f) {
                    z = true;
                }
                this.f25996d = z;
                this.f26002k = motionEvent.getX();
                this.f26003l = motionEvent.getY();
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: b */
    private boolean m10418b() {
        PhotoView currentPhotoView = getCurrentPhotoView();
        return currentPhotoView != null && (currentPhotoView.f25868a.f25922a || currentPhotoView.f25868a.f25924b);
    }

    private PhotoView getCurrentPhotoView() {
        ViewPager viewPager = this.f25993a;
        return (PhotoView) viewPager.getChildAt(viewPager.getCurrentItem());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f25998g.m34372a(motionEvent);
        if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2) {
            return false;
        }
        if (!m10418b() || !this.f25995c) {
            return a && this.f25995c;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        try {
            this.f25998g.m34356b(motionEvent);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f25998g.m34364a(false)) {
            ViewCompat.m35217h(this);
        }
    }

    /* renamed from: a */
    public int m10420a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setOnDragChangeListener(OnDragChangeListener dVar) {
        this.f26001j = dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25994b = false;
    }
}
