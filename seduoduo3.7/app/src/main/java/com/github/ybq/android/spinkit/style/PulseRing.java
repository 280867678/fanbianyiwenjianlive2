package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.animation.interpolator.KeyFrameInterpolator;
import com.github.ybq.android.spinkit.sprite.RingSprite;

/* loaded from: classes.dex */
public class PulseRing extends RingSprite {
    public PulseRing() {
        m31240c(0.0f);
    }

    @Override // com.github.ybq.android.spinkit.sprite.RingSprite, com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: p */
    public ValueAnimator mo31184p() {
        float[] fArr = {0.0f, 0.7f, 1.0f};
        SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
        Float valueOf = Float.valueOf(1.0f);
        return spriteAnimatorBuilder.m31266a(fArr, Float.valueOf(0.0f), valueOf, valueOf).m31265a(fArr, 255, 178, 0).m31271a(1000L).m31270a(KeyFrameInterpolator.m31257a(0.21f, 0.53f, 0.56f, 0.8f, fArr)).m31274a();
    }
}
