package defpackage;

import android.graphics.PointF;
import android.support.annotation.RestrictTo;

/* compiled from: CubicCurveData.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: s0  reason: default package */
/* loaded from: classes.dex */
public class s0 {
    private final PointF a;
    private final PointF b;
    private final PointF c;

    public s0() {
        this.a = new PointF();
        this.b = new PointF();
        this.c = new PointF();
    }

    public void a(float f, float f2) {
        this.a.set(f, f2);
    }

    public void b(float f, float f2) {
        this.b.set(f, f2);
    }

    public void c(float f, float f2) {
        this.c.set(f, f2);
    }

    public PointF a() {
        return this.a;
    }

    public PointF b() {
        return this.b;
    }

    public PointF c() {
        return this.c;
    }

    public s0(PointF pointF, PointF pointF2, PointF pointF3) {
        this.a = pointF;
        this.b = pointF2;
        this.c = pointF3;
    }
}
