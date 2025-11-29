package c.d.a.a.j;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* compiled from: MotionVelocityUtil.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private VelocityTracker f2778a;

    /* renamed from: b  reason: collision with root package name */
    private int f2779b;

    /* renamed from: c  reason: collision with root package name */
    private int f2780c;

    public d(Context context) {
        this.f2779b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.f2780c = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
    }

    public void a(MotionEvent motionEvent) {
        if (this.f2778a == null) {
            this.f2778a = VelocityTracker.obtain();
        }
        this.f2778a.addMovement(motionEvent);
    }

    public int b() {
        int i = this.f2780c;
        if (i < 1000) {
            return 1000;
        }
        return i;
    }

    public float c() {
        return this.f2778a.getXVelocity();
    }

    public float d() {
        return this.f2778a.getYVelocity();
    }

    public void e() {
        VelocityTracker velocityTracker = this.f2778a;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f2778a.recycle();
            this.f2778a = null;
        }
    }

    public void a() {
        this.f2778a.computeCurrentVelocity(1000, this.f2779b);
    }
}
