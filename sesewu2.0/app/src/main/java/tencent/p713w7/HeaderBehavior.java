package tencent.p713w7;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* renamed from: tencent.w7.f */
/* loaded from: classes.dex */
public abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* renamed from: c */
    public Runnable f23584c;

    /* renamed from: d */
    public OverScroller f23585d;

    /* renamed from: e */
    public boolean f23586e;

    /* renamed from: g */
    public int f23588g;

    /* renamed from: i */
    public VelocityTracker f23590i;

    /* renamed from: f */
    public int f23587f = -1;

    /* renamed from: h */
    public int f23589h = -1;

    /* JADX WARN: Field signature parse error: b
    jadx.core.utils.exceptions.JadxRuntimeException: Can't parse type: TV at position 1 ('V'), unexpected: T
    	at jadx.core.dex.nodes.parser.SignatureParser.consumeType(SignatureParser.java:169)
    	at jadx.core.dex.visitors.SignatureProcessor.parseFieldSignature(SignatureProcessor.java:83)
    	at jadx.core.dex.visitors.SignatureProcessor.visit(SignatureProcessor.java:33)
     */
    /* compiled from: HeaderBehavior.java */
    /* renamed from: tencent.w7.f$a */
    /* loaded from: classes.dex */
    public class RunnableC6155a implements Runnable {

        /* renamed from: a */
        public final CoordinatorLayout f23591a;

        /* renamed from: b */
        public final View f23592b;

        public RunnableC6155a(CoordinatorLayout coordinatorLayout, V v) {
            this.f23591a = coordinatorLayout;
            this.f23592b = v;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f23592b != null && (overScroller = HeaderBehavior.this.f23585d) != null) {
                if (overScroller.computeScrollOffset()) {
                    HeaderBehavior fVar = HeaderBehavior.this;
                    fVar.m1839F(this.f23591a, this.f23592b, fVar.f23585d.getCurrY());
                    this.f23592b.postOnAnimation(this);
                    return;
                }
                HeaderBehavior fVar2 = HeaderBehavior.this;
                CoordinatorLayout coordinatorLayout = this.f23591a;
                View view = this.f23592b;
                AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) fVar2;
                Objects.requireNonNull(baseBehavior);
                AppBarLayout appBarLayout = (AppBarLayout) view;
                baseBehavior.m11885N(coordinatorLayout, appBarLayout);
                if (appBarLayout.f1947k) {
                    appBarLayout.m11895e(appBarLayout.m11894f(baseBehavior.m11889J(coordinatorLayout)));
                }
            }
        }
    }

    public HeaderBehavior() {
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo1842A(androidx.coordinatorlayout.widget.CoordinatorLayout r21, V r22, android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p713w7.HeaderBehavior.mo1842A(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: D */
    public abstract int mo1841D();

    /* renamed from: E */
    public final int m1840E(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo1838G(coordinatorLayout, v, mo1841D() - i, i2, i3);
    }

    /* renamed from: F */
    public int m1839F(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo1838G(coordinatorLayout, v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: G */
    public abstract int mo1838G(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: j */
    public boolean mo1837j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        View view;
        int findPointerIndex;
        if (this.f23589h < 0) {
            this.f23589h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f23586e) {
            int i = this.f23587f;
            if (i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y - this.f23588g) > this.f23589h) {
                this.f23588g = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f23587f = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            AppBarLayout appBarLayout = (AppBarLayout) v;
            WeakReference<View> weakReference = ((AppBarLayout.BaseBehavior) this).f1959p;
            boolean z = (weakReference == null || ((view = weakReference.get()) != null && view.isShown() && !view.canScrollVertically(-1))) && coordinatorLayout.m12345u(v, x, y2);
            this.f23586e = z;
            if (z) {
                this.f23588g = y2;
                this.f23587f = motionEvent.getPointerId(0);
                if (this.f23590i == null) {
                    this.f23590i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f23585d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f23585d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f23590i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
