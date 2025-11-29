package android.support.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* renamed from: android.support.transition.t */
/* loaded from: classes3.dex */
class C0669t<T> extends Property<T, Float> {

    /* renamed from: a */
    private final Property<T, PointF> f2719a;

    /* renamed from: b */
    private final PathMeasure f2720b;

    /* renamed from: c */
    private final float f2721c;

    /* renamed from: d */
    private final float[] f2722d = new float[2];

    /* renamed from: e */
    private final PointF f2723e = new PointF();

    /* renamed from: f */
    private float f2724f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0669t(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f2719a = property;
        this.f2720b = new PathMeasure(path, false);
        this.f2721c = this.f2720b.getLength();
    }

    /* renamed from: a */
    public Float get(T t) {
        return Float.valueOf(this.f2724f);
    }

    /* renamed from: a */
    public void set(T t, Float f) {
        this.f2724f = f.floatValue();
        this.f2720b.getPosTan(this.f2721c * f.floatValue(), this.f2722d, null);
        PointF pointF = this.f2723e;
        float[] fArr = this.f2722d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f2719a.set(t, pointF);
    }
}
