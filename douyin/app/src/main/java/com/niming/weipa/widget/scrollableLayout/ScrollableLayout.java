package com.niming.weipa.widget.scrollableLayout;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes2.dex */
public class ScrollableLayout extends LinearLayout {
    private float A0;
    private float B0;
    private float C0;
    private float D0;
    private float E0;
    private View F0;
    private ViewPager G0;
    private a H0;
    private int I0;
    private int J0;
    private int K0;
    private boolean L0;
    private boolean M0;
    private int N0;
    private boolean O0;
    private int P0;
    private int Q0;
    private int R0;
    private boolean S0;
    private int T0;
    private b U0;
    private com.niming.weipa.widget.scrollableLayout.a V0;
    private Context o0;
    private Scroller p0;
    private float q0;
    private float r0;
    private float s0;
    private float t0;
    private VelocityTracker u0;
    private int v0;
    private int w0;
    private int x0;
    private boolean y0;
    private float z0;

    /* loaded from: classes2.dex */
    enum a {
        UP,
        DOWN
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i, int i2);
    }

    public ScrollableLayout(Context context) {
        this(context, null);
    }

    private int a(int i, int i2) {
        return i - i2;
    }

    private void a(int i, int i2, int i3) {
        this.S0 = i + i3 <= i2;
    }

    @TargetApi(14)
    private int b(int i, int i2) {
        Scroller scroller = this.p0;
        if (scroller == null) {
            return 0;
        }
        if (this.K0 >= 14) {
            return (int) scroller.getCurrVelocity();
        }
        return i / i2;
    }

    private void c() {
        VelocityTracker velocityTracker = this.u0;
        if (velocityTracker == null) {
            this.u0 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void d() {
        if (this.u0 == null) {
            this.u0 = VelocityTracker.obtain();
        }
    }

    private void e() {
        VelocityTracker velocityTracker = this.u0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.u0 = null;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.p0.computeScrollOffset()) {
            int currY = this.p0.getCurrY();
            if (this.H0 != a.UP) {
                if (this.V0.a()) {
                    scrollTo(0, getScrollY() + (currY - this.N0));
                    if (this.R0 <= this.P0) {
                        this.p0.forceFinished(true);
                        return;
                    }
                }
                invalidate();
            } else if (b()) {
                int finalY = this.p0.getFinalY() - currY;
                int a2 = a(this.p0.getDuration(), this.p0.timePassed());
                this.V0.a(b(finalY, a2), finalY, a2);
                this.p0.forceFinished(true);
                return;
            } else {
                scrollTo(0, currY);
            }
            this.N0 = currY;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int abs = (int) Math.abs(x - this.q0);
        int abs2 = (int) Math.abs(y - this.r0);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.O0 = false;
            this.y0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
            this.L0 = true;
            this.M0 = true;
            this.q0 = x;
            this.r0 = y;
            this.s0 = x;
            this.t0 = y;
            this.J0 = getScrollY();
            a((int) y, this.I0, getScrollY());
            c();
            this.u0.addMovement(motionEvent);
            this.p0.forceFinished(true);
        } else if (action != 1) {
            if (action != 2) {
                if (action == 3 && this.M0 && this.S0 && (abs > (i = this.v0) || abs2 > i)) {
                    int action2 = motionEvent.getAction();
                    motionEvent.setAction(3);
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    motionEvent.setAction(action2);
                    return dispatchTouchEvent;
                }
            } else if (!this.O0) {
                d();
                this.u0.addMovement(motionEvent);
                float f = this.t0 - y;
                if (this.L0) {
                    if (abs > this.v0 && abs > abs2) {
                        this.L0 = false;
                        this.M0 = false;
                    } else if (abs2 > this.v0 && abs2 > abs) {
                        this.L0 = false;
                        this.M0 = true;
                    }
                }
                if (this.M0 && abs2 > this.v0 && abs2 > abs && (!b() || this.V0.a())) {
                    ViewPager viewPager = this.G0;
                    if (viewPager != null) {
                        viewPager.requestDisallowInterceptTouchEvent(true);
                    }
                    scrollBy(0, (int) (f + 0.5d));
                }
                this.s0 = x;
                this.t0 = y;
                this.B0 = motionEvent.getRawX();
                this.C0 = motionEvent.getRawY();
                this.D0 = (int) (this.B0 - this.z0);
                this.E0 = (int) (this.C0 - this.A0);
                if (Math.abs(this.E0) <= this.T0 || Math.abs(this.E0) * 0.1d <= Math.abs(this.D0)) {
                    this.y0 = true;
                } else {
                    this.y0 = false;
                }
            }
        } else if (this.M0 && abs2 > abs && abs2 > this.v0) {
            this.u0.computeCurrentVelocity(1000, this.x0);
            float f2 = -this.u0.getYVelocity();
            if (Math.abs(f2) > this.w0) {
                this.H0 = f2 > 0.0f ? a.UP : a.DOWN;
                if (this.H0 != a.UP || !b()) {
                    this.p0.fling(0, getScrollY(), 0, (int) f2, 0, 0, -2147483647, Integer.MAX_VALUE);
                    this.p0.computeScrollOffset();
                    this.N0 = getScrollY();
                    invalidate();
                }
            }
            if (this.S0 || !b()) {
                int action3 = motionEvent.getAction();
                motionEvent.setAction(3);
                boolean dispatchTouchEvent2 = super.dispatchTouchEvent(motionEvent);
                motionEvent.setAction(action3);
                return dispatchTouchEvent2;
            }
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public com.niming.weipa.widget.scrollableLayout.a getHelper() {
        return this.V0;
    }

    public int getMaxY() {
        return this.Q0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        View view = this.F0;
        if (view != null && !view.isClickable()) {
            this.F0.setClickable(true);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && (childAt instanceof ViewPager)) {
                this.G0 = (ViewPager) childAt;
            }
        }
        super.onFinishInflate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        this.F0 = getChildAt(0);
        View view = this.F0;
        if (view != null) {
            measureChildWithMargins(view, i, 0, 0, 0);
            this.Q0 = this.F0.getMeasuredHeight();
            this.I0 = this.F0.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + this.Q0, 1073741824));
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        int scrollY = getScrollY();
        int i3 = i2 + scrollY;
        int i4 = this.Q0;
        if (i3 < i4 && i3 > (i4 = this.P0)) {
            i4 = i3;
        }
        super.scrollBy(i, i4 - scrollY);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        int i3 = this.Q0;
        if (i2 < i3 && i2 > (i3 = this.P0)) {
            i3 = i2;
        }
        this.R0 = i3;
        b bVar = this.U0;
        if (bVar != null) {
            bVar.a(i3, this.Q0);
        }
        super.scrollTo(i, i3);
    }

    public void setOnScrollListener(b bVar) {
        this.U0 = bVar;
    }

    public void setScrollMinY(int i) {
        this.T0 = i;
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.O0 = z;
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.P0 = 0;
        this.Q0 = 0;
        this.T0 = 10;
        this.o0 = context;
        this.V0 = new com.niming.weipa.widget.scrollableLayout.a();
        this.p0 = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.v0 = viewConfiguration.getScaledTouchSlop();
        this.w0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.x0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.K0 = Build.VERSION.SDK_INT;
        setOrientation(1);
    }

    public boolean a() {
        return getScrollY() <= 0 && this.V0.a() && !this.y0;
    }

    public boolean b() {
        return this.R0 == this.Q0;
    }
}
