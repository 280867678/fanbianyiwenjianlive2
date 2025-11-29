package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* renamed from: androidx.core.view.g */
/* loaded from: classes.dex */
public final class GestureDetectorCompat {

    /* renamed from: a */
    private final AbstractC0636a f5466a;

    /* compiled from: GestureDetectorCompat.java */
    /* renamed from: androidx.core.view.g$a */
    /* loaded from: classes.dex */
    interface AbstractC0636a {
        /* renamed from: a */
        void mo38409a(GestureDetector.OnDoubleTapListener onDoubleTapListener);

        /* renamed from: a */
        void mo38407a(boolean z);

        /* renamed from: a */
        boolean mo38410a();

        /* renamed from: a */
        boolean mo38408a(MotionEvent motionEvent);
    }

    /* compiled from: GestureDetectorCompat.java */
    /* renamed from: androidx.core.view.g$b */
    /* loaded from: classes.dex */
    static class C0637b implements AbstractC0636a {

        /* renamed from: j */
        private static final int f5467j = ViewConfiguration.getLongPressTimeout();

        /* renamed from: k */
        private static final int f5468k = ViewConfiguration.getTapTimeout();

        /* renamed from: l */
        private static final int f5469l = ViewConfiguration.getDoubleTapTimeout();

        /* renamed from: m */
        private static final int f5470m = 1;

        /* renamed from: n */
        private static final int f5471n = 2;

        /* renamed from: o */
        private static final int f5472o = 3;

        /* renamed from: A */
        private VelocityTracker f5473A;

        /* renamed from: a */
        final GestureDetector.OnGestureListener f5474a;

        /* renamed from: b */
        GestureDetector.OnDoubleTapListener f5475b;

        /* renamed from: c */
        boolean f5476c;

        /* renamed from: d */
        boolean f5477d;

        /* renamed from: e */
        MotionEvent f5478e;

        /* renamed from: f */
        private int f5479f;

        /* renamed from: g */
        private int f5480g;

        /* renamed from: h */
        private int f5481h;

        /* renamed from: i */
        private int f5482i;

        /* renamed from: p */
        private final Handler f5483p;

        /* renamed from: q */
        private boolean f5484q;

        /* renamed from: r */
        private boolean f5485r;

        /* renamed from: s */
        private boolean f5486s;

        /* renamed from: t */
        private MotionEvent f5487t;

        /* renamed from: u */
        private boolean f5488u;

        /* renamed from: v */
        private float f5489v;

        /* renamed from: w */
        private float f5490w;

        /* renamed from: x */
        private float f5491x;

        /* renamed from: y */
        private float f5492y;

        /* renamed from: z */
        private boolean f5493z;

        /* compiled from: GestureDetectorCompat.java */
        /* renamed from: androidx.core.view.g$b$a */
        /* loaded from: classes.dex */
        private class HandlerC0638a extends Handler {
            HandlerC0638a() {
            }

            HandlerC0638a(Handler handler) {
                super(handler.getLooper());
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        C0637b.this.f5474a.onShowPress(C0637b.this.f5478e);
                        return;
                    case 2:
                        C0637b.this.m38413b();
                        return;
                    case 3:
                        if (C0637b.this.f5475b == null) {
                            return;
                        }
                        if (!C0637b.this.f5476c) {
                            C0637b.this.f5475b.onSingleTapConfirmed(C0637b.this.f5478e);
                            return;
                        } else {
                            C0637b.this.f5477d = true;
                            return;
                        }
                    default:
                        throw new RuntimeException("Unknown message " + message);
                }
            }
        }

