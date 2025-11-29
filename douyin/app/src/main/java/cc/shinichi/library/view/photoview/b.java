package cc.shinichi.library.view.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CustomGestureDetector.java */
/* loaded from: classes.dex */
public class b {
    private static final int k = -1;

    /* renamed from: a  reason: collision with root package name */
    private final ScaleGestureDetector f2890a;

    /* renamed from: b  reason: collision with root package name */
    private final float f2891b;

    /* renamed from: c  reason: collision with root package name */
    private final float f2892c;

    /* renamed from: d  reason: collision with root package name */
    private int f2893d = -1;
    private int e = 0;
    private VelocityTracker f;
    private boolean g;
    private float h;
    private float i;
    private c j;

    /* compiled from: CustomGestureDetector.java */
    /* loaded from: classes.dex */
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
        this.f2892c = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2891b = viewConfiguration.getScaledTouchSlop();
        this.j = cVar;
        this.f2890a = new ScaleGestureDetector(context, new a());
    }

    private float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.e);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    private float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.e);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    private boolean d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f2893d = motionEvent.getPointerId(0);
            this.f = VelocityTracker.obtain();
            VelocityTracker velocityTracker = this.f;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            this.h = b(motionEvent);
            this.i = c(motionEvent);
            this.g = false;
        } else if (action == 1) {
            this.f2893d = -1;
            if (this.g && this.f != null) {
                this.h = b(motionEvent);
                this.i = c(motionEvent);
                this.f.addMovement(motionEvent);
                this.f.computeCurrentVelocity(1000);
                float xVelocity = this.f.getXVelocity();
                float yVelocity = this.f.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f2892c) {
                    this.j.a(this.h, this.i, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker2 = this.f;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f = null;
            }
        } else if (action == 2) {
            float b2 = b(motionEvent);
            float c2 = c(motionEvent);
            float f = b2 - this.h;
            float f2 = c2 - this.i;
            if (!this.g) {
                this.g = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f2891b);
            }
            if (this.g) {
                this.j.a(f, f2);
                this.h = b2;
                this.i = c2;
                VelocityTracker velocityTracker3 = this.f;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f2893d = -1;
            VelocityTracker velocityTracker4 = this.f;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.f = null;
            }
        } else if (action == 6) {
            int a2 = l.a(motionEvent.getAction());
            if (motionEvent.getPointerId(a2) == this.f2893d) {
                int i = a2 == 0 ? 1 : 0;
                this.f2893d = motionEvent.getPointerId(i);
                this.h = motionEvent.getX(i);
                this.i = motionEvent.getY(i);
            }
        }
        int i2 = this.f2893d;
        if (i2 == -1) {
            i2 = 0;
        }
        this.e = motionEvent.findPointerIndex(i2);
        return true;
    }

    public boolean a() {
        return this.g;
    }

    public boolean a(MotionEvent motionEvent) {
        try {
            this.f2890a.onTouchEvent(motionEvent);
            return d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    public boolean b() {
        return this.f2890a.isInProgress();
    }
}
