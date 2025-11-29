package tencent.p183f4;

import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p119d4.KeyFrameInterpolator;
import tencent.p151e4.RingSprite;
import tencent.p151e4.Sprite;

/* renamed from: tencent.f4.j */
/* loaded from: classes.dex */
public class PulseRing extends RingSprite {
    public PulseRing() {
        m8945g(0.0f);
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: d */
    public ValueAnimator mo8727d() {
        float[] fArr = {0.0f, 0.7f, 1.0f};
        SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
        Float valueOf = Float.valueOf(1.0f);
        cVar.m9524d(fArr, Sprite.f8217z, new Float[]{Float.valueOf(0.0f), valueOf, valueOf});
        cVar.m9523e(fArr, Sprite.f8209A, new Integer[]{Integer.valueOf((int) NeuQuant.maxnetpos), 178, 0});
        cVar.f6499c = 1000L;
        KeyFrameInterpolator aVar = new KeyFrameInterpolator(new PathInterpolator(0.21f, 0.53f, 0.56f, 0.8f), new float[0]);
        aVar.f7217b = fArr;
        cVar.f6498b = aVar;
        return cVar.m9527a();
    }
}
