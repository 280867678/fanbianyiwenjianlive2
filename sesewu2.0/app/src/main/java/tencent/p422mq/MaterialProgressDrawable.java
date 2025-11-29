package tencent.p422mq;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import tencent.p422mq.C3311c;

/* renamed from: tencent.mq.a */
/* loaded from: classes.dex */
public class MaterialProgressDrawable extends Animation {

    /* renamed from: a */
    public final /* synthetic */ C3311c.C3312a f13955a;
    public final /* synthetic */ C3311c this$0;

    public MaterialProgressDrawable(C3311c cVar, C3311c.C3312a aVar) {
        this.this$0 = cVar;
        this.f13955a = aVar;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        C3311c cVar = this.this$0;
        if (cVar.f13968i) {
            C3311c.C3312a aVar = this.f13955a;
            cVar.m6986f(f, aVar);
            float f2 = aVar.f13979k;
            float f3 = aVar.f13980l;
            cVar.m6988d((((f3 - ((float) Math.toRadians(aVar.f13975g / (aVar.f13985q * 6.283185307179586d)))) - f2) * f) + f2, f3);
            float f4 = aVar.f13981m;
            cVar.m6990b(((((float) (Math.floor(aVar.f13981m / 0.8f) + 1.0d)) - f4) * f) + f4);
            return;
        }
        C3311c.C3312a aVar2 = this.f13955a;
        float radians = (float) Math.toRadians(aVar2.f13975g / (aVar2.f13985q * 6.283185307179586d));
        C3311c.C3312a aVar3 = this.f13955a;
        float f5 = aVar3.f13980l;
        float f6 = aVar3.f13979k;
        float f7 = aVar3.f13981m;
        this.this$0.m6986f(f, aVar3);
        if (f <= 0.5f) {
            this.f13955a.f13972d = (C3311c.f13958k.getInterpolation(f / 0.5f) * (0.8f - radians)) + f6;
        }
        if (f > 0.5f) {
            C3311c.C3312a aVar4 = this.f13955a;
            aVar4.f13973e = (C3311c.f13958k.getInterpolation((f - 0.5f) / 0.5f) * (0.8f - radians)) + f5;
        }
        this.this$0.m6990b((0.25f * f) + f7);
        C3311c cVar2 = this.this$0;
        cVar2.f13962c = ((cVar2.f13965f / 5.0f) * 1080.0f) + (f * 216.0f);
        cVar2.invalidateSelf();
    }
}
