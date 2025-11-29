package com.yalantis.ucrop.p395n;

import android.view.MotionEvent;

/* renamed from: com.yalantis.ucrop.n.h */
/* loaded from: classes2.dex */
public class C7210h {

    /* renamed from: a */
    private float f29283a;

    /* renamed from: b */
    private float f29284b;

    /* renamed from: c */
    private float f29285c;

    /* renamed from: d */
    private float f29286d;

    /* renamed from: e */
    private int f29287e = -1;

    /* renamed from: f */
    private int f29288f = -1;

    /* renamed from: g */
    private float f29289g;

    /* renamed from: h */
    private boolean f29290h;

    /* renamed from: i */
    private AbstractC7211a f29291i;

    /* renamed from: com.yalantis.ucrop.n.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7211a {
        /* renamed from: a */
        boolean mo2747a(C7210h c7210h);
    }

    /* renamed from: com.yalantis.ucrop.n.h$b */
    /* loaded from: classes2.dex */
    public static class C7212b implements AbstractC7211a {
    }

    public C7210h(AbstractC7211a abstractC7211a) {
        this.f29291i = abstractC7211a;
    }

    /* renamed from: a */
    private float m2772a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return m2771b((float) Math.toDegrees((float) Math.atan2(f2 - f4, f - f3)), (float) Math.toDegrees((float) Math.atan2(f6 - f8, f5 - f7)));
    }

    /* renamed from: b */
    private float m2771b(float f, float f2) {
        float f3;
        float f4 = (f2 % 360.0f) - (f % 360.0f);
        this.f29289g = f4;
        if (f4 >= -180.0f) {
            if (f4 > 180.0f) {
                f3 = f4 - 360.0f;
            }
            return this.f29289g;
        }
        f3 = f4 + 360.0f;
        this.f29289g = f3;
        return this.f29289g;
    }

    /* renamed from: c */
    public float m2770c() {
        return this.f29289g;
    }

    /* renamed from: d */
    public boolean m2769d(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f29287e = -1;
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    this.f29283a = motionEvent.getX();
                    this.f29284b = motionEvent.getY();
                    this.f29288f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                } else if (actionMasked == 6) {
                    this.f29288f = -1;
                }
            } else if (this.f29287e != -1 && this.f29288f != -1 && motionEvent.getPointerCount() > this.f29288f) {
                float x = motionEvent.getX(this.f29287e);
                float y = motionEvent.getY(this.f29287e);
                float x2 = motionEvent.getX(this.f29288f);
                float y2 = motionEvent.getY(this.f29288f);
                if (this.f29290h) {
                    this.f29289g = 0.0f;
                    this.f29290h = false;
                } else {
                    m2772a(this.f29283a, this.f29284b, this.f29285c, this.f29286d, x2, y2, x, y);
                }
                AbstractC7211a abstractC7211a = this.f29291i;
                if (abstractC7211a != null) {
                    abstractC7211a.mo2747a(this);
                }
                this.f29283a = x2;
                this.f29284b = y2;
                this.f29285c = x;
                this.f29286d = y;
            }
            return true;
        }
        this.f29285c = motionEvent.getX();
        this.f29286d = motionEvent.getY();
        this.f29287e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
        this.f29289g = 0.0f;
        this.f29290h = true;
        return true;
    }
}
