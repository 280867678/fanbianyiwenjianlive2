package com.yalantis.ucrop.p390n;

import android.view.MotionEvent;

/* renamed from: com.yalantis.ucrop.n.h */
/* loaded from: classes2.dex */
public class C6868h {

    /* renamed from: a */
    private float f28525a;

    /* renamed from: b */
    private float f28526b;

    /* renamed from: c */
    private float f28527c;

    /* renamed from: d */
    private float f28528d;

    /* renamed from: e */
    private int f28529e = -1;

    /* renamed from: f */
    private int f28530f = -1;

    /* renamed from: g */
    private float f28531g;

    /* renamed from: h */
    private boolean f28532h;

    /* renamed from: i */
    private AbstractC6869a f28533i;

    /* renamed from: com.yalantis.ucrop.n.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6869a {
        /* renamed from: a */
        boolean mo2618a(C6868h c6868h);
    }

    /* renamed from: com.yalantis.ucrop.n.h$b */
    /* loaded from: classes2.dex */
    public static class C6870b implements AbstractC6869a {
    }

    public C6868h(AbstractC6869a abstractC6869a) {
        this.f28533i = abstractC6869a;
    }

    /* renamed from: a */
    private float m2643a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return m2642b((float) Math.toDegrees((float) Math.atan2(f2 - f4, f - f3)), (float) Math.toDegrees((float) Math.atan2(f6 - f8, f5 - f7)));
    }

    /* renamed from: b */
    private float m2642b(float f, float f2) {
        float f3;
        float f4 = (f2 % 360.0f) - (f % 360.0f);
        this.f28531g = f4;
        if (f4 >= -180.0f) {
            if (f4 > 180.0f) {
                f3 = f4 - 360.0f;
            }
            return this.f28531g;
        }
        f3 = f4 + 360.0f;
        this.f28531g = f3;
        return this.f28531g;
    }

    /* renamed from: c */
    public float m2641c() {
        return this.f28531g;
    }

    /* renamed from: d */
    public boolean m2640d(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f28529e = -1;
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    this.f28525a = motionEvent.getX();
                    this.f28526b = motionEvent.getY();
                    this.f28530f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                } else if (actionMasked == 6) {
                    this.f28530f = -1;
                }
            } else if (this.f28529e != -1 && this.f28530f != -1 && motionEvent.getPointerCount() > this.f28530f) {
                float x = motionEvent.getX(this.f28529e);
                float y = motionEvent.getY(this.f28529e);
                float x2 = motionEvent.getX(this.f28530f);
                float y2 = motionEvent.getY(this.f28530f);
                if (this.f28532h) {
                    this.f28531g = 0.0f;
                    this.f28532h = false;
                } else {
                    m2643a(this.f28525a, this.f28526b, this.f28527c, this.f28528d, x2, y2, x, y);
                }
                AbstractC6869a abstractC6869a = this.f28533i;
                if (abstractC6869a != null) {
                    abstractC6869a.mo2618a(this);
                }
                this.f28525a = x2;
                this.f28526b = y2;
                this.f28527c = x;
                this.f28528d = y;
            }
            return true;
        }
        this.f28527c = motionEvent.getX();
        this.f28528d = motionEvent.getY();
        this.f28529e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
        this.f28531g = 0.0f;
        this.f28532h = true;
        return true;
    }
}
