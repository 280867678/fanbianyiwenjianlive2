package com.lxj.xpopup.widget;

import android.content.Context;
import android.support.p001v4.view.NestedScrollingParent;
import android.support.p001v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.lxj.xpopup.enums.LayoutStatus;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p277b.ShadowBgAnimator;

/* loaded from: classes.dex */
public class SmartDragLayout extends FrameLayout implements NestedScrollingParent {

    /* renamed from: b */
    public View f4246b;

    /* renamed from: c */
    public OverScroller f4247c;

    /* renamed from: d */
    public VelocityTracker f4248d;

    /* renamed from: e */
    public ShadowBgAnimator f4249e;

    /* renamed from: f */
    public boolean f4250f;

    /* renamed from: g */
    public boolean f4251g;

    /* renamed from: h */
    public boolean f4252h;

    /* renamed from: i */
    public boolean f4253i;

    /* renamed from: j */
    public LayoutStatus f4254j;

    /* renamed from: k */
    public int f4255k;

    /* renamed from: l */
    public int f4256l;

    /* renamed from: m */
    public int f4257m;

    /* renamed from: n */
    public float f4258n;

    /* renamed from: o */
    public float f4259o;

    /* renamed from: p */
    public boolean f4260p;

    /* renamed from: q */
    public AbstractC1775d f4261q;

