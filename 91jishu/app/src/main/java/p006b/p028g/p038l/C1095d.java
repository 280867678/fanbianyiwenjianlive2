package p006b.p028g.p038l;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: b.g.l.d */
/* loaded from: classes.dex */
public final class C1095d {

    /* renamed from: a */
    private final AbstractC1096a f5667a;

    /* renamed from: b.g.l.d$a */
    /* loaded from: classes.dex */
    interface AbstractC1096a {
        /* renamed from: a */
        boolean mo21800a(MotionEvent motionEvent);
    }

    /* renamed from: b.g.l.d$b */
    /* loaded from: classes.dex */
    static class C1097b implements AbstractC1096a {

        /* renamed from: a */
        private static final int f5668a = ViewConfiguration.getLongPressTimeout();

        /* renamed from: b */
        private static final int f5669b = ViewConfiguration.getTapTimeout();

        /* renamed from: c */
        private static final int f5670c = ViewConfiguration.getDoubleTapTimeout();

        /* renamed from: d */
        private int f5671d;

        /* renamed from: e */
        private int f5672e;

        /* renamed from: f */
        private int f5673f;

        /* renamed from: g */
        private int f5674g;

        /* renamed from: h */
        private final Handler f5675h;

        /* renamed from: i */
        final GestureDetector.OnGestureListener f5676i;

        /* renamed from: j */
        GestureDetector.OnDoubleTapListener f5677j;

        /* renamed from: k */
        boolean f5678k;

        /* renamed from: l */
        boolean f5679l;

        /* renamed from: m */
        private boolean f5680m;

        /* renamed from: n */
        private boolean f5681n;

        /* renamed from: o */
        private boolean f5682o;

        /* renamed from: p */
        MotionEvent f5683p;

        /* renamed from: q */
        private MotionEvent f5684q;

        /* renamed from: r */
        private boolean f5685r;

        /* renamed from: s */
        private float f5686s;

        /* renamed from: t */
        private float f5687t;

        /* renamed from: u */
        private float f5688u;

        /* renamed from: v */
        private float f5689v;

        /* renamed from: w */
        private boolean f5690w;

        /* renamed from: x */
        private VelocityTracker f5691x;

        /* renamed from: b.g.l.d$b$a */
        /* loaded from: classes.dex */
        private class HandlerC1098a extends Handler {
            HandlerC1098a() {
            }

            HandlerC1098a(Handler handler) {
                super(handler.getLooper());
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    C1097b c1097b = C1097b.this;
                    c1097b.f5676i.onShowPress(c1097b.f5683p);
                } else if (i == 2) {
                    C1097b.this.m21804d();
                } else if (i != 3) {
                    throw new RuntimeException("Unknown message " + message);
                } else {
                    C1097b c1097b2 = C1097b.this;
                    GestureDetector.OnDoubleTapListener onDoubleTapListener = c1097b2.f5677j;
                    if (onDoubleTapListener == null) {
                        return;
                    }
                    if (!c1097b2.f5678k) {
                        onDoubleTapListener.onSingleTapConfirmed(c1097b2.f5683p);
                    } else {
                        c1097b2.f5679l = true;
                    }
                }
            }
        }

