package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* renamed from: androidx.core.view.f */
/* loaded from: classes.dex */
public final class GestureDetectorCompat {

    /* renamed from: a */
    private final AbstractC0502a f4038a;

    /* compiled from: GestureDetectorCompat.java */
    /* renamed from: androidx.core.view.f$a */
    /* loaded from: classes.dex */
    interface AbstractC0502a {
        /* renamed from: a */
        void mo34705a(GestureDetector.OnDoubleTapListener onDoubleTapListener);

        /* renamed from: a */
        void mo34703a(boolean z);

        /* renamed from: a */
        boolean mo34706a();

        /* renamed from: a */
        boolean mo34704a(MotionEvent motionEvent);
    }

    /* compiled from: GestureDetectorCompat.java */
    /* renamed from: androidx.core.view.f$b */
    /* loaded from: classes.dex */
    static class C0503b implements AbstractC0502a {

        /* renamed from: j */
        private static final int f4039j = ViewConfiguration.getLongPressTimeout();

        /* renamed from: k */
        private static final int f4040k = ViewConfiguration.getTapTimeout();

        /* renamed from: l */
        private static final int f4041l = ViewConfiguration.getDoubleTapTimeout();

        /* renamed from: m */
        private static final int f4042m = 1;

        /* renamed from: n */
        private static final int f4043n = 2;

        /* renamed from: o */
        private static final int f4044o = 3;

        /* renamed from: A */
        private VelocityTracker f4045A;

        /* renamed from: a */
        final GestureDetector.OnGestureListener f4046a;

        /* renamed from: b */
        GestureDetector.OnDoubleTapListener f4047b;

        /* renamed from: c */
        boolean f4048c;

        /* renamed from: d */
        boolean f4049d;

        /* renamed from: e */
        MotionEvent f4050e;

        /* renamed from: f */
        private int f4051f;

        /* renamed from: g */
        private int f4052g;

        /* renamed from: h */
        private int f4053h;

        /* renamed from: i */
        private int f4054i;

        /* renamed from: p */
        private final Handler f4055p;

        /* renamed from: q */
        private boolean f4056q;

        /* renamed from: r */
        private boolean f4057r;

        /* renamed from: s */
        private boolean f4058s;

        /* renamed from: t */
        private MotionEvent f4059t;

        /* renamed from: u */
        private boolean f4060u;

        /* renamed from: v */
        private float f4061v;

        /* renamed from: w */
        private float f4062w;

        /* renamed from: x */
        private float f4063x;

        /* renamed from: y */
        private float f4064y;

        /* renamed from: z */
        private boolean f4065z;

        /* compiled from: GestureDetectorCompat.java */
        /* renamed from: androidx.core.view.f$b$a */
        /* loaded from: classes.dex */
        private class HandlerC0504a extends Handler {
            HandlerC0504a() {
            }

            HandlerC0504a(Handler handler) {
                super(handler.getLooper());
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        C0503b.this.f4046a.onShowPress(C0503b.this.f4050e);
                        return;
                    case 2:
                        C0503b.this.m34709b();
                        return;
                    case 3:
                        if (C0503b.this.f4047b == null) {
                            return;
                        }
                        if (!C0503b.this.f4048c) {
                            C0503b.this.f4047b.onSingleTapConfirmed(C0503b.this.f4050e);
                            return;
                        } else {
                            C0503b.this.f4049d = true;
                            return;
                        }
                    default:
                        throw new RuntimeException("Unknown message " + message);
                }
            }
        }

