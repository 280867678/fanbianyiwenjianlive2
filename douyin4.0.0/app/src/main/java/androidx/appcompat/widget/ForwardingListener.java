package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.ShowableListMenu;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.s */
/* loaded from: classes.dex */
public abstract class ForwardingListener implements View.OnAttachStateChangeListener, View.OnTouchListener {

    /* renamed from: a */
    private final float f1667a;

    /* renamed from: c */
    final View f1669c;

    /* renamed from: e */
    private Runnable f1671e;

    /* renamed from: f */
    private Runnable f1672f;

    /* renamed from: g */
    private boolean f1673g;

    /* renamed from: h */
    private int f1674h;

    /* renamed from: i */
    private final int[] f1675i = new int[2];

    /* renamed from: b */
    private final int f1668b = ViewConfiguration.getTapTimeout();

    /* renamed from: d */
    private final int f1670d = (this.f1668b + ViewConfiguration.getLongPressTimeout()) / 2;

    /* renamed from: a */
    public abstract ShowableListMenu mo42393a();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public ForwardingListener(View view) {
        this.f1669c = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1667a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f1673g;
        if (z2) {
            z = m42410b(motionEvent) || !mo42391c();
        } else {
            z = m42413a(motionEvent) && mo42392b();
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1669c.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1673g = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1673g = false;
        this.f1674h = -1;
        Runnable runnable = this.f1671e;
        if (runnable != null) {
            this.f1669c.removeCallbacks(runnable);
        }
    }

    /* renamed from: b */
    protected boolean mo42392b() {
        ShowableListMenu a = mo42393a();
        if (a == null || a.mo42931e()) {
            return true;
        }
        a.mo42948a_();
        return true;
    }

    /* renamed from: c */
    protected boolean mo42391c() {
        ShowableListMenu a = mo42393a();
        if (a == null || !a.mo42931e()) {
            return true;
        }
        a.mo42935d();
        return true;
    }

    /* renamed from: a */
    private boolean m42413a(MotionEvent motionEvent) {
        View view = this.f1669c;
        if (!view.isEnabled()) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f1674h = motionEvent.getPointerId(0);
                if (this.f1671e == null) {
                    this.f1671e = new RunnableC0262a();
                }
                view.postDelayed(this.f1671e, this.f1668b);
                if (this.f1672f == null) {
                    this.f1672f = new RunnableC0263b();
                }
                view.postDelayed(this.f1672f, this.f1670d);
                break;
            case 1:
            case 3:
                m42407e();
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.f1674h);
                if (findPointerIndex >= 0 && !m42412a(view, motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex), this.f1667a)) {
                    m42407e();
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                break;
        }
        return false;
    }

    /* renamed from: e */
    private void m42407e() {
        Runnable runnable = this.f1672f;
        if (runnable != null) {
            this.f1669c.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1671e;
        if (runnable2 != null) {
            this.f1669c.removeCallbacks(runnable2);
        }
    }

    /* renamed from: d */
    void m42408d() {
        m42407e();
        View view = this.f1669c;
        if (view.isEnabled() && !view.isLongClickable() && mo42392b()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f1673g = true;
        }
    }

    /* renamed from: b */
    private boolean m42410b(MotionEvent motionEvent) {
        DropDownListView qVar;
        View view = this.f1669c;
        ShowableListMenu a = mo42393a();
        if (a == null || !a.mo42931e() || (qVar = (DropDownListView) a.mo42941b_()) == null || !qVar.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m42409b(view, obtainNoHistory);
        m42411a(qVar, obtainNoHistory);
        boolean a2 = qVar.mo42423a(obtainNoHistory, this.f1674h);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return a2 && (actionMasked != 1 && actionMasked != 3);
    }

    /* renamed from: a */
    private static boolean m42412a(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    /* renamed from: a */
    private boolean m42411a(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1675i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    /* renamed from: b */
    private boolean m42409b(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1675i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ForwardingListener.java */
    /* renamed from: androidx.appcompat.widget.s$a */
    /* loaded from: classes.dex */
    public class RunnableC0262a implements Runnable {
        RunnableC0262a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ForwardingListener.this.f1669c.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ForwardingListener.java */
    /* renamed from: androidx.appcompat.widget.s$b */
    /* loaded from: classes.dex */
    public class RunnableC0263b implements Runnable {
        RunnableC0263b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ForwardingListener.this.m42408d();
        }
    }
}
