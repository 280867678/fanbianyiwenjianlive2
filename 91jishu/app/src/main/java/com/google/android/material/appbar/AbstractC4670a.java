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
import p006b.p028g.p038l.C1150w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.material.appbar.a */
/* loaded from: classes.dex */
abstract class AbstractC4670a<V extends View> extends C4673c<V> {

    /* renamed from: d */
    private Runnable f18039d;

    /* renamed from: e */
    OverScroller f18040e;

    /* renamed from: f */
    private boolean f18041f;

    /* renamed from: h */
    private int f18043h;

    /* renamed from: j */
    private VelocityTracker f18045j;

    /* renamed from: g */
    private int f18042g = -1;

    /* renamed from: i */
    private int f18044i = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.appbar.a$a */
    /* loaded from: classes.dex */
    public class RunnableC4671a implements Runnable {

        /* renamed from: a */
        private final CoordinatorLayout f18046a;

        /* renamed from: b */
        private final V f18047b;

        RunnableC4671a(CoordinatorLayout coordinatorLayout, V v) {
            this.f18046a = coordinatorLayout;
            this.f18047b = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f18047b == null || (overScroller = AbstractC4670a.this.f18040e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC4670a.this.mo10434N(this.f18046a, this.f18047b);
                return;
            }
            AbstractC4670a abstractC4670a = AbstractC4670a.this;
            abstractC4670a.m10432P(this.f18046a, this.f18047b, abstractC4670a.f18040e.getCurrY());
            C1150w.m21545f0(this.f18047b, this);
        }
    }

    public AbstractC4670a() {
    }

    public AbstractC4670a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: I */
    private void m10439I() {
        if (this.f18045j == null) {
            this.f18045j = VelocityTracker.obtain();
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
    public boolean mo8490D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f18042g);
                if (findPointerIndex == -1) {
                    return false;
                }
                int y = (int) motionEvent.getY(findPointerIndex);
                this.f18043h = y;
                m10433O(coordinatorLayout, v, this.f18043h - y, mo10437K(v), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f18042g = motionEvent.getPointerId(i);
                    this.f18043h = (int) (motionEvent.getY(i) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = this.f18045j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f18041f || z;
        }
        VelocityTracker velocityTracker3 = this.f18045j;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f18045j.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
            m10438J(coordinatorLayout, v, -mo10436L(v), 0, this.f18045j.getYVelocity(this.f18042g));
            z = true;
            this.f18041f = false;
            this.f18042g = -1;
            velocityTracker = this.f18045j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f18045j = null;
            }
            velocityTracker2 = this.f18045j;
            if (velocityTracker2 != null) {
            }
            if (!this.f18041f) {
                return true;
            }
        }
        z = false;
        this.f18041f = false;
        this.f18042g = -1;
        velocityTracker = this.f18045j;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f18045j;
        if (velocityTracker2 != null) {
        }
        if (!this.f18041f) {
        }
    }

    /* renamed from: H */
    abstract boolean mo10440H(V v);

    /* renamed from: J */
    final boolean m10438J(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f18039d;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f18039d = null;
        }
        if (this.f18040e == null) {
            this.f18040e = new OverScroller(v.getContext());
        }
        this.f18040e.fling(0, mo10420E(), 0, Math.round(f), 0, 0, i, i2);
        if (!this.f18040e.computeScrollOffset()) {
            mo10434N(coordinatorLayout, v);
            return false;
        }
        RunnableC4671a runnableC4671a = new RunnableC4671a(coordinatorLayout, v);
        this.f18039d = runnableC4671a;
        C1150w.m21545f0(v, runnableC4671a);
        return true;
    }

    /* renamed from: K */
    abstract int mo10437K(V v);

    /* renamed from: L */
    abstract int mo10436L(V v);

    /* renamed from: M */
    abstract int mo10435M();

    /* renamed from: N */
    abstract void mo10434N(CoordinatorLayout coordinatorLayout, V v);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: O */
    public final int m10433O(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo10431Q(coordinatorLayout, v, mo10435M() - i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: P */
    public int m10432P(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo10431Q(coordinatorLayout, v, i, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: Q */
    abstract int mo10431Q(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: k */
    public boolean mo8995k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f18044i < 0) {
            this.f18044i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f18041f) {
            int i = this.f18042g;
            if (i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y - this.f18043h) > this.f18044i) {
                this.f18043h = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f18042g = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = mo10440H(v) && coordinatorLayout.m24823F(v, x, y2);
            this.f18041f = z;
            if (z) {
                this.f18043h = y2;
                this.f18042g = motionEvent.getPointerId(0);
                m10439I();
                OverScroller overScroller = this.f18040e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f18040e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f18045j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}
