package p067e.slzhibo.library.ui.view.widget.heard.animation;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* renamed from: e.t.a.h.f.k.r.a.a */
/* loaded from: classes2.dex */
public class FloatAnimation extends Animation {

    /* renamed from: b */
    public PathMeasure f19625b;

    /* renamed from: c */
    public View f19626c;

    /* renamed from: d */
    public float f19627d;

    /* renamed from: e */
    public float f19628e;

    public FloatAnimation(boolean z, Path path, float f, View view, View view2) {
        this.f19625b = new PathMeasure(path, false);
        this.f19627d = this.f19625b.getLength();
        this.f19626c = view2;
        this.f19628e = f;
        if (z) {
            view.setLayerType(1, null);
        } else {
            view.setLayerType(2, null);
        }
    }

    /* renamed from: a */
    public static float m2129a(double d, double d2, double d3, double d4, double d5) {
        return (float) ((((d - d2) / (d3 - d2)) * (d5 - d4)) + d4);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        float f2;
        this.f19625b.getMatrix(this.f19627d * f, transformation.getMatrix(), 1);
        this.f19626c.setRotation(this.f19628e * f);
        float f3 = 3000.0f * f;
        if (f3 < 200.0f) {
            f2 = m2129a(f, 0.0d, 0.06666667014360428d, 0.20000000298023224d, 1.100000023841858d);
        } else {
            f2 = f3 < 300.0f ? m2129a(f, 0.06666667014360428d, 0.10000000149011612d, 1.100000023841858d, 1.0d) : 1.0f;
        }
        this.f19626c.setScaleX(f2);
        this.f19626c.setScaleY(f2);
        transformation.setAlpha(1.0f - f);
    }
}
