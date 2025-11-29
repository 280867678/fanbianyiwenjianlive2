package com.lxj.xpopup.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.core.view.w;
import com.lxj.xpopup.c.e;
import com.lxj.xpopup.enums.LayoutStatus;

/* loaded from: classes2.dex */
public class SmartDragLayout extends FrameLayout implements w {
    private static final String E0 = "SmartDragLayout";
    float A0;
    float B0;
    boolean C0;
    private d D0;
    private View o0;
    OverScroller p0;
    VelocityTracker q0;
    e r0;
    boolean s0;
    boolean t0;
    boolean u0;
    boolean v0;
    LayoutStatus w0;
    int x0;
    int y0;
    int z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.a(smartDragLayout.x0 - smartDragLayout.getScrollY());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.a(smartDragLayout.y0 - smartDragLayout.getScrollY());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        final /* synthetic */ int o0;

        c(int i) {
            this.o0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.p0.startScroll(smartDragLayout.getScrollX(), SmartDragLayout.this.getScrollY(), 0, this.o0, com.lxj.xpopup.b.a());
            ViewCompat.x0(SmartDragLayout.this);
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a();

        void b();
    }

    public SmartDragLayout(Context context) {
        this(context, null);
    }

    private void c() {
        if (this.s0) {
            this.p0.startScroll(getScrollX(), getScrollY(), 0, (getScrollY() > (this.C0 ? this.x0 - this.y0 : (this.x0 - this.y0) * 2) / 3 ? this.x0 : this.y0) - getScrollY(), com.lxj.xpopup.b.a());
            ViewCompat.x0(this);
        }
    }

    public void a() {
        this.v0 = true;
        this.w0 = LayoutStatus.Closing;
        post(new b());
    }

    public void b() {
        this.w0 = LayoutStatus.Opening;
        post(new a());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.p0.computeScrollOffset()) {
            scrollTo(this.p0.getCurrX(), this.p0.getCurrY());
            ViewCompat.x0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.v0 = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, androidx.core.view.w
    public int getNestedScrollAxes() {
        return 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.C0 = false;
        this.v0 = false;
        setTranslationY(0.0f);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.x0 = this.o0.getMeasuredHeight();
        this.y0 = 0;
        int measuredWidth = (getMeasuredWidth() / 2) - (this.o0.getMeasuredWidth() / 2);
        if (this.s0) {
            this.o0.layout(measuredWidth, getMeasuredHeight(), this.o0.getMeasuredWidth() + measuredWidth, getMeasuredHeight() + this.x0);
            if (this.w0 == LayoutStatus.Open) {
                scrollTo(getScrollX(), getScrollY() - (this.z0 - this.x0));
            }
        } else {
            this.o0.layout(measuredWidth, getMeasuredHeight() - this.o0.getMeasuredHeight(), this.o0.getMeasuredWidth() + measuredWidth, getMeasuredHeight());
        }
        this.z0 = this.x0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if ((getScrollY() > this.y0 && getScrollY() < this.x0) && f2 < -1500.0f) {
            a();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            int scrollY = getScrollY() + i2;
            if (scrollY < this.x0) {
                iArr[1] = i2;
            }
            scrollTo(getScrollX(), scrollY);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        scrollTo(getScrollX(), getScrollY() + i4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.p0.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return i == 2 && this.s0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onStopNestedScroll(View view) {
        c();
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
            android.widget.OverScroller r0 = r8.p0
            boolean r0 = r0.computeScrollOffset()
            if (r0 == 0) goto L_0x000f
            r9 = 0
            r8.A0 = r9
            r8.B0 = r9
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
            boolean r0 = r8.s0
            if (r0 == 0) goto L_0x00d5
            android.view.VelocityTracker r0 = r8.q0
            r0.addMovement(r9)
            android.view.VelocityTracker r0 = r8.q0
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2)
            float r0 = r9.getY()
            float r2 = r8.B0
            float r0 = r0 - r2
            int r0 = (int) r0
            int r2 = r8.getScrollX()
            int r3 = r8.getScrollY()
            int r3 = r3 - r0
            r8.scrollTo(r2, r3)
            float r9 = r9.getY()
            r8.B0 = r9
            goto L_0x00d5
        L_0x004c:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.View r2 = r8.o0
            r2.getGlobalVisibleRect(r0)
            float r2 = r9.getRawX()
            float r3 = r9.getRawY()
            boolean r0 = com.lxj.xpopup.e.c.a(r2, r3, r0)
            if (r0 != 0) goto L_0x009c
            boolean r0 = r8.t0
            if (r0 == 0) goto L_0x009c
            float r0 = r9.getX()
            float r2 = r8.A0
            float r0 = r0 - r2
            double r2 = (double) r0
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.pow(r2, r4)
            float r9 = r9.getY()
            float r0 = r8.B0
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
            boolean r9 = r8.s0
            if (r9 == 0) goto L_0x00d5
            android.view.VelocityTracker r9 = r8.q0
            float r9 = r9.getYVelocity()
            r0 = 1153138688(0x44bb8000, float:1500.0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 <= 0) goto L_0x00b1
            r8.a()
            goto L_0x00b4
        L_0x00b1:
            r8.c()
        L_0x00b4:
            android.view.VelocityTracker r9 = r8.q0
            r9.clear()
            android.view.VelocityTracker r9 = r8.q0
            r9.recycle()
            goto L_0x00d5
        L_0x00bf:
            boolean r0 = r8.s0
            if (r0 == 0) goto L_0x00c9
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r8.q0 = r0
        L_0x00c9:
            float r0 = r9.getX()
            r8.A0 = r0
            float r9 = r9.getY()
            r8.B0 = r9
        L_0x00d5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.SmartDragLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        this.o0 = view;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        int i3 = this.x0;
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.y0;
        if (i2 < i4) {
            i2 = i4;
        }
        int i5 = this.y0;
        float f = ((i2 - i5) * 1.0f) / (this.x0 - i5);
        this.C0 = i2 > getScrollY();
        if (this.u0) {
            setBackgroundColor(this.r0.a(f));
        }
        d dVar = this.D0;
        if (dVar != null) {
            if (this.v0 && f == 0.0f) {
                LayoutStatus layoutStatus = this.w0;
                LayoutStatus layoutStatus2 = LayoutStatus.Close;
                if (layoutStatus != layoutStatus2) {
                    this.w0 = layoutStatus2;
                    dVar.a();
                }
            }
            if (f == 1.0f) {
                LayoutStatus layoutStatus3 = this.w0;
                LayoutStatus layoutStatus4 = LayoutStatus.Open;
                if (layoutStatus3 != layoutStatus4) {
                    this.w0 = layoutStatus4;
                    this.D0.b();
                }
            }
        }
        super.scrollTo(i, i2);
    }

    public void setOnCloseListener(d dVar) {
        this.D0 = dVar;
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r0 = new e();
        this.s0 = true;
        this.t0 = true;
        this.u0 = true;
        this.v0 = false;
        this.w0 = LayoutStatus.Close;
        if (this.s0) {
            this.p0 = new OverScroller(context);
        }
    }

    public void b(boolean z) {
        this.s0 = z;
    }

    public void a(int i) {
        post(new c(i));
    }

    public void a(boolean z) {
        this.t0 = z;
    }

    public void c(boolean z) {
        this.u0 = z;
    }
}
