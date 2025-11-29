package com.google.android.material.transition.platform;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.transition.platform.MaterialContainerTransform;

/* loaded from: classes.dex */
public class MaskEvaluator {

    /* renamed from: a */
    public final Path f24209a = new Path();

    /* renamed from: b */
    public final Path f24210b = new Path();

    /* renamed from: c */
    public final Path f24211c = new Path();

    /* renamed from: d */
    public final ShapeAppearancePathProvider f24212d = ShapeAppearancePathProvider.m20075a();

    /* renamed from: e */
    public ShapeAppearanceModel f24213e;

    /* renamed from: a */
    public void m19246a(float f, ShapeAppearanceModel shapeAppearanceModel, ShapeAppearanceModel shapeAppearanceModel2, RectF rectF, RectF rectF2, RectF rectF3, MaterialContainerTransform.ProgressThresholds progressThresholds) {
        this.f24213e = TransitionUtils.m19162a(shapeAppearanceModel, shapeAppearanceModel2, rectF, rectF3, progressThresholds.m19228b(), progressThresholds.m19230a(), f);
        this.f24212d.m20069a(this.f24213e, 1.0f, rectF2, this.f24210b);
        this.f24212d.m20069a(this.f24213e, 1.0f, rectF3, this.f24211c);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f24209a.op(this.f24210b, this.f24211c, Path.Op.UNION);
        }
    }

    /* renamed from: b */
    public Path m19244b() {
        return this.f24209a;
    }

    /* renamed from: a */
    public void m19245a(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 23) {
            canvas.clipPath(this.f24209a);
            return;
        }
        canvas.clipPath(this.f24210b);
        canvas.clipPath(this.f24211c, Region.Op.UNION);
    }

    /* renamed from: a */
    public ShapeAppearanceModel m19247a() {
        return this.f24213e;
    }
}
