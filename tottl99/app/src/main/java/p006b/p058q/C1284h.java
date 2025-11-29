package p006b.p058q;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* renamed from: b.q.h */
/* loaded from: classes.dex */
class C1284h<T> extends Property<T, Float> {

    /* renamed from: a */
    private final Property<T, PointF> f6194a;

    /* renamed from: b */
    private final PathMeasure f6195b;

    /* renamed from: c */
    private final float f6196c;

    /* renamed from: d */
    private final float[] f6197d = new float[2];

    /* renamed from: e */
    private final PointF f6198e = new PointF();

    /* renamed from: f */
    private float f6199f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1284h(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f6194a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f6195b = pathMeasure;
        this.f6196c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Float get(T t) {
        return Float.valueOf(this.f6199f);
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(T t, Float f) {
        this.f6199f = f.floatValue();
        this.f6195b.getPosTan(this.f6196c * f.floatValue(), this.f6197d, null);
        PointF pointF = this.f6198e;
        float[] fArr = this.f6197d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f6194a.set(t, pointF);
    }
}
