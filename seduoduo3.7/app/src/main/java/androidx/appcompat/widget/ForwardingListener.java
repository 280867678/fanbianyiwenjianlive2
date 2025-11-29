package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ShowableListMenu;

/* loaded from: classes.dex */
public abstract class ForwardingListener implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final float f1097a;

    /* renamed from: d */
    public final View f1100d;

    /* renamed from: e */
    public Runnable f1101e;

    /* renamed from: f */
    public Runnable f1102f;

    /* renamed from: g */
    public boolean f1103g;

    /* renamed from: h */
    public int f1104h;

    /* renamed from: i */
    public final int[] f1105i = new int[2];

    /* renamed from: b */
    public final int f1098b = ViewConfiguration.getTapTimeout();

    /* renamed from: c */
    public final int f1099c = (this.f1098b + ViewConfiguration.getLongPressTimeout()) / 2;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class DisallowIntercept implements Runnable {
        public DisallowIntercept() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ForwardingListener.this.f1100d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class TriggerLongPress implements Runnable {
        public TriggerLongPress() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ForwardingListener.this.m41894e();
        }
    }

    public ForwardingListener(View view) {
        this.f1100d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1097a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
    }

    /* renamed from: a */
    public final void m41900a() {
        Runnable runnable = this.f1102f;
        if (runnable != null) {
            this.f1100d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1101e;
        if (runnable2 != null) {
            this.f1100d.removeCallbacks(runnable2);
        }
    }

    /* renamed from: b */
    public abstract ShowableListMenu mo41832b();

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
        if (r1 != 3) goto L27;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m41896b(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f1100d
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.f1104h
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f1097a
            boolean r6 = m41898a(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.m41900a()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.m41900a()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.f1104h = r6
            java.lang.Runnable r6 = r5.f1101e
            if (r6 != 0) goto L52
            androidx.appcompat.widget.ForwardingListener$DisallowIntercept r6 = new androidx.appcompat.widget.ForwardingListener$DisallowIntercept
            r6.<init>()
            r5.f1101e = r6
        L52:
            java.lang.Runnable r6 = r5.f1101e
            int r1 = r5.f1098b
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f1102f
            if (r6 != 0) goto L65
            androidx.appcompat.widget.ForwardingListener$TriggerLongPress r6 = new androidx.appcompat.widget.ForwardingListener$TriggerLongPress
            r6.<init>()
            r5.f1102f = r6
        L65:
            java.lang.Runnable r6 = r5.f1102f
            int r1 = r5.f1099c
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ForwardingListener.m41896b(android.view.MotionEvent):boolean");
    }

    /* renamed from: c */
    public boolean mo41831c() {
        ShowableListMenu b = mo41832b();
        if (b == null || b.isShowing()) {
            return true;
        }
        b.show();
        return true;
    }

    /* renamed from: d */
    public boolean mo41830d() {
        ShowableListMenu b = mo41832b();
        if (b == null || !b.isShowing()) {
            return true;
        }
        b.dismiss();
        return true;
    }

    /* renamed from: e */
    public void m41894e() {
        m41900a();
        View view = this.f1100d;
        if (view.isEnabled() && !view.isLongClickable() && mo41831c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f1103g = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f1103g;
        if (z2) {
            z = m41899a(motionEvent) || !mo41830d();
        } else {
            z = m41896b(motionEvent) && mo41831c();
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1100d.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1103g = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1103g = false;
        this.f1104h = -1;
        Runnable runnable = this.f1101e;
        if (runnable != null) {
            this.f1100d.removeCallbacks(runnable);
        }
    }

    /* renamed from: a */
    public final boolean m41899a(MotionEvent motionEvent) {
        DropDownListView dropDownListView;
        View view = this.f1100d;
        ShowableListMenu b = mo41832b();
        if (b == null || !b.isShowing() || (dropDownListView = (DropDownListView) b.mo41859e()) == null || !dropDownListView.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m41897a(view, obtainNoHistory);
        m41895b(dropDownListView, obtainNoHistory);
        boolean a = dropDownListView.m41910a(obtainNoHistory, this.f1104h);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return a && (actionMasked != 1 && actionMasked != 3);
    }

    /* renamed from: a */
    public static boolean m41898a(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    /* renamed from: a */
    public final boolean m41897a(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1105i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* renamed from: b */
    public final boolean m41895b(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1105i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }
}
