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
import p006b.p028g.p038l.C1132w;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.material.appbar.a */
/* loaded from: classes.dex */
abstract class AbstractC4648a<V extends View> extends C4651c<V> {

    /* renamed from: d */
    private Runnable f18026d;

    /* renamed from: e */
    OverScroller f18027e;

    /* renamed from: f */
    private boolean f18028f;

    /* renamed from: h */
    private int f18030h;

    /* renamed from: j */
    private VelocityTracker f18032j;

    /* renamed from: g */
    private int f18029g = -1;

    /* renamed from: i */
    private int f18031i = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.appbar.a$a */
    /* loaded from: classes.dex */
    public class RunnableC4649a implements Runnable {

        /* renamed from: a */
        private final CoordinatorLayout f18033a;

        /* renamed from: b */
        private final V f18034b;

        RunnableC4649a(CoordinatorLayout coordinatorLayout, V v) {
            this.f18033a = coordinatorLayout;
            this.f18034b = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f18034b == null || (overScroller = AbstractC4648a.this.f18027e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC4648a.this.mo16170N(this.f18033a, this.f18034b);
                return;
            }
            AbstractC4648a abstractC4648a = AbstractC4648a.this;
            abstractC4648a.mo16272P(this.f18033a, this.f18034b, abstractC4648a.f18027e.getCurrY());
            C1132w.m6303f0(this.f18034b, this);
        }
    }

    public AbstractC4648a() {
    }

    public AbstractC4648a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: I */
    private void m20439I() {
        if (this.f18032j == null) {
            this.f18032j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo2546D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f18029g);
                if (findPointerIndex == -1) {
                    return false;
                }
                int y = (int) motionEvent.getY(findPointerIndex);
                this.f18030h = y;
                mo16271O(coordinatorLayout, v, this.f18030h - y, mo16167K(v), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f18029g = motionEvent.getPointerId(i);
                    this.f18030h = (int) (motionEvent.getY(i) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = this.f18032j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f18028f || z;
        }
        VelocityTracker velocityTracker3 = this.f18032j;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f18032j.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
            mo16270J(coordinatorLayout, v, -mo16168L(v), 0, this.f18032j.getYVelocity(this.f18029g));
            z = true;
            this.f18028f = false;
            this.f18029g = -1;
            velocityTracker = this.f18032j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f18032j = null;
            }
            velocityTracker2 = this.f18032j;
            if (velocityTracker2 != null) {
            }
            if (!this.f18028f) {
                return true;
            }
        }
        z = false;
        this.f18028f = false;
        this.f18029g = -1;
        velocityTracker = this.f18032j;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f18032j;
        if (velocityTracker2 != null) {
        }
        if (!this.f18028f) {
        }
    }

    /* renamed from: H */
    abstract boolean mo16166H(V v);

    /* renamed from: J */
    final boolean mo16270J(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f18026d;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f18026d = null;
        }
        if (this.f18027e == null) {
            this.f18027e = new OverScroller(v.getContext());
        }
        this.f18027e.fling(0, mo16192E(), 0, Math.round(f), 0, 0, i, i2);
        if (!this.f18027e.computeScrollOffset()) {
            mo16170N(coordinatorLayout, v);
            return false;
        }
        RunnableC4649a runnableC4649a = new RunnableC4649a(coordinatorLayout, v);
        this.f18026d = runnableC4649a;
        C1132w.m6303f0(v, runnableC4649a);
        return true;
    }

    /* renamed from: K */
    abstract int mo16167K(V v);

    /* renamed from: L */
    abstract int mo16168L(V v);

    /* renamed from: M */
    abstract int mo16169M();

    /* renamed from: N */
    abstract void mo16170N(CoordinatorLayout coordinatorLayout, V v);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: O */
    public final int mo16271O(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo16171Q(coordinatorLayout, v, mo16169M() - i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: P */
    public int mo16272P(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo16171Q(coordinatorLayout, v, i, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: Q */
    abstract int mo16171Q(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: k */
    public boolean mo2557k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f18031i < 0) {
            this.f18031i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f18028f) {
            int i = this.f18029g;
            if (i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y - this.f18030h) > this.f18031i) {
                this.f18030h = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f18029g = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = mo16166H(v) && coordinatorLayout.mo2493F(v, x, y2);
            this.f18028f = z;
            if (z) {
                this.f18030h = y2;
                this.f18029g = motionEvent.getPointerId(0);
                m20439I();
                OverScroller overScroller = this.f18027e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f18027e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f18032j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}
