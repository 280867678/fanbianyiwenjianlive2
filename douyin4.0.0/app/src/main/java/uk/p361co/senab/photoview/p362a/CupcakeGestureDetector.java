package uk.p361co.senab.photoview.p362a;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import uk.p361co.senab.photoview.p363b.LogManager;

/* renamed from: uk.co.senab.photoview.a.a */
/* loaded from: classes2.dex */
public class CupcakeGestureDetector implements GestureDetector {

    /* renamed from: f */
    private static final String f38072f = "CupcakeGestureDetector";

    /* renamed from: a */
    protected AbstractC7684g f38073a;

    /* renamed from: b */
    float f38074b;

    /* renamed from: c */
    float f38075c;

    /* renamed from: d */
    final float f38076d;

    /* renamed from: e */
    final float f38077e;

    /* renamed from: g */
    private VelocityTracker f38078g;

    /* renamed from: h */
    private boolean f38079h;

    @Override // uk.p361co.senab.photoview.p362a.GestureDetector
    /* renamed from: a */
    public boolean mo100a() {
        return false;
    }

    @Override // uk.p361co.senab.photoview.p362a.GestureDetector
    /* renamed from: a */
    public void mo99a(AbstractC7684g gVar) {
        this.f38073a = gVar;
    }

    public CupcakeGestureDetector(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f38077e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f38076d = viewConfiguration.getScaledTouchSlop();
    }

    /* renamed from: a */
    float mo102a(MotionEvent motionEvent) {
        return motionEvent.getX();
    }

    /* renamed from: b */
    float mo101b(MotionEvent motionEvent) {
        return motionEvent.getY();
    }

    @Override // uk.p361co.senab.photoview.p362a.GestureDetector
    /* renamed from: b */
    public boolean mo98b() {
        return this.f38079h;
    }

    @Override // uk.p361co.senab.photoview.p362a.GestureDetector
    /* renamed from: c */
    public boolean mo97c(MotionEvent motionEvent) {
        boolean z = false;
        switch (motionEvent.getAction()) {
            case 0:
                this.f38078g = VelocityTracker.obtain();
                VelocityTracker velocityTracker = this.f38078g;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                } else {
                    LogManager.m84a().mo78c(f38072f, "Velocity tracker is null");
                }
                this.f38074b = mo102a(motionEvent);
                this.f38075c = mo101b(motionEvent);
                this.f38079h = false;
                break;
            case 1:
                if (this.f38079h && this.f38078g != null) {
                    this.f38074b = mo102a(motionEvent);
                    this.f38075c = mo101b(motionEvent);
                    this.f38078g.addMovement(motionEvent);
                    this.f38078g.computeCurrentVelocity(1000);
                    float xVelocity = this.f38078g.getXVelocity();
                    float yVelocity = this.f38078g.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f38077e) {
                        this.f38073a.mo60a(this.f38074b, this.f38075c, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker2 = this.f38078g;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f38078g = null;
                    break;
                }
                break;
            case 2:
                float a = mo102a(motionEvent);
                float b = mo101b(motionEvent);
                float f = a - this.f38074b;
                float f2 = b - this.f38075c;
                if (!this.f38079h) {
                    if (Math.sqrt((f * f) + (f2 * f2)) >= this.f38076d) {
                        z = true;
                    }
                    this.f38079h = z;
                }
                if (this.f38079h) {
                    this.f38073a.mo62a(f, f2);
                    this.f38074b = a;
                    this.f38075c = b;
                    VelocityTracker velocityTracker3 = this.f38078g;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                        break;
                    }
                }
                break;
            case 3:
                VelocityTracker velocityTracker4 = this.f38078g;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.f38078g = null;
                    break;
                }
                break;
        }
        return true;
    }
}