    /* renamed from: com.lxj.xpopup.widget.SmartDragLayout$a */
    /* loaded from: classes.dex */
    public class RunnableC1772a implements Runnable {
        public RunnableC1772a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.m18568a(smartDragLayout.f4255k - smartDragLayout.getScrollY());
        }
    }

    /* renamed from: com.lxj.xpopup.widget.SmartDragLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC1773b implements Runnable {
        public RunnableC1773b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.m18568a(smartDragLayout.f4256l - smartDragLayout.getScrollY());
        }
    }

    /* renamed from: com.lxj.xpopup.widget.SmartDragLayout$c */
    /* loaded from: classes.dex */
    public class RunnableC1774c implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ int f4264b;

        public RunnableC1774c(int i) {
            this.f4264b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.f4247c.startScroll(smartDragLayout.getScrollX(), SmartDragLayout.this.getScrollY(), 0, this.f4264b, XPopup.m4898a());
            ViewCompat.postInvalidateOnAnimation(SmartDragLayout.this);
        }
    }

    /* renamed from: com.lxj.xpopup.widget.SmartDragLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC1775d {
        /* renamed from: a */
        void mo18562a();

        void onClose();
    }

    public SmartDragLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m18569a() {
        this.f4253i = true;
        this.f4254j = LayoutStatus.Closing;
        post(new RunnableC1773b());
    }

    /* renamed from: b */
    public final void m18566b() {
        if (this.f4250f) {
            this.f4247c.startScroll(getScrollX(), getScrollY(), 0, (getScrollY() > (this.f4260p ? this.f4255k - this.f4256l : (this.f4255k - this.f4256l) * 2) / 3 ? this.f4255k : this.f4256l) - getScrollY(), XPopup.m4898a());
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* renamed from: c */
    public void m18564c() {
        this.f4254j = LayoutStatus.Opening;
        post(new RunnableC1772a());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f4247c.computeScrollOffset()) {
            scrollTo(this.f4247c.getCurrX(), this.f4247c.getCurrY());
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f4253i = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.support.p001v4.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4260p = false;
        this.f4253i = false;
        setTranslationY(0.0f);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f4255k = this.f4246b.getMeasuredHeight();
        this.f4256l = 0;
        int measuredWidth = (getMeasuredWidth() / 2) - (this.f4246b.getMeasuredWidth() / 2);
        if (this.f4250f) {
            this.f4246b.layout(measuredWidth, getMeasuredHeight(), this.f4246b.getMeasuredWidth() + measuredWidth, getMeasuredHeight() + this.f4255k);
            if (this.f4254j == LayoutStatus.Open) {
                scrollTo(getScrollX(), getScrollY() - (this.f4257m - this.f4255k));
            }
        } else {
            this.f4246b.layout(measuredWidth, getMeasuredHeight() - this.f4246b.getMeasuredHeight(), this.f4246b.getMeasuredWidth() + measuredWidth, getMeasuredHeight());
        }
        this.f4257m = this.f4255k;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if ((getScrollY() > this.f4256l && getScrollY() < this.f4255k) && f2 < -1500.0f) {
            m18569a();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            int scrollY = getScrollY() + i2;
            if (scrollY < this.f4255k) {
                iArr[1] = i2;
            }
            scrollTo(getScrollX(), scrollY);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        scrollTo(getScrollX(), getScrollY() + i4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f4247c.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return i == 2 && this.f4250f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        m18566b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        if (r0 != 3) goto L_0x00d5;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            android.widget.OverScroller r0 = r8.f4247c
            boolean r0 = r0.computeScrollOffset()
            if (r0 == 0) goto L_0x000f
            r9 = 0
            r8.f4258n = r9
            r8.f4259o = r9
            r9 = 0
            return r9
        L_0x000f:
            int r0 = r9.getAction()
            r1 = 1
            if (r0 == 0) goto L_0x00bf
            if (r0 == r1) goto L_0x004c
            r2 = 2
            if (r0 == r2) goto L_0x0020
            r2 = 3
            if (r0 == r2) goto L_0x004c
            goto L_0x00d5
        L_0x0020:
            boolean r0 = r8.f4250f
            if (r0 == 0) goto L_0x00d5
            android.view.VelocityTracker r0 = r8.f4248d
            r0.addMovement(r9)
            android.view.VelocityTracker r0 = r8.f4248d
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2)
            float r0 = r9.getY()
            float r2 = r8.f4259o
            float r0 = r0 - r2
            int r0 = (int) r0
            int r2 = r8.getScrollX()
            int r3 = r8.getScrollY()
            int r3 = r3 - r0
            r8.scrollTo(r2, r3)
            float r9 = r9.getY()
            r8.f4259o = r9
            goto L_0x00d5
        L_0x004c:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.View r2 = r8.f4246b
            r2.getGlobalVisibleRect(r0)
            float r2 = r9.getRawX()
            float r3 = r9.getRawY()
            boolean r0 = p067e.p273q.p276c.p281f.XPopupUtils.m4776a(r2, r3, r0)
            if (r0 != 0) goto L_0x009c
            boolean r0 = r8.f4251g
            if (r0 == 0) goto L_0x009c
            float r0 = r9.getX()
            float r2 = r8.f4258n
            float r0 = r0 - r2
            double r2 = (double) r0
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.pow(r2, r4)
            float r9 = r9.getY()
            float r0 = r8.f4259o
            float r9 = r9 - r0
            double r6 = (double) r9
            double r4 = java.lang.Math.pow(r6, r4)
            double r2 = r2 + r4
            double r2 = java.lang.Math.sqrt(r2)
            float r9 = (float) r2
            android.content.Context r0 = r8.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            float r0 = (float) r0
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 >= 0) goto L_0x009c
            r8.performClick()
        L_0x009c:
            boolean r9 = r8.f4250f
            if (r9 == 0) goto L_0x00d5
            android.view.VelocityTracker r9 = r8.f4248d
            float r9 = r9.getYVelocity()
            r0 = 1153138688(0x44bb8000, float:1500.0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 <= 0) goto L_0x00b1
            r8.m18569a()
            goto L_0x00b4
        L_0x00b1:
            r8.m18566b()
        L_0x00b4:
            android.view.VelocityTracker r9 = r8.f4248d
            r9.clear()
            android.view.VelocityTracker r9 = r8.f4248d
            r9.recycle()
            goto L_0x00d5
        L_0x00bf:
            boolean r0 = r8.f4250f
            if (r0 == 0) goto L_0x00c9
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r8.f4248d = r0
        L_0x00c9:
            float r0 = r9.getX()
            r8.f4258n = r0
            float r9 = r9.getY()
            r8.f4259o = r9
        L_0x00d5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.SmartDragLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        this.f4246b = view;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        int i3 = this.f4255k;
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.f4256l;
        if (i2 < i4) {
            i2 = i4;
        }
        int i5 = this.f4256l;
        float f = ((i2 - i5) * 1.0f) / (this.f4255k - i5);
        this.f4260p = i2 > getScrollY();
        if (this.f4252h) {
            setBackgroundColor(this.f4249e.m4883a(f));
        }
        AbstractC1775d dVar = this.f4261q;
        if (dVar != null) {
            if (this.f4253i && f == 0.0f) {
                LayoutStatus layoutStatus = this.f4254j;
                LayoutStatus layoutStatus2 = LayoutStatus.Close;
                if (layoutStatus != layoutStatus2) {
                    this.f4254j = layoutStatus2;
                    dVar.onClose();
                }
            }
            if (f == 1.0f) {
                LayoutStatus layoutStatus3 = this.f4254j;
                LayoutStatus layoutStatus4 = LayoutStatus.Open;
                if (layoutStatus3 != layoutStatus4) {
                    this.f4254j = layoutStatus4;
                    this.f4261q.mo18562a();
                }
            }
        }
        super.scrollTo(i, i2);
    }

    public void setOnCloseListener(AbstractC1775d dVar) {
        this.f4261q = dVar;
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4249e = new ShadowBgAnimator();
        this.f4250f = true;
        this.f4251g = true;
        this.f4252h = true;
        this.f4253i = false;
        this.f4254j = LayoutStatus.Close;
        if (this.f4250f) {
            this.f4247c = new OverScroller(context);
        }
    }

    /* renamed from: c */
    public void m18563c(boolean z) {
        this.f4252h = z;
    }

    /* renamed from: a */
    public void m18568a(int i) {
        post(new RunnableC1774c(i));
    }

    /* renamed from: a */
    public void m18567a(boolean z) {
        this.f4251g = z;
    }

    /* renamed from: b */
    public void m18565b(boolean z) {
        this.f4250f = z;
    }
}
