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
import androidx.customview.p037a.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.p275a.ShadowBgAnimator;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class PopupDrawerLayout extends FrameLayout {

    /* renamed from: a */
    LayoutStatus f28189a;

    /* renamed from: b */
    ViewDragHelper f28190b;

    /* renamed from: c */
    View f28191c;

    /* renamed from: d */
    View f28192d;

    /* renamed from: e */
    public PopupPosition f28193e;

    /* renamed from: f */
    ShadowBgAnimator f28194f;

    /* renamed from: g */
    ArgbEvaluator f28195g;

    /* renamed from: h */
    int f28196h;

    /* renamed from: i */
    public boolean f28197i;

    /* renamed from: j */
    float f28198j;

    /* renamed from: k */
    public boolean f28199k;

    /* renamed from: l */
    float f28200l;

    /* renamed from: m */
    boolean f28201m;

    /* renamed from: n */
    boolean f28202n;

    /* renamed from: o */
    float f28203o;

    /* renamed from: p */
    float f28204p;

    /* renamed from: q */
    boolean f28205q;

    /* renamed from: r */
    boolean f28206r;

    /* renamed from: s */
    ViewDragHelper.AbstractC0664a f28207s;

    /* renamed from: t */
    Paint f28208t;

    /* renamed from: u */
    Rect f28209u;

    /* renamed from: v */
    public boolean f28210v;

    /* renamed from: w */
    private AbstractC4981a f28211w;

    /* renamed from: com.lxj.xpopup.widget.PopupDrawerLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4981a {
        /* renamed from: a */
        void mo12812a();

        /* renamed from: a */
        void mo12811a(float f);

        /* renamed from: b */
        void mo12810b();
    }

    public PopupDrawerLayout(Context context) {
        this(context, null);
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28189a = null;
        this.f28193e = PopupPosition.Left;
        this.f28194f = new ShadowBgAnimator();
        this.f28195g = new ArgbEvaluator();
        this.f28196h = 0;
        this.f28197i = false;
        this.f28198j = 0.0f;
        this.f28199k = true;
        this.f28201m = false;
        this.f28202n = false;
        this.f28207s = new ViewDragHelper.AbstractC0664a() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.1
            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: a */
            public int mo12818a(@NonNull View view) {
                return 1;
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: b */
            public boolean mo12814b(@NonNull View view, int i2) {
                return !PopupDrawerLayout.this.f28190b.m38068a(true);
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: a */
            public int mo12816a(@NonNull View view, int i2, int i3) {
                return view == PopupDrawerLayout.this.f28191c ? i2 : PopupDrawerLayout.this.m12824a(i2);
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: a */
            public void mo12815a(@NonNull View view, int i2, int i3, int i4, int i5) {
                super.mo12815a(view, i2, i3, i4, i5);
                if (view == PopupDrawerLayout.this.f28191c) {
                    PopupDrawerLayout.this.f28191c.layout(0, 0, PopupDrawerLayout.this.f28191c.getMeasuredWidth(), PopupDrawerLayout.this.f28191c.getMeasuredHeight());
                    PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                    int a = popupDrawerLayout.m12824a(popupDrawerLayout.f28192d.getLeft() + i4);
                    PopupDrawerLayout.this.f28192d.layout(a, PopupDrawerLayout.this.f28192d.getTop(), PopupDrawerLayout.this.f28192d.getMeasuredWidth() + a, PopupDrawerLayout.this.f28192d.getBottom());
                    m12813d(a);
                    return;
                }
                m12813d(i2);
            }

            /* renamed from: d */
            private void m12813d(int i2) {
                if (PopupDrawerLayout.this.f28193e == PopupPosition.Left) {
                    PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                    popupDrawerLayout.f28198j = ((popupDrawerLayout.f28192d.getMeasuredWidth() + i2) * 1.0f) / PopupDrawerLayout.this.f28192d.getMeasuredWidth();
                    if (!(i2 != (-PopupDrawerLayout.this.f28192d.getMeasuredWidth()) || PopupDrawerLayout.this.f28211w == null || PopupDrawerLayout.this.f28189a == LayoutStatus.Close)) {
                        PopupDrawerLayout.this.f28189a = LayoutStatus.Close;
                        PopupDrawerLayout.this.f28211w.mo12812a();
                    }
                } else if (PopupDrawerLayout.this.f28193e == PopupPosition.Right) {
                    PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                    popupDrawerLayout2.f28198j = ((popupDrawerLayout2.getMeasuredWidth() - i2) * 1.0f) / PopupDrawerLayout.this.f28192d.getMeasuredWidth();
                    if (!(i2 != PopupDrawerLayout.this.getMeasuredWidth() || PopupDrawerLayout.this.f28211w == null || PopupDrawerLayout.this.f28189a == LayoutStatus.Close)) {
                        PopupDrawerLayout.this.f28189a = LayoutStatus.Close;
                        PopupDrawerLayout.this.f28211w.mo12812a();
                    }
                }
                if (PopupDrawerLayout.this.f28199k) {
                    PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                    popupDrawerLayout3.setBackgroundColor(popupDrawerLayout3.f28194f.m13194a(PopupDrawerLayout.this.f28198j));
                }
                if (PopupDrawerLayout.this.f28211w != null) {
                    PopupDrawerLayout.this.f28211w.mo12811a(PopupDrawerLayout.this.f28198j);
                    if (PopupDrawerLayout.this.f28198j == 1.0f && PopupDrawerLayout.this.f28189a != LayoutStatus.Open) {
                        PopupDrawerLayout.this.f28189a = LayoutStatus.Open;
                        PopupDrawerLayout.this.f28211w.mo12810b();
                    }
                }
            }

            @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
            /* renamed from: a */
            public void mo12817a(@NonNull View view, float f, float f2) {
                int i2;
                super.mo12817a(view, f, f2);
                if (view == PopupDrawerLayout.this.f28191c && f == 0.0f) {
                    PopupDrawerLayout.this.m12819b();
                } else if (view != PopupDrawerLayout.this.f28192d || !PopupDrawerLayout.this.f28205q || PopupDrawerLayout.this.f28206r || f >= -500.0f) {
                    if (PopupDrawerLayout.this.f28193e == PopupPosition.Left) {
                        if (f < -1000.0f) {
                            i2 = -PopupDrawerLayout.this.f28192d.getMeasuredWidth();
                        } else {
                            i2 = PopupDrawerLayout.this.f28192d.getLeft() < (-PopupDrawerLayout.this.f28192d.getMeasuredWidth()) / 2 ? -PopupDrawerLayout.this.f28192d.getMeasuredWidth() : 0;
                        }
                    } else if (f > 1000.0f) {
                        i2 = PopupDrawerLayout.this.getMeasuredWidth();
                    } else {
                        i2 = view.getLeft() < PopupDrawerLayout.this.getMeasuredWidth() - (PopupDrawerLayout.this.f28192d.getMeasuredWidth() / 2) ? PopupDrawerLayout.this.getMeasuredWidth() - PopupDrawerLayout.this.f28192d.getMeasuredWidth() : PopupDrawerLayout.this.getMeasuredWidth();
                    }
                    PopupDrawerLayout.this.f28190b.m38073a(PopupDrawerLayout.this.f28192d, i2, view.getTop());
                    ViewCompat.m38979h(PopupDrawerLayout.this);
                } else {
                    PopupDrawerLayout.this.m12819b();
                }
            }
        };
        this.f28210v = true;
        this.f28190b = ViewDragHelper.m38069a(this, this.f28207s);
    }

    public void setDrawerPosition(PopupPosition popupPosition) {
        this.f28193e = popupPosition;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f28191c = getChildAt(0);
        this.f28192d = getChildAt(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f28200l = getTranslationY();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.f28191c;
        view.layout(0, 0, view.getMeasuredWidth(), this.f28191c.getMeasuredHeight());
        if (!this.f28201m) {
            if (this.f28193e == PopupPosition.Left) {
                View view2 = this.f28192d;
                view2.layout(-view2.getMeasuredWidth(), 0, 0, getMeasuredHeight());
            } else {
                this.f28192d.layout(getMeasuredWidth(), 0, getMeasuredWidth() + this.f28192d.getMeasuredWidth(), getMeasuredHeight());
            }
            this.f28201m = true;
            return;
        }
        View view3 = this.f28192d;
        view3.layout(view3.getLeft(), this.f28192d.getTop(), this.f28192d.getRight(), this.f28192d.getBottom());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f28205q = motionEvent.getX() < this.f28203o;
        this.f28203o = motionEvent.getX();
        this.f28204p = motionEvent.getY();
        this.f28206r = m12822a(this, motionEvent.getX(), motionEvent.getY(), 1);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f28203o = 0.0f;
            this.f28204p = 0.0f;
        }
        this.f28202n = this.f28190b.m38076a(motionEvent);
        if (this.f28205q && !this.f28206r) {
            return this.f28202n;
        }
        if (!m12823a(this, motionEvent.getX(), motionEvent.getY())) {
            return this.f28202n;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private boolean m12822a(ViewGroup viewGroup, float f, float f2, int i) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            int[] iArr = new int[2];
            childAt.getLocationInWindow(iArr);
            if (XPopupUtils.m13096a(f, f2, new Rect(iArr[0], iArr[1], iArr[0] + childAt.getWidth(), iArr[1] + childAt.getHeight())) && (childAt instanceof ViewGroup)) {
                if (childAt instanceof ViewPager) {
                    ViewPager viewPager = (ViewPager) childAt;
                    if (i == 0) {
                        return viewPager.canScrollHorizontally(-1) || viewPager.canScrollHorizontally(1);
                    }
                    return viewPager.canScrollHorizontally(i);
                } else if (!(childAt instanceof HorizontalScrollView)) {
                    return m12822a((ViewGroup) childAt, f, f2, i);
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
    private boolean m12823a(ViewGroup viewGroup, float f, float f2) {
        return m12822a(viewGroup, f, f2, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f28190b.m38068a(true)) {
            return true;
        }
        this.f28190b.m38060b(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m12824a(int i) {
        if (this.f28193e == PopupPosition.Left) {
            if (i < (-this.f28192d.getMeasuredWidth())) {
                i = -this.f28192d.getMeasuredWidth();
            }
            if (i > 0) {
                return 0;
            }
            return i;
        } else if (this.f28193e != PopupPosition.Right) {
            return i;
        } else {
            if (i < getMeasuredWidth() - this.f28192d.getMeasuredWidth()) {
                i = getMeasuredWidth() - this.f28192d.getMeasuredWidth();
            }
            return i > getMeasuredWidth() ? getMeasuredWidth() : i;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f28190b.m38068a(false)) {
            ViewCompat.m38979h(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f28197i) {
            if (this.f28208t == null) {
                this.f28208t = new Paint();
                this.f28209u = new Rect(0, 0, getMeasuredHeight(), XPopupUtils.m13097a());
            }
            this.f28208t.setColor(((Integer) this.f28195g.evaluate(this.f28198j, Integer.valueOf(this.f28196h), Integer.valueOf(XPopup.f27787a))).intValue());
            canvas.drawRect(this.f28209u, this.f28208t);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f28189a = null;
        this.f28198j = 0.0f;
        setTranslationY(this.f28200l);
    }

    /* renamed from: a */
    public void m12825a() {
        post(new Runnable() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.2
            @Override // java.lang.Runnable
            public void run() {
                PopupDrawerLayout.this.f28190b.m38073a(PopupDrawerLayout.this.f28192d, PopupDrawerLayout.this.f28193e == PopupPosition.Left ? 0 : PopupDrawerLayout.this.f28192d.getLeft() - PopupDrawerLayout.this.f28192d.getMeasuredWidth(), 0);
                ViewCompat.m38979h(PopupDrawerLayout.this);
            }
        });
    }

    /* renamed from: b */
    public void m12819b() {
        if (!this.f28190b.m38068a(true) && this.f28210v) {
            post(new Runnable() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    PopupDrawerLayout.this.f28190b.m38073a(PopupDrawerLayout.this.f28192d, PopupDrawerLayout.this.f28193e == PopupPosition.Left ? -PopupDrawerLayout.this.f28192d.getMeasuredWidth() : PopupDrawerLayout.this.getMeasuredWidth(), 0);
                    ViewCompat.m38979h(PopupDrawerLayout.this);
                }
            });
        }
    }

    public void setOnCloseListener(AbstractC4981a aVar) {
        this.f28211w = aVar;
    }
}