        C0503b(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            if (handler != null) {
                this.f4055p = new HandlerC0504a(handler);
            } else {
                this.f4055p = new HandlerC0504a();
            }
            this.f4046a = onGestureListener;
            if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
                mo34705a((GestureDetector.OnDoubleTapListener) onGestureListener);
            }
            m34711a(context);
        }

        /* renamed from: a */
        private void m34711a(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null");
            } else if (this.f4046a != null) {
                this.f4065z = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
                int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
                this.f4053h = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f4054i = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f4051f = scaledTouchSlop * scaledTouchSlop;
                this.f4052g = scaledDoubleTapSlop * scaledDoubleTapSlop;
            } else {
                throw new IllegalArgumentException("OnGestureListener must not be null");
            }
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0502a
        /* renamed from: a */
        public void mo34705a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f4047b = onDoubleTapListener;
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0502a
        /* renamed from: a */
        public void mo34703a(boolean z) {
            this.f4065z = z;
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0502a
        /* renamed from: a */
        public boolean mo34706a() {
            return this.f4065z;
        }

        /* JADX WARN: Removed duplicated region for block: B:95:0x01ff  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0216  */
        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0502a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo34704a(android.view.MotionEvent r12) {
            /*
                Method dump skipped, instructions count: 600
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.GestureDetectorCompat.C0503b.mo34704a(android.view.MotionEvent):boolean");
        }

        /* renamed from: c */
        private void m34708c() {
            this.f4055p.removeMessages(1);
            this.f4055p.removeMessages(2);
            this.f4055p.removeMessages(3);
            this.f4045A.recycle();
            this.f4045A = null;
            this.f4060u = false;
            this.f4048c = false;
            this.f4057r = false;
            this.f4058s = false;
            this.f4049d = false;
            if (this.f4056q) {
                this.f4056q = false;
            }
        }

        /* renamed from: d */
        private void m34707d() {
            this.f4055p.removeMessages(1);
            this.f4055p.removeMessages(2);
            this.f4055p.removeMessages(3);
            this.f4060u = false;
            this.f4057r = false;
            this.f4058s = false;
            this.f4049d = false;
            if (this.f4056q) {
                this.f4056q = false;
            }
        }

        /* renamed from: a */
        private boolean m34710a(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            if (!this.f4058s || motionEvent3.getEventTime() - motionEvent2.getEventTime() > f4041l) {
                return false;
            }
            int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
            int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
            return (x * x) + (y * y) < this.f4052g;
        }

        /* renamed from: b */
        void m34709b() {
            this.f4055p.removeMessages(3);
            this.f4049d = false;
            this.f4056q = true;
            this.f4046a.onLongPress(this.f4050e);
        }
    }

    /* compiled from: GestureDetectorCompat.java */
    /* renamed from: androidx.core.view.f$c */
    /* loaded from: classes.dex */
    static class C0505c implements AbstractC0502a {

        /* renamed from: a */
        private final GestureDetector f4067a;

        C0505c(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.f4067a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0502a
        /* renamed from: a */
        public boolean mo34706a() {
            return this.f4067a.isLongpressEnabled();
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0502a
        /* renamed from: a */
        public boolean mo34704a(MotionEvent motionEvent) {
            return this.f4067a.onTouchEvent(motionEvent);
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0502a
        /* renamed from: a */
        public void mo34703a(boolean z) {
            this.f4067a.setIsLongpressEnabled(z);
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0502a
        /* renamed from: a */
        public void mo34705a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f4067a.setOnDoubleTapListener(onDoubleTapListener);
        }
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        if (Build.VERSION.SDK_INT > 17) {
            this.f4038a = new C0505c(context, onGestureListener, handler);
        } else {
            this.f4038a = new C0503b(context, onGestureListener, handler);
        }
    }

    /* renamed from: a */
    public boolean m34715a() {
        return this.f4038a.mo34706a();
    }

    /* renamed from: a */
    public boolean m34713a(MotionEvent motionEvent) {
        return this.f4038a.mo34704a(motionEvent);
    }

    /* renamed from: a */
    public void m34712a(boolean z) {
        this.f4038a.mo34703a(z);
    }

    /* renamed from: a */
    public void m34714a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f4038a.mo34705a(onDoubleTapListener);
    }
}
