package tencent.p516pr;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import tencent.p516pr.C4382a;

/* compiled from: MaterialProgressDrawable.java */
/* renamed from: tencent.pr.d */
/* loaded from: classes.dex */
public class C4390d extends Animation {

    /* renamed from: a */
    public final /* synthetic */ C4382a.C4386d f17372a;
    public final /* synthetic */ C4382a this$0;

    public C4390d(C4382a aVar, C4382a.C4386d dVar) {
        this.this$0 = aVar;
        this.f17372a = dVar;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        C4382a.C4386d dVar = this.f17372a;
        float radians = (float) Math.toRadians(dVar.f17355i / (dVar.f17365s * 6.283185307179586d));
        C4382a.C4386d dVar2 = this.f17372a;
        float f2 = dVar2.f17360n;
        float f3 = dVar2.f17359m;
        float f4 = dVar2.f17361o;
        float interpolation = C4382a.f17327q.getInterpolation(f);
        C4382a.C4386d dVar3 = this.f17372a;
        dVar3.f17353g = (interpolation * (0.8f - radians)) + f2;
        dVar3.m4894a();
        C4382a.C4386d dVar4 = this.f17372a;
        dVar4.f17352f = (C4382a.f17326p.getInterpolation(f) * 0.8f) + f3;
        dVar4.m4894a();
        float f5 = (0.25f * f) + f4;
        C4382a.C4386d dVar5 = this.f17372a;
        dVar5.f17354h = f5;
        dVar5.m4894a();
        C4382a aVar = this.this$0;
        aVar.f17333e = ((aVar.f17337i / 5.0f) * 720.0f) + (f * 144.0f);
        aVar.invalidateSelf();
    }
}
