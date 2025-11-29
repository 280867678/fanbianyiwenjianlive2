package com.github.chrisbanes.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.github.chrisbanes.photoview.b */
/* loaded from: classes.dex */
public class C4193b {

    /* renamed from: a */
    private int f15786a = -1;

    /* renamed from: b */
    private int f15787b = 0;

    /* renamed from: c */
    private final ScaleGestureDetector f15788c;

    /* renamed from: d */
    private VelocityTracker f15789d;

    /* renamed from: e */
    private boolean f15790e;

    /* renamed from: f */
    private float f15791f;

    /* renamed from: g */
    private float f15792g;

    /* renamed from: h */
    private final float f15793h;

    /* renamed from: i */
    private final float f15794i;

    /* renamed from: j */
    private AbstractC4195c f15795j;

    /* renamed from: com.github.chrisbanes.photoview.b$a */
    /* loaded from: classes.dex */
    class ScaleGestureDetector$OnScaleGestureListenerC4194a implements ScaleGestureDetector.OnScaleGestureListener {
        ScaleGestureDetector$OnScaleGestureListenerC4194a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            if (scaleFactor < 0.0f) {
                return true;
            }
            C4193b.this.f15795j.mo14943b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4193b(Context context, AbstractC4195c abstractC4195c) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f15794i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15793h = viewConfiguration.getScaledTouchSlop();
        this.f15795j = abstractC4195c;
        this.f15788c = new ScaleGestureDetector(context, new ScaleGestureDetector$OnScaleGestureListenerC4194a());
    }

    /* renamed from: b */
    private float m18062b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f15787b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m18063c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f15787b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
        if (r0 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
        r0.recycle();
        r12.f15789d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00db, code lost:
        if (r0 != null) goto L25;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m18064g(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction() & 255;
        int i = 0;
        if (action == 0) {
            this.f15786a = motionEvent.getPointerId(0);
            VelocityTracker obtain = VelocityTracker.obtain();
            this.f15789d = obtain;
            if (obtain != null) {
                obtain.addMovement(motionEvent);
            }
            this.f15791f = m18062b(motionEvent);
            this.f15792g = m18063c(motionEvent);
            this.f15790e = false;
        } else if (action == 1) {
            this.f15786a = -1;
            if (this.f15790e && this.f15789d != null) {
                this.f15791f = m18062b(motionEvent);
                this.f15792g = m18063c(motionEvent);
                this.f15789d.addMovement(motionEvent);
                this.f15789d.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
                float xVelocity = this.f15789d.getXVelocity();
                float yVelocity = this.f15789d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f15794i) {
                    this.f15795j.mo14944c(this.f15791f, this.f15792g, -xVelocity, -yVelocity);
                }
            }
            velocityTracker = this.f15789d;
        } else if (action == 2) {
            float m18062b = m18062b(motionEvent);
            float m18063c = m18063c(motionEvent);
            float f = m18062b - this.f15791f;
            float f2 = m18063c - this.f15792g;
            if (!this.f15790e) {
                this.f15790e = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f15793h);
            }
            if (this.f15790e) {
                this.f15795j.mo14942a(f, f2);
                this.f15791f = m18062b;
                this.f15792g = m18063c;
                VelocityTracker velocityTracker2 = this.f15789d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f15786a = -1;
            velocityTracker = this.f15789d;
        } else if (action == 6) {
            int m18151b = C4210l.m18151b(motionEvent.getAction());
            if (motionEvent.getPointerId(m18151b) == this.f15786a) {
                int i2 = m18151b == 0 ? 1 : 0;
                this.f15786a = motionEvent.getPointerId(i2);
                this.f15791f = motionEvent.getX(i2);
                this.f15792g = motionEvent.getY(i2);
            }
        }
        int i3 = this.f15786a;
        if (i3 != -1) {
            i = i3;
        }
        this.f15787b = motionEvent.findPointerIndex(i);
        return true;
    }

    /* renamed from: d */
    public boolean mo14936d() {
        return this.f15790e;
    }

    /* renamed from: e */
    public boolean mo14937e() {
        return this.f15788c.isInProgress();
    }

    /* renamed from: f */
    public boolean mo14938f(MotionEvent motionEvent) {
        try {
            this.f15788c.onTouchEvent(motionEvent);
            return m18064g(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
