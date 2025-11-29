package com.yalantis.ucrop.p310c;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* renamed from: com.yalantis.ucrop.c.h */
/* loaded from: classes2.dex */
public class RotationGestureDetector {

    /* renamed from: a */
    private static final int f31411a = -1;

    /* renamed from: b */
    private float f31412b;

    /* renamed from: c */
    private float f31413c;

    /* renamed from: d */
    private float f31414d;

    /* renamed from: e */
    private float f31415e;

    /* renamed from: f */
    private int f31416f = -1;

    /* renamed from: g */
    private int f31417g = -1;

    /* renamed from: h */
    private float f31418h;

    /* renamed from: i */
    private boolean f31419i;

    /* renamed from: j */
    private AbstractC5887a f31420j;

    /* compiled from: RotationGestureDetector.java */
    /* renamed from: com.yalantis.ucrop.c.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5887a {
        /* renamed from: a */
        boolean mo4145a(RotationGestureDetector hVar);
    }

    /* compiled from: RotationGestureDetector.java */
    /* renamed from: com.yalantis.ucrop.c.h$b */
    /* loaded from: classes2.dex */
    public static class C5888b implements AbstractC5887a {
        @Override // com.yalantis.ucrop.p310c.RotationGestureDetector.AbstractC5887a
        /* renamed from: a */
        public boolean mo4145a(RotationGestureDetector hVar) {
            return false;
        }
    }

    public RotationGestureDetector(AbstractC5887a aVar) {
        this.f31420j = aVar;
    }

    /* renamed from: a */
    public float m4193a() {
        return this.f31418h;
    }

    /* renamed from: a */
    public boolean m4190a(@NonNull MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f31414d = motionEvent.getX();
                this.f31415e = motionEvent.getY();
                this.f31416f = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
                this.f31418h = 0.0f;
                this.f31419i = true;
                break;
            case 1:
                this.f31416f = -1;
                break;
            case 2:
                if (!(this.f31416f == -1 || this.f31417g == -1 || motionEvent.getPointerCount() <= this.f31417g)) {
                    float x = motionEvent.getX(this.f31416f);
                    float y = motionEvent.getY(this.f31416f);
                    float x2 = motionEvent.getX(this.f31417g);
                    float y2 = motionEvent.getY(this.f31417g);
                    if (this.f31419i) {
                        this.f31418h = 0.0f;
                        this.f31419i = false;
                    } else {
                        m4191a(this.f31412b, this.f31413c, this.f31414d, this.f31415e, x2, y2, x, y);
                    }
                    AbstractC5887a aVar = this.f31420j;
                    if (aVar != null) {
                        aVar.mo4145a(this);
                    }
                    this.f31412b = x2;
                    this.f31413c = y2;
                    this.f31414d = x;
                    this.f31415e = y;
                    break;
                }
                break;
            case 5:
                this.f31412b = motionEvent.getX();
                this.f31413c = motionEvent.getY();
                this.f31417g = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                this.f31418h = 0.0f;
                this.f31419i = true;
                break;
            case 6:
                this.f31417g = -1;
                break;
        }
        return true;
    }

    /* renamed from: a */
    private float m4191a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return m4192a((float) Math.toDegrees((float) Math.atan2(f2 - f4, f - f3)), (float) Math.toDegrees((float) Math.atan2(f6 - f8, f5 - f7)));
    }

    /* renamed from: a */
    private float m4192a(float f, float f2) {
        this.f31418h = (f2 % 360.0f) - (f % 360.0f);
        float f3 = this.f31418h;
        if (f3 < -180.0f) {
            this.f31418h = f3 + 360.0f;
        } else if (f3 > 180.0f) {
            this.f31418h = f3 - 360.0f;
        }
        return this.f31418h;
    }
}
