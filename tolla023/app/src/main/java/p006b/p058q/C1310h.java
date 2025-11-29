package p006b.p058q;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* renamed from: b.q.h */
/* loaded from: classes.dex */
class C1310h<T> extends Property<T, Float> {

    /* renamed from: a */
    private final Property<T, PointF> f6187a;

    /* renamed from: b */
    private final PathMeasure f6188b;

    /* renamed from: c */
    private final float f6189c;

    /* renamed from: d */
    private final float[] f6190d = new float[2];

    /* renamed from: e */
    private final PointF f6191e = new PointF();

    /* renamed from: f */
    private float f6192f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1310h(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f6187a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f6188b = pathMeasure;
        this.f6189c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Float get(T t) {
        return Float.valueOf(this.f6192f);
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(T t, Float f) {
        this.f6192f = f.floatValue();
        this.f6188b.getPosTan(this.f6189c * f.floatValue(), this.f6190d, null);
        PointF pointF = this.f6191e;
        float[] fArr = this.f6190d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f6187a.set(t, pointF);
    }
}
