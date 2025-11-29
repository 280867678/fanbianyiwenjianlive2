package tencent.p183f4;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.RectSprite;
import tencent.p151e4.Sprite;

/* renamed from: tencent.f4.l */
/* loaded from: classes.dex */
public class RotatingPlane extends RectSprite {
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

    @Override // tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Rect a = m8947a(rect);
        m8946f(a.left, a.top, a.right, a.bottom);
    }
}
