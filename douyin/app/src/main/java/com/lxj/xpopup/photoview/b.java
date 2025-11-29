package com.lxj.xpopup.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CustomGestureDetector.java */
/* loaded from: classes2.dex */
public class b {
    private static final int k = -1;

    /* renamed from: a  reason: collision with root package name */
    private int f8113a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f8114b = 0;

    /* renamed from: c  reason: collision with root package name */
    private final ScaleGestureDetector f8115c;

    /* renamed from: d  reason: collision with root package name */
    private VelocityTracker f8116d;
    private boolean e;
    private float f;
    private float g;
    private final float h;
    private final float i;
    private c j;

    /* compiled from: CustomGestureDetector.java */
    /* loaded from: classes2.dex */
    class a implements ScaleGestureDetector.OnScaleGestureListener {
        a() {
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
            b.this.j.a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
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
    public b(Context context, c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.h = viewConfiguration.getScaledTouchSlop();
        this.j = cVar;
        this.f8115c = new ScaleGestureDetector(context, new a());
    }

    private float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f8114b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    private float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f8114b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    private boolean d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f8113a = motionEvent.getPointerId(0);
            this.f8116d = VelocityTracker.obtain();
            VelocityTracker velocityTracker = this.f8116d;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            this.f = b(motionEvent);
            this.g = c(motionEvent);
            this.e = false;
        } else if (action == 1) {
            this.f8113a = -1;
            if (this.e && this.f8116d != null) {
                this.f = b(motionEvent);
                this.g = c(motionEvent);
                this.f8116d.addMovement(motionEvent);
                this.f8116d.computeCurrentVelocity(1000);
                float xVelocity = this.f8116d.getXVelocity();
                float yVelocity = this.f8116d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.i) {
                    this.j.a(this.f, this.g, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker2 = this.f8116d;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f8116d = null;
            }
        } else if (action == 2) {
            float b2 = b(motionEvent);
            float c2 = c(motionEvent);
            float f = b2 - this.f;
            float f2 = c2 - this.g;
            if (!this.e) {
                this.e = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.h);
            }
            if (this.e) {
                this.j.a(f, f2);
                this.f = b2;
                this.g = c2;
                VelocityTracker velocityTracker3 = this.f8116d;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f8113a = -1;
            VelocityTracker velocityTracker4 = this.f8116d;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.f8116d = null;
            }
        } else if (action == 6) {
            int a2 = l.a(motionEvent.getAction());
            if (motionEvent.getPointerId(a2) == this.f8113a) {
                int i = a2 == 0 ? 1 : 0;
                this.f8113a = motionEvent.getPointerId(i);
                this.f = motionEvent.getX(i);
                this.g = motionEvent.getY(i);
            }
        }
        int i2 = this.f8113a;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f8114b = motionEvent.findPointerIndex(i2);
        return true;
    }

    public boolean a() {
        return this.e;
    }

    public boolean a(MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() > 1) {
                this.f8115c.onTouchEvent(motionEvent);
            }
            return d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    public boolean b() {
        return this.f8115c.isInProgress();
    }
}
