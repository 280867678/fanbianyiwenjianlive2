package com.yalantis.ucrop.p339c;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* renamed from: com.yalantis.ucrop.c.h */
/* loaded from: classes2.dex */
public class RotationGestureDetector {

    /* renamed from: a */
    private static final int f35037a = -1;

    /* renamed from: b */
    private float f35038b;

    /* renamed from: c */
    private float f35039c;

    /* renamed from: d */
    private float f35040d;

    /* renamed from: e */
    private float f35041e;

    /* renamed from: f */
    private int f35042f = -1;

    /* renamed from: g */
    private int f35043g = -1;

    /* renamed from: h */
    private float f35044h;

    /* renamed from: i */
    private boolean f35045i;

    /* renamed from: j */
    private AbstractC6957a f35046j;

    /* compiled from: RotationGestureDetector.java */
    /* renamed from: com.yalantis.ucrop.c.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6957a {
        /* renamed from: a */
        boolean mo4072a(RotationGestureDetector hVar);
    }

    /* compiled from: RotationGestureDetector.java */
    /* renamed from: com.yalantis.ucrop.c.h$b */
    /* loaded from: classes2.dex */
    public static class C6958b implements AbstractC6957a {
        @Override // com.yalantis.ucrop.p339c.RotationGestureDetector.AbstractC6957a
        /* renamed from: a */
        public boolean mo4072a(RotationGestureDetector hVar) {
            return false;
        }
    }

    public RotationGestureDetector(AbstractC6957a aVar) {
        this.f35046j = aVar;
    }

    /* renamed from: a */
    public float m4120a() {
        return this.f35044h;
    }

    /* renamed from: a */
    public boolean m4117a(@NonNull MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f35040d = motionEvent.getX();
                this.f35041e = motionEvent.getY();
                this.f35042f = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
                this.f35044h = 0.0f;
                this.f35045i = true;
                break;
            case 1:
                this.f35042f = -1;
                break;
            case 2:
                if (!(this.f35042f == -1 || this.f35043g == -1 || motionEvent.getPointerCount() <= this.f35043g)) {
                    float x = motionEvent.getX(this.f35042f);
                    float y = motionEvent.getY(this.f35042f);
                    float x2 = motionEvent.getX(this.f35043g);
                    float y2 = motionEvent.getY(this.f35043g);
                    if (this.f35045i) {
                        this.f35044h = 0.0f;
                        this.f35045i = false;
                    } else {
                        m4118a(this.f35038b, this.f35039c, this.f35040d, this.f35041e, x2, y2, x, y);
                    }
                    AbstractC6957a aVar = this.f35046j;
                    if (aVar != null) {
                        aVar.mo4072a(this);
                    }
                    this.f35038b = x2;
                    this.f35039c = y2;
                    this.f35040d = x;
                    this.f35041e = y;
                    break;
                }
                break;
            case 5:
                this.f35038b = motionEvent.getX();
                this.f35039c = motionEvent.getY();
                this.f35043g = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                this.f35044h = 0.0f;
                this.f35045i = true;
                break;
            case 6:
                this.f35043g = -1;
                break;
        }
        return true;
    }

    /* renamed from: a */
    private float m4118a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return m4119a((float) Math.toDegrees((float) Math.atan2(f2 - f4, f - f3)), (float) Math.toDegrees((float) Math.atan2(f6 - f8, f5 - f7)));
    }

    /* renamed from: a */
    private float m4119a(float f, float f2) {
        this.f35044h = (f2 % 360.0f) - (f % 360.0f);
        float f3 = this.f35044h;
        if (f3 < -180.0f) {
            this.f35044h = f3 + 360.0f;
        } else if (f3 > 180.0f) {
            this.f35044h = f3 - 360.0f;
        }
        return this.f35044h;
    }
}