        C1097b(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            if (handler != null) {
                this.f5675h = new HandlerC1098a(handler);
            } else {
                this.f5675h = new HandlerC1098a();
            }
            this.f5676i = onGestureListener;
            if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
                m21801g((GestureDetector.OnDoubleTapListener) onGestureListener);
            }
            m21803e(context);
        }

        /* renamed from: b */
        private void m21806b() {
            this.f5675h.removeMessages(1);
            this.f5675h.removeMessages(2);
            this.f5675h.removeMessages(3);
            this.f5691x.recycle();
            this.f5691x = null;
            this.f5685r = false;
            this.f5678k = false;
            this.f5681n = false;
            this.f5682o = false;
            this.f5679l = false;
            if (this.f5680m) {
                this.f5680m = false;
            }
        }

        /* renamed from: c */
        private void m21805c() {
            this.f5675h.removeMessages(1);
            this.f5675h.removeMessages(2);
            this.f5675h.removeMessages(3);
            this.f5685r = false;
            this.f5681n = false;
            this.f5682o = false;
            this.f5679l = false;
            if (this.f5680m) {
                this.f5680m = false;
            }
        }

        /* renamed from: e */
        private void m21803e(Context context) {
            if (context != null) {
                if (this.f5676i == null) {
                    throw new IllegalArgumentException("OnGestureListener must not be null");
                }
                this.f5690w = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
                int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
                this.f5673f = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f5674g = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f5671d = scaledTouchSlop * scaledTouchSlop;
                this.f5672e = scaledDoubleTapSlop * scaledDoubleTapSlop;
                return;
            }
            throw new IllegalArgumentException("Context must not be null");
        }

        /* renamed from: f */
        private boolean m21802f(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            if (this.f5682o && motionEvent3.getEventTime() - motionEvent2.getEventTime() <= f5670c) {
                int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
                int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
                return (x * x) + (y * y) < this.f5672e;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x021f  */
        @Override // p006b.p028g.p038l.C1095d.AbstractC1096a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo21800a(MotionEvent motionEvent) {
            boolean z;
            MotionEvent motionEvent2;
            MotionEvent motionEvent3;
            boolean onFling;
            GestureDetector.OnDoubleTapListener onDoubleTapListener;
            int action = motionEvent.getAction();
            if (this.f5691x == null) {
                this.f5691x = VelocityTracker.obtain();
            }
            this.f5691x.addMovement(motionEvent);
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
                if (this.f5677j != null) {
                    boolean hasMessages = this.f5675h.hasMessages(3);
                    if (hasMessages) {
                        this.f5675h.removeMessages(3);
                    }
                    MotionEvent motionEvent4 = this.f5683p;
                    if (motionEvent4 != null && (motionEvent3 = this.f5684q) != null && hasMessages && m21802f(motionEvent4, motionEvent3, motionEvent)) {
                        this.f5685r = true;
                        z = this.f5677j.onDoubleTap(this.f5683p) | false | this.f5677j.onDoubleTapEvent(motionEvent);
                        this.f5686s = f4;
                        this.f5688u = f4;
                        this.f5687t = f5;
                        this.f5689v = f5;
                        motionEvent2 = this.f5683p;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f5683p = MotionEvent.obtain(motionEvent);
                        this.f5681n = true;
                        this.f5682o = true;
                        this.f5678k = true;
                        this.f5680m = false;
                        this.f5679l = false;
                        if (this.f5690w) {
                            this.f5675h.removeMessages(2);
                            this.f5675h.sendEmptyMessageAtTime(2, this.f5683p.getDownTime() + f5669b + f5668a);
                        }
                        this.f5675h.sendEmptyMessageAtTime(1, this.f5683p.getDownTime() + f5669b);
                        return z | this.f5676i.onDown(motionEvent);
                    }
                    this.f5675h.sendEmptyMessageDelayed(3, f5670c);
                }
                z = false;
                this.f5686s = f4;
                this.f5688u = f4;
                this.f5687t = f5;
                this.f5689v = f5;
                motionEvent2 = this.f5683p;
                if (motionEvent2 != null) {
                }
                this.f5683p = MotionEvent.obtain(motionEvent);
                this.f5681n = true;
                this.f5682o = true;
                this.f5678k = true;
                this.f5680m = false;
                this.f5679l = false;
                if (this.f5690w) {
                }
                this.f5675h.sendEmptyMessageAtTime(1, this.f5683p.getDownTime() + f5669b);
                return z | this.f5676i.onDown(motionEvent);
            }
            if (i == 1) {
                this.f5678k = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                if (this.f5685r) {
                    onFling = this.f5677j.onDoubleTapEvent(motionEvent) | false;
                } else {
                    if (this.f5680m) {
                        this.f5675h.removeMessages(3);
                        this.f5680m = false;
                    } else if (this.f5681n) {
                        boolean onSingleTapUp = this.f5676i.onSingleTapUp(motionEvent);
                        if (this.f5679l && (onDoubleTapListener = this.f5677j) != null) {
                            onDoubleTapListener.onSingleTapConfirmed(motionEvent);
                        }
                        onFling = onSingleTapUp;
                    } else {
                        VelocityTracker velocityTracker = this.f5691x;
                        int pointerId = motionEvent.getPointerId(0);
                        velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5674g);
                        float yVelocity = velocityTracker.getYVelocity(pointerId);
                        float xVelocity = velocityTracker.getXVelocity(pointerId);
                        if (Math.abs(yVelocity) > this.f5673f || Math.abs(xVelocity) > this.f5673f) {
                            onFling = this.f5676i.onFling(this.f5683p, motionEvent, xVelocity, yVelocity);
                        }
                    }
                    onFling = false;
                }
                MotionEvent motionEvent5 = this.f5684q;
                if (motionEvent5 != null) {
                    motionEvent5.recycle();
                }
                this.f5684q = obtain;
                VelocityTracker velocityTracker2 = this.f5691x;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f5691x = null;
                }
                this.f5685r = false;
                this.f5679l = false;
                this.f5675h.removeMessages(1);
                this.f5675h.removeMessages(2);
            } else if (i != 2) {
                if (i == 3) {
                    m21806b();
                    return false;
                } else if (i == 5) {
                    this.f5686s = f4;
                    this.f5688u = f4;
                    this.f5687t = f5;
                    this.f5689v = f5;
                    m21805c();
                    return false;
                } else if (i != 6) {
                    return false;
                } else {
                    this.f5686s = f4;
                    this.f5688u = f4;
                    this.f5687t = f5;
                    this.f5689v = f5;
                    this.f5691x.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5674g);
                    int actionIndex2 = motionEvent.getActionIndex();
                    int pointerId2 = motionEvent.getPointerId(actionIndex2);
                    float xVelocity2 = this.f5691x.getXVelocity(pointerId2);
                    float yVelocity2 = this.f5691x.getYVelocity(pointerId2);
                    for (int i3 = 0; i3 < pointerCount; i3++) {
                        if (i3 != actionIndex2) {
                            int pointerId3 = motionEvent.getPointerId(i3);
                            if ((this.f5691x.getXVelocity(pointerId3) * xVelocity2) + (this.f5691x.getYVelocity(pointerId3) * yVelocity2) < 0.0f) {
                                this.f5691x.clear();
                                return false;
                            }
                        }
                    }
                    return false;
                }
            } else if (this.f5680m) {
                return false;
            } else {
                float f6 = this.f5686s - f4;
                float f7 = this.f5687t - f5;
                if (this.f5685r) {
                    return false | this.f5677j.onDoubleTapEvent(motionEvent);
                }
                if (!this.f5681n) {
                    if (Math.abs(f6) < 1.0f && Math.abs(f7) < 1.0f) {
                        return false;
                    }
                    boolean onScroll = this.f5676i.onScroll(this.f5683p, motionEvent, f6, f7);
                    this.f5686s = f4;
                    this.f5687t = f5;
                    return onScroll;
                }
                int i4 = (int) (f4 - this.f5688u);
                int i5 = (int) (f5 - this.f5689v);
                int i6 = (i4 * i4) + (i5 * i5);
                if (i6 > this.f5671d) {
                    onFling = this.f5676i.onScroll(this.f5683p, motionEvent, f6, f7);
                    this.f5686s = f4;
                    this.f5687t = f5;
                    this.f5681n = false;
                    this.f5675h.removeMessages(3);
                    this.f5675h.removeMessages(1);
                    this.f5675h.removeMessages(2);
                } else {
                    onFling = false;
                }
                if (i6 > this.f5671d) {
                    this.f5682o = false;
                }
            }
            return onFling;
        }

        /* renamed from: d */
        void m21804d() {
            this.f5675h.removeMessages(3);
            this.f5679l = false;
            this.f5680m = true;
            this.f5676i.onLongPress(this.f5683p);
        }

        /* renamed from: g */
        public void m21801g(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f5677j = onDoubleTapListener;
        }
    }

    /* renamed from: b.g.l.d$c */
    /* loaded from: classes.dex */
    static class C1099c implements AbstractC1096a {

        /* renamed from: a */
        private final GestureDetector f5693a;

        C1099c(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.f5693a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // p006b.p028g.p038l.C1095d.AbstractC1096a
        /* renamed from: a */
        public boolean mo21800a(MotionEvent motionEvent) {
            return this.f5693a.onTouchEvent(motionEvent);
        }
    }

    public C1095d(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public C1095d(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f5667a = Build.VERSION.SDK_INT > 17 ? new C1099c(context, onGestureListener, handler) : new C1097b(context, onGestureListener, handler);
    }

    /* renamed from: a */
    public boolean m21807a(MotionEvent motionEvent) {
        return this.f5667a.mo21800a(motionEvent);
    }
}
