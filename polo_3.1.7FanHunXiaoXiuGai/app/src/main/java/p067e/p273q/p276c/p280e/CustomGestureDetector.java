package p067e.p273q.p276c.p280e;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* renamed from: e.q.c.e.b */
/* loaded from: classes.dex */
public class CustomGestureDetector {

    /* renamed from: a */
    public int f17272a = -1;

    /* renamed from: b */
    public int f17273b = 0;

    /* renamed from: c */
    public final ScaleGestureDetector f17274c;

    /* renamed from: d */
    public VelocityTracker f17275d;

    /* renamed from: e */
    public boolean f17276e;

    /* renamed from: f */
    public float f17277f;

    /* renamed from: g */
    public float f17278g;

    /* renamed from: h */
    public final float f17279h;

    /* renamed from: i */
    public final float f17280i;

    /* renamed from: j */
    public OnGestureListener f17281j;

    /* compiled from: CustomGestureDetector.java */
    /* renamed from: e.q.c.e.b$a */
    /* loaded from: classes.dex */
    public class ScaleGestureDetector$OnScaleGestureListenerC4746a implements ScaleGestureDetector.OnScaleGestureListener {
        public ScaleGestureDetector$OnScaleGestureListenerC4746a() {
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
            CustomGestureDetector.this.f17281j.onScale(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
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

    public CustomGestureDetector(Context context, OnGestureListener cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f17280i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f17279h = viewConfiguration.getScaledTouchSlop();
        this.f17281j = cVar;
        this.f17274c = new ScaleGestureDetector(context, new ScaleGestureDetector$OnScaleGestureListenerC4746a());
    }

    /* renamed from: b */
    public final float m4860b(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f17273b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: c */
    public boolean m4859c(MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() > 1) {
                this.f17274c.onTouchEvent(motionEvent);
            }
            return m4858d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: d */
    public final boolean m4858d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f17272a = motionEvent.getPointerId(0);
            this.f17275d = VelocityTracker.obtain();
            VelocityTracker velocityTracker = this.f17275d;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            this.f17277f = m4863a(motionEvent);
            this.f17278g = m4860b(motionEvent);
            this.f17276e = false;
        } else if (action == 1) {
            this.f17272a = -1;
            if (this.f17276e && this.f17275d != null) {
                this.f17277f = m4863a(motionEvent);
                this.f17278g = m4860b(motionEvent);
                this.f17275d.addMovement(motionEvent);
                this.f17275d.computeCurrentVelocity(1000);
                float xVelocity = this.f17275d.getXVelocity();
                float yVelocity = this.f17275d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f17280i) {
                    this.f17281j.onFling(this.f17277f, this.f17278g, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker2 = this.f17275d;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f17275d = null;
            }
        } else if (action == 2) {
            float a = m4863a(motionEvent);
            float b = m4860b(motionEvent);
            float f = a - this.f17277f;
            float f2 = b - this.f17278g;
            if (!this.f17276e) {
                this.f17276e = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f17279h);
            }
            if (this.f17276e) {
                this.f17281j.onDrag(f, f2);
                this.f17277f = a;
                this.f17278g = b;
                VelocityTracker velocityTracker3 = this.f17275d;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f17272a = -1;
            VelocityTracker velocityTracker4 = this.f17275d;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.f17275d = null;
            }
        } else if (action == 6) {
            int a2 = C4753l.m4792a(motionEvent.getAction());
            if (motionEvent.getPointerId(a2) == this.f17272a) {
                int i = a2 == 0 ? 1 : 0;
                this.f17272a = motionEvent.getPointerId(i);
                this.f17277f = motionEvent.getX(i);
                this.f17278g = motionEvent.getY(i);
            }
        }
        int i2 = this.f17272a;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f17273b = motionEvent.findPointerIndex(i2);
        return true;
    }

    /* renamed from: a */
    public final float m4863a(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f17273b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: b */
    public boolean m4861b() {
        return this.f17274c.isInProgress();
    }

    /* renamed from: a */
    public boolean m4864a() {
        return this.f17276e;
    }
}
