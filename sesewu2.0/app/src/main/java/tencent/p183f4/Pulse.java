package tencent.p183f4;

import android.animation.ValueAnimator;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.CircleSprite;
import tencent.p151e4.Sprite;

/* renamed from: tencent.f4.i */
/* loaded from: classes.dex */
public class Pulse extends CircleSprite {
    public Pulse() {
        m8945g(0.0f);
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: d */
    public ValueAnimator mo8727d() {
        float[] fArr = {0.0f, 1.0f};
        SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
        cVar.m9524d(fArr, Sprite.f8217z, new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)});
        cVar.m9523e(fArr, Sprite.f8209A, new Integer[]{Integer.valueOf((int) NeuQuant.maxnetpos), 0});
        cVar.f6499c = 1000L;
        cVar.m9526b(fArr);
        return cVar.m9527a();
    }
}
