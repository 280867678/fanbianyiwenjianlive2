package com.google.android.material.transition;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.transition.MaterialContainerTransform;

/* loaded from: classes.dex */
public class MaskEvaluator {

    /* renamed from: a */
    public final Path f24061a = new Path();

    /* renamed from: b */
    public final Path f24062b = new Path();

    /* renamed from: c */
    public final Path f24063c = new Path();

    /* renamed from: d */
    public final ShapeAppearancePathProvider f24064d = ShapeAppearancePathProvider.m20075a();

    /* renamed from: e */
    public ShapeAppearanceModel f24065e;

    /* renamed from: a */
    public void m19350a(float f, ShapeAppearanceModel shapeAppearanceModel, ShapeAppearanceModel shapeAppearanceModel2, RectF rectF, RectF rectF2, RectF rectF3, MaterialContainerTransform.ProgressThresholds progressThresholds) {
        this.f24065e = TransitionUtils.m19273a(shapeAppearanceModel, shapeAppearanceModel2, rectF, rectF3, progressThresholds.m19331b(), progressThresholds.m19333a(), f);
        this.f24064d.m20069a(this.f24065e, 1.0f, rectF2, this.f24062b);
        this.f24064d.m20069a(this.f24065e, 1.0f, rectF3, this.f24063c);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f24061a.op(this.f24062b, this.f24063c, Path.Op.UNION);
        }
    }

    /* renamed from: b */
    public Path m19348b() {
        return this.f24061a;
    }

    /* renamed from: a */
    public void m19349a(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 23) {
            canvas.clipPath(this.f24061a);
            return;
        }
        canvas.clipPath(this.f24062b);
        canvas.clipPath(this.f24063c, Region.Op.UNION);
    }

    /* renamed from: a */
    public ShapeAppearanceModel m19351a() {
        return this.f24065e;
    }
}
