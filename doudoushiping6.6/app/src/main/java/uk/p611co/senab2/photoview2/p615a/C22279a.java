package uk.p611co.senab2.photoview2.p615a;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import uk.p611co.senab2.photoview2.p616b.C22287a;

/* renamed from: uk.co.senab2.photoview2.a.a */
/* loaded from: classes.dex */
public class C22279a implements AbstractC22283d {

    /* renamed from: f */
    private static final String f67806f = "CupcakeGestureDetector";

    /* renamed from: a */
    protected AbstractC22284e f67807a;

    /* renamed from: b */
    float f67808b;

    /* renamed from: c */
    float f67809c;

    /* renamed from: d */
    final float f67810d;

    /* renamed from: e */
    final float f67811e;

    /* renamed from: g */
    private VelocityTracker f67812g;

    /* renamed from: h */
    private boolean f67813h;

    @Override // uk.p611co.senab2.photoview2.p615a.AbstractC22283d
    /* renamed from: a */
    public boolean mo70a() {
        return false;
    }

    @Override // uk.p611co.senab2.photoview2.p615a.AbstractC22283d
    public void setOnGestureListener(AbstractC22284e eVar) {
        this.f67807a = eVar;
    }

    public C22279a(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f67811e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f67810d = viewConfiguration.getScaledTouchSlop();
    }

    /* renamed from: a */
    float mo72a(MotionEvent motionEvent) {
        return motionEvent.getX();
    }

    /* renamed from: b */
    float mo71b(MotionEvent motionEvent) {
        return motionEvent.getY();
    }

    @Override // uk.p611co.senab2.photoview2.p615a.AbstractC22283d
    /* renamed from: b */
    public boolean mo69b() {
        return this.f67813h;
    }

    @Override // uk.p611co.senab2.photoview2.p615a.AbstractC22283d
    /* renamed from: c */
    public boolean mo68c(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f67812g = VelocityTracker.obtain();
            VelocityTracker velocityTracker2 = this.f67812g;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            } else {
                C22287a.m65a().mo59c(f67806f, "Velocity tracker is null");
            }
            this.f67808b = mo72a(motionEvent);
            this.f67809c = mo71b(motionEvent);
            this.f67813h = false;
        } else if (action == 1) {
            if (this.f67813h && this.f67812g != null) {
                this.f67808b = mo72a(motionEvent);
                this.f67809c = mo71b(motionEvent);
                this.f67812g.addMovement(motionEvent);
                this.f67812g.computeCurrentVelocity(1000);
                float xVelocity = this.f67812g.getXVelocity();
                float yVelocity = this.f67812g.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f67811e) {
                    this.f67807a.mo42a(this.f67808b, this.f67809c, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker3 = this.f67812g;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f67812g = null;
            }
        } else if (action == 2) {
            float a = mo72a(motionEvent);
            float b = mo71b(motionEvent);
            float f = a - this.f67808b;
            float f2 = b - this.f67809c;
            if (!this.f67813h) {
                if (Math.sqrt((f * f) + (f2 * f2)) >= this.f67810d) {
                    z = true;
                }
                this.f67813h = z;
            }
            if (this.f67813h) {
                this.f67807a.mo44a(f, f2);
                this.f67808b = a;
                this.f67809c = b;
                VelocityTracker velocityTracker4 = this.f67812g;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
            }
        } else if (action == 3 && (velocityTracker = this.f67812g) != null) {
            velocityTracker.recycle();
            this.f67812g = null;
        }
        return true;
    }
}
