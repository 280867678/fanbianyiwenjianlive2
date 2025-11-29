package a.t;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* loaded from: classes.dex */
public class g<T> extends Property<T, Float> {

    /* renamed from: a  reason: collision with root package name */
    public final Property<T, PointF> f1399a;

    /* renamed from: b  reason: collision with root package name */
    public final PathMeasure f1400b;

    /* renamed from: c  reason: collision with root package name */
    public final float f1401c;

    /* renamed from: d  reason: collision with root package name */
    public final float[] f1402d = new float[2];

    /* renamed from: e  reason: collision with root package name */
    public final PointF f1403e = new PointF();

    /* renamed from: f  reason: collision with root package name */
    public float f1404f;

    public g(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f1399a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f1400b = pathMeasure;
        this.f1401c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    public Float get(Object obj) {
        return Float.valueOf(this.f1404f);
    }

    @Override // android.util.Property
    public void set(Object obj, Float f2) {
        Float f3 = f2;
        this.f1404f = f3.floatValue();
        this.f1400b.getPosTan(f3.floatValue() * this.f1401c, this.f1402d, null);
        PointF pointF = this.f1403e;
        float[] fArr = this.f1402d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f1399a.set(obj, pointF);
    }
}
