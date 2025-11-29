package e.v.g;

import android.annotation.TargetApi;
import android.graphics.PointF;

/* compiled from: PointFAnimator.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class d extends b {

    /* renamed from: e  reason: collision with root package name */
    public float f14179e;

    /* renamed from: f  reason: collision with root package name */
    public float f14180f;

    /* renamed from: g  reason: collision with root package name */
    public float f14181g;

    /* renamed from: h  reason: collision with root package name */
    public float f14182h;

    public d(Object obj, e eVar) {
        super(obj, eVar);
    }

    public static float a(float f2, float f3, float f4) {
        return f3 + ((f4 - f3) * f2);
    }

    public static <T> d a(T t, e<T> eVar, float f2, float f3, float f4, float f5) {
        if (t == null || eVar == null) {
            return null;
        }
        d dVar = new d(t, eVar);
        dVar.f14180f = f2;
        dVar.f14179e = f3;
        dVar.f14182h = f4;
        dVar.f14181g = f5;
        return dVar;
    }

    @Override // e.v.g.b
    public void a(PointF pointF, float f2) {
        pointF.x = a(f2, this.f14180f, this.f14182h);
        pointF.y = a(f2, this.f14179e, this.f14181g);
    }
}
