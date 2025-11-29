package android.support.design.widget;

import android.content.Context;
import android.support.p025v4.p028b.C0300a;
import android.support.p025v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import com.zhihu.matisse.filter.Filter;

/* renamed from: android.support.design.widget.g */
/* loaded from: classes.dex */
abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* renamed from: a */
    OverScroller f1458a;

    /* renamed from: b */
    private Runnable f1459b;

    /* renamed from: c */
    private boolean f1460c;

    /* renamed from: e */
    private int f1462e;

    /* renamed from: g */
    private VelocityTracker f1464g;

    /* renamed from: d */
    private int f1461d = -1;

    /* renamed from: f */
    private int f1463f = -1;

    /* renamed from: a */
    void mo25004a(CoordinatorLayout coordinatorLayout, V v) {
    }

    /* renamed from: c */
    boolean mo24995c(V v) {
        return false;
    }

    public HeaderBehavior() {
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: b */
    public boolean mo24997b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f1463f < 0) {
            this.f1463f = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getAction() == 2 && this.f1460c) {
            return true;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f1460c = false;
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (mo24995c(v) && coordinatorLayout.m25306a(v, x, y)) {
                    this.f1462e = y;
                    this.f1461d = motionEvent.getPointerId(0);
                    m24994d();
                    break;
                }
                break;
            case 1:
            case 3:
                this.f1460c = false;
                this.f1461d = -1;
                VelocityTracker velocityTracker = this.f1464g;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f1464g = null;
                    break;
                }
                break;
            case 2:
                int i = this.f1461d;
                if (!(i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1)) {
                    int y2 = (int) motionEvent.getY(findPointerIndex);
                    if (Math.abs(y2 - this.f1462e) > this.f1463f) {
                        this.f1460c = true;
                        this.f1462e = y2;
                        break;
                    }
                }
                break;
        }
        VelocityTracker velocityTracker2 = this.f1464g;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return this.f1460c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo25001a(android.support.design.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r11.f1463f
            if (r0 >= 0) goto L_0x0012
            android.content.Context r0 = r12.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r11.f1463f = r0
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
            int r0 = r11.f1461d
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r2) goto L_0x0027
            return r3
        L_0x0027:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r2 = r11.f1462e
            int r2 = r2 - r0
            boolean r3 = r11.f1460c
            if (r3 != 0) goto L_0x0045
            int r3 = java.lang.Math.abs(r2)
            int r4 = r11.f1463f
            if (r3 <= r4) goto L_0x0045
            r11.f1460c = r1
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
            boolean r2 = r11.f1460c
            if (r2 == 0) goto L_0x00ac
            r11.f1462e = r0
            int r7 = r11.mo24996b(r13)
            r8 = 0
            r3 = r11
            r4 = r12
            r5 = r13
            r3.m24998b(r4, r5, r6, r7, r8)
            goto L_0x00ac
        L_0x0058:
            android.view.VelocityTracker r0 = r11.f1464g
            if (r0 == 0) goto L_0x007a
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f1464g
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f1464g
            int r4 = r11.f1461d
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.mo25000a(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.m25003a(r6, r7, r8, r9, r10)
        L_0x007a:
            r11.f1460c = r3
            r11.f1461d = r2
            android.view.VelocityTracker r12 = r11.f1464g
            if (r12 == 0) goto L_0x00ac
            r12.recycle()
            r12 = 0
            r11.f1464g = r12
            goto L_0x00ac
        L_0x0089:
            float r0 = r14.getX()
            int r0 = (int) r0
            float r2 = r14.getY()
            int r2 = (int) r2
            boolean r12 = r12.m25306a(r13, r0, r2)
            if (r12 == 0) goto L_0x00ab
            boolean r12 = r11.mo24995c(r13)
            if (r12 == 0) goto L_0x00ab
            r11.f1462e = r2
            int r12 = r14.getPointerId(r3)
            r11.f1461d = r12
            r11.m24994d()
            goto L_0x00ac
        L_0x00ab:
            return r3
        L_0x00ac:
            android.view.VelocityTracker r12 = r11.f1464g
            if (r12 == 0) goto L_0x00b3
            r12.addMovement(r14)
        L_0x00b3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.HeaderBehavior.mo25001a(android.support.design.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a_ */
    public int m24999a_(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo25002a(coordinatorLayout, (CoordinatorLayout) v, i, Integer.MIN_VALUE, (int) Filter.MAX);
    }

    /* renamed from: a */
    int mo25002a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int a;
        int b = mo24942b();
        if (i2 == 0 || b < i2 || b > i3 || b == (a = C0300a.m24485a(i, i2, i3))) {
            return 0;
        }
        mo24944a(a);
        return b - a;
    }

    /* renamed from: a */
    int mo25005a() {
        return mo24942b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m24998b(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo25002a(coordinatorLayout, (CoordinatorLayout) v, mo25005a() - i, i2, i3);
    }

    /* renamed from: a */
    final boolean m25003a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f1459b;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f1459b = null;
        }
        if (this.f1458a == null) {
            this.f1458a = new OverScroller(v.getContext());
        }
        this.f1458a.fling(0, mo24942b(), 0, Math.round(f), 0, 0, i, i2);
        if (this.f1458a.computeScrollOffset()) {
            this.f1459b = new RunnableC0216a(coordinatorLayout, v);
            ViewCompat.m23686a(v, this.f1459b);
            return true;
        }
        mo25004a(coordinatorLayout, v);
        return false;
    }

    /* renamed from: b */
    int mo24996b(V v) {
        return -v.getHeight();
    }

    /* renamed from: a */
    int mo25000a(V v) {
        return v.getHeight();
    }

    /* renamed from: d */
    private void m24994d() {
        if (this.f1464g == null) {
            this.f1464g = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeaderBehavior.java */
    /* renamed from: android.support.design.widget.g$a */
    /* loaded from: classes.dex */
    public class RunnableC0216a implements Runnable {

        /* renamed from: b */
        private final CoordinatorLayout f1466b;

        /* renamed from: c */
        private final V f1467c;

        RunnableC0216a(CoordinatorLayout coordinatorLayout, V v) {
            this.f1466b = coordinatorLayout;
            this.f1467c = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1467c != null && HeaderBehavior.this.f1458a != null) {
                if (HeaderBehavior.this.f1458a.computeScrollOffset()) {
                    HeaderBehavior gVar = HeaderBehavior.this;
                    gVar.m24999a_(this.f1466b, this.f1467c, gVar.f1458a.getCurrY());
                    ViewCompat.m23686a(this.f1467c, this);
                    return;
                }
                HeaderBehavior.this.mo25004a(this.f1466b, this.f1467c);
            }
        }
    }
}
