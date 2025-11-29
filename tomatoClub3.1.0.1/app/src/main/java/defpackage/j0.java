package defpackage;

import android.graphics.PointF;
import java.util.List;

/* compiled from: PointKeyframeAnimation.java */
/* renamed from: j0  reason: default package */
/* loaded from: classes.dex */
public class j0 extends f0<PointF> {
    private final PointF g = new PointF();

    public j0(List<e3<PointF>> list) {
        super(list);
    }

    @Override // defpackage.a0
    public PointF a(e3<PointF> e3Var, float f) {
        PointF pointF;
        PointF pointF2 = e3Var.b;
        if (pointF2 == null || (pointF = e3Var.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = pointF2;
        PointF pointF4 = pointF;
        g3<A> g3Var = this.e;
        if (g3Var != 0) {
            return (PointF) g3Var.a(e3Var.e, e3Var.f.floatValue(), pointF3, pointF4, f, b(), c());
        }
        PointF pointF5 = this.g;
        float f2 = pointF3.x;
        float f3 = f2 + ((pointF4.x - f2) * f);
        float f4 = pointF3.y;
        pointF5.set(f3, f4 + (f * (pointF4.y - f4)));
        return this.g;
    }
}
