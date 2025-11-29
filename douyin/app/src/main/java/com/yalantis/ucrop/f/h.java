package com.yalantis.ucrop.f;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* compiled from: RotationGestureDetector.java */
/* loaded from: classes2.dex */
public class h {
    private static final int j = -1;

    /* renamed from: a  reason: collision with root package name */
    private float f9769a;

    /* renamed from: b  reason: collision with root package name */
    private float f9770b;

    /* renamed from: c  reason: collision with root package name */
    private float f9771c;

    /* renamed from: d  reason: collision with root package name */
    private float f9772d;
    private int e = -1;
    private int f = -1;
    private float g;
    private boolean h;
    private a i;

    /* compiled from: RotationGestureDetector.java */
    /* loaded from: classes2.dex */
    public interface a {
        boolean a(h hVar);
    }

    /* compiled from: RotationGestureDetector.java */
    /* loaded from: classes2.dex */
    public static class b implements a {
        @Override // com.yalantis.ucrop.f.h.a
        public boolean a(h hVar) {
            return false;
        }
    }

    public h(a aVar) {
        this.i = aVar;
    }

    public float a() {
        return this.g;
    }

    public boolean a(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f9771c = motionEvent.getX();
            this.f9772d = motionEvent.getY();
            this.e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
            this.g = 0.0f;
            this.h = true;
        } else if (actionMasked == 1) {
            this.e = -1;
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                this.f9769a = motionEvent.getX();
                this.f9770b = motionEvent.getY();
                this.f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                this.g = 0.0f;
                this.h = true;
            } else if (actionMasked == 6) {
                this.f = -1;
            }
        } else if (!(this.e == -1 || this.f == -1 || motionEvent.getPointerCount() <= this.f)) {
            float x = motionEvent.getX(this.e);
            float y = motionEvent.getY(this.e);
            float x2 = motionEvent.getX(this.f);
            float y2 = motionEvent.getY(this.f);
            if (this.h) {
                this.g = 0.0f;
                this.h = false;
            } else {
                a(this.f9769a, this.f9770b, this.f9771c, this.f9772d, x2, y2, x, y);
            }
            a aVar = this.i;
            if (aVar != null) {
                aVar.a(this);
            }
            this.f9769a = x2;
            this.f9770b = y2;
            this.f9771c = x;
            this.f9772d = y;
        }
        return true;
    }

    private float a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return a((float) Math.toDegrees((float) Math.atan2(f2 - f4, f - f3)), (float) Math.toDegrees((float) Math.atan2(f6 - f8, f5 - f7)));
    }

    private float a(float f, float f2) {
        this.g = (f2 % 360.0f) - (f % 360.0f);
        float f3 = this.g;
        if (f3 < -180.0f) {
            this.g = f3 + 360.0f;
        } else if (f3 > 180.0f) {
            this.g = f3 - 360.0f;
        }
        return this.g;
    }
}
