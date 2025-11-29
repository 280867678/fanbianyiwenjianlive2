package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.ViewPager;
import android.support.v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.enums.PopupPosition;
import e.q.c.b.e;

/* loaded from: classes.dex */
public class PopupDrawerLayout extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public LayoutStatus f2928b;

    /* renamed from: c  reason: collision with root package name */
    public ViewDragHelper f2929c;

    /* renamed from: d  reason: collision with root package name */
    public View f2930d;

    /* renamed from: e  reason: collision with root package name */
    public View f2931e;

    /* renamed from: f  reason: collision with root package name */
    public PopupPosition f2932f;

    /* renamed from: g  reason: collision with root package name */
    public e f2933g;

    /* renamed from: h  reason: collision with root package name */
    public ArgbEvaluator f2934h;

    /* renamed from: i  reason: collision with root package name */
    public int f2935i;
    public boolean j;
    public float k;
    public boolean l;
    public float m;
    public boolean n;
    public boolean o;
    public float p;
    public boolean q;
    public boolean r;
    public ViewDragHelper.Callback s;
    public Paint t;
    public Rect u;
    public d v;

    /* loaded from: classes.dex */
    public class a extends ViewDragHelper.Callback {
        public a() {
        }

        public final void a(int i2) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            PopupPosition popupPosition = popupDrawerLayout.f2932f;
            if (popupPosition == PopupPosition.Left) {
                popupDrawerLayout.k = ((popupDrawerLayout.f2931e.getMeasuredWidth() + i2) * 1.0f) / PopupDrawerLayout.this.f2931e.getMeasuredWidth();
                if (i2 == (-PopupDrawerLayout.this.f2931e.getMeasuredWidth()) && PopupDrawerLayout.this.v != null) {
                    PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                    LayoutStatus layoutStatus = popupDrawerLayout2.f2928b;
                    LayoutStatus layoutStatus2 = LayoutStatus.Close;
                    if (layoutStatus != layoutStatus2) {
                        popupDrawerLayout2.f2928b = layoutStatus2;
                        popupDrawerLayout2.v.onClose();
                    }
                }
            } else if (popupPosition == PopupPosition.Right) {
                popupDrawerLayout.k = ((popupDrawerLayout.getMeasuredWidth() - i2) * 1.0f) / PopupDrawerLayout.this.f2931e.getMeasuredWidth();
                if (i2 == PopupDrawerLayout.this.getMeasuredWidth() && PopupDrawerLayout.this.v != null) {
                    PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                    LayoutStatus layoutStatus3 = popupDrawerLayout3.f2928b;
                    LayoutStatus layoutStatus4 = LayoutStatus.Close;
                    if (layoutStatus3 != layoutStatus4) {
                        popupDrawerLayout3.f2928b = layoutStatus4;
                        popupDrawerLayout3.v.onClose();
                    }
                }
            }
            PopupDrawerLayout popupDrawerLayout4 = PopupDrawerLayout.this;
            if (popupDrawerLayout4.l) {
                popupDrawerLayout4.setBackgroundColor(popupDrawerLayout4.f2933g.a(popupDrawerLayout4.k));
            }
            if (PopupDrawerLayout.this.v != null) {
                PopupDrawerLayout.this.v.a(PopupDrawerLayout.this.k);
                PopupDrawerLayout popupDrawerLayout5 = PopupDrawerLayout.this;
                if (popupDrawerLayout5.k == 1.0f) {
                    LayoutStatus layoutStatus5 = popupDrawerLayout5.f2928b;
                    LayoutStatus layoutStatus6 = LayoutStatus.Open;
                    if (layoutStatus5 != layoutStatus6) {
                        popupDrawerLayout5.f2928b = layoutStatus6;
                        popupDrawerLayout5.v.a();
                    }
                }
            }
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(@NonNull View view, int i2, int i3) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            return view == popupDrawerLayout.f2930d ? i2 : popupDrawerLayout.a(i2);
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(@NonNull View view) {
            return 1;
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(@NonNull View view, int i2, int i3, int i4, int i5) {
            super.onViewPositionChanged(view, i2, i3, i4, i5);
            View view2 = PopupDrawerLayout.this.f2930d;
            if (view == view2) {
                view2.layout(0, 0, view2.getMeasuredWidth(), PopupDrawerLayout.this.f2930d.getMeasuredHeight());
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                int a2 = popupDrawerLayout.a(popupDrawerLayout.f2931e.getLeft() + i4);
                View view3 = PopupDrawerLayout.this.f2931e;
                view3.layout(a2, view3.getTop(), PopupDrawerLayout.this.f2931e.getMeasuredWidth() + a2, PopupDrawerLayout.this.f2931e.getBottom());
                a(a2);
                return;
            }
            a(i2);
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewReleased(@NonNull View view, float f2, float f3) {
            int i2;
            int measuredWidth;
            super.onViewReleased(view, f2, f3);
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            if (view == popupDrawerLayout.f2930d && f2 == 0.0f) {
                popupDrawerLayout.a();
                return;
            }
            PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
            if (view != popupDrawerLayout2.f2931e || !popupDrawerLayout2.q || popupDrawerLayout2.r || f2 >= -500.0f) {
                PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                if (popupDrawerLayout3.f2932f == PopupPosition.Left) {
                    if (f2 < -1000.0f) {
                        measuredWidth = popupDrawerLayout3.f2931e.getMeasuredWidth();
                    } else {
                        if (PopupDrawerLayout.this.f2931e.getLeft() < (-popupDrawerLayout3.f2931e.getMeasuredWidth()) / 2) {
                            measuredWidth = PopupDrawerLayout.this.f2931e.getMeasuredWidth();
                        } else {
                            i2 = 0;
                        }
                    }
                    i2 = -measuredWidth;
                } else if (f2 > 1000.0f) {
                    i2 = popupDrawerLayout3.getMeasuredWidth();
                } else {
                    i2 = view.getLeft() < popupDrawerLayout3.getMeasuredWidth() - (PopupDrawerLayout.this.f2931e.getMeasuredWidth() / 2) ? PopupDrawerLayout.this.getMeasuredWidth() - PopupDrawerLayout.this.f2931e.getMeasuredWidth() : PopupDrawerLayout.this.getMeasuredWidth();
                }
                PopupDrawerLayout popupDrawerLayout4 = PopupDrawerLayout.this;
                popupDrawerLayout4.f2929c.smoothSlideViewTo(popupDrawerLayout4.f2931e, i2, view.getTop());
                ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
                return;
            }
            popupDrawerLayout2.a();
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(@NonNull View view, int i2) {
            return !PopupDrawerLayout.this.f2929c.continueSettling(true);
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            ViewDragHelper viewDragHelper = popupDrawerLayout.f2929c;
            View view = popupDrawerLayout.f2931e;
            viewDragHelper.smoothSlideViewTo(view, popupDrawerLayout.f2932f == PopupPosition.Left ? 0 : view.getLeft() - PopupDrawerLayout.this.f2931e.getMeasuredWidth(), 0);
            ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            ViewDragHelper viewDragHelper = popupDrawerLayout.f2929c;
            View view = popupDrawerLayout.f2931e;
            viewDragHelper.smoothSlideViewTo(view, popupDrawerLayout.f2932f == PopupPosition.Left ? -view.getMeasuredWidth() : popupDrawerLayout.getMeasuredWidth(), 0);
            ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void a(float f2);

        void onClose();
    }

    public PopupDrawerLayout(Context context) {
        this(context, null);
    }

    public void b() {
        post(new b());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f2929c.continueSettling(false)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.j) {
            if (this.t == null) {
                this.t = new Paint();
                this.u = new Rect(0, 0, getMeasuredHeight(), e.q.c.f.c.c());
            }
            this.t.setColor(((Integer) this.f2934h.evaluate(this.k, Integer.valueOf(this.f2935i), Integer.valueOf(e.q.c.a.f11521c))).intValue());
            canvas.drawRect(this.u, this.t);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m = getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2928b = null;
        this.k = 0.0f;
        setTranslationY(this.m);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f2930d = getChildAt(0);
        this.f2931e = getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.q = motionEvent.getX() < this.p;
        this.p = motionEvent.getX();
        motionEvent.getY();
        this.r = a(this, motionEvent.getX(), motionEvent.getY(), 1);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.p = 0.0f;
        }
        this.o = this.f2929c.shouldInterceptTouchEvent(motionEvent);
        if (this.q && !this.r) {
            return this.o;
        }
        if (!a(this, motionEvent.getX(), motionEvent.getY())) {
            return this.o;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        View view = this.f2930d;
        view.layout(0, 0, view.getMeasuredWidth(), this.f2930d.getMeasuredHeight());
        if (!this.n) {
            if (this.f2932f == PopupPosition.Left) {
                View view2 = this.f2931e;
                view2.layout(-view2.getMeasuredWidth(), 0, 0, getMeasuredHeight());
            } else {
                this.f2931e.layout(getMeasuredWidth(), 0, getMeasuredWidth() + this.f2931e.getMeasuredWidth(), getMeasuredHeight());
            }
            this.n = true;
            return;
        }
        View view3 = this.f2931e;
        view3.layout(view3.getLeft(), this.f2931e.getTop(), this.f2931e.getRight(), this.f2931e.getBottom());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f2929c.continueSettling(true)) {
            return true;
        }
        this.f2929c.processTouchEvent(motionEvent);
        return true;
    }

    public void setDrawerPosition(PopupPosition popupPosition) {
        this.f2932f = popupPosition;
    }

    public void setOnCloseListener(d dVar) {
        this.v = dVar;
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2928b = null;
        this.f2932f = PopupPosition.Left;
        this.f2933g = new e();
        this.f2934h = new ArgbEvaluator();
        this.f2935i = 0;
        this.j = false;
        this.k = 0.0f;
        this.l = true;
        this.n = false;
        this.o = false;
        this.s = new a();
        this.f2929c = ViewDragHelper.create(this, this.s);
    }

    public final boolean a(ViewGroup viewGroup, float f2, float f3, int i2) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            int[] iArr = new int[2];
            childAt.getLocationInWindow(iArr);
            if (e.q.c.f.c.a(f2, f3, new Rect(iArr[0], iArr[1], iArr[0] + childAt.getWidth(), iArr[1] + childAt.getHeight())) && (childAt instanceof ViewGroup)) {
                if (childAt instanceof ViewPager) {
                    ViewPager viewPager = (ViewPager) childAt;
                    if (i2 == 0) {
                        return viewPager.canScrollHorizontally(-1) || viewPager.canScrollHorizontally(1);
                    }
                    return viewPager.canScrollHorizontally(i2);
                } else if (!(childAt instanceof HorizontalScrollView)) {
                    return a((ViewGroup) childAt, f2, f3, i2);
                } else {
                    HorizontalScrollView horizontalScrollView = (HorizontalScrollView) childAt;
                    if (i2 == 0) {
                        return horizontalScrollView.canScrollHorizontally(-1) || horizontalScrollView.canScrollHorizontally(1);
                    }
                    return horizontalScrollView.canScrollHorizontally(i2);
                }
            }
        }
        return false;
    }

    public final boolean a(ViewGroup viewGroup, float f2, float f3) {
        return a(viewGroup, f2, f3, 0);
    }

    public final int a(int i2) {
        PopupPosition popupPosition = this.f2932f;
        if (popupPosition == PopupPosition.Left) {
            if (i2 < (-this.f2931e.getMeasuredWidth())) {
                i2 = -this.f2931e.getMeasuredWidth();
            }
            if (i2 > 0) {
                return 0;
            }
            return i2;
        } else if (popupPosition != PopupPosition.Right) {
            return i2;
        } else {
            if (i2 < getMeasuredWidth() - this.f2931e.getMeasuredWidth()) {
                i2 = getMeasuredWidth() - this.f2931e.getMeasuredWidth();
            }
            return i2 > getMeasuredWidth() ? getMeasuredWidth() : i2;
        }
    }

    public void a() {
        if (!this.f2929c.continueSettling(true)) {
            post(new c());
        }
    }
}
