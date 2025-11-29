package p006b.p028g.p038l;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: b.g.l.d */
/* loaded from: classes.dex */
public final class C1077d {

    /* renamed from: a */
    private final AbstractC1078a f5661a;

    /* renamed from: b.g.l.d$a */
    /* loaded from: classes.dex */
    interface AbstractC1078a {
        /* renamed from: a */
        boolean mo5947a(MotionEvent motionEvent);
    }

    /* renamed from: b.g.l.d$b */
    /* loaded from: classes.dex */
    static class C1079b implements AbstractC1078a {

        /* renamed from: a */
        private static final int f5662a = ViewConfiguration.getLongPressTimeout();

        /* renamed from: b */
        private static final int f5663b = ViewConfiguration.getTapTimeout();

        /* renamed from: c */
        private static final int f5664c = ViewConfiguration.getDoubleTapTimeout();

        /* renamed from: d */
        private int f5665d;

        /* renamed from: e */
        private int f5666e;

        /* renamed from: f */
        private int f5667f;

        /* renamed from: g */
        private int f5668g;

        /* renamed from: h */
        private final Handler f5669h;

        /* renamed from: i */
        final GestureDetector.OnGestureListener f5670i;

        /* renamed from: j */
        GestureDetector.OnDoubleTapListener f5671j;

        /* renamed from: k */
        boolean f5672k;

        /* renamed from: l */
        boolean f5673l;

        /* renamed from: m */
        private boolean f5674m;

        /* renamed from: n */
        private boolean f5675n;

        /* renamed from: o */
        private boolean f5676o;

        /* renamed from: p */
        MotionEvent f5677p;

        /* renamed from: q */
        private MotionEvent f5678q;

        /* renamed from: r */
        private boolean f5679r;

        /* renamed from: s */
        private float f5680s;

        /* renamed from: t */
        private float f5681t;

        /* renamed from: u */
        private float f5682u;

        /* renamed from: v */
        private float f5683v;

        /* renamed from: w */
        private boolean f5684w;

        /* renamed from: x */
        private VelocityTracker f5685x;

        /* renamed from: b.g.l.d$b$a */
        /* loaded from: classes.dex */
        private class HandlerC1080a extends Handler {
            HandlerC1080a() {
            }

            HandlerC1080a(Handler handler) {
                super(handler.getLooper());
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    C1079b c1079b = C1079b.this;
                    c1079b.f5670i.onShowPress(c1079b.f5677p);
                } else if (i == 2) {
                    C1079b.this.mo5948d();
                } else if (i != 3) {
                    throw new RuntimeException("Unknown message " + message);
                } else {
                    C1079b c1079b2 = C1079b.this;
                    GestureDetector.OnDoubleTapListener onDoubleTapListener = c1079b2.f5671j;
                    if (onDoubleTapListener == null) {
                        return;
                    }
                    if (!c1079b2.f5672k) {
                        onDoubleTapListener.onSingleTapConfirmed(c1079b2.f5677p);
                    } else {
                        c1079b2.f5673l = true;
                    }
                }
            }
        }

