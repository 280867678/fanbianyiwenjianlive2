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
import androidx.customview.p037a.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.p276b.OnDragChangeListener;
import com.lxj.xpopup.photoview.PhotoView;

/* loaded from: classes2.dex */
public class PhotoViewContainer extends FrameLayout {

    /* renamed from: f */
    private static final String f28176f = "PhotoViewContainer";

    /* renamed from: a */
    public ViewPager f28177a;

    /* renamed from: b */
    public boolean f28178b;

    /* renamed from: c */
    boolean f28179c;

    /* renamed from: d */
    boolean f28180d;

    /* renamed from: e */
    ViewDragHelper.AbstractC0664a f28181e;

    /* renamed from: g */
    private ViewDragHelper f28182g;

    /* renamed from: h */
    private int f28183h;

    /* renamed from: i */
    private int f28184i;

    /* renamed from: j */
    private OnDragChangeListener f28185j;

    /* renamed from: k */
    private float f28186k;

    /* renamed from: l */
    private float f28187l;

    public PhotoViewContainer(@NonNull Context context) {
        this(context, null);
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28183h = 80;
        this.f28178b = false;
        this.f28179c = false;
        this.f28180d = false;
        this.f28181e = new ViewDragHelper.AbstractC0664a() { // from class: com.lxj.xpopup.widget.PhotoViewContainer.1
            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: b */
            public int mo12827b(@NonNull View view) {
                return 1;
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: b */
            public boolean mo12814b(@NonNull View view, int i2) {
                return !PhotoViewContainer.this.f28178b;
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: a */
            public int mo12818a(@NonNull View view) {
                Log.d("onViewPositionChanged", "getViewHorizontalDragRange ");
                if (PhotoViewContainer.this.f28185j != null) {
                    PhotoViewContainer.this.f28185j.mo6289g(PhotoViewContainer.this.f28180d);
                }
                return super.mo12818a(view);
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: b */
            public int mo12826b(@NonNull View view, int i2, int i3) {
                int top2 = PhotoViewContainer.this.f28177a.getTop() + (i3 / 2);
                return top2 >= 0 ? Math.min(top2, PhotoViewContainer.this.f28184i) : -Math.min(-top2, PhotoViewContainer.this.f28184i);
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: a */
            public void mo12815a(@NonNull View view, int i2, int i3, int i4, int i5) {
                super.mo12815a(view, i2, i3, i4, i5);
                Log.d("onViewPositionChanged", "onDragChange left = " + i2 + ";  dx = " + i4);
                if (view != PhotoViewContainer.this.f28177a) {
                    PhotoViewContainer.this.f28177a.offsetTopAndBottom(i5);
                }
                float abs = (Math.abs(i3) * 1.0f) / PhotoViewContainer.this.f28184i;
                float f = 1.0f - (0.2f * abs);
                PhotoViewContainer.this.f28177a.setScaleX(f);
                PhotoViewContainer.this.f28177a.setScaleY(f);
                view.setScaleX(f);
                view.setScaleY(f);
                if (PhotoViewContainer.this.f28185j != null) {
                    PhotoViewContainer.this.f28185j.mo6312a(i5, f, abs);
                }
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: a */
            public void mo12817a(@NonNull View view, float f, float f2) {
                super.mo12817a(view, f, f2);
                if (Math.abs(view.getTop()) <= PhotoViewContainer.this.f28183h) {
                    PhotoViewContainer.this.f28182g.m38073a((View) PhotoViewContainer.this.f28177a, 0, 0);
                    PhotoViewContainer.this.f28182g.m38073a(view, 0, 0);
                    ViewCompat.m38979h(PhotoViewContainer.this);
                } else if (PhotoViewContainer.this.f28185j != null) {
                    PhotoViewContainer.this.f28185j.mo6302b();
                }
            }
        };
        m12834a();
    }

    /* renamed from: a */
    private void m12834a() {
        this.f28183h = m12833a(this.f28183h);
        this.f28182g = ViewDragHelper.m38069a(this, this.f28181e);
        setBackgroundColor(0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f28177a = (ViewPager) getChildAt(0);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f28184i = getHeight() / 3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        switch (motionEvent.getAction()) {
            case 0:
                this.f28186k = motionEvent.getX();
                this.f28187l = motionEvent.getY();
                break;
            case 1:
            case 3:
                this.f28186k = 0.0f;
                this.f28187l = 0.0f;
                this.f28179c = false;
                break;
            case 2:
                float x = motionEvent.getX() - this.f28186k;
                float y = motionEvent.getY() - this.f28187l;
                this.f28177a.dispatchTouchEvent(motionEvent);
                this.f28179c = Math.abs(y) > Math.abs(x);
                if (x > 0.0f) {
                    z = true;
                }
                this.f28180d = z;
                this.f28186k = motionEvent.getX();
                this.f28187l = motionEvent.getY();
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: b */
    private boolean m12831b() {
        PhotoView currentPhotoView = getCurrentPhotoView();
        return currentPhotoView != null && (currentPhotoView.f28052a.f28106a || currentPhotoView.f28052a.f28108b);
    }

    private PhotoView getCurrentPhotoView() {
        ViewPager viewPager = this.f28177a;
        return (PhotoView) viewPager.getChildAt(viewPager.getCurrentItem());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f28182g.m38076a(motionEvent);
        if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2) {
            return false;
        }
        if (!m12831b() || !this.f28179c) {
            return a && this.f28179c;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        try {
            this.f28182g.m38060b(motionEvent);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f28182g.m38068a(false)) {
            ViewCompat.m38979h(this);
        }
    }

    /* renamed from: a */
    public int m12833a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setOnDragChangeListener(OnDragChangeListener dVar) {
        this.f28185j = dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f28178b = false;
    }
}
