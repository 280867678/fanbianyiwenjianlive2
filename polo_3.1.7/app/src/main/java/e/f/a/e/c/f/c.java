package e.f.a.e.c.f;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: MotionVelocityUtil.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public VelocityTracker f8759a;

    /* renamed from: b  reason: collision with root package name */
    public int f8760b;

    /* renamed from: c  reason: collision with root package name */
    public int f8761c;

    public c(Context context) {
        this.f8760b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.f8761c = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
    }

    public void a(MotionEvent motionEvent) {
        if (this.f8759a == null) {
            this.f8759a = VelocityTracker.obtain();
        }
        this.f8759a.addMovement(motionEvent);
    }

    public int b() {
        int i2 = this.f8761c;
        if (i2 < 1000) {
            return 1000;
        }
        return i2;
    }

    public float c() {
        return this.f8759a.getXVelocity();
    }

    public float d() {
        return this.f8759a.getYVelocity();
    }

    public void e() {
        VelocityTracker velocityTracker = this.f8759a;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f8759a.recycle();
            this.f8759a = null;
        }
    }

    public void a() {
        this.f8759a.computeCurrentVelocity(1000, this.f8760b);
    }
}
