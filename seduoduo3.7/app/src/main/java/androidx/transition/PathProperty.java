package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* loaded from: classes.dex */
public class PathProperty<T> extends Property<T, Float> {

    /* renamed from: a */
    public final Property<T, PointF> f6035a;

    /* renamed from: b */
    public final PathMeasure f6036b;

    /* renamed from: c */
    public final float f6037c;

    /* renamed from: d */
    public final float[] f6038d = new float[2];

    /* renamed from: e */
    public final PointF f6039e = new PointF();

    /* renamed from: f */
    public float f6040f;

    public PathProperty(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f6035a = property;
        this.f6036b = new PathMeasure(path, false);
        this.f6037c = this.f6036b.getLength();
    }

    /* renamed from: a */
    public void set(T t, Float f) {
        this.f6040f = f.floatValue();
        this.f6036b.getPosTan(this.f6037c * f.floatValue(), this.f6038d, null);
        PointF pointF = this.f6039e;
        float[] fArr = this.f6038d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f6035a.set(t, pointF);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    public Float get(T t) {
        return Float.valueOf(this.f6040f);
    }
}
