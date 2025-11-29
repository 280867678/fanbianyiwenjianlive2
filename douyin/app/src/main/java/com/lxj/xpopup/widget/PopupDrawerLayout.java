package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.customview.a.c;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.c.e;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.enums.PopupPosition;

/* loaded from: classes2.dex */
public class PopupDrawerLayout extends FrameLayout {
    boolean A0;
    boolean B0;
    float C0;
    float D0;
    boolean E0;
    boolean F0;
    c.AbstractC0039c G0;
    Paint H0;
    Rect I0;
    public boolean J0;
    private d K0;
    LayoutStatus o0;
    androidx.customview.a.c p0;
    View q0;
    View r0;
    public PopupPosition s0;
    e t0;
    ArgbEvaluator u0;
    int v0;
    public boolean w0;
    float x0;
    public boolean y0;
    float z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            androidx.customview.a.c cVar = popupDrawerLayout.p0;
            View view = popupDrawerLayout.r0;
            cVar.b(view, popupDrawerLayout.s0 == PopupPosition.Left ? 0 : view.getLeft() - PopupDrawerLayout.this.r0.getMeasuredWidth(), 0);
            ViewCompat.x0(PopupDrawerLayout.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            androidx.customview.a.c cVar = popupDrawerLayout.p0;
            View view = popupDrawerLayout.r0;
            cVar.b(view, popupDrawerLayout.s0 == PopupPosition.Left ? -view.getMeasuredWidth() : popupDrawerLayout.getMeasuredWidth(), 0);
            ViewCompat.x0(PopupDrawerLayout.this);
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a();

        void a(float f);

        void b();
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
        if (this.p0.a(false)) {
            ViewCompat.x0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.w0) {
            if (this.H0 == null) {
                this.H0 = new Paint();
                this.I0 = new Rect(0, 0, getMeasuredHeight(), com.lxj.xpopup.e.c.b());
            }
            this.H0.setColor(((Integer) this.u0.evaluate(this.x0, Integer.valueOf(this.v0), Integer.valueOf(com.lxj.xpopup.b.f8057c))).intValue());
            canvas.drawRect(this.I0, this.H0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.z0 = getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = null;
        this.x0 = 0.0f;
        setTranslationY(this.z0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.q0 = getChildAt(0);
        this.r0 = getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.E0 = motionEvent.getX() < this.C0;
        this.C0 = motionEvent.getX();
        this.D0 = motionEvent.getY();
        this.F0 = a(this, motionEvent.getX(), motionEvent.getY(), 1);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.C0 = 0.0f;
            this.D0 = 0.0f;
        }
        this.B0 = this.p0.b(motionEvent);
        if (this.E0 && !this.F0) {
            return this.B0;
        }
        if (!a(this, motionEvent.getX(), motionEvent.getY())) {
            return this.B0;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.q0;
        view.layout(0, 0, view.getMeasuredWidth(), this.q0.getMeasuredHeight());
        if (!this.A0) {
            if (this.s0 == PopupPosition.Left) {
                View view2 = this.r0;
                view2.layout(-view2.getMeasuredWidth(), 0, 0, getMeasuredHeight());
            } else {
                this.r0.layout(getMeasuredWidth(), 0, getMeasuredWidth() + this.r0.getMeasuredWidth(), getMeasuredHeight());
            }
            this.A0 = true;
            return;
        }
        View view3 = this.r0;
        view3.layout(view3.getLeft(), this.r0.getTop(), this.r0.getRight(), this.r0.getBottom());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.p0.a(true)) {
            return true;
        }
        this.p0.a(motionEvent);
        return true;
    }

    public void setDrawerPosition(PopupPosition popupPosition) {
        this.s0 = popupPosition;
    }

    public void setOnCloseListener(d dVar) {
        this.K0 = dVar;
    }

    /* loaded from: classes2.dex */
    class a extends c.AbstractC0039c {
        a() {
        }

        private void d(int i) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            PopupPosition popupPosition = popupDrawerLayout.s0;
            if (popupPosition == PopupPosition.Left) {
                popupDrawerLayout.x0 = ((popupDrawerLayout.r0.getMeasuredWidth() + i) * 1.0f) / PopupDrawerLayout.this.r0.getMeasuredWidth();
                if (i == (-PopupDrawerLayout.this.r0.getMeasuredWidth()) && PopupDrawerLayout.this.K0 != null) {
                    PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                    LayoutStatus layoutStatus = popupDrawerLayout2.o0;
                    LayoutStatus layoutStatus2 = LayoutStatus.Close;
                    if (layoutStatus != layoutStatus2) {
                        popupDrawerLayout2.o0 = layoutStatus2;
                        popupDrawerLayout2.K0.a();
                    }
                }
            } else if (popupPosition == PopupPosition.Right) {
                popupDrawerLayout.x0 = ((popupDrawerLayout.getMeasuredWidth() - i) * 1.0f) / PopupDrawerLayout.this.r0.getMeasuredWidth();
                if (i == PopupDrawerLayout.this.getMeasuredWidth() && PopupDrawerLayout.this.K0 != null) {
                    PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                    LayoutStatus layoutStatus3 = popupDrawerLayout3.o0;
                    LayoutStatus layoutStatus4 = LayoutStatus.Close;
                    if (layoutStatus3 != layoutStatus4) {
                        popupDrawerLayout3.o0 = layoutStatus4;
                        popupDrawerLayout3.K0.a();
                    }
                }
            }
            PopupDrawerLayout popupDrawerLayout4 = PopupDrawerLayout.this;
            if (popupDrawerLayout4.y0) {
                popupDrawerLayout4.setBackgroundColor(popupDrawerLayout4.t0.a(popupDrawerLayout4.x0));
            }
            if (PopupDrawerLayout.this.K0 != null) {
                PopupDrawerLayout.this.K0.a(PopupDrawerLayout.this.x0);
                PopupDrawerLayout popupDrawerLayout5 = PopupDrawerLayout.this;
                if (popupDrawerLayout5.x0 == 1.0f) {
                    LayoutStatus layoutStatus5 = popupDrawerLayout5.o0;
                    LayoutStatus layoutStatus6 = LayoutStatus.Open;
                    if (layoutStatus5 != layoutStatus6) {
                        popupDrawerLayout5.o0 = layoutStatus6;
                        popupDrawerLayout5.K0.b();
                    }
                }
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(@NonNull View view) {
            return 1;
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(@NonNull View view, int i, int i2) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            return view == popupDrawerLayout.q0 ? i : popupDrawerLayout.a(i);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public boolean b(@NonNull View view, int i) {
            return !PopupDrawerLayout.this.p0.a(true);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(@NonNull View view, int i, int i2, int i3, int i4) {
            super.a(view, i, i2, i3, i4);
            View view2 = PopupDrawerLayout.this.q0;
            if (view == view2) {
                view2.layout(0, 0, view2.getMeasuredWidth(), PopupDrawerLayout.this.q0.getMeasuredHeight());
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                int a2 = popupDrawerLayout.a(popupDrawerLayout.r0.getLeft() + i3);
                View view3 = PopupDrawerLayout.this.r0;
                view3.layout(a2, view3.getTop(), PopupDrawerLayout.this.r0.getMeasuredWidth() + a2, PopupDrawerLayout.this.r0.getBottom());
                d(a2);
                return;
            }
            d(i);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(@NonNull View view, float f, float f2) {
            int i;
            int measuredWidth;
            super.a(view, f, f2);
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            if (view == popupDrawerLayout.q0 && f == 0.0f) {
                popupDrawerLayout.a();
                return;
            }
            PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
            if (view != popupDrawerLayout2.r0 || !popupDrawerLayout2.E0 || popupDrawerLayout2.F0 || f >= -500.0f) {
                PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                if (popupDrawerLayout3.s0 == PopupPosition.Left) {
                    if (f < -1000.0f) {
                        measuredWidth = popupDrawerLayout3.r0.getMeasuredWidth();
                    } else {
                        if (PopupDrawerLayout.this.r0.getLeft() < (-popupDrawerLayout3.r0.getMeasuredWidth()) / 2) {
                            measuredWidth = PopupDrawerLayout.this.r0.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                    }
                    i = -measuredWidth;
                } else if (f > 1000.0f) {
                    i = popupDrawerLayout3.getMeasuredWidth();
                } else {
                    i = view.getLeft() < popupDrawerLayout3.getMeasuredWidth() - (PopupDrawerLayout.this.r0.getMeasuredWidth() / 2) ? PopupDrawerLayout.this.getMeasuredWidth() - PopupDrawerLayout.this.r0.getMeasuredWidth() : PopupDrawerLayout.this.getMeasuredWidth();
                }
                PopupDrawerLayout popupDrawerLayout4 = PopupDrawerLayout.this;
                popupDrawerLayout4.p0.b(popupDrawerLayout4.r0, i, view.getTop());
                ViewCompat.x0(PopupDrawerLayout.this);
                return;
            }
            popupDrawerLayout2.a();
        }
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = null;
        this.s0 = PopupPosition.Left;
        this.t0 = new e();
        this.u0 = new ArgbEvaluator();
        this.v0 = 0;
        this.w0 = false;
        this.x0 = 0.0f;
        this.y0 = true;
        this.A0 = false;
        this.B0 = false;
        this.G0 = new a();
        this.J0 = true;
        this.p0 = androidx.customview.a.c.a(this, this.G0);
    }

    private boolean a(ViewGroup viewGroup, float f, float f2, int i) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            int[] iArr = new int[2];
            childAt.getLocationInWindow(iArr);
            if (com.lxj.xpopup.e.c.a(f, f2, new Rect(iArr[0], iArr[1], iArr[0] + childAt.getWidth(), iArr[1] + childAt.getHeight())) && (childAt instanceof ViewGroup)) {
                if (childAt instanceof ViewPager) {
                    ViewPager viewPager = (ViewPager) childAt;
                    if (i == 0) {
                        return viewPager.canScrollHorizontally(-1) || viewPager.canScrollHorizontally(1);
                    }
                    return viewPager.canScrollHorizontally(i);
                } else if (!(childAt instanceof HorizontalScrollView)) {
                    return a((ViewGroup) childAt, f, f2, i);
                } else {
                    HorizontalScrollView horizontalScrollView = (HorizontalScrollView) childAt;
                    if (i == 0) {
                        return horizontalScrollView.canScrollHorizontally(-1) || horizontalScrollView.canScrollHorizontally(1);
                    }
                    return horizontalScrollView.canScrollHorizontally(i);
                }
            }
        }
        return false;
    }

    private boolean a(ViewGroup viewGroup, float f, float f2) {
        return a(viewGroup, f, f2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int i) {
        PopupPosition popupPosition = this.s0;
        if (popupPosition == PopupPosition.Left) {
            if (i < (-this.r0.getMeasuredWidth())) {
                i = -this.r0.getMeasuredWidth();
            }
            if (i > 0) {
                return 0;
            }
            return i;
        } else if (popupPosition != PopupPosition.Right) {
            return i;
        } else {
            if (i < getMeasuredWidth() - this.r0.getMeasuredWidth()) {
                i = getMeasuredWidth() - this.r0.getMeasuredWidth();
            }
            return i > getMeasuredWidth() ? getMeasuredWidth() : i;
        }
    }

    public void a() {
        if (!this.p0.a(true) && this.J0) {
            post(new c());
        }
    }
}
