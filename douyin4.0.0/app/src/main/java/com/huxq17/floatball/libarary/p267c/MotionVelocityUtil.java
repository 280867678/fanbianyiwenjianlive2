package com.huxq17.floatball.libarary.p267c;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* renamed from: com.huxq17.floatball.libarary.c.d */
/* loaded from: classes2.dex */
public class MotionVelocityUtil {

    /* renamed from: a */
    private VelocityTracker f26601a;

    /* renamed from: b */
    private int f26602b;

    /* renamed from: c */
    private int f26603c;

    public MotionVelocityUtil(Context context) {
        this.f26602b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.f26603c = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
    }

    /* renamed from: a */
    public int m14750a() {
        int i = this.f26603c;
        if (i < 1000) {
            return 1000;
        }
        return i;
    }

    /* renamed from: a */
    public void m14749a(MotionEvent motionEvent) {
        if (this.f26601a == null) {
            this.f26601a = VelocityTracker.obtain();
        }
        this.f26601a.addMovement(motionEvent);
    }

    /* renamed from: b */
    public void m14748b() {
        this.f26601a.computeCurrentVelocity(1000, this.f26602b);
    }

    /* renamed from: c */
    public float m14747c() {
        return this.f26601a.getXVelocity();
    }

    /* renamed from: d */
    public float m14746d() {
        return this.f26601a.getYVelocity();
    }

    /* renamed from: e */
    public void m14745e() {
        VelocityTracker velocityTracker = this.f26601a;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f26601a.recycle();
            this.f26601a = null;
        }
    }
}
