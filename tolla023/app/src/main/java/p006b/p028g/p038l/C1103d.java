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
public final class C1103d {

    /* renamed from: a */
    private final AbstractC1104a f5652a;

    /* renamed from: b.g.l.d$a */
    /* loaded from: classes.dex */
    interface AbstractC1104a {
        /* renamed from: a */
        boolean mo22845a(MotionEvent motionEvent);
    }

    /* renamed from: b.g.l.d$b */
    /* loaded from: classes.dex */
    static class C1105b implements AbstractC1104a {

        /* renamed from: a */
        private static final int f5653a = ViewConfiguration.getLongPressTimeout();

        /* renamed from: b */
        private static final int f5654b = ViewConfiguration.getTapTimeout();

        /* renamed from: c */
        private static final int f5655c = ViewConfiguration.getDoubleTapTimeout();

        /* renamed from: d */
        private int f5656d;

        /* renamed from: e */
        private int f5657e;

        /* renamed from: f */
        private int f5658f;

        /* renamed from: g */
        private int f5659g;

        /* renamed from: h */
        private final Handler f5660h;

        /* renamed from: i */
        final GestureDetector.OnGestureListener f5661i;

        /* renamed from: j */
        GestureDetector.OnDoubleTapListener f5662j;

        /* renamed from: k */
        boolean f5663k;

        /* renamed from: l */
        boolean f5664l;

        /* renamed from: m */
        private boolean f5665m;

        /* renamed from: n */
        private boolean f5666n;

        /* renamed from: o */
        private boolean f5667o;

        /* renamed from: p */
        MotionEvent f5668p;

        /* renamed from: q */
        private MotionEvent f5669q;

        /* renamed from: r */
        private boolean f5670r;

        /* renamed from: s */
        private float f5671s;

        /* renamed from: t */
        private float f5672t;

        /* renamed from: u */
        private float f5673u;

        /* renamed from: v */
        private float f5674v;

        /* renamed from: w */
        private boolean f5675w;

        /* renamed from: x */
        private VelocityTracker f5676x;

        /* renamed from: b.g.l.d$b$a */
        /* loaded from: classes.dex */
        private class HandlerC1106a extends Handler {
            HandlerC1106a() {
            }

            HandlerC1106a(Handler handler) {
                super(handler.getLooper());
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    C1105b c1105b = C1105b.this;
                    c1105b.f5661i.onShowPress(c1105b.f5668p);
                } else if (i == 2) {
                    C1105b.this.m22849d();
                } else if (i != 3) {
                    throw new RuntimeException("Unknown message " + message);
                } else {
                    C1105b c1105b2 = C1105b.this;
                    GestureDetector.OnDoubleTapListener onDoubleTapListener = c1105b2.f5662j;
                    if (onDoubleTapListener == null) {
                        return;
                    }
                    if (!c1105b2.f5663k) {
                        onDoubleTapListener.onSingleTapConfirmed(c1105b2.f5668p);
                    } else {
                        c1105b2.f5664l = true;
                    }
                }
            }
        }

