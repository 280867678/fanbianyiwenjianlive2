package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p006b.p028g.p038l.C1158w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.material.appbar.a */
/* loaded from: classes.dex */
abstract class AbstractC4743a<V extends View> extends C4746c<V> {

    /* renamed from: d */
    private Runnable f18212d;

    /* renamed from: e */
    OverScroller f18213e;

    /* renamed from: f */
    private boolean f18214f;

    /* renamed from: h */
    private int f18216h;

    /* renamed from: j */
    private VelocityTracker f18218j;

    /* renamed from: g */
    private int f18215g = -1;

    /* renamed from: i */
    private int f18217i = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.appbar.a$a */
    /* loaded from: classes.dex */
    public class RunnableC4744a implements Runnable {

        /* renamed from: a */
        private final CoordinatorLayout f18219a;

        /* renamed from: b */
        private final V f18220b;

        RunnableC4744a(CoordinatorLayout coordinatorLayout, V v) {
            this.f18219a = coordinatorLayout;
            this.f18220b = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f18220b == null || (overScroller = AbstractC4743a.this.f18213e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC4743a.this.mo11344N(this.f18219a, this.f18220b);
                return;
            }
            AbstractC4743a abstractC4743a = AbstractC4743a.this;
            abstractC4743a.m11342P(this.f18219a, this.f18220b, abstractC4743a.f18213e.getCurrY());
            C1158w.m22590f0(this.f18220b, this);
        }
    }

    public AbstractC4743a() {
    }

    public AbstractC4743a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: I */
    private void m11349I() {
        if (this.f18218j == null) {
            this.f18218j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo9400D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f18215g);
                if (findPointerIndex == -1) {
                    return false;
                }
                int y = (int) motionEvent.getY(findPointerIndex);
                this.f18216h = y;
                m11343O(coordinatorLayout, v, this.f18216h - y, mo11347K(v), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f18215g = motionEvent.getPointerId(i);
                    this.f18216h = (int) (motionEvent.getY(i) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = this.f18218j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f18214f || z;
        }
        VelocityTracker velocityTracker3 = this.f18218j;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f18218j.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
            m11348J(coordinatorLayout, v, -mo11346L(v), 0, this.f18218j.getYVelocity(this.f18215g));
            z = true;
            this.f18214f = false;
            this.f18215g = -1;
            velocityTracker = this.f18218j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f18218j = null;
            }
            velocityTracker2 = this.f18218j;
            if (velocityTracker2 != null) {
            }
            if (!this.f18214f) {
                return true;
            }
        }
        z = false;
        this.f18214f = false;
        this.f18215g = -1;
        velocityTracker = this.f18218j;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f18218j;
        if (velocityTracker2 != null) {
        }
        if (!this.f18214f) {
        }
    }

    /* renamed from: H */
    abstract boolean mo11350H(V v);

    /* renamed from: J */
    final boolean m11348J(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f18212d;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f18212d = null;
        }
        if (this.f18213e == null) {
            this.f18213e = new OverScroller(v.getContext());
        }
        this.f18213e.fling(0, mo11330E(), 0, Math.round(f), 0, 0, i, i2);
        if (!this.f18213e.computeScrollOffset()) {
            mo11344N(coordinatorLayout, v);
            return false;
        }
        RunnableC4744a runnableC4744a = new RunnableC4744a(coordinatorLayout, v);
        this.f18212d = runnableC4744a;
        C1158w.m22590f0(v, runnableC4744a);
        return true;
    }

    /* renamed from: K */
    abstract int mo11347K(V v);

    /* renamed from: L */
    abstract int mo11346L(V v);

    /* renamed from: M */
    abstract int mo11345M();

    /* renamed from: N */
    abstract void mo11344N(CoordinatorLayout coordinatorLayout, V v);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: O */
    public final int m11343O(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo11341Q(coordinatorLayout, v, mo11345M() - i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: P */
    public int m11342P(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo11341Q(coordinatorLayout, v, i, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: Q */
    abstract int mo11341Q(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: k */
    public boolean mo9905k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f18217i < 0) {
            this.f18217i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f18214f) {
            int i = this.f18215g;
            if (i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y - this.f18216h) > this.f18217i) {
                this.f18216h = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f18215g = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = mo11350H(v) && coordinatorLayout.m25858F(v, x, y2);
            this.f18214f = z;
            if (z) {
                this.f18216h = y2;
                this.f18215g = motionEvent.getPointerId(0);
                m11349I();
                OverScroller overScroller = this.f18213e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f18213e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f18218j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}
