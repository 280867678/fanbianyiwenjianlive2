package com.yalantis.ucrop.p391n;

import android.view.MotionEvent;

/* renamed from: com.yalantis.ucrop.n.h */
/* loaded from: classes2.dex */
public class C6841h {

    /* renamed from: a */
    private float f25676a;

    /* renamed from: b */
    private float f25677b;

    /* renamed from: c */
    private float f25678c;

    /* renamed from: d */
    private float f25679d;

    /* renamed from: e */
    private int f25680e = -1;

    /* renamed from: f */
    private int f25681f = -1;

    /* renamed from: g */
    private float f25682g;

    /* renamed from: h */
    private boolean f25683h;

    /* renamed from: i */
    private AbstractC6842a f25684i;

    /* renamed from: com.yalantis.ucrop.n.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6842a {
        /* renamed from: a */
        boolean mo24410a(C6841h c6841h);
    }

    /* renamed from: com.yalantis.ucrop.n.h$b */
    /* loaded from: classes2.dex */
    public static class C6843b implements AbstractC6842a {
    }

    public C6841h(AbstractC6842a abstractC6842a) {
        this.f25684i = abstractC6842a;
    }

    /* renamed from: a */
    private float m29702a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return m29703b((float) Math.toDegrees((float) Math.atan2(f2 - f4, f - f3)), (float) Math.toDegrees((float) Math.atan2(f6 - f8, f5 - f7)));
    }

    /* renamed from: b */
    private float m29703b(float f, float f2) {
        float f3;
        float f4 = (f2 % 360.0f) - (f % 360.0f);
        this.f25682g = f4;
        if (f4 >= -180.0f) {
            if (f4 > 180.0f) {
                f3 = f4 - 360.0f;
            }
            return this.f25682g;
        }
        f3 = f4 + 360.0f;
        this.f25682g = f3;
        return this.f25682g;
    }

    /* renamed from: c */
    public float mo24408c() {
        return this.f25682g;
    }

    /* renamed from: d */
    public boolean mo24409d(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f25680e = -1;
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    this.f25676a = motionEvent.getX();
                    this.f25677b = motionEvent.getY();
                    this.f25681f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                } else if (actionMasked == 6) {
                    this.f25681f = -1;
                }
            } else if (this.f25680e != -1 && this.f25681f != -1 && motionEvent.getPointerCount() > this.f25681f) {
                float x = motionEvent.getX(this.f25680e);
                float y = motionEvent.getY(this.f25680e);
                float x2 = motionEvent.getX(this.f25681f);
                float y2 = motionEvent.getY(this.f25681f);
                if (this.f25683h) {
                    this.f25682g = 0.0f;
                    this.f25683h = false;
                } else {
                    m29702a(this.f25676a, this.f25677b, this.f25678c, this.f25679d, x2, y2, x, y);
                }
                AbstractC6842a abstractC6842a = this.f25684i;
                if (abstractC6842a != null) {
                    abstractC6842a.mo24410a(this);
                }
                this.f25676a = x2;
                this.f25677b = y2;
                this.f25678c = x;
                this.f25679d = y;
            }
            return true;
        }
        this.f25678c = motionEvent.getX();
        this.f25679d = motionEvent.getY();
        this.f25680e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
        this.f25682g = 0.0f;
        this.f25683h = true;
        return true;
    }
}
