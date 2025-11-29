package com.one.cucumber.recyclerview;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

/* renamed from: com.one.cucumber.recyclerview.a */
/* loaded from: classes4.dex */
public class ScaleGestureDetector$OnScaleGestureListenerC9275a extends GestureDetector.SimpleOnGestureListener implements ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {

    /* renamed from: a */
    public static final boolean f30838a = true;

    /* renamed from: b */
    public static final int f30839b = 20;

    /* renamed from: c */
    public static final int f30840c = 10;

    /* renamed from: d */
    public static final int f30841d = 5;

    /* renamed from: e */
    public static final int f30842e = 300;

    /* renamed from: f */
    public static final int f30843f = 150;

    /* renamed from: g */
    public static final long f30844g = 300;

    /* renamed from: h */
    public static final long f30845h = 0;

    /* renamed from: i */
    public static final long f30846i = 100;

    /* renamed from: j */
    static final /* synthetic */ boolean f30847j = !ScaleGestureDetector$OnScaleGestureListenerC9275a.class.desiredAssertionStatus();

    /* renamed from: k */
    private static final String f30848k = "GestureDetectHandler";

    /* renamed from: l */
    private static final int f30849l = 1;

    /* renamed from: m */
    private static final int f30850m = 2;

    /* renamed from: n */
    private static final int f30851n = 3;

    /* renamed from: A */
    private AbstractC9277b f30852A;

    /* renamed from: B */
    private GestureDetector f30853B;

    /* renamed from: C */
    private ScaleGestureDetector f30854C;

    /* renamed from: o */
    private long f30855o = 300;

    /* renamed from: p */
    private long f30856p = 0;

    /* renamed from: q */
    private long f30857q = 100;

    /* renamed from: r */
    private boolean f30858r = false;

    /* renamed from: s */
    private boolean f30859s = false;

    /* renamed from: t */
    private boolean f30860t = false;

    /* renamed from: u */
    private boolean f30861u = true;

    /* renamed from: v */
    private boolean f30862v = true;

    /* renamed from: w */
    private float f30863w;

    /* renamed from: x */
    private MotionEvent f30864x;

    /* renamed from: y */
    private View f30865y;

    /* renamed from: z */
    private Handler f30866z;

    public ScaleGestureDetector$OnScaleGestureListenerC9275a(View view, AbstractC9277b bVar) {
        if (!f30847j && view == null) {
            throw new AssertionError(Log.e(f30848k, "detectedView is null in constructor!"));
        } else if (f30847j || bVar != null) {
            this.f30865y = view;
            view.setOnTouchListener(this);
            this.f30866z = new HandlerC9276a(view.getContext().getMainLooper());
            this.f30852A = bVar;
            this.f30853B = new GestureDetector(this.f30865y.getContext(), this);
            this.f30854C = new ScaleGestureDetector(this.f30865y.getContext(), this);
            m40573a(true);
        } else {
            throw new AssertionError(Log.e(f30848k, "GestureOperateListener is null in constructor!"));
        }
    }

    /* renamed from: com.one.cucumber.recyclerview.a$a */
    /* loaded from: classes4.dex */
    private class HandlerC9276a extends Handler {
        HandlerC9276a() {
        }

