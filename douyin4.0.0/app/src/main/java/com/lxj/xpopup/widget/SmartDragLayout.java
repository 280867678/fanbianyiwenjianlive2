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
import com.lxj.xpopup.p275a.ShadowBgAnimator;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class SmartDragLayout extends FrameLayout implements NestedScrollingParent {

    /* renamed from: o */
    private static final String f28215o = "SmartDragLayout";

    /* renamed from: a */
    OverScroller f28216a;

    /* renamed from: b */
    VelocityTracker f28217b;

    /* renamed from: c */
    ShadowBgAnimator f28218c;

    /* renamed from: d */
    boolean f28219d;

    /* renamed from: e */
    boolean f28220e;

    /* renamed from: f */
    boolean f28221f;

    /* renamed from: g */
    boolean f28222g;

    /* renamed from: h */
    LayoutStatus f28223h;

    /* renamed from: i */
    int f28224i;

    /* renamed from: j */
    int f28225j;

    /* renamed from: k */
    int f28226k;

    /* renamed from: l */
    float f28227l;

    /* renamed from: m */
    float f28228m;

    /* renamed from: n */
    boolean f28229n;

    /* renamed from: p */
    private View f28230p;

    /* renamed from: q */
    private AbstractC4985a f28231q;

    /* renamed from: com.lxj.xpopup.widget.SmartDragLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4985a {
        /* renamed from: a */
        void mo12802a();

        /* renamed from: b */
        void mo12801b();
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
        this.f28218c = new ShadowBgAnimator();
        this.f28219d = true;
        this.f28220e = true;
        this.f28221f = true;
        this.f28222g = false;
        this.f28223h = LayoutStatus.Close;
        if (this.f28219d) {
            this.f28216a = new OverScroller(context);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        this.f28230p = view;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f28224i = this.f28230p.getMeasuredHeight();
        this.f28225j = 0;
        int measuredWidth = (getMeasuredWidth() / 2) - (this.f28230p.getMeasuredWidth() / 2);
        if (this.f28219d) {
            this.f28230p.layout(measuredWidth, getMeasuredHeight(), this.f28230p.getMeasuredWidth() + measuredWidth, getMeasuredHeight() + this.f28224i);
            if (this.f28223h == LayoutStatus.Open) {
                scrollTo(getScrollX(), getScrollY() - (this.f28226k - this.f28224i));
            }
        } else {
            this.f28230p.layout(measuredWidth, getMeasuredHeight() - this.f28230p.getMeasuredHeight(), this.f28230p.getMeasuredWidth() + measuredWidth, getMeasuredHeight());
        }
        this.f28226k = this.f28224i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f28222g = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f28216a.computeScrollOffset()) {
            this.f28227l = 0.0f;
            this.f28228m = 0.0f;
            return false;
        }
        switch (motionEvent.getAction()) {
            case 0:
                if (this.f28219d) {
                    this.f28217b = VelocityTracker.obtain();
                }
                this.f28227l = motionEvent.getX();
                this.f28228m = motionEvent.getY();
                return true;
            case 1:
            case 3:
                Rect rect = new Rect();
                this.f28230p.getGlobalVisibleRect(rect);
                if (!XPopupUtils.m13096a(motionEvent.getRawX(), motionEvent.getRawY(), rect) && this.f28220e && ((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f28227l, 2.0d) + Math.pow(motionEvent.getY() - this.f28228m, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    performClick();
                }
                if (!this.f28219d) {
                    return true;
                }
                if (this.f28217b.getYVelocity() > 1500.0f) {
                    m12806b();
                } else {
                    m12804c();
                }
                this.f28217b.clear();
                this.f28217b.recycle();
                return true;
            case 2:
                if (!this.f28219d) {
                    return true;
                }
                this.f28217b.addMovement(motionEvent);
                this.f28217b.computeCurrentVelocity(1000);
                scrollTo(getScrollX(), getScrollY() - ((int) (motionEvent.getY() - this.f28228m)));
                this.f28228m = motionEvent.getY();
                return true;
            default:
                return true;
        }
    }

    /* renamed from: c */
    private void m12804c() {
        if (this.f28219d) {
            this.f28216a.startScroll(getScrollX(), getScrollY(), 0, (getScrollY() > (this.f28229n ? this.f28224i - this.f28225j : (this.f28224i - this.f28225j) * 2) / 3 ? this.f28224i : this.f28225j) - getScrollY(), XPopup.m13184c());
            ViewCompat.m38979h(this);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        int i3 = this.f28224i;
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.f28225j;
        if (i2 < i4) {
            i2 = i4;
        }
        int i5 = this.f28225j;
        float f = ((i2 - i5) * 1.0f) / (this.f28224i - i5);
        this.f28229n = i2 > getScrollY();
        if (this.f28221f) {
            setBackgroundColor(this.f28218c.m13194a(f));
        }
        if (this.f28231q != null) {
            if (this.f28222g && f == 0.0f && this.f28223h != LayoutStatus.Close) {
                this.f28223h = LayoutStatus.Close;
                this.f28231q.mo12802a();
            } else if (f == 1.0f && this.f28223h != LayoutStatus.Open) {
                this.f28223h = LayoutStatus.Open;
                this.f28231q.mo12801b();
            }
        }
        super.scrollTo(i, i2);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f28216a.computeScrollOffset()) {
            scrollTo(this.f28216a.getCurrX(), this.f28216a.getCurrY());
            ViewCompat.m38979h(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f28229n = false;
        this.f28222g = false;
        setTranslationY(0.0f);
    }

    /* renamed from: a */
    public void m12809a() {
        this.f28223h = LayoutStatus.Opening;
        post(new Runnable() { // from class: com.lxj.xpopup.widget.SmartDragLayout.1
            @Override // java.lang.Runnable
            public void run() {
                SmartDragLayout smartDragLayout = SmartDragLayout.this;
                smartDragLayout.m12808a(smartDragLayout.f28224i - SmartDragLayout.this.getScrollY());
            }
        });
    }

    /* renamed from: b */
    public void m12806b() {
        this.f28222g = true;
        this.f28223h = LayoutStatus.Closing;
        post(new Runnable() { // from class: com.lxj.xpopup.widget.SmartDragLayout.2
            @Override // java.lang.Runnable
            public void run() {
                SmartDragLayout smartDragLayout = SmartDragLayout.this;
                smartDragLayout.m12808a(smartDragLayout.f28225j - SmartDragLayout.this.getScrollY());
            }
        });
    }

    /* renamed from: a */
    public void m12808a(final int i) {
        post(new Runnable() { // from class: com.lxj.xpopup.widget.SmartDragLayout.3
            @Override // java.lang.Runnable
            public void run() {
                SmartDragLayout.this.f28216a.startScroll(SmartDragLayout.this.getScrollX(), SmartDragLayout.this.getScrollY(), 0, i, XPopup.m13184c());
                ViewCompat.m38979h(SmartDragLayout.this);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return i == 2 && this.f28219d;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f28216a.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        m12804c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        scrollTo(getScrollX(), getScrollY() + i4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            int scrollY = getScrollY() + i2;
            if (scrollY < this.f28224i) {
                iArr[1] = i2;
            }
            scrollTo(getScrollX(), scrollY);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if ((getScrollY() > this.f28225j && getScrollY() < this.f28224i) && f2 < -1500.0f) {
            m12806b();
        }
        return false;
    }

    /* renamed from: a */
    public void m12807a(boolean z) {
        this.f28219d = z;
    }

    /* renamed from: b */
    public void m12805b(boolean z) {
        this.f28220e = z;
    }

    /* renamed from: c */
    public void m12803c(boolean z) {
        this.f28221f = z;
    }

    public void setOnCloseListener(AbstractC4985a aVar) {
        this.f28231q = aVar;
    }
}
