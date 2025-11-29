package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.appcompat.view.menu.AbstractC0136p;

/* renamed from: androidx.appcompat.widget.u */
/* loaded from: classes.dex */
public abstract class AbstractView$OnTouchListenerC0263u implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    private final float f1269a;

    /* renamed from: b */
    private final int f1270b;

    /* renamed from: c */
    private final int f1271c;

    /* renamed from: d */
    final View f1272d;

    /* renamed from: e */
    private Runnable f1273e;

    /* renamed from: f */
    private Runnable f1274f;

    /* renamed from: g */
    private boolean f1275g;

    /* renamed from: h */
    private int f1276h;

    /* renamed from: i */
    private final int[] f1277i = new int[2];

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.u$a */
    /* loaded from: classes.dex */
    public class RunnableC0264a implements Runnable {
        RunnableC0264a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractView$OnTouchListenerC0263u.this.f1272d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.u$b */
    /* loaded from: classes.dex */
    public class RunnableC0265b implements Runnable {
        RunnableC0265b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractView$OnTouchListenerC0263u.this.mo1845e();
        }
    }

    public AbstractView$OnTouchListenerC0263u(View view) {
        this.f1272d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1269a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1270b = tapTimeout;
        this.f1271c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* renamed from: a */
    private void m1419a() {
        Runnable runnable = this.f1274f;
        if (runnable != null) {
            this.f1272d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1273e;
        if (runnable2 != null) {
            this.f1272d.removeCallbacks(runnable2);
        }
    }

    /* renamed from: f */
    private boolean m1420f(MotionEvent motionEvent) {
        C0258s c0258s;
        View view = this.f1272d;
        AbstractC0136p mo459b = mo459b();
        if (mo459b == null || !mo459b.mo558a() || (c0258s = (C0258s) mo459b.mo562k()) == null || !c0258s.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m1423i(view, obtainNoHistory);
        m1424j(c0258s, obtainNoHistory);
        boolean mo1323e = c0258s.mo1323e(obtainNoHistory, this.f1276h);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return mo1323e && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
        if (r1 != 3) goto L13;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m1421g(MotionEvent motionEvent) {
        View view = this.f1272d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f1276h);
                    if (findPointerIndex >= 0 && !m1422h(view, motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex), this.f1269a)) {
                        m1419a();
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                        return true;
                    }
                }
            }
            m1419a();
        } else {
            this.f1276h = motionEvent.getPointerId(0);
            if (this.f1273e == null) {
                this.f1273e = new RunnableC0264a();
            }
            view.postDelayed(this.f1273e, this.f1270b);
            if (this.f1274f == null) {
                this.f1274f = new RunnableC0265b();
            }
            view.postDelayed(this.f1274f, this.f1271c);
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m1422h(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    /* renamed from: i */
    private boolean m1423i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1277i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* renamed from: j */
    private boolean m1424j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1277i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    /* renamed from: b */
    public abstract AbstractC0136p mo459b();

    /* renamed from: c */
    protected abstract boolean mo460c();

    /* renamed from: d */
    protected boolean mo1039d() {
        AbstractC0136p mo459b = mo459b();
        if (mo459b == null || !mo459b.mo558a()) {
            return true;
        }
        mo459b.dismiss();
        return true;
    }

    /* renamed from: e */
    void mo1845e() {
        m1419a();
        View view = this.f1272d;
        if (!view.isEnabled() || view.isLongClickable() || !mo460c()) {
            return;
        }
        view.getParent().requestDisallowInterceptTouchEvent(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        view.onTouchEvent(obtain);
        obtain.recycle();
        this.f1275g = true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f1275g;
        if (z2) {
            z = m1420f(motionEvent) || !mo1039d();
        } else {
            z = m1421g(motionEvent) && mo460c();
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1272d.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1275g = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1275g = false;
        this.f1276h = -1;
        Runnable runnable = this.f1273e;
        if (runnable != null) {
            this.f1272d.removeCallbacks(runnable);
        }
    }
}
