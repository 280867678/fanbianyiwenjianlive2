package tencent.p488p;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import tencent.p457o.ShowableListMenu;

/* renamed from: tencent.p.w */
/* loaded from: classes.dex */
public abstract class ForwardingListener implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final float f16814a;

    /* renamed from: b */
    public final int f16815b;

    /* renamed from: c */
    public final int f16816c;

    /* renamed from: d */
    public final View f16817d;

    /* renamed from: e */
    public Runnable f16818e;

    /* renamed from: f */
    public Runnable f16819f;

    /* renamed from: g */
    public boolean f16820g;

    /* renamed from: h */
    public int f16821h;

    /* renamed from: i */
    public final int[] f16822i = new int[2];

    /* compiled from: ForwardingListener.java */
    /* renamed from: tencent.p.w$a */
    /* loaded from: classes.dex */
    public class RunnableC4249a implements Runnable {
        public RunnableC4249a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ForwardingListener.this.f16817d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* compiled from: ForwardingListener.java */
    /* renamed from: tencent.p.w$b */
    /* loaded from: classes.dex */
    public class RunnableC4250b implements Runnable {
        public RunnableC4250b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ForwardingListener wVar = ForwardingListener.this;
            wVar.m5076a();
            View view = wVar.f16817d;
            if (view.isEnabled() && !view.isLongClickable() && wVar.mo5074c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(obtain);
                obtain.recycle();
                wVar.f16820g = true;
            }
        }
    }

    public ForwardingListener(View view) {
        this.f16817d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f16814a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f16815b = tapTimeout;
        this.f16816c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* renamed from: a */
    public final void m5076a() {
        Runnable runnable = this.f16819f;
        if (runnable != null) {
            this.f16817d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f16818e;
        if (runnable2 != null) {
            this.f16817d.removeCallbacks(runnable2);
        }
    }

    /* renamed from: b */
    public abstract ShowableListMenu mo5075b();

    /* renamed from: c */
    public abstract boolean mo5074c();

    /* renamed from: d */
    public boolean mo5073d() {
        ShowableListMenu b = mo5075b();
        if (b == null || !b.isShowing()) {
            return true;
        }
        b.dismiss();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
        if (r4 != 3) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0113  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p488p.ForwardingListener.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f16820g = false;
        this.f16821h = -1;
        Runnable runnable = this.f16818e;
        if (runnable != null) {
            this.f16817d.removeCallbacks(runnable);
        }
    }
}
