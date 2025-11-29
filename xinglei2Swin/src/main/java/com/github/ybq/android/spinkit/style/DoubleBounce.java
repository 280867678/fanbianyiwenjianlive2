package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.os.Build.VERSION;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;
import io.agora.rtc.Constants;

public class DoubleBounce extends SpriteContainer {

    private class Bounce extends CircleSprite {
        Bounce() {
            setAlpha(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED);
            setScale(null);
        }

        public ValueAnimator onCreateAnimation() {
            float[] fArr = new float[]{0.0f, 0.5f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            r0 = new Float[3];
            Float valueOf = Float.valueOf(0.0f);
            r0[0] = valueOf;
            r0[1] = Float.valueOf(1.0f);
            r0[2] = valueOf;
            return spriteAnimatorBuilder.scale(fArr, r0).duration(2000).easeInOut(fArr).build();
        }
    }

    public Sprite[] onCreateChild() {
        return new Sprite[]{new Bounce(), new Bounce()};
    }

    public void onChildCreated(Sprite... spriteArr) {
        super.onChildCreated(spriteArr);
        if (VERSION.SDK_INT >= 24) {
            spriteArr[1].setAnimationDelay(1000);
        } else {
            spriteArr[1].setAnimationDelay(-1000);
        }
    }
}
