package uk.co.senab.photoview.f;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: CupcakeGestureDetector.java */
/* loaded from: classes2.dex */
public class a implements d {
    private static final String h = "CupcakeGestureDetector";

    /* renamed from: a  reason: collision with root package name */
    protected g f10739a;

    /* renamed from: b  reason: collision with root package name */
    float f10740b;

    /* renamed from: c  reason: collision with root package name */
    float f10741c;

    /* renamed from: d  reason: collision with root package name */
    final float f10742d;
    final float e;
    private VelocityTracker f;
    private boolean g;

    public a(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10742d = viewConfiguration.getScaledTouchSlop();
    }

    @Override // uk.co.senab.photoview.f.d
    public void a(g gVar) {
        this.f10739a = gVar;
    }

    float b(MotionEvent motionEvent) {
        return motionEvent.getX();
    }

    @Override // uk.co.senab.photoview.f.d
    public boolean b() {
        return false;
    }

    float c(MotionEvent motionEvent) {
        return motionEvent.getY();
    }

    @Override // uk.co.senab.photoview.f.d
    public boolean a() {
        return this.g;
    }

    @Override // uk.co.senab.photoview.f.d
    public boolean a(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f = VelocityTracker.obtain();
            VelocityTracker velocityTracker2 = this.f;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            } else {
                uk.co.senab.photoview.g.a.a().e(h, "Velocity tracker is null");
            }
            this.f10740b = b(motionEvent);
            this.f10741c = c(motionEvent);
            this.g = false;
        } else if (action == 1) {
            if (this.g && this.f != null) {
                this.f10740b = b(motionEvent);
                this.f10741c = c(motionEvent);
                this.f.addMovement(motionEvent);
                this.f.computeCurrentVelocity(1000);
                float xVelocity = this.f.getXVelocity();
                float yVelocity = this.f.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.e) {
                    this.f10739a.a(this.f10740b, this.f10741c, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker3 = this.f;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f = null;
            }
        } else if (action == 2) {
            float b2 = b(motionEvent);
            float c2 = c(motionEvent);
            float f = b2 - this.f10740b;
            float f2 = c2 - this.f10741c;
            if (!this.g) {
                if (Math.sqrt((f * f) + (f2 * f2)) >= this.f10742d) {
                    z = true;
                }
                this.g = z;
            }
            if (this.g) {
                this.f10739a.a(f, f2);
                this.f10740b = b2;
                this.f10741c = c2;
                VelocityTracker velocityTracker4 = this.f;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
            }
        } else if (action == 3 && (velocityTracker = this.f) != null) {
            velocityTracker.recycle();
            this.f = null;
        }
        return true;
    }
}
