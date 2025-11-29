package com.github.chrisbanes.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.TIMImageElem;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.github.chrisbanes.photoview.b */
/* loaded from: classes.dex */
public class CustomGestureDetector {

    /* renamed from: a */
    private int f14876a = -1;

    /* renamed from: b */
    private int f14877b = 0;

    /* renamed from: c */
    private final ScaleGestureDetector f14878c;

    /* renamed from: d */
    private VelocityTracker f14879d;

    /* renamed from: e */
    private boolean f14880e;

    /* renamed from: f */
    private float f14881f;

    /* renamed from: g */
    private float f14882g;

    /* renamed from: h */
    private final float f14883h;

    /* renamed from: i */
    private final float f14884i;

    /* renamed from: j */
    private OnGestureListener f14885j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CustomGestureDetector(Context context, OnGestureListener cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f14884i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f14883h = viewConfiguration.getScaledTouchSlop();
        this.f14885j = cVar;
        this.f14878c = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.github.chrisbanes.photoview.b.1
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
                CustomGestureDetector.this.f14885j.mo9839a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    /* renamed from: b */
    private float m9916b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f14877b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m9915c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f14877b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: a */
    public boolean m9920a() {
        return this.f14878c.isInProgress();
    }

    /* renamed from: b */
    public boolean m9917b() {
        return this.f14880e;
    }

    /* renamed from: a */
    public boolean m9919a(MotionEvent motionEvent) {
        try {
            this.f14878c.onTouchEvent(motionEvent);
            return m9914d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: d */
    private boolean m9914d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
        if (action != 6) {
            switch (action) {
                case 0:
                    this.f14876a = motionEvent.getPointerId(0);
                    this.f14879d = VelocityTracker.obtain();
                    VelocityTracker velocityTracker = this.f14879d;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    this.f14881f = m9916b(motionEvent);
                    this.f14882g = m9915c(motionEvent);
                    this.f14880e = false;
                    break;
                case 1:
                    this.f14876a = -1;
                    if (this.f14880e && this.f14879d != null) {
                        this.f14881f = m9916b(motionEvent);
                        this.f14882g = m9915c(motionEvent);
                        this.f14879d.addMovement(motionEvent);
                        this.f14879d.computeCurrentVelocity(AidConstants.EVENT_REQUEST_STARTED);
                        float xVelocity = this.f14879d.getXVelocity();
                        float yVelocity = this.f14879d.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f14884i) {
                            this.f14885j.mo9838a(this.f14881f, this.f14882g, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker2 = this.f14879d;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f14879d = null;
                        break;
                    }
                    break;
                case 2:
                    float b = m9916b(motionEvent);
                    float c = m9915c(motionEvent);
                    float f = b - this.f14881f;
                    float f2 = c - this.f14882g;
                    if (!this.f14880e) {
                        this.f14880e = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f14883h);
                    }
                    if (this.f14880e) {
                        this.f14885j.mo9840a(f, f2);
                        this.f14881f = b;
                        this.f14882g = c;
                        VelocityTracker velocityTracker3 = this.f14879d;
                        if (velocityTracker3 != null) {
                            velocityTracker3.addMovement(motionEvent);
                            break;
                        }
                    }
                    break;
                case 3:
                    this.f14876a = -1;
                    VelocityTracker velocityTracker4 = this.f14879d;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.f14879d = null;
                        break;
                    }
                    break;
            }
        } else {
            int a = C3032l.m9833a(motionEvent.getAction());
            if (motionEvent.getPointerId(a) == this.f14876a) {
                int i = a == 0 ? 1 : 0;
                this.f14876a = motionEvent.getPointerId(i);
                this.f14881f = motionEvent.getX(i);
                this.f14882g = motionEvent.getY(i);
            }
        }
        int i2 = this.f14876a;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f14877b = motionEvent.findPointerIndex(i2);
        return true;
    }
}
