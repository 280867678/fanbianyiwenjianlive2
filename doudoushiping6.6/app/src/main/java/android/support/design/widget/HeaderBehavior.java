package android.support.design.widget;

import android.content.Context;
import android.support.p019v4.math.MathUtils;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.OverScroller;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* renamed from: b */
    private static final int f1320b = -1;

    /* renamed from: a */
    OverScroller f1321a;

    /* renamed from: c */
    private Runnable f1322c;

    /* renamed from: d */
    private boolean f1323d;

    /* renamed from: f */
    private int f1325f;

    /* renamed from: h */
    private VelocityTracker f1327h;

    /* renamed from: e */
    private int f1324e = -1;

    /* renamed from: g */
    private int f1326g = -1;

    /* renamed from: a */
    void mo71389a(CoordinatorLayout coordinatorLayout, V v) {
    }

    /* renamed from: c */
    boolean mo71381c(V v) {
        return false;
    }

    public HeaderBehavior() {
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        if (r0 != 3) goto L32;
     */
    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo71342a(android.support.design.widget.CoordinatorLayout r5, V r6, android.view.MotionEvent r7) {
        /*
            r4 = this;
            int r0 = r4.f1326g
            if (r0 >= 0) goto L12
            android.content.Context r0 = r5.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r4.f1326g = r0
        L12:
            int r0 = r7.getAction()
            r1 = 2
            r2 = 1
            if (r0 != r1) goto L1f
            boolean r0 = r4.f1323d
            if (r0 == 0) goto L1f
            return r2
        L1f:
            int r0 = r7.getActionMasked()
            r3 = 0
            if (r0 == 0) goto L60
            r5 = -1
            if (r0 == r2) goto L51
            if (r0 == r1) goto L2f
            r6 = 3
            if (r0 == r6) goto L51
            goto L83
        L2f:
            int r6 = r4.f1324e
            if (r6 != r5) goto L34
            goto L83
        L34:
            int r6 = r7.findPointerIndex(r6)
            if (r6 != r5) goto L3b
            goto L83
        L3b:
            float r5 = r7.getY(r6)
            int r5 = (int) r5
            int r6 = r4.f1325f
            int r6 = r5 - r6
            int r6 = java.lang.Math.abs(r6)
            int r0 = r4.f1326g
            if (r6 <= r0) goto L83
            r4.f1323d = r2
            r4.f1325f = r5
            goto L83
        L51:
            r4.f1323d = r3
            r4.f1324e = r5
            android.view.VelocityTracker r5 = r4.f1327h
            if (r5 == 0) goto L83
            r5.recycle()
            r5 = 0
            r4.f1327h = r5
            goto L83
        L60:
            r4.f1323d = r3
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            boolean r2 = r4.mo71381c(r6)
            if (r2 == 0) goto L83
            boolean r5 = r5.m71494a(r6, r0, r1)
            if (r5 == 0) goto L83
            r4.f1325f = r1
            int r5 = r7.getPointerId(r3)
            r4.f1324e = r5
            r4.m71390a()
        L83:
            android.view.VelocityTracker r5 = r4.f1327h
            if (r5 == 0) goto L8a
            r5.addMovement(r7)
        L8a:
            boolean r5 = r4.f1323d
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.HeaderBehavior.mo71342a(android.support.design.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        if (r0 != 3) goto L38;
     */
    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo42040b(android.support.design.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r11.f1326g
            if (r0 >= 0) goto L12
            android.content.Context r0 = r12.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r11.f1326g = r0
        L12:
            int r0 = r14.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L8d
            r3 = -1
            if (r0 == r1) goto L5c
            r4 = 2
            if (r0 == r4) goto L25
            r12 = 3
            if (r0 == r12) goto L7e
            goto Lae
        L25:
            int r0 = r11.f1324e
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r3) goto L2e
            return r2
        L2e:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r2 = r11.f1325f
            int r2 = r2 - r0
            boolean r3 = r11.f1323d
            if (r3 != 0) goto L49
            int r3 = java.lang.Math.abs(r2)
            int r4 = r11.f1326g
            if (r3 <= r4) goto L49
            r11.f1323d = r1
            if (r2 <= 0) goto L48
            int r2 = r2 - r4
            goto L49
        L48:
            int r2 = r2 + r4
        L49:
            r6 = r2
            boolean r2 = r11.f1323d
            if (r2 == 0) goto Lae
            r11.f1325f = r0
            int r7 = r11.mo71382b(r13)
            r8 = 0
            r3 = r11
            r4 = r12
            r5 = r13
            r3.m71383b(r4, r5, r6, r7, r8)
            goto Lae
        L5c:
            android.view.VelocityTracker r0 = r11.f1327h
            if (r0 == 0) goto L7e
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f1327h
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f1327h
            int r4 = r11.f1324e
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.mo71386a(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.m71388a(r6, r7, r8, r9, r10)
        L7e:
            r11.f1323d = r2
            r11.f1324e = r3
            android.view.VelocityTracker r12 = r11.f1327h
            if (r12 == 0) goto Lae
            r12.recycle()
            r12 = 0
            r11.f1327h = r12
            goto Lae
        L8d:
            float r0 = r14.getX()
            int r0 = (int) r0
            float r3 = r14.getY()
            int r3 = (int) r3
            boolean r12 = r12.m71494a(r13, r0, r3)
            if (r12 == 0) goto Lb6
            boolean r12 = r11.mo71381c(r13)
            if (r12 == 0) goto Lb6
            r11.f1325f = r3
            int r12 = r14.getPointerId(r2)
            r11.f1324e = r12
            r11.m71390a()
        Lae:
            android.view.VelocityTracker r12 = r11.f1327h
            if (r12 == 0) goto Lb5
            r12.addMovement(r14)
        Lb5:
            return r1
        Lb6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.HeaderBehavior.mo42040b(android.support.design.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a_ */
    public int m71385a_(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo71387a(coordinatorLayout, (CoordinatorLayout) v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    int mo71387a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int clamp;
        int d = mo71281d();
        if (i2 == 0 || d < i2 || d > i3 || d == (clamp = MathUtils.clamp(i, i2, i3))) {
            return 0;
        }
        mo71284b(clamp);
        return d - clamp;
    }

    /* renamed from: b */
    int mo71384b() {
        return mo71281d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m71383b(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo71387a(coordinatorLayout, (CoordinatorLayout) v, mo71384b() - i, i2, i3);
    }

    /* renamed from: a */
    final boolean m71388a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f1322c;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f1322c = null;
        }
        if (this.f1321a == null) {
            this.f1321a = new OverScroller(v.getContext());
        }
        this.f1321a.fling(0, mo71281d(), 0, Math.round(f), 0, 0, i, i2);
        if (this.f1321a.computeScrollOffset()) {
            this.f1322c = new RunnableC0400a(coordinatorLayout, v);
            ViewCompat.postOnAnimation(v, this.f1322c);
            return true;
        }
        mo71389a(coordinatorLayout, (CoordinatorLayout) v);
        return false;
    }

    /* renamed from: b */
    int mo71382b(V v) {
        return -v.getHeight();
    }

    /* renamed from: a */
    int mo71386a(V v) {
        return v.getHeight();
    }

    /* renamed from: a */
    private void m71390a() {
        if (this.f1327h == null) {
            this.f1327h = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.HeaderBehavior$a */
    /* loaded from: classes3.dex */
    public class RunnableC0400a implements Runnable {

        /* renamed from: b */
        private final CoordinatorLayout f1329b;

        /* renamed from: c */
        private final V f1330c;

        RunnableC0400a(CoordinatorLayout coordinatorLayout, V v) {
            this.f1329b = coordinatorLayout;
            this.f1330c = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1330c != null && HeaderBehavior.this.f1321a != null) {
                if (HeaderBehavior.this.f1321a.computeScrollOffset()) {
                    HeaderBehavior headerBehavior = HeaderBehavior.this;
                    headerBehavior.m71385a_(this.f1329b, this.f1330c, headerBehavior.f1321a.getCurrY());
                    ViewCompat.postOnAnimation(this.f1330c, this);
                    return;
                }
                HeaderBehavior.this.mo71389a(this.f1329b, (CoordinatorLayout) this.f1330c);
            }
        }
    }
}
