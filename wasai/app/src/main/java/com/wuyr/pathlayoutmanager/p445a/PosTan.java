package com.wuyr.pathlayoutmanager.p445a;

import android.graphics.PointF;
import java.util.Locale;

/* renamed from: com.wuyr.pathlayoutmanager.a.b */
/* loaded from: classes2.dex */
public class PosTan extends PointF {

    /* renamed from: a */
    public float f23729a;

    /* renamed from: b */
    public int f23730b;

    /* renamed from: c */
    private float f23731c;

    PosTan() {
    }

    private PosTan(int i, float f, float f2, float f3) {
        super(f, f2);
        this.f23731c = f3;
        this.f23730b = i;
    }

    public PosTan(PosTan bVar, int i, float f) {
        this(i, bVar.x, bVar.y, bVar.f23731c);
        this.f23729a = f;
    }

    /* renamed from: a */
    public void m3183a(float f, float f2, float f3) {
        this.x = f;
        this.y = f2;
        this.f23731c = f3;
    }

    /* renamed from: a */
    public float m3184a() {
        return this.f23731c - 90.0f;
    }

    @Override // android.graphics.PointF
    public String toString() {
        return String.format(Locale.getDefault(), "x: %f\ty: %f\tangle: %f", Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.f23731c));
    }

    @Override // android.graphics.PointF
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof PosTan)) {
            if (this == obj) {
                return true;
            }
        } else if (this.f23730b == ((PosTan) obj).f23730b) {
            return true;
        }
        return false;
    }
}
