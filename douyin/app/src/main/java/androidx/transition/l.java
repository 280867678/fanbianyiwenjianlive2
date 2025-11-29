package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* compiled from: PathProperty.java */
/* loaded from: classes.dex */
class l<T> extends Property<T, Float> {

    /* renamed from: a  reason: collision with root package name */
    private final Property<T, PointF> f2013a;

    /* renamed from: b  reason: collision with root package name */
    private final PathMeasure f2014b;

    /* renamed from: c  reason: collision with root package name */
    private final float f2015c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f2016d = new float[2];
    private final PointF e = new PointF();
    private float f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f2013a = property;
        this.f2014b = new PathMeasure(path, false);
        this.f2015c = this.f2014b.getLength();
    }

    /* renamed from: a */
    public void set(T t, Float f) {
        this.f = f.floatValue();
        this.f2014b.getPosTan(this.f2015c * f.floatValue(), this.f2016d, null);
        PointF pointF = this.e;
        float[] fArr = this.f2016d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f2013a.set(t, pointF);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    public Float get(T t) {
        return Float.valueOf(this.f);
    }
}
