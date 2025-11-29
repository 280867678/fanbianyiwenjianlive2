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
public class C4568b {

    /* renamed from: a */
    private static final int f25871a = -1;

    /* renamed from: b */
    private int f25872b = -1;

    /* renamed from: c */
    private int f25873c = 0;

    /* renamed from: d */
    private final ScaleGestureDetector f25874d;

    /* renamed from: e */
    private VelocityTracker f25875e;

    /* renamed from: f */
    private boolean f25876f;

    /* renamed from: g */
    private float f25877g;

    /* renamed from: h */
    private float f25878h;

    /* renamed from: i */
    private final float f25879i;

    /* renamed from: j */
    private final float f25880j;

    /* renamed from: k */
    private AbstractC4570c f25881k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4568b(Context context, AbstractC4570c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f25880j = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f25879i = viewConfiguration.getScaledTouchSlop();
        this.f25881k = cVar;
        this.f25874d = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.lxj.xpopup.photoview.b.1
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
                C4568b.this.f25881k.mo10434a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    /* renamed from: b */
    private float m10521b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f25873c);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m10520c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f25873c);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: a */
    public boolean m10525a() {
        return this.f25874d.isInProgress();
    }

    /* renamed from: b */
    public boolean m10522b() {
        return this.f25876f;
    }

    /* renamed from: a */
    public boolean m10524a(MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() > 1) {
                this.f25874d.onTouchEvent(motionEvent);
            }
            return m10519d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: d */
    private boolean m10519d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 6) {
            switch (action) {
                case 0:
                    this.f25872b = motionEvent.getPointerId(0);
                    this.f25875e = VelocityTracker.obtain();
                    VelocityTracker velocityTracker = this.f25875e;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    this.f25877g = m10521b(motionEvent);
                    this.f25878h = m10520c(motionEvent);
                    this.f25876f = false;
                    break;
                case 1:
                    this.f25872b = -1;
                    if (this.f25876f && this.f25875e != null) {
                        this.f25877g = m10521b(motionEvent);
                        this.f25878h = m10520c(motionEvent);
                        this.f25875e.addMovement(motionEvent);
                        this.f25875e.computeCurrentVelocity(1000);
                        float xVelocity = this.f25875e.getXVelocity();
                        float yVelocity = this.f25875e.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f25880j) {
                            this.f25881k.mo10433a(this.f25877g, this.f25878h, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker2 = this.f25875e;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f25875e = null;
                        break;
                    }
                    break;
                case 2:
                    float b = m10521b(motionEvent);
                    float c = m10520c(motionEvent);
                    float f = b - this.f25877g;
                    float f2 = c - this.f25878h;
                    if (!this.f25876f) {
                        this.f25876f = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f25879i);
                    }
                    if (this.f25876f) {
                        this.f25881k.mo10435a(f, f2);
                        this.f25877g = b;
                        this.f25878h = c;
                        VelocityTracker velocityTracker3 = this.f25875e;
                        if (velocityTracker3 != null) {
                            velocityTracker3.addMovement(motionEvent);
                            break;
                        }
                    }
                    break;
                case 3:
                    this.f25872b = -1;
                    VelocityTracker velocityTracker4 = this.f25875e;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.f25875e = null;
                        break;
                    }
                    break;
            }
        } else {
            int a = C4585l.m10428a(motionEvent.getAction());
            if (motionEvent.getPointerId(a) == this.f25872b) {
                int i = a == 0 ? 1 : 0;
                this.f25872b = motionEvent.getPointerId(i);
                this.f25877g = motionEvent.getX(i);
                this.f25878h = motionEvent.getY(i);
            }
        }
        int i2 = this.f25872b;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f25873c = motionEvent.findPointerIndex(i2);
        return true;
    }
}
