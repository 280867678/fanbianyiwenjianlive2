package cc.shinichi.library.view.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cc.shinichi.library.view.photoview.b */
/* loaded from: classes2.dex */
public class C1088b {

    /* renamed from: a */
    private static final int f3330a = -1;

    /* renamed from: b */
    private final ScaleGestureDetector f3331b;

    /* renamed from: c */
    private final float f3332c;

    /* renamed from: d */
    private final float f3333d;

    /* renamed from: e */
    private int f3334e = -1;

    /* renamed from: f */
    private int f3335f = 0;

    /* renamed from: g */
    private VelocityTracker f3336g;

    /* renamed from: h */
    private boolean f3337h;

    /* renamed from: i */
    private float f3338i;

    /* renamed from: j */
    private float f3339j;

    /* renamed from: k */
    private AbstractC1090c f3340k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1088b(Context context, AbstractC1090c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3333d = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3332c = viewConfiguration.getScaledTouchSlop();
        this.f3340k = cVar;
        this.f3331b = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: cc.shinichi.library.view.photoview.b.1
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
                C1088b.this.f3340k.mo69675a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    /* renamed from: b */
    private float m69751b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f3335f);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m69750c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f3335f);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: a */
    public boolean m69755a() {
        return this.f3331b.isInProgress();
    }

    /* renamed from: b */
    public boolean m69752b() {
        return this.f3337h;
    }

    /* renamed from: a */
    public boolean m69754a(MotionEvent motionEvent) {
        try {
            this.f3331b.onTouchEvent(motionEvent);
            return m69749d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: d */
    private boolean m69749d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f3334e = motionEvent.getPointerId(0);
            this.f3336g = VelocityTracker.obtain();
            VelocityTracker velocityTracker = this.f3336g;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            this.f3338i = m69751b(motionEvent);
            this.f3339j = m69750c(motionEvent);
            this.f3337h = false;
        } else if (action == 1) {
            this.f3334e = -1;
            if (this.f3337h && this.f3336g != null) {
                this.f3338i = m69751b(motionEvent);
                this.f3339j = m69750c(motionEvent);
                this.f3336g.addMovement(motionEvent);
                this.f3336g.computeCurrentVelocity(1000);
                float xVelocity = this.f3336g.getXVelocity();
                float yVelocity = this.f3336g.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f3333d) {
                    this.f3340k.mo69674a(this.f3338i, this.f3339j, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker2 = this.f3336g;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f3336g = null;
            }
        } else if (action == 2) {
            float b = m69751b(motionEvent);
            float c = m69750c(motionEvent);
            float f = b - this.f3338i;
            float f2 = c - this.f3339j;
            if (!this.f3337h) {
                this.f3337h = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f3332c);
            }
            if (this.f3337h) {
                this.f3340k.mo69676a(f, f2);
                this.f3338i = b;
                this.f3339j = c;
                VelocityTracker velocityTracker3 = this.f3336g;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f3334e = -1;
            VelocityTracker velocityTracker4 = this.f3336g;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.f3336g = null;
            }
        } else if (action == 6) {
            int a = C1105l.m69669a(motionEvent.getAction());
            if (motionEvent.getPointerId(a) == this.f3334e) {
                int i = a == 0 ? 1 : 0;
                this.f3334e = motionEvent.getPointerId(i);
                this.f3338i = motionEvent.getX(i);
                this.f3339j = motionEvent.getY(i);
            }
        }
        int i2 = this.f3334e;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f3335f = motionEvent.findPointerIndex(i2);
        return true;
    }
}
