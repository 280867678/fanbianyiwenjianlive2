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
public class C4288b {

    /* renamed from: a */
    private int f15972a = -1;

    /* renamed from: b */
    private int f15973b = 0;

    /* renamed from: c */
    private final ScaleGestureDetector f15974c;

    /* renamed from: d */
    private VelocityTracker f15975d;

    /* renamed from: e */
    private boolean f15976e;

    /* renamed from: f */
    private float f15977f;

    /* renamed from: g */
    private float f15978g;

    /* renamed from: h */
    private final float f15979h;

    /* renamed from: i */
    private final float f15980i;

    /* renamed from: j */
    private AbstractC4290c f15981j;

    /* renamed from: com.github.chrisbanes.photoview.b$a */
    /* loaded from: classes.dex */
    class ScaleGestureDetector$OnScaleGestureListenerC4289a implements ScaleGestureDetector.OnScaleGestureListener {
        ScaleGestureDetector$OnScaleGestureListenerC4289a() {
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
            C4288b.this.f15981j.mo13219b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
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
    public C4288b(Context context, AbstractC4290c abstractC4290c) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f15980i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15979h = viewConfiguration.getScaledTouchSlop();
        this.f15981j = abstractC4290c;
        this.f15974c = new ScaleGestureDetector(context, new ScaleGestureDetector$OnScaleGestureListenerC4289a());
    }

    /* renamed from: b */
    private float m13298b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f15973b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m13297c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f15973b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
        if (r0 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
        r0.recycle();
        r12.f15975d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00db, code lost:
        if (r0 != null) goto L25;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m13293g(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction() & 255;
        int i = 0;
        if (action == 0) {
            this.f15972a = motionEvent.getPointerId(0);
            VelocityTracker obtain = VelocityTracker.obtain();
            this.f15975d = obtain;
            if (obtain != null) {
                obtain.addMovement(motionEvent);
            }
            this.f15977f = m13298b(motionEvent);
            this.f15978g = m13297c(motionEvent);
            this.f15976e = false;
        } else if (action == 1) {
            this.f15972a = -1;
            if (this.f15976e && this.f15975d != null) {
                this.f15977f = m13298b(motionEvent);
                this.f15978g = m13297c(motionEvent);
                this.f15975d.addMovement(motionEvent);
                this.f15975d.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
                float xVelocity = this.f15975d.getXVelocity();
                float yVelocity = this.f15975d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f15980i) {
                    this.f15981j.mo13218c(this.f15977f, this.f15978g, -xVelocity, -yVelocity);
                }
            }
            velocityTracker = this.f15975d;
        } else if (action == 2) {
            float m13298b = m13298b(motionEvent);
            float m13297c = m13297c(motionEvent);
            float f = m13298b - this.f15977f;
            float f2 = m13297c - this.f15978g;
            if (!this.f15976e) {
                this.f15976e = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f15979h);
            }
            if (this.f15976e) {
                this.f15981j.mo13220a(f, f2);
                this.f15977f = m13298b;
                this.f15978g = m13297c;
                VelocityTracker velocityTracker2 = this.f15975d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f15972a = -1;
            velocityTracker = this.f15975d;
        } else if (action == 6) {
            int m13213b = C4305l.m13213b(motionEvent.getAction());
            if (motionEvent.getPointerId(m13213b) == this.f15972a) {
                int i2 = m13213b == 0 ? 1 : 0;
                this.f15972a = motionEvent.getPointerId(i2);
                this.f15977f = motionEvent.getX(i2);
                this.f15978g = motionEvent.getY(i2);
            }
        }
        int i3 = this.f15972a;
        if (i3 != -1) {
            i = i3;
        }
        this.f15973b = motionEvent.findPointerIndex(i);
        return true;
    }

    /* renamed from: d */
    public boolean m13296d() {
        return this.f15976e;
    }

    /* renamed from: e */
    public boolean m13295e() {
        return this.f15974c.isInProgress();
    }

    /* renamed from: f */
    public boolean m13294f(MotionEvent motionEvent) {
        try {
            this.f15974c.onTouchEvent(motionEvent);
            return m13293g(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
