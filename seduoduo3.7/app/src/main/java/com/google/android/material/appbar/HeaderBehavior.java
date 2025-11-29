package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {
    @Nullable

    /* renamed from: d */
    public Runnable f22227d;

    /* renamed from: e */
    public OverScroller f22228e;

    /* renamed from: f */
    public boolean f22229f;

    /* renamed from: h */
    public int f22231h;
    @Nullable

    /* renamed from: j */
    public VelocityTracker f22233j;

    /* renamed from: g */
    public int f22230g = -1;

    /* renamed from: i */
    public int f22232i = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class FlingRunnable implements Runnable {

        /* renamed from: a */
        public final CoordinatorLayout f22234a;

        /* renamed from: b */
        public final V f22235b;

        public FlingRunnable(CoordinatorLayout coordinatorLayout, V v) {
            this.f22234a = coordinatorLayout;
            this.f22235b = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f22235b != null && (overScroller = HeaderBehavior.this.f22228e) != null) {
                if (overScroller.computeScrollOffset()) {
                    HeaderBehavior headerBehavior = HeaderBehavior.this;
                    headerBehavior.m21708c(this.f22234a, (CoordinatorLayout) this.f22235b, headerBehavior.f22228e.getCurrY());
                    ViewCompat.m39631a(this.f22235b, this);
                    return;
                }
                HeaderBehavior.this.mo21706e(this.f22234a, this.f22235b);
            }
        }
    }

    public HeaderBehavior() {
    }

    /* renamed from: a */
    public boolean mo21715a(V v) {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo19873a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f22232i < 0) {
            this.f22232i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f22229f) {
            int i = this.f22230g;
            if (i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y - this.f22231h) > this.f22232i) {
                this.f22231h = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f22230g = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            this.f22229f = mo21715a((HeaderBehavior<V>) v) && coordinatorLayout.m40433a(v, x, y2);
            if (this.f22229f) {
                this.f22231h = y2;
                this.f22230g = motionEvent.getPointerId(0);
                m21710c();
                OverScroller overScroller = this.f22228e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f22228e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f22233j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo19367b(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r12, @androidx.annotation.NonNull V r13, @androidx.annotation.NonNull android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r14.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L4e
            r4 = 2
            if (r0 == r4) goto L2d
            r12 = 3
            if (r0 == r12) goto L72
            r12 = 6
            if (r0 == r12) goto L13
            goto L4c
        L13:
            int r12 = r14.getActionIndex()
            if (r12 != 0) goto L1b
            r12 = 1
            goto L1c
        L1b:
            r12 = 0
        L1c:
            int r13 = r14.getPointerId(r12)
            r11.f22230g = r13
            float r12 = r14.getY(r12)
            r13 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 + r13
            int r12 = (int) r12
            r11.f22231h = r12
            goto L4c
        L2d:
            int r0 = r11.f22230g
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r1) goto L36
            return r3
        L36:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r1 = r11.f22231h
            int r7 = r1 - r0
            r11.f22231h = r0
            int r8 = r11.mo21712b(r13)
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.m21713a(r5, r6, r7, r8, r9)
        L4c:
            r12 = 0
            goto L81
        L4e:
            android.view.VelocityTracker r0 = r11.f22233j
            if (r0 == 0) goto L72
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f22233j
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f22233j
            int r4 = r11.f22230g
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.mo21709c(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.m21714a(r6, r7, r8, r9, r10)
            r12 = 1
            goto L73
        L72:
            r12 = 0
        L73:
            r11.f22229f = r3
            r11.f22230g = r1
            android.view.VelocityTracker r13 = r11.f22233j
            if (r13 == 0) goto L81
            r13.recycle()
            r13 = 0
            r11.f22233j = r13
        L81:
            android.view.VelocityTracker r13 = r11.f22233j
            if (r13 == 0) goto L88
            r13.addMovement(r14)
        L88:
            boolean r13 = r11.f22229f
            if (r13 != 0) goto L90
            if (r12 == 0) goto L8f
            goto L90
        L8f:
            r2 = 0
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.HeaderBehavior.mo19367b(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: c */
    public int m21708c(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo21711b(coordinatorLayout, (CoordinatorLayout) v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: d */
    public int mo21707d() {
        return m21689b();
    }

    /* renamed from: e */
    public void mo21706e(CoordinatorLayout coordinatorLayout, V v) {
    }

    /* renamed from: c */
    public int mo21709c(@NonNull V v) {
        return v.getHeight();
    }

    /* renamed from: c */
    public final void m21710c() {
        if (this.f22233j == null) {
            this.f22233j = VelocityTracker.obtain();
        }
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public final int m21713a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo21711b(coordinatorLayout, (CoordinatorLayout) v, mo21707d() - i, i2, i3);
    }

    /* renamed from: b */
    public int mo21711b(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int a;
        int b = m21689b();
        if (i2 == 0 || b < i2 || b > i3 || b == (a = MathUtils.m39902a(i, i2, i3))) {
            return 0;
        }
        m21690a(a);
        return b - a;
    }

    /* renamed from: a */
    public final boolean m21714a(CoordinatorLayout coordinatorLayout, @NonNull V v, int i, int i2, float f) {
        Runnable runnable = this.f22227d;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f22227d = null;
        }
        if (this.f22228e == null) {
            this.f22228e = new OverScroller(v.getContext());
        }
        this.f22228e.fling(0, m21689b(), 0, Math.round(f), 0, 0, i, i2);
        if (this.f22228e.computeScrollOffset()) {
            this.f22227d = new FlingRunnable(coordinatorLayout, v);
            ViewCompat.m39631a(v, this.f22227d);
            return true;
        }
        mo21706e(coordinatorLayout, v);
        return false;
    }

    /* renamed from: b */
    public int mo21712b(@NonNull V v) {
        return -v.getHeight();
    }
}
