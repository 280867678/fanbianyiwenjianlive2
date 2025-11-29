package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* renamed from: androidx.transition.l */
/* loaded from: classes.dex */
class PathProperty<T> extends Property<T, Float> {

    /* renamed from: a */
    private final Property<T, PointF> f7429a;

    /* renamed from: b */
    private final PathMeasure f7430b;

    /* renamed from: c */
    private final float f7431c;

    /* renamed from: d */
    private final float[] f7432d = new float[2];

    /* renamed from: e */
    private final PointF f7433e = new PointF();

    /* renamed from: f */
    private float f7434f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PathProperty(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f7429a = property;
        this.f7430b = new PathMeasure(path, false);
        this.f7431c = this.f7430b.getLength();
    }

    /* renamed from: a */
    public Float get(T t) {
        return Float.valueOf(this.f7434f);
    }

    /* renamed from: a */
    public void set(T t, Float f) {
        this.f7434f = f.floatValue();
        this.f7430b.getPosTan(this.f7431c * f.floatValue(), this.f7432d, null);
        PointF pointF = this.f7433e;
        float[] fArr = this.f7432d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f7429a.set(t, pointF);
    }
}