        C1105b(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            if (handler != null) {
                this.f5660h = new HandlerC1106a(handler);
            } else {
                this.f5660h = new HandlerC1106a();
            }
            this.f5661i = onGestureListener;
            if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
                m22846g((GestureDetector.OnDoubleTapListener) onGestureListener);
            }
            m22848e(context);
        }

        /* renamed from: b */
        private void m22851b() {
            this.f5660h.removeMessages(1);
            this.f5660h.removeMessages(2);
            this.f5660h.removeMessages(3);
            this.f5676x.recycle();
            this.f5676x = null;
            this.f5670r = false;
            this.f5663k = false;
            this.f5666n = false;
            this.f5667o = false;
            this.f5664l = false;
            if (this.f5665m) {
                this.f5665m = false;
            }
        }

        /* renamed from: c */
        private void m22850c() {
            this.f5660h.removeMessages(1);
            this.f5660h.removeMessages(2);
            this.f5660h.removeMessages(3);
            this.f5670r = false;
            this.f5666n = false;
            this.f5667o = false;
            this.f5664l = false;
            if (this.f5665m) {
                this.f5665m = false;
            }
        }

        /* renamed from: e */
        private void m22848e(Context context) {
            if (context != null) {
                if (this.f5661i == null) {
                    throw new IllegalArgumentException("OnGestureListener must not be null");
                }
                this.f5675w = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
                int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
                this.f5658f = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f5659g = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f5656d = scaledTouchSlop * scaledTouchSlop;
                this.f5657e = scaledDoubleTapSlop * scaledDoubleTapSlop;
                return;
            }
            throw new IllegalArgumentException("Context must not be null");
        }

        /* renamed from: f */
        private boolean m22847f(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            if (this.f5667o && motionEvent3.getEventTime() - motionEvent2.getEventTime() <= f5655c) {
                int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
                int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
                return (x * x) + (y * y) < this.f5657e;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x021f  */
        @Override // p006b.p028g.p038l.C1103d.AbstractC1104a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo22845a(MotionEvent motionEvent) {
            boolean z;
            MotionEvent motionEvent2;
            MotionEvent motionEvent3;
            boolean onFling;
            GestureDetector.OnDoubleTapListener onDoubleTapListener;
            int action = motionEvent.getAction();
            if (this.f5676x == null) {
                this.f5676x = VelocityTracker.obtain();
            }
            this.f5676x.addMovement(motionEvent);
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
                if (this.f5662j != null) {
                    boolean hasMessages = this.f5660h.hasMessages(3);
                    if (hasMessages) {
                        this.f5660h.removeMessages(3);
                    }
                    MotionEvent motionEvent4 = this.f5668p;
                    if (motionEvent4 != null && (motionEvent3 = this.f5669q) != null && hasMessages && m22847f(motionEvent4, motionEvent3, motionEvent)) {
                        this.f5670r = true;
                        z = this.f5662j.onDoubleTap(this.f5668p) | false | this.f5662j.onDoubleTapEvent(motionEvent);
                        this.f5671s = f4;
                        this.f5673u = f4;
                        this.f5672t = f5;
                        this.f5674v = f5;
                        motionEvent2 = this.f5668p;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f5668p = MotionEvent.obtain(motionEvent);
                        this.f5666n = true;
                        this.f5667o = true;
                        this.f5663k = true;
                        this.f5665m = false;
                        this.f5664l = false;
                        if (this.f5675w) {
                            this.f5660h.removeMessages(2);
                            this.f5660h.sendEmptyMessageAtTime(2, this.f5668p.getDownTime() + f5654b + f5653a);
                        }
                        this.f5660h.sendEmptyMessageAtTime(1, this.f5668p.getDownTime() + f5654b);
                        return z | this.f5661i.onDown(motionEvent);
                    }
                    this.f5660h.sendEmptyMessageDelayed(3, f5655c);
                }
                z = false;
                this.f5671s = f4;
                this.f5673u = f4;
                this.f5672t = f5;
                this.f5674v = f5;
                motionEvent2 = this.f5668p;
                if (motionEvent2 != null) {
                }
                this.f5668p = MotionEvent.obtain(motionEvent);
                this.f5666n = true;
                this.f5667o = true;
                this.f5663k = true;
                this.f5665m = false;
                this.f5664l = false;
                if (this.f5675w) {
                }
                this.f5660h.sendEmptyMessageAtTime(1, this.f5668p.getDownTime() + f5654b);
                return z | this.f5661i.onDown(motionEvent);
            }
            if (i == 1) {
                this.f5663k = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                if (this.f5670r) {
                    onFling = this.f5662j.onDoubleTapEvent(motionEvent) | false;
                } else {
                    if (this.f5665m) {
                        this.f5660h.removeMessages(3);
                        this.f5665m = false;
                    } else if (this.f5666n) {
                        boolean onSingleTapUp = this.f5661i.onSingleTapUp(motionEvent);
                        if (this.f5664l && (onDoubleTapListener = this.f5662j) != null) {
                            onDoubleTapListener.onSingleTapConfirmed(motionEvent);
                        }
                        onFling = onSingleTapUp;
                    } else {
                        VelocityTracker velocityTracker = this.f5676x;
                        int pointerId = motionEvent.getPointerId(0);
                        velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5659g);
                        float yVelocity = velocityTracker.getYVelocity(pointerId);
                        float xVelocity = velocityTracker.getXVelocity(pointerId);
                        if (Math.abs(yVelocity) > this.f5658f || Math.abs(xVelocity) > this.f5658f) {
                            onFling = this.f5661i.onFling(this.f5668p, motionEvent, xVelocity, yVelocity);
                        }
                    }
                    onFling = false;
                }
                MotionEvent motionEvent5 = this.f5669q;
                if (motionEvent5 != null) {
                    motionEvent5.recycle();
                }
                this.f5669q = obtain;
                VelocityTracker velocityTracker2 = this.f5676x;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f5676x = null;
                }
                this.f5670r = false;
                this.f5664l = false;
                this.f5660h.removeMessages(1);
                this.f5660h.removeMessages(2);
            } else if (i != 2) {
                if (i == 3) {
                    m22851b();
                    return false;
                } else if (i == 5) {
                    this.f5671s = f4;
                    this.f5673u = f4;
                    this.f5672t = f5;
                    this.f5674v = f5;
                    m22850c();
                    return false;
                } else if (i != 6) {
                    return false;
                } else {
                    this.f5671s = f4;
                    this.f5673u = f4;
                    this.f5672t = f5;
                    this.f5674v = f5;
                    this.f5676x.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5659g);
                    int actionIndex2 = motionEvent.getActionIndex();
                    int pointerId2 = motionEvent.getPointerId(actionIndex2);
                    float xVelocity2 = this.f5676x.getXVelocity(pointerId2);
                    float yVelocity2 = this.f5676x.getYVelocity(pointerId2);
                    for (int i3 = 0; i3 < pointerCount; i3++) {
                        if (i3 != actionIndex2) {
                            int pointerId3 = motionEvent.getPointerId(i3);
                            if ((this.f5676x.getXVelocity(pointerId3) * xVelocity2) + (this.f5676x.getYVelocity(pointerId3) * yVelocity2) < 0.0f) {
                                this.f5676x.clear();
                                return false;
                            }
                        }
                    }
                    return false;
                }
            } else if (this.f5665m) {
                return false;
            } else {
                float f6 = this.f5671s - f4;
                float f7 = this.f5672t - f5;
                if (this.f5670r) {
                    return false | this.f5662j.onDoubleTapEvent(motionEvent);
                }
                if (!this.f5666n) {
                    if (Math.abs(f6) < 1.0f && Math.abs(f7) < 1.0f) {
                        return false;
                    }
                    boolean onScroll = this.f5661i.onScroll(this.f5668p, motionEvent, f6, f7);
                    this.f5671s = f4;
                    this.f5672t = f5;
                    return onScroll;
                }
                int i4 = (int) (f4 - this.f5673u);
                int i5 = (int) (f5 - this.f5674v);
                int i6 = (i4 * i4) + (i5 * i5);
                if (i6 > this.f5656d) {
                    onFling = this.f5661i.onScroll(this.f5668p, motionEvent, f6, f7);
                    this.f5671s = f4;
                    this.f5672t = f5;
                    this.f5666n = false;
                    this.f5660h.removeMessages(3);
                    this.f5660h.removeMessages(1);
                    this.f5660h.removeMessages(2);
                } else {
                    onFling = false;
                }
                if (i6 > this.f5656d) {
                    this.f5667o = false;
                }
            }
            return onFling;
        }

        /* renamed from: d */
        void m22849d() {
            this.f5660h.removeMessages(3);
            this.f5664l = false;
            this.f5665m = true;
            this.f5661i.onLongPress(this.f5668p);
        }

        /* renamed from: g */
        public void m22846g(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f5662j = onDoubleTapListener;
        }
    }

    /* renamed from: b.g.l.d$c */
    /* loaded from: classes.dex */
    static class C1107c implements AbstractC1104a {

        /* renamed from: a */
        private final GestureDetector f5678a;

        C1107c(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.f5678a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // p006b.p028g.p038l.C1103d.AbstractC1104a
        /* renamed from: a */
        public boolean mo22845a(MotionEvent motionEvent) {
            return this.f5678a.onTouchEvent(motionEvent);
        }
    }

    public C1103d(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public C1103d(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f5652a = Build.VERSION.SDK_INT > 17 ? new C1107c(context, onGestureListener, handler) : new C1105b(context, onGestureListener, handler);
    }

    /* renamed from: a */
    public boolean m22852a(MotionEvent motionEvent) {
        return this.f5652a.mo22845a(motionEvent);
    }
}
