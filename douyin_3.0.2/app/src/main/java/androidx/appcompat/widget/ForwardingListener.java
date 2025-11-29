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
    private final float f1674a;

    /* renamed from: c */
    final View f1676c;

    /* renamed from: e */
    private Runnable f1678e;

    /* renamed from: f */
    private Runnable f1679f;

    /* renamed from: g */
    private boolean f1680g;

    /* renamed from: h */
    private int f1681h;

    /* renamed from: i */
    private final int[] f1682i = new int[2];

    /* renamed from: b */
    private final int f1675b = ViewConfiguration.getTapTimeout();

    /* renamed from: d */
    private final int f1677d = (this.f1675b + ViewConfiguration.getLongPressTimeout()) / 2;

    /* renamed from: a */
    public abstract ShowableListMenu mo37473a();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public ForwardingListener(View view) {
        this.f1676c = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1674a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f1680g;
        if (z2) {
            z = m37490b(motionEvent) || !mo37471c();
        } else {
            z = m37493a(motionEvent) && mo37472b();
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1676c.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1680g = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1680g = false;
        this.f1681h = -1;
        Runnable runnable = this.f1678e;
        if (runnable != null) {
            this.f1676c.removeCallbacks(runnable);
        }
    }

    /* renamed from: b */
    protected boolean mo37472b() {
        ShowableListMenu a = mo37473a();
        if (a == null || a.mo38008e()) {
            return true;
        }
        a.mo38025a_();
        return true;
    }

    /* renamed from: c */
    protected boolean mo37471c() {
        ShowableListMenu a = mo37473a();
        if (a == null || !a.mo38008e()) {
            return true;
        }
        a.mo38012d();
        return true;
    }

    /* renamed from: a */
    private boolean m37493a(MotionEvent motionEvent) {
        View view = this.f1676c;
        if (!view.isEnabled()) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f1681h = motionEvent.getPointerId(0);
                if (this.f1678e == null) {
                    this.f1678e = new RunnableC0257a();
                }
                view.postDelayed(this.f1678e, this.f1675b);
                if (this.f1679f == null) {
                    this.f1679f = new RunnableC0258b();
                }
                view.postDelayed(this.f1679f, this.f1677d);
                break;
            case 1:
            case 3:
                m37487e();
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.f1681h);
                if (findPointerIndex >= 0 && !m37492a(view, motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex), this.f1674a)) {
                    m37487e();
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                break;
        }
        return false;
    }

    /* renamed from: e */
    private void m37487e() {
        Runnable runnable = this.f1679f;
        if (runnable != null) {
            this.f1676c.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1678e;
        if (runnable2 != null) {
            this.f1676c.removeCallbacks(runnable2);
        }
    }

    /* renamed from: d */
    void m37488d() {
        m37487e();
        View view = this.f1676c;
        if (view.isEnabled() && !view.isLongClickable() && mo37472b()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f1680g = true;
        }
    }

    /* renamed from: b */
    private boolean m37490b(MotionEvent motionEvent) {
        DropDownListView qVar;
        View view = this.f1676c;
        ShowableListMenu a = mo37473a();
        if (a == null || !a.mo38008e() || (qVar = (DropDownListView) a.mo38018b_()) == null || !qVar.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m37489b(view, obtainNoHistory);
        m37491a(qVar, obtainNoHistory);
        boolean a2 = qVar.mo37503a(obtainNoHistory, this.f1681h);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return a2 && (actionMasked != 1 && actionMasked != 3);
    }

    /* renamed from: a */
    private static boolean m37492a(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    /* renamed from: a */
    private boolean m37491a(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1682i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    /* renamed from: b */
    private boolean m37489b(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1682i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ForwardingListener.java */
    /* renamed from: androidx.appcompat.widget.s$a */
    /* loaded from: classes.dex */
    public class RunnableC0257a implements Runnable {
        RunnableC0257a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ForwardingListener.this.f1676c.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ForwardingListener.java */
    /* renamed from: androidx.appcompat.widget.s$b */
    /* loaded from: classes.dex */
    public class RunnableC0258b implements Runnable {
        RunnableC0258b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ForwardingListener.this.m37488d();
        }
    }
}
