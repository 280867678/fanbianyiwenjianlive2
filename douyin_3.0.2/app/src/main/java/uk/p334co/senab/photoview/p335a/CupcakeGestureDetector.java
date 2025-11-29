package uk.p334co.senab.photoview.p335a;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import uk.p334co.senab.photoview.p336b.LogManager;

/* renamed from: uk.co.senab.photoview.a.a */
/* loaded from: classes2.dex */
public class CupcakeGestureDetector implements GestureDetector {

    /* renamed from: f */
    private static final String f34554f = "CupcakeGestureDetector";

    /* renamed from: a */
    protected AbstractC6616g f34555a;

    /* renamed from: b */
    float f34556b;

    /* renamed from: c */
    float f34557c;

    /* renamed from: d */
    final float f34558d;

    /* renamed from: e */
    final float f34559e;

    /* renamed from: g */
    private VelocityTracker f34560g;

    /* renamed from: h */
    private boolean f34561h;

    @Override // uk.p334co.senab.photoview.p335a.GestureDetector
    /* renamed from: a */
    public boolean mo100a() {
        return false;
    }

    @Override // uk.p334co.senab.photoview.p335a.GestureDetector
    /* renamed from: a */
    public void mo99a(AbstractC6616g gVar) {
        this.f34555a = gVar;
    }

    public CupcakeGestureDetector(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f34559e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f34558d = viewConfiguration.getScaledTouchSlop();
    }

    /* renamed from: a */
    float mo102a(MotionEvent motionEvent) {
        return motionEvent.getX();
    }

    /* renamed from: b */
    float mo101b(MotionEvent motionEvent) {
        return motionEvent.getY();
    }

    @Override // uk.p334co.senab.photoview.p335a.GestureDetector
    /* renamed from: b */
    public boolean mo98b() {
        return this.f34561h;
    }

    @Override // uk.p334co.senab.photoview.p335a.GestureDetector
    /* renamed from: c */
    public boolean mo97c(MotionEvent motionEvent) {
        boolean z = false;
        switch (motionEvent.getAction()) {
            case 0:
                this.f34560g = VelocityTracker.obtain();
                VelocityTracker velocityTracker = this.f34560g;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                } else {
                    LogManager.m84a().mo78c(f34554f, "Velocity tracker is null");
                }
                this.f34556b = mo102a(motionEvent);
                this.f34557c = mo101b(motionEvent);
                this.f34561h = false;
                break;
            case 1:
                if (this.f34561h && this.f34560g != null) {
                    this.f34556b = mo102a(motionEvent);
                    this.f34557c = mo101b(motionEvent);
                    this.f34560g.addMovement(motionEvent);
                    this.f34560g.computeCurrentVelocity(1000);
                    float xVelocity = this.f34560g.getXVelocity();
                    float yVelocity = this.f34560g.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f34559e) {
                        this.f34555a.mo60a(this.f34556b, this.f34557c, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker2 = this.f34560g;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f34560g = null;
                    break;
                }
                break;
            case 2:
                float a = mo102a(motionEvent);
                float b = mo101b(motionEvent);
                float f = a - this.f34556b;
                float f2 = b - this.f34557c;
                if (!this.f34561h) {
                    if (Math.sqrt((f * f) + (f2 * f2)) >= this.f34558d) {
                        z = true;
                    }
                    this.f34561h = z;
                }
                if (this.f34561h) {
                    this.f34555a.mo62a(f, f2);
                    this.f34556b = a;
                    this.f34557c = b;
                    VelocityTracker velocityTracker3 = this.f34560g;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                        break;
                    }
                }
                break;
            case 3:
                VelocityTracker velocityTracker4 = this.f34560g;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.f34560g = null;
                    break;
                }
                break;
        }
        return true;
    }
}
