package uk.p611co.senab.photoview.p612a;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import uk.p611co.senab.photoview.p613b.C22258a;

/* renamed from: uk.co.senab.photoview.a.a */
/* loaded from: classes.dex */
public class C22250a implements AbstractC22254d {

    /* renamed from: f */
    private static final String f67731f = "CupcakeGestureDetector";

    /* renamed from: a */
    protected AbstractC22255e f67732a;

    /* renamed from: b */
    float f67733b;

    /* renamed from: c */
    float f67734c;

    /* renamed from: d */
    final float f67735d;

    /* renamed from: e */
    final float f67736e;

    /* renamed from: g */
    private VelocityTracker f67737g;

    /* renamed from: h */
    private boolean f67738h;

    @Override // uk.p611co.senab.photoview.p612a.AbstractC22254d
    /* renamed from: a */
    public boolean mo148a() {
        return false;
    }

    @Override // uk.p611co.senab.photoview.p612a.AbstractC22254d
    public void setOnGestureListener(AbstractC22255e eVar) {
        this.f67732a = eVar;
    }

    public C22250a(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f67736e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f67735d = viewConfiguration.getScaledTouchSlop();
    }

    /* renamed from: a */
    float mo150a(MotionEvent motionEvent) {
        return motionEvent.getX();
    }

    /* renamed from: b */
    float mo149b(MotionEvent motionEvent) {
        return motionEvent.getY();
    }

    @Override // uk.p611co.senab.photoview.p612a.AbstractC22254d
    /* renamed from: b */
    public boolean mo147b() {
        return this.f67738h;
    }

    @Override // uk.p611co.senab.photoview.p612a.AbstractC22254d
    /* renamed from: c */
    public boolean mo146c(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f67737g = VelocityTracker.obtain();
            VelocityTracker velocityTracker2 = this.f67737g;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            } else {
                C22258a.m139a().mo133c(f67731f, "Velocity tracker is null");
            }
            this.f67733b = mo150a(motionEvent);
            this.f67734c = mo149b(motionEvent);
            this.f67738h = false;
        } else if (action == 1) {
            if (this.f67738h && this.f67737g != null) {
                this.f67733b = mo150a(motionEvent);
                this.f67734c = mo149b(motionEvent);
                this.f67737g.addMovement(motionEvent);
                this.f67737g.computeCurrentVelocity(1000);
                float xVelocity = this.f67737g.getXVelocity();
                float yVelocity = this.f67737g.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f67736e) {
                    this.f67732a.mo115a(this.f67733b, this.f67734c, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker3 = this.f67737g;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f67737g = null;
            }
        } else if (action == 2) {
            float a = mo150a(motionEvent);
            float b = mo149b(motionEvent);
            float f = a - this.f67733b;
            float f2 = b - this.f67734c;
            if (!this.f67738h) {
                if (Math.sqrt((f * f) + (f2 * f2)) >= this.f67735d) {
                    z = true;
                }
                this.f67738h = z;
            }
            if (this.f67738h) {
                this.f67732a.mo117a(f, f2);
                this.f67733b = a;
                this.f67734c = b;
                VelocityTracker velocityTracker4 = this.f67737g;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
            }
        } else if (action == 3 && (velocityTracker = this.f67737g) != null) {
            velocityTracker.recycle();
            this.f67737g = null;
        }
        return true;
    }
}
