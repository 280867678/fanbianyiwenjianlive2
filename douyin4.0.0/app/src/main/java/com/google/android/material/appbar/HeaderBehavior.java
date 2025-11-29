package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.p029f.MathUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* renamed from: b */
    private static final int f23805b = -1;

    /* renamed from: a */
    OverScroller f23806a;

    /* renamed from: c */
    private Runnable f23807c;

    /* renamed from: d */
    private boolean f23808d;

    /* renamed from: f */
    private int f23810f;

    /* renamed from: h */
    private VelocityTracker f23812h;

    /* renamed from: e */
    private int f23809e = -1;

    /* renamed from: g */
    private int f23811g = -1;

    /* renamed from: d */
    boolean mo17994d(V v) {
        return false;
    }

    /* renamed from: e */
    void mo17993e(CoordinatorLayout coordinatorLayout, V v) {
    }

    public HeaderBehavior() {
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo17172a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f23811g < 0) {
            this.f23811g = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getAction() == 2 && this.f23808d) {
            return true;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f23808d = false;
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (mo17994d(v) && coordinatorLayout.m40432a(v, x, y)) {
                    this.f23810f = y;
                    this.f23809e = motionEvent.getPointerId(0);
                    m17999b();
                    break;
                }
                break;
            case 1:
            case 3:
                this.f23808d = false;
                this.f23809e = -1;
                VelocityTracker velocityTracker = this.f23812h;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f23812h = null;
                    break;
                }
                break;
            case 2:
                int i = this.f23809e;
                if (!(i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1)) {
                    int y2 = (int) motionEvent.getY(findPointerIndex);
                    if (Math.abs(y2 - this.f23810f) > this.f23811g) {
                        this.f23808d = true;
                        this.f23810f = y2;
                        break;
                    }
                }
                break;
        }
        VelocityTracker velocityTracker2 = this.f23812h;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return this.f23808d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo16896b(androidx.coordinatorlayout.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r11.f23811g
            if (r0 >= 0) goto L_0x0012
            android.content.Context r0 = r12.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r11.f23811g = r0
        L_0x0012:
            int r0 = r14.getActionMasked()
            r1 = 1
            r2 = -1
            r3 = 0
            switch(r0) {
                case 0: goto L_0x0089;
                case 1: goto L_0x0058;
                case 2: goto L_0x001e;
                case 3: goto L_0x007a;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x00ac
        L_0x001e:
            int r0 = r11.f23809e
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r2) goto L_0x0027
            return r3
        L_0x0027:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r2 = r11.f23810f
            int r2 = r2 - r0
            boolean r3 = r11.f23808d
            if (r3 != 0) goto L_0x0045
            int r3 = java.lang.Math.abs(r2)
            int r4 = r11.f23811g
            if (r3 <= r4) goto L_0x0045
            r11.f23808d = r1
            if (r2 <= 0) goto L_0x0042
            int r2 = r2 - r4
            r6 = r2
            goto L_0x0046
        L_0x0042:
            int r2 = r2 + r4
            r6 = r2
            goto L_0x0046
        L_0x0045:
            r6 = r2
        L_0x0046:
            boolean r2 = r11.f23808d
            if (r2 == 0) goto L_0x00ac
            r11.f23810f = r0
            int r7 = r11.mo17995c(r13)
            r8 = 0
            r3 = r11
            r4 = r12
            r5 = r13
            r3.m17997b(r4, r5, r6, r7, r8)
            goto L_0x00ac
        L_0x0058:
            android.view.VelocityTracker r0 = r11.f23812h
            if (r0 == 0) goto L_0x007a
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f23812h
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f23812h
            int r4 = r11.f23809e
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.mo17998b(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.m18002a(r6, r7, r8, r9, r10)
        L_0x007a:
            r11.f23808d = r3
            r11.f23809e = r2
            android.view.VelocityTracker r12 = r11.f23812h
            if (r12 == 0) goto L_0x00ac
            r12.recycle()
            r12 = 0
            r11.f23812h = r12
            goto L_0x00ac
        L_0x0089:
            float r0 = r14.getX()
            int r0 = (int) r0
            float r2 = r14.getY()
            int r2 = (int) r2
            boolean r12 = r12.m40432a(r13, r0, r2)
            if (r12 == 0) goto L_0x00ab
            boolean r12 = r11.mo17994d(r13)
            if (r12 == 0) goto L_0x00ab
            r11.f23810f = r2
            int r12 = r14.getPointerId(r3)
            r11.f23809e = r12
            r11.m17999b()
            goto L_0x00ac
        L_0x00ab:
            return r3
        L_0x00ac:
            android.view.VelocityTracker r12 = r11.f23812h
            if (r12 == 0) goto L_0x00b3
            r12.addMovement(r14)
        L_0x00b3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.HeaderBehavior.mo16896b(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a_ */
    public int m18000a_(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo18001a(coordinatorLayout, (CoordinatorLayout) v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    int mo18001a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int a;
        int e = mo17979e();
        if (i2 == 0 || e < i2 || e > i3 || e == (a = MathUtils.m39564a(i, i2, i3))) {
            return 0;
        }
        mo17982b(a);
        return e - a;
    }

    /* renamed from: c */
    int mo17996c() {
        return mo17979e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m17997b(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo18001a(coordinatorLayout, (CoordinatorLayout) v, mo17996c() - i, i2, i3);
    }

    /* renamed from: a */
    final boolean m18002a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f23807c;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f23807c = null;
        }
        if (this.f23806a == null) {
            this.f23806a = new OverScroller(v.getContext());
        }
        this.f23806a.fling(0, mo17979e(), 0, Math.round(f), 0, 0, i, i2);
        if (this.f23806a.computeScrollOffset()) {
            this.f23807c = new RunnableC4224a(coordinatorLayout, v);
            ViewCompat.m39051a(v, this.f23807c);
            return true;
        }
        mo17993e(coordinatorLayout, v);
        return false;
    }

    /* renamed from: c */
    int mo17995c(V v) {
        return -v.getHeight();
    }

    /* renamed from: b */
    int mo17998b(V v) {
        return v.getHeight();
    }

    /* renamed from: b */
    private void m17999b() {
        if (this.f23812h == null) {
            this.f23812h = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.appbar.HeaderBehavior$a */
    /* loaded from: classes.dex */
    public class RunnableC4224a implements Runnable {

        /* renamed from: b */
        private final CoordinatorLayout f23814b;

        /* renamed from: c */
        private final V f23815c;

        RunnableC4224a(CoordinatorLayout coordinatorLayout, V v) {
            this.f23814b = coordinatorLayout;
            this.f23815c = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f23815c != null && HeaderBehavior.this.f23806a != null) {
                if (HeaderBehavior.this.f23806a.computeScrollOffset()) {
                    HeaderBehavior headerBehavior = HeaderBehavior.this;
                    headerBehavior.m18000a_(this.f23814b, this.f23815c, headerBehavior.f23806a.getCurrY());
                    ViewCompat.m39051a(this.f23815c, this);
                    return;
                }
                HeaderBehavior.this.mo17993e(this.f23814b, this.f23815c);
            }
        }
    }
}
