package cd;

import android.os.SystemClock;
import android.support.annotation.RestrictTo;
import android.support.p022v7.widget.DropDownListView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̙̙̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractView$OnAttachStateChangeListenerC22632 implements View.OnAttachStateChangeListener, View.OnTouchListener {
    private int mActivePointerId;

    /* renamed from: ̗̗̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private Runnable f68521;

    /* renamed from: ̗̗̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private Runnable f68523;

    /* renamed from: ̗̗̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    final View f68524;

    /* renamed from: ̗̗̙̗̖̙̖  reason: not valid java name and contains not printable characters */
    private final float f68525;

    /* renamed from: ̗̗̙̗̙̙̗  reason: not valid java name and contains not printable characters */
    private boolean f68526;

    /* renamed from: ̗̗̖̗̖̗̖  reason: not valid java name and contains not printable characters */
    private final int[] f68520 = new int[2];

    /* renamed from: ̗̗̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    private final int f68527 = ViewConfiguration.getTapTimeout();

    /* renamed from: ̗̗̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private final int f68522 = (this.f68527 + ViewConfiguration.getLongPressTimeout()) / 2;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    /* renamed from: ̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    public abstract AbstractC22759 mo72978();

    public AbstractView$OnAttachStateChangeListenerC22632(View view) {
        this.f68524 = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f68525 = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f68526;
        if (z2) {
            z = m69278(motionEvent) || !mo72975();
        } else {
            z = m69276(motionEvent) && mo72977();
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f68524.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f68526 = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f68526 = false;
        this.mActivePointerId = -1;
        Runnable runnable = this.f68521;
        if (runnable != null) {
            this.f68524.removeCallbacks(runnable);
        }
    }

    /* renamed from: ̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    protected boolean mo72977() {
        AbstractC22759 r0 = mo72978();
        if (r0 == null || r0.isShowing()) {
            return true;
        }
        r0.show();
        return true;
    }

    /* renamed from: ̗̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    protected boolean mo72975() {
        AbstractC22759 r0 = mo72978();
        if (r0 == null || !r0.isShowing()) {
            return true;
        }
        r0.dismiss();
        return true;
    }

    /* renamed from: ̗ */
    private boolean m69276(MotionEvent motionEvent) {
        View view = this.f68524;
        if (!view.isEnabled()) {
            return false;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.mActivePointerId = motionEvent.getPointerId(0);
                if (this.f68521 == null) {
                    this.f68521 = new RunnableC22631(this);
                }
                view.postDelayed(this.f68521, this.f68527);
                if (this.f68523 == null) {
                    this.f68523 = new RunnableC22630(this);
                }
                view.postDelayed(this.f68523, this.f68522);
                break;
            case 1:
            case 3:
                m72974();
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                if (findPointerIndex >= 0 && !m69275(view, motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex), this.f68525)) {
                    m72974();
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                break;
        }
        return false;
    }

    /* renamed from: ̗̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private void m72974() {
        Runnable runnable = this.f68523;
        if (runnable != null) {
            this.f68524.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f68521;
        if (runnable2 != null) {
            this.f68524.removeCallbacks(runnable2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    public void m72976() {
        m72974();
        View view = this.f68524;
        if (view.isEnabled() && !view.isLongClickable() && mo72977()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f68526 = true;
        }
    }

    /* renamed from: ̖ */
    private boolean m69278(MotionEvent motionEvent) {
        DropDownListView dropDownListView;
        View view = this.f68524;
        AbstractC22759 r1 = mo72978();
        if (r1 == null || !r1.isShowing() || (dropDownListView = (DropDownListView) r1.getListView()) == null || !dropDownListView.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m69277(view, obtainNoHistory);
        m69274(dropDownListView, obtainNoHistory);
        boolean z = dropDownListView.̖(obtainNoHistory, this.mActivePointerId);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return z && (actionMasked != 1 && actionMasked != 3);
    }

    /* renamed from: ̗ */
    private static boolean m69275(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    /* renamed from: ̗ */
    private boolean m69274(View view, MotionEvent motionEvent) {
        int[] iArr = this.f68520;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    /* renamed from: ̖ */
    private boolean m69277(View view, MotionEvent motionEvent) {
        int[] iArr = this.f68520;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }
}
