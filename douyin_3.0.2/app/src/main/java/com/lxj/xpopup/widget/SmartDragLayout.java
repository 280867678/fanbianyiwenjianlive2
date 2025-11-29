package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ViewCompat;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.p251a.ShadowBgAnimator;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class SmartDragLayout extends FrameLayout implements NestedScrollingParent {

    /* renamed from: o */
    private static final String f26031o = "SmartDragLayout";

    /* renamed from: a */
    OverScroller f26032a;

    /* renamed from: b */
    VelocityTracker f26033b;

    /* renamed from: c */
    ShadowBgAnimator f26034c;

    /* renamed from: d */
    boolean f26035d;

    /* renamed from: e */
    boolean f26036e;

    /* renamed from: f */
    boolean f26037f;

    /* renamed from: g */
    boolean f26038g;

    /* renamed from: h */
    LayoutStatus f26039h;

    /* renamed from: i */
    int f26040i;

    /* renamed from: j */
    int f26041j;

    /* renamed from: k */
    int f26042k;

    /* renamed from: l */
    float f26043l;

    /* renamed from: m */
    float f26044m;

    /* renamed from: n */
    boolean f26045n;

    /* renamed from: p */
    private View f26046p;

    /* renamed from: q */
    private AbstractC4596a f26047q;

    /* renamed from: com.lxj.xpopup.widget.SmartDragLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4596a {
        /* renamed from: a */
        void mo10389a();

        /* renamed from: b */
        void mo10388b();
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    public SmartDragLayout(Context context) {
        this(context, null);
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26034c = new ShadowBgAnimator();
        this.f26035d = true;
        this.f26036e = true;
        this.f26037f = true;
        this.f26038g = false;
        this.f26039h = LayoutStatus.Close;
        if (this.f26035d) {
            this.f26032a = new OverScroller(context);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        this.f26046p = view;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f26040i = this.f26046p.getMeasuredHeight();
        this.f26041j = 0;
        int measuredWidth = (getMeasuredWidth() / 2) - (this.f26046p.getMeasuredWidth() / 2);
        if (this.f26035d) {
            this.f26046p.layout(measuredWidth, getMeasuredHeight(), this.f26046p.getMeasuredWidth() + measuredWidth, getMeasuredHeight() + this.f26040i);
            if (this.f26039h == LayoutStatus.Open) {
                scrollTo(getScrollX(), getScrollY() - (this.f26042k - this.f26040i));
            }
        } else {
            this.f26046p.layout(measuredWidth, getMeasuredHeight() - this.f26046p.getMeasuredHeight(), this.f26046p.getMeasuredWidth() + measuredWidth, getMeasuredHeight());
        }
        this.f26042k = this.f26040i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f26038g = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f26032a.computeScrollOffset()) {
            this.f26043l = 0.0f;
            this.f26044m = 0.0f;
            return false;
        }
        switch (motionEvent.getAction()) {
            case 0:
                if (this.f26035d) {
                    this.f26033b = VelocityTracker.obtain();
                }
                this.f26043l = motionEvent.getX();
                this.f26044m = motionEvent.getY();
                return true;
            case 1:
            case 3:
                Rect rect = new Rect();
                this.f26046p.getGlobalVisibleRect(rect);
                if (!XPopupUtils.m10694a(motionEvent.getRawX(), motionEvent.getRawY(), rect) && this.f26036e && ((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f26043l, 2.0d) + Math.pow(motionEvent.getY() - this.f26044m, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    performClick();
                }
                if (!this.f26035d) {
                    return true;
                }
                if (this.f26033b.getYVelocity() > 1500.0f) {
                    m10393b();
                } else {
                    m10391c();
                }
                this.f26033b.clear();
                this.f26033b.recycle();
                return true;
            case 2:
                if (!this.f26035d) {
                    return true;
                }
                this.f26033b.addMovement(motionEvent);
                this.f26033b.computeCurrentVelocity(1000);
                scrollTo(getScrollX(), getScrollY() - ((int) (motionEvent.getY() - this.f26044m)));
                this.f26044m = motionEvent.getY();
                return true;
            default:
                return true;
        }
    }

    /* renamed from: c */
    private void m10391c() {
        if (this.f26035d) {
            this.f26032a.startScroll(getScrollX(), getScrollY(), 0, (getScrollY() > (this.f26045n ? this.f26040i - this.f26041j : (this.f26040i - this.f26041j) * 2) / 3 ? this.f26040i : this.f26041j) - getScrollY(), XPopup.m10782c());
            ViewCompat.m35217h(this);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        int i3 = this.f26040i;
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.f26041j;
        if (i2 < i4) {
            i2 = i4;
        }
        int i5 = this.f26041j;
        float f = ((i2 - i5) * 1.0f) / (this.f26040i - i5);
        this.f26045n = i2 > getScrollY();
        if (this.f26037f) {
            setBackgroundColor(this.f26034c.m10792a(f));
        }
        if (this.f26047q != null) {
            if (this.f26038g && f == 0.0f && this.f26039h != LayoutStatus.Close) {
                this.f26039h = LayoutStatus.Close;
                this.f26047q.mo10389a();
            } else if (f == 1.0f && this.f26039h != LayoutStatus.Open) {
                this.f26039h = LayoutStatus.Open;
                this.f26047q.mo10388b();
            }
        }
        super.scrollTo(i, i2);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f26032a.computeScrollOffset()) {
            scrollTo(this.f26032a.getCurrX(), this.f26032a.getCurrY());
            ViewCompat.m35217h(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f26045n = false;
        this.f26038g = false;
        setTranslationY(0.0f);
    }

    /* renamed from: a */
    public void m10396a() {
        this.f26039h = LayoutStatus.Opening;
        post(new Runnable() { // from class: com.lxj.xpopup.widget.SmartDragLayout.1
            @Override // java.lang.Runnable
            public void run() {
                SmartDragLayout smartDragLayout = SmartDragLayout.this;
                smartDragLayout.m10395a(smartDragLayout.f26040i - SmartDragLayout.this.getScrollY());
            }
        });
    }

    /* renamed from: b */
    public void m10393b() {
        this.f26038g = true;
        this.f26039h = LayoutStatus.Closing;
        post(new Runnable() { // from class: com.lxj.xpopup.widget.SmartDragLayout.2
            @Override // java.lang.Runnable
            public void run() {
                SmartDragLayout smartDragLayout = SmartDragLayout.this;
                smartDragLayout.m10395a(smartDragLayout.f26041j - SmartDragLayout.this.getScrollY());
            }
        });
    }

    /* renamed from: a */
    public void m10395a(final int i) {
        post(new Runnable() { // from class: com.lxj.xpopup.widget.SmartDragLayout.3
            @Override // java.lang.Runnable
            public void run() {
                SmartDragLayout.this.f26032a.startScroll(SmartDragLayout.this.getScrollX(), SmartDragLayout.this.getScrollY(), 0, i, XPopup.m10782c());
                ViewCompat.m35217h(SmartDragLayout.this);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return i == 2 && this.f26035d;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f26032a.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        m10391c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        scrollTo(getScrollX(), getScrollY() + i4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            int scrollY = getScrollY() + i2;
            if (scrollY < this.f26040i) {
                iArr[1] = i2;
            }
            scrollTo(getScrollX(), scrollY);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if ((getScrollY() > this.f26041j && getScrollY() < this.f26040i) && f2 < -1500.0f) {
            m10393b();
        }
        return false;
    }

    /* renamed from: a */
    public void m10394a(boolean z) {
        this.f26035d = z;
    }

    /* renamed from: b */
    public void m10392b(boolean z) {
        this.f26036e = z;
    }

    /* renamed from: c */
    public void m10390c(boolean z) {
        this.f26037f = z;
    }

    public void setOnCloseListener(AbstractC4596a aVar) {
        this.f26047q = aVar;
    }
}
