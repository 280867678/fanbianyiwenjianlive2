package cc.shinichi.library.view.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cc.shinichi.library.view.photoview.b */
/* loaded from: classes.dex */
public class CustomGestureDetector {

    /* renamed from: a */
    private static final int f8898a = -1;

    /* renamed from: b */
    private final ScaleGestureDetector f8899b;

    /* renamed from: c */
    private final float f8900c;

    /* renamed from: d */
    private final float f8901d;

    /* renamed from: e */
    private int f8902e = -1;

    /* renamed from: f */
    private int f8903f = 0;

    /* renamed from: g */
    private VelocityTracker f8904g;

    /* renamed from: h */
    private boolean f8905h;

    /* renamed from: i */
    private float f8906i;

    /* renamed from: j */
    private float f8907j;

    /* renamed from: k */
    private OnGestureListener f8908k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CustomGestureDetector(Context context, OnGestureListener cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f8901d = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8900c = viewConfiguration.getScaledTouchSlop();
        this.f8908k = cVar;
        this.f8899b = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: cc.shinichi.library.view.photoview.b.1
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
                CustomGestureDetector.this.f8908k.mo29744a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    /* renamed from: b */
    private float m29830b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f8903f);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m29829c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f8903f);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: a */
    public boolean m29834a() {
        return this.f8899b.isInProgress();
    }

    /* renamed from: b */
    public boolean m29831b() {
        return this.f8905h;
    }

    /* renamed from: a */
    public boolean m29833a(MotionEvent motionEvent) {
        try {
            this.f8899b.onTouchEvent(motionEvent);
            return m29828d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: d */
    private boolean m29828d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 6) {
            switch (action) {
                case 0:
                    this.f8902e = motionEvent.getPointerId(0);
                    this.f8904g = VelocityTracker.obtain();
                    VelocityTracker velocityTracker = this.f8904g;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    this.f8906i = m29830b(motionEvent);
                    this.f8907j = m29829c(motionEvent);
                    this.f8905h = false;
                    break;
                case 1:
                    this.f8902e = -1;
                    if (this.f8905h && this.f8904g != null) {
                        this.f8906i = m29830b(motionEvent);
                        this.f8907j = m29829c(motionEvent);
                        this.f8904g.addMovement(motionEvent);
                        this.f8904g.computeCurrentVelocity(1000);
                        float xVelocity = this.f8904g.getXVelocity();
                        float yVelocity = this.f8904g.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f8901d) {
                            this.f8908k.mo29743a(this.f8906i, this.f8907j, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker2 = this.f8904g;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f8904g = null;
                        break;
                    }
                    break;
                case 2:
                    float b = m29830b(motionEvent);
                    float c = m29829c(motionEvent);
                    float f = b - this.f8906i;
                    float f2 = c - this.f8907j;
                    if (!this.f8905h) {
                        this.f8905h = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f8900c);
                    }
                    if (this.f8905h) {
                        this.f8908k.mo29745a(f, f2);
                        this.f8906i = b;
                        this.f8907j = c;
                        VelocityTracker velocityTracker3 = this.f8904g;
                        if (velocityTracker3 != null) {
                            velocityTracker3.addMovement(motionEvent);
                            break;
                        }
                    }
                    break;
                case 3:
                    this.f8902e = -1;
                    VelocityTracker velocityTracker4 = this.f8904g;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.f8904g = null;
                        break;
                    }
                    break;
            }
        } else {
            int a = Util.m29738a(motionEvent.getAction());
            if (motionEvent.getPointerId(a) == this.f8902e) {
                int i = a == 0 ? 1 : 0;
                this.f8902e = motionEvent.getPointerId(i);
                this.f8906i = motionEvent.getX(i);
                this.f8907j = motionEvent.getY(i);
            }
        }
        int i2 = this.f8902e;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f8903f = motionEvent.findPointerIndex(i2);
        return true;
    }
}
