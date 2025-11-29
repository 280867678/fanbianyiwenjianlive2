package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public final class GestureDetectorCompat {

    /* renamed from: a */
    public final GestureDetectorCompatImpl f3555a;

    /* loaded from: classes.dex */
    interface GestureDetectorCompatImpl {
        boolean onTouchEvent(MotionEvent motionEvent);
    }

    /* loaded from: classes.dex */
    static class GestureDetectorCompatImplBase implements GestureDetectorCompatImpl {

        /* renamed from: a */
        public static final int f3556a = ViewConfiguration.getLongPressTimeout();

        /* renamed from: b */
        public static final int f3557b = ViewConfiguration.getTapTimeout();

        /* renamed from: c */
        public static final int f3558c = ViewConfiguration.getDoubleTapTimeout();

        /* renamed from: d */
        public int f3559d;

        /* renamed from: e */
        public int f3560e;

        /* renamed from: f */
        public int f3561f;

        /* renamed from: g */
        public int f3562g;

        /* renamed from: h */
        public final Handler f3563h;

        /* renamed from: i */
        public final GestureDetector.OnGestureListener f3564i;

        /* renamed from: j */
        public GestureDetector.OnDoubleTapListener f3565j;

        /* renamed from: k */
        public boolean f3566k;

        /* renamed from: l */
        public boolean f3567l;

        /* renamed from: m */
        public boolean f3568m;

        /* renamed from: n */
        public boolean f3569n;

        /* renamed from: o */
        public boolean f3570o;

        /* renamed from: p */
        public MotionEvent f3571p;

        /* renamed from: q */
        public MotionEvent f3572q;

        /* renamed from: r */
        public boolean f3573r;

        /* renamed from: s */
        public float f3574s;

        /* renamed from: t */
        public float f3575t;

        /* renamed from: u */
        public float f3576u;

        /* renamed from: v */
        public float f3577v;

        /* renamed from: w */
        public boolean f3578w;

        /* renamed from: x */
        public VelocityTracker f3579x;

        public GestureDetectorCompatImplBase(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            if (handler != null) {
                this.f3563h = new GestureHandler(handler);
            } else {
                this.f3563h = new GestureHandler();
            }
            this.f3564i = onGestureListener;
            if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
                m39738a((GestureDetector.OnDoubleTapListener) onGestureListener);
            }
            m39739a(context);
        }

        /* renamed from: a */
        public final void m39739a(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null");
            } else if (this.f3564i != null) {
                this.f3578w = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
                int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
                this.f3561f = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f3562g = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f3559d = scaledTouchSlop * scaledTouchSlop;
                this.f3560e = scaledDoubleTapSlop * scaledDoubleTapSlop;
            } else {
                throw new IllegalArgumentException("OnGestureListener must not be null");
            }
        }

        /* renamed from: b */
        public final void m39736b() {
            this.f3563h.removeMessages(1);
            this.f3563h.removeMessages(2);
            this.f3563h.removeMessages(3);
            this.f3573r = false;
            this.f3569n = false;
            this.f3570o = false;
            this.f3567l = false;
            if (this.f3568m) {
                this.f3568m = false;
            }
        }

        /* renamed from: c */
        public void m39735c() {
            this.f3563h.removeMessages(3);
            this.f3567l = false;
            this.f3568m = true;
            this.f3564i.onLongPress(this.f3571p);
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:105:0x021f  */
        @Override // androidx.core.view.GestureDetectorCompat.GestureDetectorCompatImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouchEvent(android.view.MotionEvent r13) {
            /*
                Method dump skipped, instructions count: 591
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.GestureDetectorCompat.GestureDetectorCompatImplBase.onTouchEvent(android.view.MotionEvent):boolean");
        }

        /* loaded from: classes.dex */
        private class GestureHandler extends Handler {
            public GestureHandler() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    GestureDetectorCompatImplBase gestureDetectorCompatImplBase = GestureDetectorCompatImplBase.this;
                    gestureDetectorCompatImplBase.f3564i.onShowPress(gestureDetectorCompatImplBase.f3571p);
                } else if (i == 2) {
                    GestureDetectorCompatImplBase.this.m39735c();
                } else if (i == 3) {
                    GestureDetectorCompatImplBase gestureDetectorCompatImplBase2 = GestureDetectorCompatImplBase.this;
                    GestureDetector.OnDoubleTapListener onDoubleTapListener = gestureDetectorCompatImplBase2.f3565j;
                    if (onDoubleTapListener == null) {
                        return;
                    }
                    if (!gestureDetectorCompatImplBase2.f3566k) {
                        onDoubleTapListener.onSingleTapConfirmed(gestureDetectorCompatImplBase2.f3571p);
                    } else {
                        gestureDetectorCompatImplBase2.f3567l = true;
                    }
                } else {
                    throw new RuntimeException("Unknown message " + message);
                }
            }

            public GestureHandler(Handler handler) {
                super(handler.getLooper());
            }
        }

        /* renamed from: a */
        public void m39738a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f3565j = onDoubleTapListener;
        }

        /* renamed from: a */
        public final void m39740a() {
            this.f3563h.removeMessages(1);
            this.f3563h.removeMessages(2);
            this.f3563h.removeMessages(3);
            this.f3579x.recycle();
            this.f3579x = null;
            this.f3573r = false;
            this.f3566k = false;
            this.f3569n = false;
            this.f3570o = false;
            this.f3567l = false;
            if (this.f3568m) {
                this.f3568m = false;
            }
        }

        /* renamed from: a */
        public final boolean m39737a(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            if (!this.f3570o || motionEvent3.getEventTime() - motionEvent2.getEventTime() > f3558c) {
                return false;
            }
            int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
            int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
            return (x * x) + (y * y) < this.f3560e;
        }
    }

    /* loaded from: classes.dex */
    static class GestureDetectorCompatImplJellybeanMr2 implements GestureDetectorCompatImpl {

        /* renamed from: a */
        public final GestureDetector f3580a;

        public GestureDetectorCompatImplJellybeanMr2(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.f3580a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // androidx.core.view.GestureDetectorCompat.GestureDetectorCompatImpl
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return this.f3580a.onTouchEvent(motionEvent);
        }
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    /* renamed from: a */
    public boolean m39741a(MotionEvent motionEvent) {
        return this.f3555a.onTouchEvent(motionEvent);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        if (Build.VERSION.SDK_INT > 17) {
            this.f3555a = new GestureDetectorCompatImplJellybeanMr2(context, onGestureListener, handler);
        } else {
            this.f3555a = new GestureDetectorCompatImplBase(context, onGestureListener, handler);
        }
    }
}
