package e.v.g;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;

/* compiled from: PathAnimatorCompat.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class c extends b {

    /* renamed from: e  reason: collision with root package name */
    public PathMeasure f14176e;

    /* renamed from: f  reason: collision with root package name */
    public float f14177f;

    /* renamed from: g  reason: collision with root package name */
    public float[] f14178g = new float[2];

    public c(Object obj, e eVar) {
        super(obj, eVar);
    }

    public static <T> c a(T t, e<T> eVar, Path path) {
        if (t == null || eVar == null || path == null) {
            return null;
        }
        c cVar = new c(t, eVar);
        cVar.f14176e = new PathMeasure(path, false);
        cVar.f14177f = cVar.f14176e.getLength();
        return cVar;
    }

    @Override // e.v.g.b
    public void a(PointF pointF, float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.f14176e.getPosTan(f2 * this.f14177f, this.f14178g, null);
        float[] fArr = this.f14178g;
        pointF.set(fArr[0], fArr[1]);
    }
}
