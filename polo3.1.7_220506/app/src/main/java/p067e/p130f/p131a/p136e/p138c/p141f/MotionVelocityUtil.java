package p067e.p130f.p131a.p136e.p138c.p141f;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* renamed from: e.f.a.e.c.f.c */
/* loaded from: classes.dex */
public class MotionVelocityUtil {

    /* renamed from: a */
    public VelocityTracker f13238a;

    /* renamed from: b */
    public int f13239b;

    /* renamed from: c */
    public int f13240c;

    public MotionVelocityUtil(Context context) {
        this.f13239b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.f13240c = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
    }

    /* renamed from: a */
    public void m9024a(MotionEvent motionEvent) {
        if (this.f13238a == null) {
            this.f13238a = VelocityTracker.obtain();
        }
        this.f13238a.addMovement(motionEvent);
    }

    /* renamed from: b */
    public int m9023b() {
        int i = this.f13240c;
        if (i < 1000) {
            return 1000;
        }
        return i;
    }

    /* renamed from: c */
    public float m9022c() {
        return this.f13238a.getXVelocity();
    }

    /* renamed from: d */
    public float m9021d() {
        return this.f13238a.getYVelocity();
    }

    /* renamed from: e */
    public void m9020e() {
        VelocityTracker velocityTracker = this.f13238a;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f13238a.recycle();
            this.f13238a = null;
        }
    }

    /* renamed from: a */
    public void m9025a() {
        this.f13238a.computeCurrentVelocity(1000, this.f13239b);
    }
}
