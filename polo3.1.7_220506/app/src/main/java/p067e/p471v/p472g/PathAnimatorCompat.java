package p067e.p471v.p472g;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;

@TargetApi(14)
/* renamed from: e.v.g.c */
/* loaded from: classes2.dex */
public class PathAnimatorCompat extends BasePointFAnimator {

    /* renamed from: e */
    public PathMeasure f20439e;

    /* renamed from: f */
    public float f20440f;

    /* renamed from: g */
    public float[] f20441g = new float[2];

    public PathAnimatorCompat(Object obj, PointFProperty eVar) {
        super(obj, eVar);
    }

    /* renamed from: a */
    public static <T> PathAnimatorCompat m894a(T t, PointFProperty<T> eVar, Path path) {
        if (t == null || eVar == null || path == null) {
            return null;
        }
        PathAnimatorCompat cVar = new PathAnimatorCompat(t, eVar);
        cVar.f20439e = new PathMeasure(path, false);
        cVar.f20440f = cVar.f20439e.getLength();
        return cVar;
    }

    @Override // p067e.p471v.p472g.BasePointFAnimator
    /* renamed from: a */
    public void mo892a(PointF pointF, float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.f20439e.getPosTan(f * this.f20440f, this.f20441g, null);
        float[] fArr = this.f20441g;
        pointF.set(fArr[0], fArr[1]);
    }
}
