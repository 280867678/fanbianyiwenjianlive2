package e.q.c.e;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: CustomGestureDetector.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public int f11562a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f11563b = 0;

    /* renamed from: c  reason: collision with root package name */
    public final ScaleGestureDetector f11564c;

    /* renamed from: d  reason: collision with root package name */
    public VelocityTracker f11565d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f11566e;

    /* renamed from: f  reason: collision with root package name */
    public float f11567f;

    /* renamed from: g  reason: collision with root package name */
    public float f11568g;

    /* renamed from: h  reason: collision with root package name */
    public final float f11569h;

    /* renamed from: i  reason: collision with root package name */
    public final float f11570i;
    public c j;

    /* compiled from: CustomGestureDetector.java */
    /* loaded from: classes.dex */
    public class a implements ScaleGestureDetector.OnScaleGestureListener {
        public a() {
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
            b.this.j.onScale(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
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

    public b(Context context, c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f11570i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f11569h = viewConfiguration.getScaledTouchSlop();
        this.j = cVar;
        this.f11564c = new ScaleGestureDetector(context, new a());
    }

    public final float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f11563b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public boolean c(MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() > 1) {
                this.f11564c.onTouchEvent(motionEvent);
            }
            return d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    public final boolean d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f11562a = motionEvent.getPointerId(0);
            this.f11565d = VelocityTracker.obtain();
            VelocityTracker velocityTracker = this.f11565d;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            this.f11567f = a(motionEvent);
            this.f11568g = b(motionEvent);
            this.f11566e = false;
        } else if (action == 1) {
            this.f11562a = -1;
            if (this.f11566e && this.f11565d != null) {
                this.f11567f = a(motionEvent);
                this.f11568g = b(motionEvent);
                this.f11565d.addMovement(motionEvent);
                this.f11565d.computeCurrentVelocity(1000);
                float xVelocity = this.f11565d.getXVelocity();
                float yVelocity = this.f11565d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f11570i) {
                    this.j.onFling(this.f11567f, this.f11568g, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker2 = this.f11565d;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f11565d = null;
            }
        } else if (action == 2) {
            float a2 = a(motionEvent);
            float b2 = b(motionEvent);
            float f2 = a2 - this.f11567f;
            float f3 = b2 - this.f11568g;
            if (!this.f11566e) {
                this.f11566e = Math.sqrt((double) ((f2 * f2) + (f3 * f3))) >= ((double) this.f11569h);
            }
            if (this.f11566e) {
                this.j.onDrag(f2, f3);
                this.f11567f = a2;
                this.f11568g = b2;
                VelocityTracker velocityTracker3 = this.f11565d;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f11562a = -1;
            VelocityTracker velocityTracker4 = this.f11565d;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.f11565d = null;
            }
        } else if (action == 6) {
            int a3 = l.a(motionEvent.getAction());
            if (motionEvent.getPointerId(a3) == this.f11562a) {
                int i2 = a3 == 0 ? 1 : 0;
                this.f11562a = motionEvent.getPointerId(i2);
                this.f11567f = motionEvent.getX(i2);
                this.f11568g = motionEvent.getY(i2);
            }
        }
        int i3 = this.f11562a;
        if (i3 == -1) {
            i3 = 0;
        }
        this.f11563b = motionEvent.findPointerIndex(i3);
        return true;
    }

    public final float a(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f11563b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    public boolean b() {
        return this.f11564c.isInProgress();
    }

    public boolean a() {
        return this.f11566e;
    }
}