        C1079b(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            if (handler != null) {
                this.f5669h = new HandlerC1080a(handler);
            } else {
                this.f5669h = new HandlerC1080a();
            }
            this.f5670i = onGestureListener;
            if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
                mo5949g((GestureDetector.OnDoubleTapListener) onGestureListener);
            }
            m6022e(context);
        }

        /* renamed from: b */
        private void m6020b() {
            this.f5669h.removeMessages(1);
            this.f5669h.removeMessages(2);
            this.f5669h.removeMessages(3);
            this.f5685x.recycle();
            this.f5685x = null;
            this.f5679r = false;
            this.f5672k = false;
            this.f5675n = false;
            this.f5676o = false;
            this.f5673l = false;
            if (this.f5674m) {
                this.f5674m = false;
            }
        }

        /* renamed from: c */
        private void m6021c() {
            this.f5669h.removeMessages(1);
            this.f5669h.removeMessages(2);
            this.f5669h.removeMessages(3);
            this.f5679r = false;
            this.f5675n = false;
            this.f5676o = false;
            this.f5673l = false;
            if (this.f5674m) {
                this.f5674m = false;
            }
        }

        /* renamed from: e */
        private void m6022e(Context context) {
            if (context != null) {
                if (this.f5670i == null) {
                    throw new IllegalArgumentException("OnGestureListener must not be null");
                }
                this.f5684w = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
                int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
                this.f5667f = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f5668g = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f5665d = scaledTouchSlop * scaledTouchSlop;
                this.f5666e = scaledDoubleTapSlop * scaledDoubleTapSlop;
                return;
            }
            throw new IllegalArgumentException("Context must not be null");
        }

        /* renamed from: f */
        private boolean m6023f(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            if (this.f5676o && motionEvent3.getEventTime() - motionEvent2.getEventTime() <= f5664c) {
                int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
                int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
                return (x * x) + (y * y) < this.f5666e;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x021f  */
        @Override // p006b.p028g.p038l.C1077d.AbstractC1078a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo5947a(MotionEvent motionEvent) {
            boolean z;
            MotionEvent motionEvent2;
            MotionEvent motionEvent3;
            boolean onFling;
            GestureDetector.OnDoubleTapListener onDoubleTapListener;
            int action = motionEvent.getAction();
            if (this.f5685x == null) {
                this.f5685x = VelocityTracker.obtain();
            }
            this.f5685x.addMovement(motionEvent);
            int i = action & 255;
            boolean z2 = i == 6;
            int actionIndex = z2 ? motionEvent.getActionIndex() : -1;
            int pointerCount = motionEvent.getPointerCount();
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i2 = 0; i2 < pointerCount; i2++) {
                if (actionIndex != i2) {
                    f += motionEvent.getX(i2);
                    f2 += motionEvent.getY(i2);
                }
            }
            float f3 = z2 ? pointerCount - 1 : pointerCount;
            float f4 = f / f3;
            float f5 = f2 / f3;
            if (i == 0) {
                if (this.f5671j != null) {
                    boolean hasMessages = this.f5669h.hasMessages(3);
                    if (hasMessages) {
                        this.f5669h.removeMessages(3);
                    }
                    MotionEvent motionEvent4 = this.f5677p;
                    if (motionEvent4 != null && (motionEvent3 = this.f5678q) != null && hasMessages && m6023f(motionEvent4, motionEvent3, motionEvent)) {
                        this.f5679r = true;
                        z = this.f5671j.onDoubleTap(this.f5677p) | false | this.f5671j.onDoubleTapEvent(motionEvent);
                        this.f5680s = f4;
                        this.f5682u = f4;
                        this.f5681t = f5;
                        this.f5683v = f5;
                        motionEvent2 = this.f5677p;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f5677p = MotionEvent.obtain(motionEvent);
                        this.f5675n = true;
                        this.f5676o = true;
                        this.f5672k = true;
                        this.f5674m = false;
                        this.f5673l = false;
                        if (this.f5684w) {
                            this.f5669h.removeMessages(2);
                            this.f5669h.sendEmptyMessageAtTime(2, this.f5677p.getDownTime() + f5663b + f5662a);
                        }
                        this.f5669h.sendEmptyMessageAtTime(1, this.f5677p.getDownTime() + f5663b);
                        return z | this.f5670i.onDown(motionEvent);
                    }
                    this.f5669h.sendEmptyMessageDelayed(3, f5664c);
                }
                z = false;
                this.f5680s = f4;
                this.f5682u = f4;
                this.f5681t = f5;
                this.f5683v = f5;
                motionEvent2 = this.f5677p;
                if (motionEvent2 != null) {
                }
                this.f5677p = MotionEvent.obtain(motionEvent);
                this.f5675n = true;
                this.f5676o = true;
                this.f5672k = true;
                this.f5674m = false;
                this.f5673l = false;
                if (this.f5684w) {
                }
                this.f5669h.sendEmptyMessageAtTime(1, this.f5677p.getDownTime() + f5663b);
                return z | this.f5670i.onDown(motionEvent);
            }
            if (i == 1) {
                this.f5672k = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                if (this.f5679r) {
                    onFling = this.f5671j.onDoubleTapEvent(motionEvent) | false;
                } else {
                    if (this.f5674m) {
                        this.f5669h.removeMessages(3);
                        this.f5674m = false;
                    } else if (this.f5675n) {
                        boolean onSingleTapUp = this.f5670i.onSingleTapUp(motionEvent);
                        if (this.f5673l && (onDoubleTapListener = this.f5671j) != null) {
                            onDoubleTapListener.onSingleTapConfirmed(motionEvent);
                        }
                        onFling = onSingleTapUp;
                    } else {
                        VelocityTracker velocityTracker = this.f5685x;
                        int pointerId = motionEvent.getPointerId(0);
                        velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5668g);
                        float yVelocity = velocityTracker.getYVelocity(pointerId);
                        float xVelocity = velocityTracker.getXVelocity(pointerId);
                        if (Math.abs(yVelocity) > this.f5667f || Math.abs(xVelocity) > this.f5667f) {
                            onFling = this.f5670i.onFling(this.f5677p, motionEvent, xVelocity, yVelocity);
                        }
                    }
                    onFling = false;
                }
                MotionEvent motionEvent5 = this.f5678q;
                if (motionEvent5 != null) {
                    motionEvent5.recycle();
                }
                this.f5678q = obtain;
                VelocityTracker velocityTracker2 = this.f5685x;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f5685x = null;
                }
                this.f5679r = false;
                this.f5673l = false;
                this.f5669h.removeMessages(1);
                this.f5669h.removeMessages(2);
            } else if (i != 2) {
                if (i == 3) {
                    m6020b();
                    return false;
                } else if (i == 5) {
                    this.f5680s = f4;
                    this.f5682u = f4;
                    this.f5681t = f5;
                    this.f5683v = f5;
                    m6021c();
                    return false;
                } else if (i != 6) {
                    return false;
                } else {
                    this.f5680s = f4;
                    this.f5682u = f4;
                    this.f5681t = f5;
                    this.f5683v = f5;
                    this.f5685x.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5668g);
                    int actionIndex2 = motionEvent.getActionIndex();
                    int pointerId2 = motionEvent.getPointerId(actionIndex2);
                    float xVelocity2 = this.f5685x.getXVelocity(pointerId2);
                    float yVelocity2 = this.f5685x.getYVelocity(pointerId2);
                    for (int i3 = 0; i3 < pointerCount; i3++) {
                        if (i3 != actionIndex2) {
                            int pointerId3 = motionEvent.getPointerId(i3);
                            if ((this.f5685x.getXVelocity(pointerId3) * xVelocity2) + (this.f5685x.getYVelocity(pointerId3) * yVelocity2) < 0.0f) {
                                this.f5685x.clear();
                                return false;
                            }
                        }
                    }
                    return false;
                }
            } else if (this.f5674m) {
                return false;
            } else {
                float f6 = this.f5680s - f4;
                float f7 = this.f5681t - f5;
                if (this.f5679r) {
                    return false | this.f5671j.onDoubleTapEvent(motionEvent);
                }
                if (!this.f5675n) {
                    if (Math.abs(f6) < 1.0f && Math.abs(f7) < 1.0f) {
                        return false;
                    }
                    boolean onScroll = this.f5670i.onScroll(this.f5677p, motionEvent, f6, f7);
                    this.f5680s = f4;
                    this.f5681t = f5;
                    return onScroll;
                }
                int i4 = (int) (f4 - this.f5682u);
                int i5 = (int) (f5 - this.f5683v);
                int i6 = (i4 * i4) + (i5 * i5);
                if (i6 > this.f5665d) {
                    onFling = this.f5670i.onScroll(this.f5677p, motionEvent, f6, f7);
                    this.f5680s = f4;
                    this.f5681t = f5;
                    this.f5675n = false;
                    this.f5669h.removeMessages(3);
                    this.f5669h.removeMessages(1);
                    this.f5669h.removeMessages(2);
                } else {
                    onFling = false;
                }
                if (i6 > this.f5665d) {
                    this.f5676o = false;
                }
            }
            return onFling;
        }

        /* renamed from: d */
        void mo5948d() {
            this.f5669h.removeMessages(3);
            this.f5673l = false;
            this.f5674m = true;
            this.f5670i.onLongPress(this.f5677p);
        }

        /* renamed from: g */
        public void mo5949g(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f5671j = onDoubleTapListener;
        }
    }

    /* renamed from: b.g.l.d$c */
    /* loaded from: classes.dex */
    static class C1081c implements AbstractC1078a {

        /* renamed from: a */
        private final GestureDetector f5687a;

        C1081c(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.f5687a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // p006b.p028g.p038l.C1077d.AbstractC1078a
        /* renamed from: a */
        public boolean mo5947a(MotionEvent motionEvent) {
            return this.f5687a.onTouchEvent(motionEvent);
        }
    }

    public C1077d(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public C1077d(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f5661a = Build.VERSION.SDK_INT > 17 ? new C1081c(context, onGestureListener, handler) : new C1079b(context, onGestureListener, handler);
    }

    /* renamed from: a */
    public boolean mo5946a(MotionEvent motionEvent) {
        return this.f5661a.mo5947a(motionEvent);
    }
}
