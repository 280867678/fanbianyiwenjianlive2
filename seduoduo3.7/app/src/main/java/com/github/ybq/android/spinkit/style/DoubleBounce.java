package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.os.Build;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

/* loaded from: classes.dex */
public class DoubleBounce extends SpriteContainer {

    /* loaded from: classes.dex */
    private class Bounce extends CircleSprite {
        public Bounce() {
            setAlpha(153);
            m31240c(0.0f);
        }

        @Override // com.github.ybq.android.spinkit.sprite.CircleSprite, com.github.ybq.android.spinkit.sprite.Sprite
        /* renamed from: p */
        public ValueAnimator mo31184p() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(0.0f);
            return spriteAnimatorBuilder.m31266a(fArr, valueOf, Float.valueOf(1.0f), valueOf).m31271a(2000L).m31269a(fArr).m31274a();
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: a */
    public void mo31186a(Sprite... spriteArr) {
        super.mo31186a(spriteArr);
        if (Build.VERSION.SDK_INT >= 24) {
            spriteArr[1].m31247a(1000);
        } else {
            spriteArr[1].m31247a(-1000);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: t */
    public Sprite[] mo31185t() {
        return new Sprite[]{new Bounce(), new Bounce()};
    }
}