        HandlerC9276a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                ScaleGestureDetector$OnScaleGestureListenerC9275a.this.m40567c();
            } else if (i == 2) {
                ScaleGestureDetector$OnScaleGestureListenerC9275a.this.m40564d();
            } else if (i == 3) {
                ScaleGestureDetector$OnScaleGestureListenerC9275a.this.m40563e();
            } else {
                throw new RuntimeException("Unknown message " + message);
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    @Deprecated
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 3) {
            return false;
        }
        m40574a("onTouch", m40579a(action));
        m40563e();
        return false;
    }

    /* renamed from: a */
    public boolean m40577a(MotionEvent motionEvent) {
        this.f30853B.onTouchEvent(motionEvent);
        this.f30854C.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m40567c() {
        this.f30865y.getParent().requestDisallowInterceptTouchEvent(true);
        this.f30858r = true;
        onLongPress(this.f30864x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m40564d() {
        this.f30865y.getParent().requestDisallowInterceptTouchEvent(true);
        this.f30859s = true;
        if (this.f30858r) {
            this.f30858r = false;
            this.f30866z.removeMessages(1);
            this.f30852A.mo37248a();
            this.f30852A.mo37244b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m40563e() {
        m40574a("dispatchCancel", "dispatchCancel");
        if (!this.f30861u) {
            this.f30861u = true;
            this.f30865y.getParent().requestDisallowInterceptTouchEvent(false);
            this.f30866z.removeMessages(3);
            this.f30866z.removeMessages(1);
            this.f30866z.removeMessages(2);
            this.f30860t = false;
            this.f30858r = false;
            this.f30859s = false;
            this.f30852A.mo37248a();
        }
        this.f30852A.mo37244b();
    }

    /* renamed from: a */
    public void m40573a(boolean z) {
        if (z) {
            this.f30853B.setIsLongpressEnabled(false);
        } else {
            this.f30853B.setIsLongpressEnabled(true);
        }
        this.f30862v = z;
    }

    /* renamed from: b */
    public void m40568b(boolean z) {
        this.f30853B.setIsLongpressEnabled(z);
        this.f30862v = false;
    }

    /* renamed from: a */
    public void m40578a(long j) {
        if (j >= 0) {
            this.f30856p = j;
        }
    }

    /* renamed from: b */
    public void m40571b(long j) {
        if (j >= 0) {
            this.f30855o = j;
        }
    }

    /* renamed from: c */
    public void m40566c(long j) {
        if (j >= 100) {
            m40573a(true);
            this.f30857q = j;
        }
    }

    /* renamed from: f */
    private void m40562f() {
        this.f30866z.removeMessages(3);
        this.f30866z.sendEmptyMessageDelayed(3, this.f30857q);
    }

    /* renamed from: a */
    public GestureDetector m40580a() {
        return this.f30853B;
    }

    /* renamed from: b */
    public ScaleGestureDetector m40572b() {
        return this.f30854C;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        m40574a("view-手势", "onDown event.getAction=" + m40579a(motionEvent.getAction()) + ", event.getX()=" + motionEvent.getX() + ", event.getY()=" + motionEvent.getY());
        this.f30858r = false;
        this.f30861u = false;
        return super.onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m40574a("view-手势", "onFling newAction=" + m40579a(motionEvent2.getAction()) + ", downEvent.getRawX()=" + motionEvent.getRawX() + ", event.getRawX()=" + motionEvent2.getRawX() + ", velocityX=" + f + ", velocityY=" + f2);
        this.f30852A.mo37242b(motionEvent, motionEvent2, f, f2);
        this.f30852A.mo37244b();
        if (!this.f30862v || !this.f30858r) {
            m40563e();
        } else {
            m40562f();
        }
        if (motionEvent2.getRawX() - motionEvent.getRawX() > 300.0f && Math.abs(f) > 150.0f) {
            m40574a("view-手势", "onFling-从左往右滑111");
            return true;
        } else if (motionEvent.getRawX() - motionEvent2.getRawX() <= 300.0f || Math.abs(f) <= 150.0f) {
            return super.onFling(motionEvent, motionEvent2, f, f2);
        } else {
            m40574a("view-手势", "onFling-从右往左滑222");
            return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.f30859s) {
            m40574a("view-手势", "onScroll 缩放中>>> " + m40579a(motionEvent2.getAction()) + ", -X-" + ((int) motionEvent.getX()) + "/" + ((int) motionEvent2.getX()) + "/" + ((int) f) + ", >>> -Y-" + ((int) motionEvent.getY()) + "/" + ((int) motionEvent2.getY()) + "/" + ((int) f2));
        } else if (this.f30858r) {
            m40574a("view-手势", "onScroll 长按中>>> " + m40579a(motionEvent2.getAction()) + ", -X-" + ((int) motionEvent.getX()) + "/" + ((int) motionEvent2.getX()) + "/" + ((int) f) + ", >>> -Y-" + ((int) motionEvent.getY()) + "/" + ((int) motionEvent2.getY()) + "/" + ((int) f2));
            this.f30852A.mo37247a(motionEvent2);
            this.f30852A.mo37244b();
            if (this.f30862v) {
                m40562f();
            }
        } else {
            m40574a("view-手势", "onScroll 滑动中>>> " + m40579a(motionEvent2.getAction()) + ", -X-" + ((int) motionEvent.getX()) + "/" + ((int) motionEvent2.getX()) + "/" + ((int) f) + ", >>> -Y-" + ((int) motionEvent.getY()) + "/" + ((int) motionEvent2.getY()) + "/" + ((int) f2));
            this.f30852A.mo37246a(motionEvent, motionEvent2, f, f2);
            this.f30852A.mo37244b();
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        m40574a("view-手势", "onLongPress event.getAction=" + m40579a(motionEvent.getAction()) + ", event.getX()=" + motionEvent.getX() + ", event.getY()=" + motionEvent.getY());
        this.f30852A.mo37243b(motionEvent);
        this.f30852A.mo37244b();
        super.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        m40574a("view-手势", "onShowPress event.getAction=" + m40579a(motionEvent.getAction()) + ",  event.getX()=" + motionEvent.getX() + ", event.getY()=" + motionEvent.getY());
        if (!this.f30862v || this.f30860t) {
            this.f30865y.getParent().requestDisallowInterceptTouchEvent(true);
            this.f30858r = true;
        } else {
            this.f30866z.sendEmptyMessageAtTime(1, motionEvent.getDownTime() + this.f30855o);
            this.f30864x = motionEvent;
        }
        super.onShowPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        m40574a("view-手势", "onSingleTapUp event.getAction=" + m40579a(motionEvent.getAction()) + ", event.getX()=" + motionEvent.getX() + ", event.getY()=" + motionEvent.getY());
        return super.onSingleTapUp(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        m40574a("view-手势", "onSingleTapConfirmed event.getAction=" + m40579a(motionEvent.getAction()) + ", event.getX()=" + motionEvent.getX() + ", event.getY()=" + motionEvent.getY());
        this.f30852A.mo37241c(motionEvent);
        return super.onSingleTapConfirmed(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        m40574a("view-手势", "onDoubleTap event.getAction=" + m40579a(motionEvent.getAction()) + ", event.getX()=" + motionEvent.getX() + ", event.getY()=" + motionEvent.getY());
        this.f30860t = true;
        return super.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        m40574a("view-手势", "onDoubleTapEvent event.getAction=" + m40579a(motionEvent.getAction()) + ", event.getX()=" + motionEvent.getX() + ", event.getY()=" + motionEvent.getY());
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f30852A.mo37240d(motionEvent);
            m40563e();
        }
        return super.onDoubleTapEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        m40574a("view-手势", "onContextClick event.getX()=" + motionEvent.getX() + ", event.getY()=" + motionEvent.getY());
        return super.onContextClick(motionEvent);
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        if (!this.f30859s) {
            return false;
        }
        float currentSpan = scaleGestureDetector.getCurrentSpan() - this.f30863w;
        if (Math.abs(currentSpan) <= 20.0f) {
            return false;
        }
        this.f30863w = scaleGestureDetector.getCurrentSpan();
        if (scaleGestureDetector.getScaleFactor() < 1.0f) {
            Log.e("view-缩放", "onScale，缩小" + scaleGestureDetector.getScaleFactor() + ", curSpan=" + scaleGestureDetector.getCurrentSpan() + ", preSpan=" + scaleGestureDetector.getPreviousSpan() + ", curSpan-preSpan=>" + currentSpan + ", timeDelta=" + scaleGestureDetector.getTimeDelta());
        } else {
            Log.e("view-缩放", "onScale，放大" + scaleGestureDetector.getScaleFactor() + ", curSpan=" + scaleGestureDetector.getCurrentSpan() + ", preSpan=" + scaleGestureDetector.getPreviousSpan() + ",  curSpan-preSpan=>" + currentSpan + ", timeDelta=" + scaleGestureDetector.getTimeDelta());
        }
        this.f30852A.mo37245a(scaleGestureDetector);
        this.f30852A.mo37244b();
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        m40574a("view-缩放", "onScaleBegin");
        this.f30866z.sendEmptyMessageAtTime(2, scaleGestureDetector.getEventTime() + this.f30856p);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        m40574a("view-缩放", "onScaleEnd");
        m40563e();
    }

    @TargetApi(11)
    /* renamed from: a */
    public static float m40576a(ScaleGestureDetector scaleGestureDetector) {
        if (Build.VERSION.SDK_INT >= 11) {
            return scaleGestureDetector.getCurrentSpanX();
        }
        return scaleGestureDetector.getCurrentSpan();
    }

    @TargetApi(11)
    /* renamed from: b */
    public static float m40570b(ScaleGestureDetector scaleGestureDetector) {
        if (Build.VERSION.SDK_INT >= 11) {
            return scaleGestureDetector.getCurrentSpanY();
        }
        return scaleGestureDetector.getCurrentSpan();
    }

    /* renamed from: a */
    private static void m40574a(String str, String str2) {
        Log.e("zp>>>" + str, str2);
    }

    /* renamed from: a */
    private static String m40579a(int i) {
        if (i == 0) {
            return "DOWN_" + i;
        } else if (i == 1) {
            return "UP_" + i;
        } else if (i == 2) {
            return "MOVE_" + i;
        } else if (i != 3) {
            return "<" + i + ">";
        } else {
            return "CANCEL_" + i;
        }
    }
}
