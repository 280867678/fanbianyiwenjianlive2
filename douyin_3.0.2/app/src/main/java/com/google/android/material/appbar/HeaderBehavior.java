package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.p026f.MathUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* renamed from: b */
    private static final int f21779b = -1;

    /* renamed from: a */
    OverScroller f21780a;

    /* renamed from: c */
    private Runnable f21781c;

    /* renamed from: d */
    private boolean f21782d;

    /* renamed from: f */
    private int f21784f;

    /* renamed from: h */
    private VelocityTracker f21786h;

    /* renamed from: e */
    private int f21783e = -1;

    /* renamed from: g */
    private int f21785g = -1;

    /* renamed from: d */
    boolean mo15409d(V v) {
        return false;
    }

    /* renamed from: e */
    void mo15408e(CoordinatorLayout coordinatorLayout, V v) {
    }

    public HeaderBehavior() {
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo14587a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f21785g < 0) {
            this.f21785g = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getAction() == 2 && this.f21782d) {
            return true;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f21782d = false;
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (mo15409d(v) && coordinatorLayout.m36597a(v, x, y)) {
                    this.f21784f = y;
                    this.f21783e = motionEvent.getPointerId(0);
                    m15414b();
                    break;
                }
                break;
            case 1:
            case 3:
                this.f21782d = false;
                this.f21783e = -1;
                VelocityTracker velocityTracker = this.f21786h;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f21786h = null;
                    break;
                }
                break;
            case 2:
                int i = this.f21783e;
                if (!(i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1)) {
                    int y2 = (int) motionEvent.getY(findPointerIndex);
                    if (Math.abs(y2 - this.f21784f) > this.f21785g) {
                        this.f21782d = true;
                        this.f21784f = y2;
                        break;
                    }
                }
                break;
        }
        VelocityTracker velocityTracker2 = this.f21786h;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return this.f21782d;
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
    public boolean mo14311b(androidx.coordinatorlayout.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r11.f21785g
            if (r0 >= 0) goto L_0x0012
            android.content.Context r0 = r12.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r11.f21785g = r0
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
            int r0 = r11.f21783e
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r2) goto L_0x0027
            return r3
        L_0x0027:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r2 = r11.f21784f
            int r2 = r2 - r0
            boolean r3 = r11.f21782d
            if (r3 != 0) goto L_0x0045
            int r3 = java.lang.Math.abs(r2)
            int r4 = r11.f21785g
            if (r3 <= r4) goto L_0x0045
            r11.f21782d = r1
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
            boolean r2 = r11.f21782d
            if (r2 == 0) goto L_0x00ac
            r11.f21784f = r0
            int r7 = r11.mo15410c(r13)
            r8 = 0
            r3 = r11
            r4 = r12
            r5 = r13
            r3.m15412b(r4, r5, r6, r7, r8)
            goto L_0x00ac
        L_0x0058:
            android.view.VelocityTracker r0 = r11.f21786h
            if (r0 == 0) goto L_0x007a
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f21786h
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f21786h
            int r4 = r11.f21783e
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.mo15413b(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.m15417a(r6, r7, r8, r9, r10)
        L_0x007a:
            r11.f21782d = r3
            r11.f21783e = r2
            android.view.VelocityTracker r12 = r11.f21786h
            if (r12 == 0) goto L_0x00ac
            r12.recycle()
            r12 = 0
            r11.f21786h = r12
            goto L_0x00ac
        L_0x0089:
            float r0 = r14.getX()
            int r0 = (int) r0
            float r2 = r14.getY()
            int r2 = (int) r2
            boolean r12 = r12.m36597a(r13, r0, r2)
            if (r12 == 0) goto L_0x00ab
            boolean r12 = r11.mo15409d(r13)
            if (r12 == 0) goto L_0x00ab
            r11.f21784f = r2
            int r12 = r14.getPointerId(r3)
            r11.f21783e = r12
            r11.m15414b()
            goto L_0x00ac
        L_0x00ab:
            return r3
        L_0x00ac:
            android.view.VelocityTracker r12 = r11.f21786h
            if (r12 == 0) goto L_0x00b3
            r12.addMovement(r14)
        L_0x00b3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.HeaderBehavior.mo14311b(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a_ */
    public int m15415a_(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo15416a(coordinatorLayout, (CoordinatorLayout) v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    int mo15416a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int a;
        int e = mo15394e();
        if (i2 == 0 || e < i2 || e > i3 || e == (a = MathUtils.m35774a(i, i2, i3))) {
            return 0;
        }
        mo15397b(a);
        return e - a;
    }

    /* renamed from: c */
    int mo15411c() {
        return mo15394e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m15412b(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo15416a(coordinatorLayout, (CoordinatorLayout) v, mo15411c() - i, i2, i3);
    }

    /* renamed from: a */
    final boolean m15417a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f21781c;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f21781c = null;
        }
        if (this.f21780a == null) {
            this.f21780a = new OverScroller(v.getContext());
        }
        this.f21780a.fling(0, mo15394e(), 0, Math.round(f), 0, 0, i, i2);
        if (this.f21780a.computeScrollOffset()) {
            this.f21781c = new RunnableC3861a(coordinatorLayout, v);
            ViewCompat.m35285a(v, this.f21781c);
            return true;
        }
        mo15408e(coordinatorLayout, v);
        return false;
    }

    /* renamed from: c */
    int mo15410c(V v) {
        return -v.getHeight();
    }

    /* renamed from: b */
    int mo15413b(V v) {
        return v.getHeight();
    }

    /* renamed from: b */
    private void m15414b() {
        if (this.f21786h == null) {
            this.f21786h = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.appbar.HeaderBehavior$a */
    /* loaded from: classes.dex */
    public class RunnableC3861a implements Runnable {

        /* renamed from: b */
        private final CoordinatorLayout f21788b;

        /* renamed from: c */
        private final V f21789c;

        RunnableC3861a(CoordinatorLayout coordinatorLayout, V v) {
            this.f21788b = coordinatorLayout;
            this.f21789c = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21789c != null && HeaderBehavior.this.f21780a != null) {
                if (HeaderBehavior.this.f21780a.computeScrollOffset()) {
                    HeaderBehavior headerBehavior = HeaderBehavior.this;
                    headerBehavior.m15415a_(this.f21788b, this.f21789c, headerBehavior.f21780a.getCurrY());
                    ViewCompat.m35285a(this.f21789c, this);
                    return;
                }
                HeaderBehavior.this.mo15408e(this.f21788b, this.f21789c);
            }
        }
    }
}
