package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleSprite;

/* loaded from: classes.dex */
public class Pulse extends CircleSprite {
    public Pulse() {
        m31240c(0.0f);
    }

    @Override // com.github.ybq.android.spinkit.sprite.CircleSprite, com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: p */
    public ValueAnimator mo31184p() {
        float[] fArr = {0.0f, 1.0f};
        return new SpriteAnimatorBuilder(this).m31266a(fArr, Float.valueOf(0.0f), Float.valueOf(1.0f)).m31265a(fArr, 255, 0).m31271a(1000L).m31269a(fArr).m31274a();
    }
}
