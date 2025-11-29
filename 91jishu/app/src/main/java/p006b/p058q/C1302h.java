package p006b.p058q;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* renamed from: b.q.h */
/* loaded from: classes.dex */
class C1302h<T> extends Property<T, Float> {

    /* renamed from: a */
    private final Property<T, PointF> f6200a;

    /* renamed from: b */
    private final PathMeasure f6201b;

    /* renamed from: c */
    private final float f6202c;

    /* renamed from: d */
    private final float[] f6203d = new float[2];

    /* renamed from: e */
    private final PointF f6204e = new PointF();

    /* renamed from: f */
    private float f6205f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1302h(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f6200a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f6201b = pathMeasure;
        this.f6202c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Float get(T t) {
        return Float.valueOf(this.f6205f);
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(T t, Float f) {
        this.f6205f = f.floatValue();
        this.f6201b.getPosTan(this.f6202c * f.floatValue(), this.f6203d, null);
        PointF pointF = this.f6204e;
        float[] fArr = this.f6203d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f6200a.set(t, pointF);
    }
}
