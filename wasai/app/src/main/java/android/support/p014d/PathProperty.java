package android.support.p014d;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* renamed from: android.support.d.h */
/* loaded from: classes.dex */
class PathProperty<T> extends Property<T, Float> {

    /* renamed from: a */
    private final Property<T, PointF> f735a;

    /* renamed from: b */
    private final PathMeasure f736b;

    /* renamed from: c */
    private final float f737c;

    /* renamed from: d */
    private final float[] f738d = new float[2];

    /* renamed from: e */
    private final PointF f739e = new PointF();

    /* renamed from: f */
    private float f740f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PathProperty(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f735a = property;
        this.f736b = new PathMeasure(path, false);
        this.f737c = this.f736b.getLength();
    }

    /* renamed from: a */
    public Float get(T t) {
        return Float.valueOf(this.f740f);
    }

    /* renamed from: a */
    public void set(T t, Float f) {
        this.f740f = f.floatValue();
        this.f736b.getPosTan(this.f737c * f.floatValue(), this.f738d, null);
        PointF pointF = this.f739e;
        float[] fArr = this.f738d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f735a.set(t, pointF);
    }
}
