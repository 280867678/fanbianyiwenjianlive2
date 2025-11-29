package com.fanchen.imovie.view.photo;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public class RotateGestureDetector {

    /* renamed from: a */
    public OnRotateListener f13164a;

    /* renamed from: b */
    public float f13165b;

    /* renamed from: c */
    public float f13166c;

    /* renamed from: d */
    public float f13167d;

    /* renamed from: e */
    public float f13168e;

    /* renamed from: f */
    public float f13169f;

    /* renamed from: g */
    public float f13170g;

    /* loaded from: classes.dex */
    public interface OnRotateListener {
        /* renamed from: a */
        void mo31354a(float f, float f2, float f3);
    }

    public RotateGestureDetector(OnRotateListener onRotateListener) {
        this.f13164a = onRotateListener;
    }

    /* renamed from: a */
    public final float m31356a(MotionEvent motionEvent) {
        this.f13167d = motionEvent.getX(0);
        this.f13168e = motionEvent.getY(0);
        this.f13169f = motionEvent.getX(1);
        this.f13170g = motionEvent.getY(1);
        return (this.f13170g - this.f13168e) / (this.f13169f - this.f13167d);
    }

    /* renamed from: b */
    public void m31355b(MotionEvent motionEvent) {
        OnRotateListener onRotateListener;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 2) {
            if ((actionMasked == 5 || actionMasked == 6) && motionEvent.getPointerCount() == 2) {
                this.f13165b = m31356a(motionEvent);
            }
        } else if (motionEvent.getPointerCount() > 1) {
            this.f13166c = m31356a(motionEvent);
            double degrees = Math.toDegrees(Math.atan(this.f13166c)) - Math.toDegrees(Math.atan(this.f13165b));
            if (Math.abs(degrees) <= 120.0d && (onRotateListener = this.f13164a) != null) {
                onRotateListener.mo31354a((float) degrees, (this.f13169f + this.f13167d) / 2.0f, (this.f13170g + this.f13168e) / 2.0f);
            }
            this.f13165b = this.f13166c;
        }
    }
}
