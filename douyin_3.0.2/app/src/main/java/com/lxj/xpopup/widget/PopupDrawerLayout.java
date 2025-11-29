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
import androidx.customview.p034a.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.p251a.ShadowBgAnimator;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class PopupDrawerLayout extends FrameLayout {

    /* renamed from: a */
    LayoutStatus f26005a;

    /* renamed from: b */
    ViewDragHelper f26006b;

    /* renamed from: c */
    View f26007c;

    /* renamed from: d */
    View f26008d;

    /* renamed from: e */
    public PopupPosition f26009e;

    /* renamed from: f */
    ShadowBgAnimator f26010f;

    /* renamed from: g */
    ArgbEvaluator f26011g;

    /* renamed from: h */
    int f26012h;

    /* renamed from: i */
    public boolean f26013i;

    /* renamed from: j */
    float f26014j;

    /* renamed from: k */
    public boolean f26015k;

    /* renamed from: l */
    float f26016l;

    /* renamed from: m */
    boolean f26017m;

    /* renamed from: n */
    boolean f26018n;

    /* renamed from: o */
    float f26019o;

    /* renamed from: p */
    float f26020p;

    /* renamed from: q */
    boolean f26021q;

    /* renamed from: r */
    boolean f26022r;

    /* renamed from: s */
    ViewDragHelper.AbstractC0530a f26023s;

    /* renamed from: t */
    Paint f26024t;

    /* renamed from: u */
    Rect f26025u;

    /* renamed from: v */
    public boolean f26026v;

    /* renamed from: w */
    private AbstractC4592a f26027w;

    /* renamed from: com.lxj.xpopup.widget.PopupDrawerLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4592a {
        /* renamed from: a */
        void mo10399a();

        /* renamed from: a */
        void mo10398a(float f);

        /* renamed from: b */
        void mo10397b();
    }

    public PopupDrawerLayout(Context context) {
        this(context, null);
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26005a = null;
        this.f26009e = PopupPosition.Left;
        this.f26010f = new ShadowBgAnimator();
        this.f26011g = new ArgbEvaluator();
        this.f26012h = 0;
        this.f26013i = false;
        this.f26014j = 0.0f;
        this.f26015k = true;
        this.f26017m = false;
        this.f26018n = false;
        this.f26023s = new ViewDragHelper.AbstractC0530a() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.1
            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: a */
            public int mo10405a(@NonNull View view) {
                return 1;
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: b */
            public boolean mo10401b(@NonNull View view, int i2) {
                return !PopupDrawerLayout.this.f26006b.m34364a(true);
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: a */
            public int mo10403a(@NonNull View view, int i2, int i3) {
                return view == PopupDrawerLayout.this.f26007c ? i2 : PopupDrawerLayout.this.m10411a(i2);
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: a */
            public void mo10402a(@NonNull View view, int i2, int i3, int i4, int i5) {
                super.mo10402a(view, i2, i3, i4, i5);
                if (view == PopupDrawerLayout.this.f26007c) {
                    PopupDrawerLayout.this.f26007c.layout(0, 0, PopupDrawerLayout.this.f26007c.getMeasuredWidth(), PopupDrawerLayout.this.f26007c.getMeasuredHeight());
                    PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                    int a = popupDrawerLayout.m10411a(popupDrawerLayout.f26008d.getLeft() + i4);
                    PopupDrawerLayout.this.f26008d.layout(a, PopupDrawerLayout.this.f26008d.getTop(), PopupDrawerLayout.this.f26008d.getMeasuredWidth() + a, PopupDrawerLayout.this.f26008d.getBottom());
                    m10400d(a);
                    return;
                }
                m10400d(i2);
            }

            /* renamed from: d */
            private void m10400d(int i2) {
                if (PopupDrawerLayout.this.f26009e == PopupPosition.Left) {
                    PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                    popupDrawerLayout.f26014j = ((popupDrawerLayout.f26008d.getMeasuredWidth() + i2) * 1.0f) / PopupDrawerLayout.this.f26008d.getMeasuredWidth();
                    if (!(i2 != (-PopupDrawerLayout.this.f26008d.getMeasuredWidth()) || PopupDrawerLayout.this.f26027w == null || PopupDrawerLayout.this.f26005a == LayoutStatus.Close)) {
                        PopupDrawerLayout.this.f26005a = LayoutStatus.Close;
                        PopupDrawerLayout.this.f26027w.mo10399a();
                    }
                } else if (PopupDrawerLayout.this.f26009e == PopupPosition.Right) {
                    PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                    popupDrawerLayout2.f26014j = ((popupDrawerLayout2.getMeasuredWidth() - i2) * 1.0f) / PopupDrawerLayout.this.f26008d.getMeasuredWidth();
                    if (!(i2 != PopupDrawerLayout.this.getMeasuredWidth() || PopupDrawerLayout.this.f26027w == null || PopupDrawerLayout.this.f26005a == LayoutStatus.Close)) {
                        PopupDrawerLayout.this.f26005a = LayoutStatus.Close;
                        PopupDrawerLayout.this.f26027w.mo10399a();
                    }
                }
                if (PopupDrawerLayout.this.f26015k) {
                    PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                    popupDrawerLayout3.setBackgroundColor(popupDrawerLayout3.f26010f.m10792a(PopupDrawerLayout.this.f26014j));
                }
                if (PopupDrawerLayout.this.f26027w != null) {
                    PopupDrawerLayout.this.f26027w.mo10398a(PopupDrawerLayout.this.f26014j);
                    if (PopupDrawerLayout.this.f26014j == 1.0f && PopupDrawerLayout.this.f26005a != LayoutStatus.Open) {
                        PopupDrawerLayout.this.f26005a = LayoutStatus.Open;
                        PopupDrawerLayout.this.f26027w.mo10397b();
                    }
                }
            }

            @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
            /* renamed from: a */
            public void mo10404a(@NonNull View view, float f, float f2) {
                int i2;
                super.mo10404a(view, f, f2);
                if (view == PopupDrawerLayout.this.f26007c && f == 0.0f) {
                    PopupDrawerLayout.this.m10406b();
                } else if (view != PopupDrawerLayout.this.f26008d || !PopupDrawerLayout.this.f26021q || PopupDrawerLayout.this.f26022r || f >= -500.0f) {
                    if (PopupDrawerLayout.this.f26009e == PopupPosition.Left) {
                        if (f < -1000.0f) {
                            i2 = -PopupDrawerLayout.this.f26008d.getMeasuredWidth();
                        } else {
                            i2 = PopupDrawerLayout.this.f26008d.getLeft() < (-PopupDrawerLayout.this.f26008d.getMeasuredWidth()) / 2 ? -PopupDrawerLayout.this.f26008d.getMeasuredWidth() : 0;
                        }
                    } else if (f > 1000.0f) {
                        i2 = PopupDrawerLayout.this.getMeasuredWidth();
                    } else {
                        i2 = view.getLeft() < PopupDrawerLayout.this.getMeasuredWidth() - (PopupDrawerLayout.this.f26008d.getMeasuredWidth() / 2) ? PopupDrawerLayout.this.getMeasuredWidth() - PopupDrawerLayout.this.f26008d.getMeasuredWidth() : PopupDrawerLayout.this.getMeasuredWidth();
                    }
                    PopupDrawerLayout.this.f26006b.m34369a(PopupDrawerLayout.this.f26008d, i2, view.getTop());
                    ViewCompat.m35217h(PopupDrawerLayout.this);
                } else {
                    PopupDrawerLayout.this.m10406b();
                }
            }
        };
        this.f26026v = true;
        this.f26006b = ViewDragHelper.m34365a(this, this.f26023s);
    }

    public void setDrawerPosition(PopupPosition popupPosition) {
        this.f26009e = popupPosition;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f26007c = getChildAt(0);
        this.f26008d = getChildAt(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f26016l = getTranslationY();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.f26007c;
        view.layout(0, 0, view.getMeasuredWidth(), this.f26007c.getMeasuredHeight());
        if (!this.f26017m) {
            if (this.f26009e == PopupPosition.Left) {
                View view2 = this.f26008d;
                view2.layout(-view2.getMeasuredWidth(), 0, 0, getMeasuredHeight());
            } else {
                this.f26008d.layout(getMeasuredWidth(), 0, getMeasuredWidth() + this.f26008d.getMeasuredWidth(), getMeasuredHeight());
            }
            this.f26017m = true;
            return;
        }
        View view3 = this.f26008d;
        view3.layout(view3.getLeft(), this.f26008d.getTop(), this.f26008d.getRight(), this.f26008d.getBottom());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f26021q = motionEvent.getX() < this.f26019o;
        this.f26019o = motionEvent.getX();
        this.f26020p = motionEvent.getY();
        this.f26022r = m10409a(this, motionEvent.getX(), motionEvent.getY(), 1);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f26019o = 0.0f;
            this.f26020p = 0.0f;
        }
        this.f26018n = this.f26006b.m34372a(motionEvent);
        if (this.f26021q && !this.f26022r) {
            return this.f26018n;
        }
        if (!m10410a(this, motionEvent.getX(), motionEvent.getY())) {
            return this.f26018n;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private boolean m10409a(ViewGroup viewGroup, float f, float f2, int i) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            int[] iArr = new int[2];
            childAt.getLocationInWindow(iArr);
            if (XPopupUtils.m10694a(f, f2, new Rect(iArr[0], iArr[1], iArr[0] + childAt.getWidth(), iArr[1] + childAt.getHeight())) && (childAt instanceof ViewGroup)) {
                if (childAt instanceof ViewPager) {
                    ViewPager viewPager = (ViewPager) childAt;
                    if (i == 0) {
                        return viewPager.canScrollHorizontally(-1) || viewPager.canScrollHorizontally(1);
                    }
                    return viewPager.canScrollHorizontally(i);
                } else if (!(childAt instanceof HorizontalScrollView)) {
                    return m10409a((ViewGroup) childAt, f, f2, i);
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
    private boolean m10410a(ViewGroup viewGroup, float f, float f2) {
        return m10409a(viewGroup, f, f2, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f26006b.m34364a(true)) {
            return true;
        }
        this.f26006b.m34356b(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m10411a(int i) {
        if (this.f26009e == PopupPosition.Left) {
            if (i < (-this.f26008d.getMeasuredWidth())) {
                i = -this.f26008d.getMeasuredWidth();
            }
            if (i > 0) {
                return 0;
            }
            return i;
        } else if (this.f26009e != PopupPosition.Right) {
            return i;
        } else {
            if (i < getMeasuredWidth() - this.f26008d.getMeasuredWidth()) {
                i = getMeasuredWidth() - this.f26008d.getMeasuredWidth();
            }
            return i > getMeasuredWidth() ? getMeasuredWidth() : i;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f26006b.m34364a(false)) {
            ViewCompat.m35217h(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f26013i) {
            if (this.f26024t == null) {
                this.f26024t = new Paint();
                this.f26025u = new Rect(0, 0, getMeasuredHeight(), XPopupUtils.m10695a());
            }
            this.f26024t.setColor(((Integer) this.f26011g.evaluate(this.f26014j, Integer.valueOf(this.f26012h), Integer.valueOf(XPopup.f25603a))).intValue());
            canvas.drawRect(this.f26025u, this.f26024t);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f26005a = null;
        this.f26014j = 0.0f;
        setTranslationY(this.f26016l);
    }

    /* renamed from: a */
    public void m10412a() {
        post(new Runnable() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.2
            @Override // java.lang.Runnable
            public void run() {
                PopupDrawerLayout.this.f26006b.m34369a(PopupDrawerLayout.this.f26008d, PopupDrawerLayout.this.f26009e == PopupPosition.Left ? 0 : PopupDrawerLayout.this.f26008d.getLeft() - PopupDrawerLayout.this.f26008d.getMeasuredWidth(), 0);
                ViewCompat.m35217h(PopupDrawerLayout.this);
            }
        });
    }

    /* renamed from: b */
    public void m10406b() {
        if (!this.f26006b.m34364a(true) && this.f26026v) {
            post(new Runnable() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    PopupDrawerLayout.this.f26006b.m34369a(PopupDrawerLayout.this.f26008d, PopupDrawerLayout.this.f26009e == PopupPosition.Left ? -PopupDrawerLayout.this.f26008d.getMeasuredWidth() : PopupDrawerLayout.this.getMeasuredWidth(), 0);
                    ViewCompat.m35217h(PopupDrawerLayout.this);
                }
            });
        }
    }

    public void setOnCloseListener(AbstractC4592a aVar) {
        this.f26027w = aVar;
    }
}
