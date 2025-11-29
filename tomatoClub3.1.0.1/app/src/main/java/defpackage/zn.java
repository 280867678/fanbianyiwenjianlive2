package defpackage;

import android.support.annotation.NonNull;
import android.view.MotionEvent;

/* compiled from: RotationGestureDetector.java */
/* renamed from: zn  reason: default package */
/* loaded from: classes2.dex */
public class zn {
    private float a;
    private float b;
    private float c;
    private float d;
    private int e = -1;
    private int f = -1;
    private float g;
    private boolean h;
    private a i;

    /* compiled from: RotationGestureDetector.java */
    /* renamed from: zn$a */
    /* loaded from: classes2.dex */
    public interface a {
        boolean a(zn znVar);
    }

    /* compiled from: RotationGestureDetector.java */
    /* renamed from: zn$b */
    /* loaded from: classes2.dex */
    public static class b implements a {
    }

    public zn(a aVar) {
        this.i = aVar;
    }

    public float a() {
        return this.g;
    }

    public boolean a(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c = motionEvent.getX();
            this.d = motionEvent.getY();
            this.e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
            this.g = 0.0f;
            this.h = true;
        } else if (actionMasked == 1) {
            this.e = -1;
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                this.a = motionEvent.getX();
                this.b = motionEvent.getY();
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
                a(this.a, this.b, this.c, this.d, x2, y2, x, y);
            }
            a aVar = this.i;
            if (aVar != null) {
                aVar.a(this);
            }
            this.a = x2;
            this.b = y2;
            this.c = x;
            this.d = y;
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
