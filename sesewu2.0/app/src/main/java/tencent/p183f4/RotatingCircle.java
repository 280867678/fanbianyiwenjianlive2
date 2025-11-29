package tencent.p183f4;

import android.animation.ValueAnimator;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.CircleSprite;
import tencent.p151e4.Sprite;

/* renamed from: tencent.f4.k */
/* loaded from: classes.dex */
public class RotatingCircle extends CircleSprite {
    @Override // tencent.p151e4.Sprite
    /* renamed from: d */
    public ValueAnimator mo8727d() {
        float[] fArr = {0.0f, 0.5f, 1.0f};
        SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
        cVar.m9523e(fArr, Sprite.f8211t, new Integer[]{0, -180, -180});
        cVar.m9523e(fArr, Sprite.f8213v, new Integer[]{0, 0, -180});
        cVar.f6499c = 1200L;
        cVar.m9526b(fArr);
        return cVar.m9527a();
    }
}
