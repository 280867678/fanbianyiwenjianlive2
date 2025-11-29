package p067e.p471v.p472g;

import android.annotation.TargetApi;
import android.graphics.PointF;

@TargetApi(14)
/* renamed from: e.v.g.d */
/* loaded from: classes2.dex */
public class PointFAnimator extends BasePointFAnimator {

    /* renamed from: e */
    public float f20442e;

    /* renamed from: f */
    public float f20443f;

    /* renamed from: g */
    public float f20444g;

    /* renamed from: h */
    public float f20445h;

    public PointFAnimator(Object obj, PointFProperty eVar) {
        super(obj, eVar);
    }

    /* renamed from: a */
    public static float m893a(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    /* renamed from: a */
    public static <T> PointFAnimator m891a(T t, PointFProperty<T> eVar, float f, float f2, float f3, float f4) {
        if (t == null || eVar == null) {
            return null;
        }
        PointFAnimator dVar = new PointFAnimator(t, eVar);
        dVar.f20443f = f;
        dVar.f20442e = f2;
        dVar.f20445h = f3;
        dVar.f20444g = f4;
        return dVar;
    }

    @Override // p067e.p471v.p472g.BasePointFAnimator
    /* renamed from: a */
    public void mo892a(PointF pointF, float f) {
        pointF.x = m893a(f, this.f20443f, this.f20445h);
        pointF.y = m893a(f, this.f20442e, this.f20444g);
    }
}
