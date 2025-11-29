package android.support.p036v7.widget;

import android.os.SystemClock;
import android.support.p036v7.view.menu.ShowableListMenu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* renamed from: android.support.v7.widget.ap */
/* loaded from: classes.dex */
public abstract class ForwardingListener implements View.OnAttachStateChangeListener, View.OnTouchListener {

    /* renamed from: a */
    private final float f3906a;

    /* renamed from: c */
    final View f3908c;

    /* renamed from: e */
    private Runnable f3910e;

    /* renamed from: f */
    private Runnable f3911f;

    /* renamed from: g */
    private boolean f3912g;

    /* renamed from: h */
    private int f3913h;

    /* renamed from: i */
    private final int[] f3914i = new int[2];

    /* renamed from: b */
    private final int f3907b = ViewConfiguration.getTapTimeout();

    /* renamed from: d */
    private final int f3909d = (this.f3907b + ViewConfiguration.getLongPressTimeout()) / 2;

    /* renamed from: a */
    public abstract ShowableListMenu mo21722a();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public ForwardingListener(View view) {
        this.f3908c = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f3906a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f3912g;
        if (z2) {
            z = m22264b(motionEvent) || !mo21856c();
        } else {
            z = m22267a(motionEvent) && mo21721b();
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f3908c.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f3912g = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f3912g = false;
        this.f3913h = -1;
        Runnable runnable = this.f3910e;
        if (runnable != null) {
            this.f3908c.removeCallbacks(runnable);
        }
    }

    /* renamed from: b */
    protected boolean mo21721b() {
        ShowableListMenu a = mo21722a();
        if (a == null || a.mo22188d()) {
            return true;
        }
        a.mo21720a();
        return true;
    }

    /* renamed from: c */
    protected boolean mo21856c() {
        ShowableListMenu a = mo21722a();
        if (a == null || !a.mo22188d()) {
            return true;
        }
        a.mo22192c();
        return true;
    }

    /* renamed from: a */
    private boolean m22267a(MotionEvent motionEvent) {
        View view = this.f3908c;
        if (!view.isEnabled()) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f3913h = motionEvent.getPointerId(0);
                if (this.f3910e == null) {
                    this.f3910e = new RunnableC0740a();
                }
                view.postDelayed(this.f3910e, this.f3907b);
                if (this.f3911f == null) {
                    this.f3911f = new RunnableC0741b();
                }
                view.postDelayed(this.f3911f, this.f3909d);
                break;
            case 1:
            case 3:
                m22261e();
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.f3913h);
                if (findPointerIndex >= 0 && !m22266a(view, motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex), this.f3906a)) {
                    m22261e();
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                break;
        }
        return false;
    }

    /* renamed from: e */
    private void m22261e() {
        Runnable runnable = this.f3911f;
        if (runnable != null) {
            this.f3908c.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f3910e;
        if (runnable2 != null) {
            this.f3908c.removeCallbacks(runnable2);
        }
    }

    /* renamed from: d */
    void m22262d() {
        m22261e();
        View view = this.f3908c;
        if (view.isEnabled() && !view.isLongClickable() && mo21721b()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f3912g = true;
        }
    }

    /* renamed from: b */
    private boolean m22264b(MotionEvent motionEvent) {
        DropDownListView amVar;
        View view = this.f3908c;
        ShowableListMenu a = mo21722a();
        if (a == null || !a.mo22188d() || (amVar = (DropDownListView) a.mo22186e()) == null || !amVar.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m22263b(view, obtainNoHistory);
        m22265a(amVar, obtainNoHistory);
        boolean a2 = amVar.mo22161a(obtainNoHistory, this.f3913h);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return a2 && (actionMasked != 1 && actionMasked != 3);
    }

    /* renamed from: a */
    private static boolean m22266a(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    /* renamed from: a */
    private boolean m22265a(View view, MotionEvent motionEvent) {
        int[] iArr = this.f3914i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    /* renamed from: b */
    private boolean m22263b(View view, MotionEvent motionEvent) {
        int[] iArr = this.f3914i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ForwardingListener.java */
    /* renamed from: android.support.v7.widget.ap$a */
    /* loaded from: classes.dex */
    public class RunnableC0740a implements Runnable {
        RunnableC0740a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ForwardingListener.this.f3908c.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ForwardingListener.java */
    /* renamed from: android.support.v7.widget.ap$b */
    /* loaded from: classes.dex */
    public class RunnableC0741b implements Runnable {
        RunnableC0741b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ForwardingListener.this.m22262d();
        }
    }
}
