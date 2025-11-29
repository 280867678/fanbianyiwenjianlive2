package com.lxj.xpopup.widget;

import android.content.Context;
import android.support.v4.view.NestedScrollingParent;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.lxj.xpopup.enums.LayoutStatus;
import e.q.c.b.e;

/* loaded from: classes.dex */
public class SmartDragLayout extends FrameLayout implements NestedScrollingParent {

    /* renamed from: b  reason: collision with root package name */
    public View f2939b;

    /* renamed from: c  reason: collision with root package name */
    public OverScroller f2940c;

    /* renamed from: d  reason: collision with root package name */
    public VelocityTracker f2941d;

    /* renamed from: e  reason: collision with root package name */
    public e f2942e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2943f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2944g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2945h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2946i;
    public LayoutStatus j;
    public int k;
    public int l;
    public int m;
    public float n;
    public float o;
    public boolean p;
    public d q;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.a(smartDragLayout.k - smartDragLayout.getScrollY());
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.a(smartDragLayout.l - smartDragLayout.getScrollY());
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f2949b;

        public c(int i2) {
            this.f2949b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.f2940c.startScroll(smartDragLayout.getScrollX(), SmartDragLayout.this.getScrollY(), 0, this.f2949b, e.q.c.a.a());
            ViewCompat.postInvalidateOnAnimation(SmartDragLayout.this);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void onClose();
    }

    public SmartDragLayout(Context context) {
        this(context, null);
    }

    public void a() {
        this.f2946i = true;
        this.j = LayoutStatus.Closing;
        post(new b());
    }

    public final void b() {
        if (this.f2943f) {
            this.f2940c.startScroll(getScrollX(), getScrollY(), 0, (getScrollY() > (this.p ? this.k - this.l : (this.k - this.l) * 2) / 3 ? this.k : this.l) - getScrollY(), e.q.c.a.a());
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void c() {
        this.j = LayoutStatus.Opening;
        post(new a());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f2940c.computeScrollOffset()) {
            scrollTo(this.f2940c.getCurrX(), this.f2940c.getCurrY());
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f2946i = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.support.v4.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p = false;
        this.f2946i = false;
        setTranslationY(0.0f);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.k = this.f2939b.getMeasuredHeight();
        this.l = 0;
        int measuredWidth = (getMeasuredWidth() / 2) - (this.f2939b.getMeasuredWidth() / 2);
        if (this.f2943f) {
            this.f2939b.layout(measuredWidth, getMeasuredHeight(), this.f2939b.getMeasuredWidth() + measuredWidth, getMeasuredHeight() + this.k);
            if (this.j == LayoutStatus.Open) {
                scrollTo(getScrollX(), getScrollY() - (this.m - this.k));
            }
        } else {
            this.f2939b.layout(measuredWidth, getMeasuredHeight() - this.f2939b.getMeasuredHeight(), this.f2939b.getMeasuredWidth() + measuredWidth, getMeasuredHeight());
        }
        this.m = this.k;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        if ((getScrollY() > this.l && getScrollY() < this.k) && f3 < -1500.0f) {
            a();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        if (i3 > 0) {
            int scrollY = getScrollY() + i3;
            if (scrollY < this.k) {
                iArr[1] = i3;
            }
            scrollTo(getScrollX(), scrollY);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        scrollTo(getScrollX(), getScrollY() + i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.f2940c.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return i2 == 2 && this.f2943f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        b();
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
            android.widget.OverScroller r0 = r8.f2940c
            boolean r0 = r0.computeScrollOffset()
            if (r0 == 0) goto L_0x000f
            r9 = 0
            r8.n = r9
            r8.o = r9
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
            boolean r0 = r8.f2943f
            if (r0 == 0) goto L_0x00d5
            android.view.VelocityTracker r0 = r8.f2941d
            r0.addMovement(r9)
            android.view.VelocityTracker r0 = r8.f2941d
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2)
            float r0 = r9.getY()
            float r2 = r8.o
            float r0 = r0 - r2
            int r0 = (int) r0
            int r2 = r8.getScrollX()
            int r3 = r8.getScrollY()
            int r3 = r3 - r0
            r8.scrollTo(r2, r3)
            float r9 = r9.getY()
            r8.o = r9
            goto L_0x00d5
        L_0x004c:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.View r2 = r8.f2939b
            r2.getGlobalVisibleRect(r0)
            float r2 = r9.getRawX()
            float r3 = r9.getRawY()
            boolean r0 = e.q.c.f.c.a(r2, r3, r0)
            if (r0 != 0) goto L_0x009c
            boolean r0 = r8.f2944g
            if (r0 == 0) goto L_0x009c
            float r0 = r9.getX()
            float r2 = r8.n
            float r0 = r0 - r2
            double r2 = (double) r0
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.pow(r2, r4)
            float r9 = r9.getY()
            float r0 = r8.o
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
            boolean r9 = r8.f2943f
            if (r9 == 0) goto L_0x00d5
            android.view.VelocityTracker r9 = r8.f2941d
            float r9 = r9.getYVelocity()
            r0 = 1153138688(0x44bb8000, float:1500.0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 <= 0) goto L_0x00b1
            r8.a()
            goto L_0x00b4
        L_0x00b1:
            r8.b()
        L_0x00b4:
            android.view.VelocityTracker r9 = r8.f2941d
            r9.clear()
            android.view.VelocityTracker r9 = r8.f2941d
            r9.recycle()
            goto L_0x00d5
        L_0x00bf:
            boolean r0 = r8.f2943f
            if (r0 == 0) goto L_0x00c9
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r8.f2941d = r0
        L_0x00c9:
            float r0 = r9.getX()
            r8.n = r0
            float r9 = r9.getY()
            r8.o = r9
        L_0x00d5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.SmartDragLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        this.f2939b = view;
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        int i4 = this.k;
        if (i3 > i4) {
            i3 = i4;
        }
        int i5 = this.l;
        if (i3 < i5) {
            i3 = i5;
        }
        int i6 = this.l;
        float f2 = ((i3 - i6) * 1.0f) / (this.k - i6);
        this.p = i3 > getScrollY();
        if (this.f2945h) {
            setBackgroundColor(this.f2942e.a(f2));
        }
        d dVar = this.q;
        if (dVar != null) {
            if (this.f2946i && f2 == 0.0f) {
                LayoutStatus layoutStatus = this.j;
                LayoutStatus layoutStatus2 = LayoutStatus.Close;
                if (layoutStatus != layoutStatus2) {
                    this.j = layoutStatus2;
                    dVar.onClose();
                }
            }
            if (f2 == 1.0f) {
                LayoutStatus layoutStatus3 = this.j;
                LayoutStatus layoutStatus4 = LayoutStatus.Open;
                if (layoutStatus3 != layoutStatus4) {
                    this.j = layoutStatus4;
                    this.q.a();
                }
            }
        }
        super.scrollTo(i2, i3);
    }

    public void setOnCloseListener(d dVar) {
        this.q = dVar;
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2942e = new e();
        this.f2943f = true;
        this.f2944g = true;
        this.f2945h = true;
        this.f2946i = false;
        this.j = LayoutStatus.Close;
        if (this.f2943f) {
            this.f2940c = new OverScroller(context);
        }
    }

    public void c(boolean z) {
        this.f2945h = z;
    }

    public void a(int i2) {
        post(new c(i2));
    }

    public void a(boolean z) {
        this.f2944g = z;
    }

    public void b(boolean z) {
        this.f2943f = z;
    }
}
