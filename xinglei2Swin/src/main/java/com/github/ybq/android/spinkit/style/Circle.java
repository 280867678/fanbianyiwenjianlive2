package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.os.Build.VERSION;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleLayoutContainer;
import com.github.ybq.android.spinkit.sprite.CircleSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;

public class Circle extends CircleLayoutContainer {

    private class Dot extends CircleSprite {
        Dot() {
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
            return spriteAnimatorBuilder.scale(fArr, r0).duration(1200).easeInOut(fArr).build();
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