        C0637b(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            if (handler != null) {
                this.f5483p = new HandlerC0638a(handler);
            } else {
                this.f5483p = new HandlerC0638a();
            }
            this.f5474a = onGestureListener;
            if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
                mo38409a((GestureDetector.OnDoubleTapListener) onGestureListener);
            }
            m38415a(context);
        }

        /* renamed from: a */
        private void m38415a(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null");
            } else if (this.f5474a != null) {
                this.f5493z = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
                int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
                this.f5481h = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f5482i = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f5479f = scaledTouchSlop * scaledTouchSlop;
                this.f5480g = scaledDoubleTapSlop * scaledDoubleTapSlop;
            } else {
                throw new IllegalArgumentException("OnGestureListener must not be null");
            }
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0636a
        /* renamed from: a */
        public void mo38409a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f5475b = onDoubleTapListener;
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0636a
        /* renamed from: a */
        public void mo38407a(boolean z) {
            this.f5493z = z;
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0636a
        /* renamed from: a */
        public boolean mo38410a() {
            return this.f5493z;
        }

        /* JADX WARN: Removed duplicated region for block: B:95:0x01ff  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0216  */
        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0636a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo38408a(android.view.MotionEvent r12) {
            /*
                Method dump skipped, instructions count: 600
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.GestureDetectorCompat.C0637b.mo38408a(android.view.MotionEvent):boolean");
        }

        /* renamed from: c */
        private void m38412c() {
            this.f5483p.removeMessages(1);
            this.f5483p.removeMessages(2);
            this.f5483p.removeMessages(3);
            this.f5473A.recycle();
            this.f5473A = null;
            this.f5488u = false;
            this.f5476c = false;
            this.f5485r = false;
            this.f5486s = false;
            this.f5477d = false;
            if (this.f5484q) {
                this.f5484q = false;
            }
        }

        /* renamed from: d */
        private void m38411d() {
            this.f5483p.removeMessages(1);
            this.f5483p.removeMessages(2);
            this.f5483p.removeMessages(3);
            this.f5488u = false;
            this.f5485r = false;
            this.f5486s = false;
            this.f5477d = false;
            if (this.f5484q) {
                this.f5484q = false;
            }
        }

        /* renamed from: a */
        private boolean m38414a(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            if (!this.f5486s || motionEvent3.getEventTime() - motionEvent2.getEventTime() > f5469l) {
                return false;
            }
            int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
            int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
            return (x * x) + (y * y) < this.f5480g;
        }

        /* renamed from: b */
        void m38413b() {
            this.f5483p.removeMessages(3);
            this.f5477d = false;
            this.f5484q = true;
            this.f5474a.onLongPress(this.f5478e);
        }
    }

    /* compiled from: GestureDetectorCompat.java */
    /* renamed from: androidx.core.view.g$c */
    /* loaded from: classes.dex */
    static class C0639c implements AbstractC0636a {

        /* renamed from: a */
        private final GestureDetector f5495a;

        C0639c(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.f5495a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0636a
        /* renamed from: a */
        public boolean mo38410a() {
            return this.f5495a.isLongpressEnabled();
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0636a
        /* renamed from: a */
        public boolean mo38408a(MotionEvent motionEvent) {
            return this.f5495a.onTouchEvent(motionEvent);
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0636a
        /* renamed from: a */
        public void mo38407a(boolean z) {
            this.f5495a.setIsLongpressEnabled(z);
        }

        @Override // androidx.core.view.GestureDetectorCompat.AbstractC0636a
        /* renamed from: a */
        public void mo38409a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f5495a.setOnDoubleTapListener(onDoubleTapListener);
        }
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        if (Build.VERSION.SDK_INT > 17) {
            this.f5466a = new C0639c(context, onGestureListener, handler);
        } else {
            this.f5466a = new C0637b(context, onGestureListener, handler);
        }
    }

    /* renamed from: a */
    public boolean m38419a() {
        return this.f5466a.mo38410a();
    }

    /* renamed from: a */
    public boolean m38417a(MotionEvent motionEvent) {
        return this.f5466a.mo38408a(motionEvent);
    }

    /* renamed from: a */
    public void m38416a(boolean z) {
        this.f5466a.mo38407a(z);
    }

    /* renamed from: a */
    public void m38418a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f5466a.mo38409a(onDoubleTapListener);
    }
}
