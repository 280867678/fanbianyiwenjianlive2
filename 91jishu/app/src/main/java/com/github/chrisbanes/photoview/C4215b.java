package com.github.chrisbanes.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.github.chrisbanes.photoview.b */
/* loaded from: classes.dex */
public class C4215b {

    /* renamed from: a */
    private int f15799a = -1;

    /* renamed from: b */
    private int f15800b = 0;

    /* renamed from: c */
    private final ScaleGestureDetector f15801c;

    /* renamed from: d */
    private VelocityTracker f15802d;

    /* renamed from: e */
    private boolean f15803e;

    /* renamed from: f */
    private float f15804f;

    /* renamed from: g */
    private float f15805g;

    /* renamed from: h */
    private final float f15806h;

    /* renamed from: i */
    private final float f15807i;

    /* renamed from: j */
    private AbstractC4217c f15808j;

    /* renamed from: com.github.chrisbanes.photoview.b$a */
    /* loaded from: classes.dex */
    class ScaleGestureDetector$OnScaleGestureListenerC4216a implements ScaleGestureDetector.OnScaleGestureListener {
        ScaleGestureDetector$OnScaleGestureListenerC4216a() {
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
            C4215b.this.f15808j.mo12309b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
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
    public C4215b(Context context, AbstractC4217c abstractC4217c) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f15807i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15806h = viewConfiguration.getScaledTouchSlop();
        this.f15808j = abstractC4217c;
        this.f15801c = new ScaleGestureDetector(context, new ScaleGestureDetector$OnScaleGestureListenerC4216a());
    }

    /* renamed from: b */
    private float m12388b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f15800b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m12387c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f15800b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
        if (r0 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
        r0.recycle();
        r12.f15802d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00db, code lost:
        if (r0 != null) goto L25;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m12383g(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction() & 255;
        int i = 0;
        if (action == 0) {
            this.f15799a = motionEvent.getPointerId(0);
            VelocityTracker obtain = VelocityTracker.obtain();
            this.f15802d = obtain;
            if (obtain != null) {
                obtain.addMovement(motionEvent);
            }
            this.f15804f = m12388b(motionEvent);
            this.f15805g = m12387c(motionEvent);
            this.f15803e = false;
        } else if (action == 1) {
            this.f15799a = -1;
            if (this.f15803e && this.f15802d != null) {
                this.f15804f = m12388b(motionEvent);
                this.f15805g = m12387c(motionEvent);
                this.f15802d.addMovement(motionEvent);
                this.f15802d.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
                float xVelocity = this.f15802d.getXVelocity();
                float yVelocity = this.f15802d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f15807i) {
                    this.f15808j.mo12308c(this.f15804f, this.f15805g, -xVelocity, -yVelocity);
                }
            }
            velocityTracker = this.f15802d;
        } else if (action == 2) {
            float m12388b = m12388b(motionEvent);
            float m12387c = m12387c(motionEvent);
            float f = m12388b - this.f15804f;
            float f2 = m12387c - this.f15805g;
            if (!this.f15803e) {
                this.f15803e = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f15806h);
            }
            if (this.f15803e) {
                this.f15808j.mo12310a(f, f2);
                this.f15804f = m12388b;
                this.f15805g = m12387c;
                VelocityTracker velocityTracker2 = this.f15802d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f15799a = -1;
            velocityTracker = this.f15802d;
        } else if (action == 6) {
            int m12303b = C4232l.m12303b(motionEvent.getAction());
            if (motionEvent.getPointerId(m12303b) == this.f15799a) {
                int i2 = m12303b == 0 ? 1 : 0;
                this.f15799a = motionEvent.getPointerId(i2);
                this.f15804f = motionEvent.getX(i2);
                this.f15805g = motionEvent.getY(i2);
            }
        }
        int i3 = this.f15799a;
        if (i3 != -1) {
            i = i3;
        }
        this.f15800b = motionEvent.findPointerIndex(i);
        return true;
    }

    /* renamed from: d */
    public boolean m12386d() {
        return this.f15803e;
    }

    /* renamed from: e */
    public boolean m12385e() {
        return this.f15801c.isInProgress();
    }

    /* renamed from: f */
    public boolean m12384f(MotionEvent motionEvent) {
        try {
            this.f15801c.onTouchEvent(motionEvent);
            return m12383g(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
