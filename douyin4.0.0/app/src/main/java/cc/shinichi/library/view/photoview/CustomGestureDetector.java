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
    private static final int f10422a = -1;

    /* renamed from: b */
    private final ScaleGestureDetector f10423b;

    /* renamed from: c */
    private final float f10424c;

    /* renamed from: d */
    private final float f10425d;

    /* renamed from: e */
    private int f10426e = -1;

    /* renamed from: f */
    private int f10427f = 0;

    /* renamed from: g */
    private VelocityTracker f10428g;

    /* renamed from: h */
    private boolean f10429h;

    /* renamed from: i */
    private float f10430i;

    /* renamed from: j */
    private float f10431j;

    /* renamed from: k */
    private OnGestureListener f10432k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CustomGestureDetector(Context context, OnGestureListener cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f10425d = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10424c = viewConfiguration.getScaledTouchSlop();
        this.f10432k = cVar;
        this.f10423b = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: cc.shinichi.library.view.photoview.b.1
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
                CustomGestureDetector.this.f10432k.mo33601a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    /* renamed from: b */
    private float m33687b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f10427f);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: c */
    private float m33686c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f10427f);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: a */
    public boolean m33691a() {
        return this.f10423b.isInProgress();
    }

    /* renamed from: b */
    public boolean m33688b() {
        return this.f10429h;
    }

    /* renamed from: a */
    public boolean m33690a(MotionEvent motionEvent) {
        try {
            this.f10423b.onTouchEvent(motionEvent);
            return m33685d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: d */
    private boolean m33685d(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 6) {
            switch (action) {
                case 0:
                    this.f10426e = motionEvent.getPointerId(0);
                    this.f10428g = VelocityTracker.obtain();
                    VelocityTracker velocityTracker = this.f10428g;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    this.f10430i = m33687b(motionEvent);
                    this.f10431j = m33686c(motionEvent);
                    this.f10429h = false;
                    break;
                case 1:
                    this.f10426e = -1;
                    if (this.f10429h && this.f10428g != null) {
                        this.f10430i = m33687b(motionEvent);
                        this.f10431j = m33686c(motionEvent);
                        this.f10428g.addMovement(motionEvent);
                        this.f10428g.computeCurrentVelocity(1000);
                        float xVelocity = this.f10428g.getXVelocity();
                        float yVelocity = this.f10428g.getYVelocity();
                        if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f10425d) {
                            this.f10432k.mo33600a(this.f10430i, this.f10431j, -xVelocity, -yVelocity);
                        }
                    }
                    VelocityTracker velocityTracker2 = this.f10428g;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f10428g = null;
                        break;
                    }
                    break;
                case 2:
                    float b = m33687b(motionEvent);
                    float c = m33686c(motionEvent);
                    float f = b - this.f10430i;
                    float f2 = c - this.f10431j;
                    if (!this.f10429h) {
                        this.f10429h = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f10424c);
                    }
                    if (this.f10429h) {
                        this.f10432k.mo33602a(f, f2);
                        this.f10430i = b;
                        this.f10431j = c;
                        VelocityTracker velocityTracker3 = this.f10428g;
                        if (velocityTracker3 != null) {
                            velocityTracker3.addMovement(motionEvent);
                            break;
                        }
                    }
                    break;
                case 3:
                    this.f10426e = -1;
                    VelocityTracker velocityTracker4 = this.f10428g;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.f10428g = null;
                        break;
                    }
                    break;
            }
        } else {
            int a = Util.m33595a(motionEvent.getAction());
            if (motionEvent.getPointerId(a) == this.f10426e) {
                int i = a == 0 ? 1 : 0;
                this.f10426e = motionEvent.getPointerId(i);
                this.f10430i = motionEvent.getX(i);
                this.f10431j = motionEvent.getY(i);
            }
        }
        int i2 = this.f10426e;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f10427f = motionEvent.findPointerIndex(i2);
        return true;
    }
}
