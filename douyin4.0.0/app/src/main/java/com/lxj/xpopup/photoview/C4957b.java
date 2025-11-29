package com.lxj.xpopup.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CustomGestureDetector.java */
/* renamed from: com.lxj.xpopup.photoview.b */
/* loaded from: classes2.dex */
public class C4957b {

    /* renamed from: a */
    private static final int f28055a = -1;

    /* renamed from: b */
    private int f28056b = -1;

    /* renamed from: c */
    private int f28057c = 0;

    /* renamed from: d */
    private final ScaleGestureDetector f28058d;

    /* renamed from: e */
    private VelocityTracker f28059e;

    /* renamed from: f */
    private boolean f28060f;

    /* renamed from: g */
    private float f28061g;

    /* renamed from: h */
    private float f28062h;

    /* renamed from: i */
    private final float f28063i;

    /* renamed from: j */
    private final float f28064j;

    /* renamed from: k */
    private AbstractC4959c f28065k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4957b(Context context, AbstractC4959c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f28064j = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f28063i = viewConfiguration.getScaledTouchSlop();
        this.f28065k = cVar;
        this.f28058d = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.lxj.xpopup.photoview.b.1
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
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
                C4957b.this.f28065k.mo12847a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    /* renamed from: b */
    private float m12934b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f28057c);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m12933c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f28057c);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: a */
    public boolean m12938a() {
        return this.f28058d.isInProgress();
    }

    /* renamed from: b */
    public boolean m12935b() {
        return this.f28060f;
    }

    /* renamed from: a */
    public boolean m12937a(MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() > 1) {
                this.f28058d.onTouchEvent(motionEvent);
            }
            return m12932d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: d */
    private boolean m12932d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 6) {
            switch (action) {
                case 0:
                    this.f28056b = motionEvent.getPointerId(0);
                    this.f28059e = VelocityTracker.obtain();
                    VelocityTracker velocityTracker = this.f28059e;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    this.f28061g = m12934b(motionEvent);
                    this.f28062h = m12933c(motionEvent);
                    this.f28060f = false;
                    break;
                case 1:
                    this.f28056b = -1;
                    if (this.f28060f && this.f28059e != null) {
                        this.f28061g = m12934b(motionEvent);
                        this.f28062h = m12933c(motionEvent);
                        this.f28059e.addMovement(motionEvent);
                        this.f28059e.computeCurrentVelocity(1000);
                        float xVelocity = this.f28059e.getXVelocity();
                        float yVelocity = this.f28059e.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f28064j) {
                            this.f28065k.mo12846a(this.f28061g, this.f28062h, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker2 = this.f28059e;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f28059e = null;
                        break;
                    }
                    break;
                case 2:
                    float b = m12934b(motionEvent);
                    float c = m12933c(motionEvent);
                    float f = b - this.f28061g;
                    float f2 = c - this.f28062h;
                    if (!this.f28060f) {
                        this.f28060f = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f28063i);
                    }
                    if (this.f28060f) {
                        this.f28065k.mo12848a(f, f2);
                        this.f28061g = b;
                        this.f28062h = c;
                        VelocityTracker velocityTracker3 = this.f28059e;
                        if (velocityTracker3 != null) {
                            velocityTracker3.addMovement(motionEvent);
                            break;
                        }
                    }
                    break;
                case 3:
                    this.f28056b = -1;
                    VelocityTracker velocityTracker4 = this.f28059e;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.f28059e = null;
                        break;
                    }
                    break;
            }
        } else {
            int a = C4974l.m12841a(motionEvent.getAction());
            if (motionEvent.getPointerId(a) == this.f28056b) {
                int i = a == 0 ? 1 : 0;
                this.f28056b = motionEvent.getPointerId(i);
                this.f28061g = motionEvent.getX(i);
                this.f28062h = motionEvent.getY(i);
            }
        }
        int i2 = this.f28056b;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f28057c = motionEvent.findPointerIndex(i2);
        return true;
    }
}
