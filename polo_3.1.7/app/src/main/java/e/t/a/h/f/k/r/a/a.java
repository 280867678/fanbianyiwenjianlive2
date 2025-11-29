package e.t.a.h.f.k.r.a;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: FloatAnimation.java */
/* loaded from: classes2.dex */
public class a extends Animation {

    /* renamed from: b  reason: collision with root package name */
    public PathMeasure f13558b;

    /* renamed from: c  reason: collision with root package name */
    public View f13559c;

    /* renamed from: d  reason: collision with root package name */
    public float f13560d;

    /* renamed from: e  reason: collision with root package name */
    public float f13561e;

    public a(boolean z, Path path, float f2, View view, View view2) {
        this.f13558b = new PathMeasure(path, false);
        this.f13560d = this.f13558b.getLength();
        this.f13559c = view2;
        this.f13561e = f2;
        if (z) {
            view.setLayerType(1, null);
        } else {
            view.setLayerType(2, null);
        }
    }

    public static float a(double d2, double d3, double d4, double d5, double d6) {
        return (float) ((((d2 - d3) / (d4 - d3)) * (d6 - d5)) + d5);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f2, Transformation transformation) {
        float f3;
        this.f13558b.getMatrix(this.f13560d * f2, transformation.getMatrix(), 1);
        this.f13559c.setRotation(this.f13561e * f2);
        float f4 = 3000.0f * f2;
        if (f4 < 200.0f) {
            f3 = a(f2, 0.0d, 0.06666667014360428d, 0.20000000298023224d, 1.100000023841858d);
        } else {
            f3 = f4 < 300.0f ? a(f2, 0.06666667014360428d, 0.10000000149011612d, 1.100000023841858d, 1.0d) : 1.0f;
        }
        this.f13559c.setScaleX(f3);
        this.f13559c.setScaleY(f3);
        transformation.setAlpha(1.0f - f2);
    }
}
