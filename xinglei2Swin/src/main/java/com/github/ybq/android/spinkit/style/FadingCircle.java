package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.os.Build.VERSION;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleLayoutContainer;
import com.github.ybq.android.spinkit.sprite.CircleSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;

public class FadingCircle extends CircleLayoutContainer {

    private class Dot extends CircleSprite {
        Dot() {
            setAlpha(null);
        }

        public ValueAnimator onCreateAnimation() {
            float[] fArr = new float[]{0.0f, 0.39f, 0.4f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            r0 = new Integer[4];
            Integer valueOf = Integer.valueOf(0);
            r0[0] = valueOf;
            r0[1] = valueOf;
            r0[2] = Integer.valueOf(255);
            r0[3] = valueOf;
            return spriteAnimatorBuilder.alpha(fArr, r0).duration(1200).easeInOut(fArr).build();
        }
    }

    public Sprite[] onCreateChild() {
        Sprite[] spriteArr = new Dot[12];
        for (int i = 0; i < spriteArr.length; i++) {
            spriteArr[i] = new Dot();
            if (VERSION.SDK_INT >= 24) {
                spriteArr[i].setAnimationDelay(i * 100);
            } else {
                spriteArr[i].setAnimationDelay((i * 100) - 1200);
            }
        }
        return spriteArr;
    }
}
