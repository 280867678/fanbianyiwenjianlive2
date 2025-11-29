package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* renamed from: androidx.transition.l */
/* loaded from: classes.dex */
class PathProperty<T> extends Property<T, Float> {

    /* renamed from: a */
    private final Property<T, PointF> f8815a;

    /* renamed from: b */
    private final PathMeasure f8816b;

    /* renamed from: c */
    private final float f8817c;

    /* renamed from: d */
    private final float[] f8818d = new float[2];

    /* renamed from: e */
    private final PointF f8819e = new PointF();

    /* renamed from: f */
    private float f8820f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PathProperty(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f8815a = property;
        this.f8816b = new PathMeasure(path, false);
        this.f8817c = this.f8816b.getLength();
    }

    /* renamed from: a */
    public Float get(T t) {
        return Float.valueOf(this.f8820f);
    }

    /* renamed from: a */
    public void set(T t, Float f) {
        this.f8820f = f.floatValue();
        this.f8816b.getPosTan(this.f8817c * f.floatValue(), this.f8818d, null);
        PointF pointF = this.f8819e;
        float[] fArr = this.f8818d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f8815a.set(t, pointF);
    }
}
