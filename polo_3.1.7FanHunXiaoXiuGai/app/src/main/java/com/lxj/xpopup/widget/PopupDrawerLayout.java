package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.support.p001v4.view.ViewCompat;
import android.support.p001v4.view.ViewPager;
import android.support.p001v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.enums.PopupPosition;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p277b.ShadowBgAnimator;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class PopupDrawerLayout extends FrameLayout {

    /* renamed from: b */
    public LayoutStatus f4222b;

    /* renamed from: c */
    public ViewDragHelper f4223c;

    /* renamed from: d */
    public View f4224d;

    /* renamed from: e */
    public View f4225e;

    /* renamed from: f */
    public PopupPosition f4226f;

    /* renamed from: g */
    public ShadowBgAnimator f4227g;

    /* renamed from: h */
    public ArgbEvaluator f4228h;

    /* renamed from: i */
    public int f4229i;

    /* renamed from: j */
    public boolean f4230j;

    /* renamed from: k */
    public float f4231k;

    /* renamed from: l */
    public boolean f4232l;

    /* renamed from: m */
    public float f4233m;

    /* renamed from: n */
    public boolean f4234n;

    /* renamed from: o */
    public boolean f4235o;

    /* renamed from: p */
    public float f4236p;

    /* renamed from: q */
    public boolean f4237q;

    /* renamed from: r */
    public boolean f4238r;

    /* renamed from: s */
    public ViewDragHelper.Callback f4239s;

    /* renamed from: t */
    public Paint f4240t;

    /* renamed from: u */
    public Rect f4241u;

    /* renamed from: v */
    public AbstractC1771d f4242v;

    /* renamed from: com.lxj.xpopup.widget.PopupDrawerLayout$a */
    /* loaded from: classes.dex */
    public class C1768a extends ViewDragHelper.Callback {
        public C1768a() {
        }

        /* renamed from: a */
        public final void m18572a(int i) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            PopupPosition popupPosition = popupDrawerLayout.f4226f;
            if (popupPosition == PopupPosition.Left) {
                popupDrawerLayout.f4231k = ((popupDrawerLayout.f4225e.getMeasuredWidth() + i) * 1.0f) / PopupDrawerLayout.this.f4225e.getMeasuredWidth();
                if (i == (-PopupDrawerLayout.this.f4225e.getMeasuredWidth()) && PopupDrawerLayout.this.f4242v != null) {
                    PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                    LayoutStatus layoutStatus = popupDrawerLayout2.f4222b;
                    LayoutStatus layoutStatus2 = LayoutStatus.Close;
                    if (layoutStatus != layoutStatus2) {
                        popupDrawerLayout2.f4222b = layoutStatus2;
                        popupDrawerLayout2.f4242v.onClose();
                    }
                }
            } else if (popupPosition == PopupPosition.Right) {
                popupDrawerLayout.f4231k = ((popupDrawerLayout.getMeasuredWidth() - i) * 1.0f) / PopupDrawerLayout.this.f4225e.getMeasuredWidth();
                if (i == PopupDrawerLayout.this.getMeasuredWidth() && PopupDrawerLayout.this.f4242v != null) {
                    PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                    LayoutStatus layoutStatus3 = popupDrawerLayout3.f4222b;
                    LayoutStatus layoutStatus4 = LayoutStatus.Close;
                    if (layoutStatus3 != layoutStatus4) {
                        popupDrawerLayout3.f4222b = layoutStatus4;
                        popupDrawerLayout3.f4242v.onClose();
                    }
                }
            }
            PopupDrawerLayout popupDrawerLayout4 = PopupDrawerLayout.this;
            if (popupDrawerLayout4.f4232l) {
                popupDrawerLayout4.setBackgroundColor(popupDrawerLayout4.f4227g.m4883a(popupDrawerLayout4.f4231k));
            }
            if (PopupDrawerLayout.this.f4242v != null) {
                PopupDrawerLayout.this.f4242v.mo18570a(PopupDrawerLayout.this.f4231k);
                PopupDrawerLayout popupDrawerLayout5 = PopupDrawerLayout.this;
                if (popupDrawerLayout5.f4231k == 1.0f) {
                    LayoutStatus layoutStatus5 = popupDrawerLayout5.f4222b;
                    LayoutStatus layoutStatus6 = LayoutStatus.Open;
                    if (layoutStatus5 != layoutStatus6) {
                        popupDrawerLayout5.f4222b = layoutStatus6;
                        popupDrawerLayout5.f4242v.mo18571a();
                    }
                }
            }
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(@NonNull View view, int i, int i2) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            return view == popupDrawerLayout.f4224d ? i : popupDrawerLayout.m18578a(i);
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(@NonNull View view) {
            return 1;
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
            super.onViewPositionChanged(view, i, i2, i3, i4);
            View view2 = PopupDrawerLayout.this.f4224d;
            if (view == view2) {
                view2.layout(0, 0, view2.getMeasuredWidth(), PopupDrawerLayout.this.f4224d.getMeasuredHeight());
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                int a = popupDrawerLayout.m18578a(popupDrawerLayout.f4225e.getLeft() + i3);
                View view3 = PopupDrawerLayout.this.f4225e;
                view3.layout(a, view3.getTop(), PopupDrawerLayout.this.f4225e.getMeasuredWidth() + a, PopupDrawerLayout.this.f4225e.getBottom());
                m18572a(a);
                return;
            }
            m18572a(i);
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public void onViewReleased(@NonNull View view, float f, float f2) {
            int i;
            int measuredWidth;
            super.onViewReleased(view, f, f2);
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            if (view == popupDrawerLayout.f4224d && f == 0.0f) {
                popupDrawerLayout.m18579a();
                return;
            }
            PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
            if (view != popupDrawerLayout2.f4225e || !popupDrawerLayout2.f4237q || popupDrawerLayout2.f4238r || f >= -500.0f) {
                PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                if (popupDrawerLayout3.f4226f == PopupPosition.Left) {
                    if (f < -1000.0f) {
                        measuredWidth = popupDrawerLayout3.f4225e.getMeasuredWidth();
                    } else {
                        if (PopupDrawerLayout.this.f4225e.getLeft() < (-popupDrawerLayout3.f4225e.getMeasuredWidth()) / 2) {
                            measuredWidth = PopupDrawerLayout.this.f4225e.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                    }
                    i = -measuredWidth;
                } else if (f > 1000.0f) {
                    i = popupDrawerLayout3.getMeasuredWidth();
                } else {
                    i = view.getLeft() < popupDrawerLayout3.getMeasuredWidth() - (PopupDrawerLayout.this.f4225e.getMeasuredWidth() / 2) ? PopupDrawerLayout.this.getMeasuredWidth() - PopupDrawerLayout.this.f4225e.getMeasuredWidth() : PopupDrawerLayout.this.getMeasuredWidth();
                }
                PopupDrawerLayout popupDrawerLayout4 = PopupDrawerLayout.this;
                popupDrawerLayout4.f4223c.smoothSlideViewTo(popupDrawerLayout4.f4225e, i, view.getTop());
                ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
                return;
            }
            popupDrawerLayout2.m18579a();
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(@NonNull View view, int i) {
            return !PopupDrawerLayout.this.f4223c.continueSettling(true);
        }
    }

    /* renamed from: com.lxj.xpopup.widget.PopupDrawerLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC1769b implements Runnable {
        public RunnableC1769b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            ViewDragHelper viewDragHelper = popupDrawerLayout.f4223c;
            View view = popupDrawerLayout.f4225e;
            viewDragHelper.smoothSlideViewTo(view, popupDrawerLayout.f4226f == PopupPosition.Left ? 0 : view.getLeft() - PopupDrawerLayout.this.f4225e.getMeasuredWidth(), 0);
            ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
        }
    }

    /* renamed from: com.lxj.xpopup.widget.PopupDrawerLayout$c */
    /* loaded from: classes.dex */
    public class RunnableC1770c implements Runnable {
        public RunnableC1770c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            ViewDragHelper viewDragHelper = popupDrawerLayout.f4223c;
            View view = popupDrawerLayout.f4225e;
            viewDragHelper.smoothSlideViewTo(view, popupDrawerLayout.f4226f == PopupPosition.Left ? -view.getMeasuredWidth() : popupDrawerLayout.getMeasuredWidth(), 0);
            ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
        }
    }

    /* renamed from: com.lxj.xpopup.widget.PopupDrawerLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC1771d {
        /* renamed from: a */
        void mo18571a();

        /* renamed from: a */
        void mo18570a(float f);

        void onClose();
    }

    public PopupDrawerLayout(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public void m18573b() {
        post(new RunnableC1769b());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f4223c.continueSettling(false)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f4230j) {
            if (this.f4240t == null) {
                this.f4240t = new Paint();
                this.f4241u = new Rect(0, 0, getMeasuredHeight(), XPopupUtils.m4755c());
            }
            this.f4240t.setColor(((Integer) this.f4228h.evaluate(this.f4231k, Integer.valueOf(this.f4229i), Integer.valueOf(XPopup.f17218c))).intValue());
            canvas.drawRect(this.f4241u, this.f4240t);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4233m = getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4222b = null;
        this.f4231k = 0.0f;
        setTranslationY(this.f4233m);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f4224d = getChildAt(0);
        this.f4225e = getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f4237q = motionEvent.getX() < this.f4236p;
        this.f4236p = motionEvent.getX();
        motionEvent.getY();
        this.f4238r = m18576a(this, motionEvent.getX(), motionEvent.getY(), 1);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f4236p = 0.0f;
        }
        this.f4235o = this.f4223c.shouldInterceptTouchEvent(motionEvent);
        if (this.f4237q && !this.f4238r) {
            return this.f4235o;
        }
        if (!m18577a(this, motionEvent.getX(), motionEvent.getY())) {
            return this.f4235o;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.f4224d;
        view.layout(0, 0, view.getMeasuredWidth(), this.f4224d.getMeasuredHeight());
        if (!this.f4234n) {
            if (this.f4226f == PopupPosition.Left) {
                View view2 = this.f4225e;
                view2.layout(-view2.getMeasuredWidth(), 0, 0, getMeasuredHeight());
            } else {
                this.f4225e.layout(getMeasuredWidth(), 0, getMeasuredWidth() + this.f4225e.getMeasuredWidth(), getMeasuredHeight());
            }
            this.f4234n = true;
            return;
        }
        View view3 = this.f4225e;
        view3.layout(view3.getLeft(), this.f4225e.getTop(), this.f4225e.getRight(), this.f4225e.getBottom());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f4223c.continueSettling(true)) {
            return true;
        }
        this.f4223c.processTouchEvent(motionEvent);
        return true;
    }

    public void setDrawerPosition(PopupPosition popupPosition) {
        this.f4226f = popupPosition;
    }

    public void setOnCloseListener(AbstractC1771d dVar) {
        this.f4242v = dVar;
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4222b = null;
        this.f4226f = PopupPosition.Left;
        this.f4227g = new ShadowBgAnimator();
        this.f4228h = new ArgbEvaluator();
        this.f4229i = 0;
        this.f4230j = false;
        this.f4231k = 0.0f;
        this.f4232l = true;
        this.f4234n = false;
        this.f4235o = false;
        this.f4239s = new C1768a();
        this.f4223c = ViewDragHelper.create(this, this.f4239s);
    }

    /* renamed from: a */
    public final boolean m18576a(ViewGroup viewGroup, float f, float f2, int i) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            int[] iArr = new int[2];
            childAt.getLocationInWindow(iArr);
            if (XPopupUtils.m4776a(f, f2, new Rect(iArr[0], iArr[1], iArr[0] + childAt.getWidth(), iArr[1] + childAt.getHeight())) && (childAt instanceof ViewGroup)) {
                if (childAt instanceof ViewPager) {
                    ViewPager viewPager = (ViewPager) childAt;
                    if (i == 0) {
                        return viewPager.canScrollHorizontally(-1) || viewPager.canScrollHorizontally(1);
                    }
                    return viewPager.canScrollHorizontally(i);
                } else if (!(childAt instanceof HorizontalScrollView)) {
                    return m18576a((ViewGroup) childAt, f, f2, i);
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

    /* renamed from: a */
    public final boolean m18577a(ViewGroup viewGroup, float f, float f2) {
        return m18576a(viewGroup, f, f2, 0);
    }

    /* renamed from: a */
    public final int m18578a(int i) {
        PopupPosition popupPosition = this.f4226f;
        if (popupPosition == PopupPosition.Left) {
            if (i < (-this.f4225e.getMeasuredWidth())) {
                i = -this.f4225e.getMeasuredWidth();
            }
            if (i > 0) {
                return 0;
            }
            return i;
        } else if (popupPosition != PopupPosition.Right) {
            return i;
        } else {
            if (i < getMeasuredWidth() - this.f4225e.getMeasuredWidth()) {
                i = getMeasuredWidth() - this.f4225e.getMeasuredWidth();
            }
            return i > getMeasuredWidth() ? getMeasuredWidth() : i;
        }
    }

    /* renamed from: a */
    public void m18579a() {
        if (!this.f4223c.continueSettling(true)) {
            post(new RunnableC1770c());
        }
    }
}
