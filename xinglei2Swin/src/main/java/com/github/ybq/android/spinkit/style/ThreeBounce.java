package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;

public class ThreeBounce extends SpriteContainer {

    private class Bounce extends CircleSprite {
        Bounce() {
            setScale(null);
        }

        public ValueAnimator onCreateAnimation() {
            float[] fArr = new float[]{0.0f, 0.4f, 0.8f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            r0 = new Float[4];
            Float valueOf = Float.valueOf(0.0f);
            r0[0] = valueOf;
            r0[1] = Float.valueOf(1.0f);
            r0[2] = valueOf;
            r0[3] = valueOf;
            return spriteAnimatorBuilder.scale(fArr, r0).duration(1400).easeInOut(fArr).build();
        }
    }

    public Sprite[] onCreateChild() {
        return new Sprite[]{new Bounce(), new Bounce(), new Bounce()};
    }

    public void onChildCreated(Sprite... spriteArr) {
        super.onChildCreated(spriteArr);
        spriteArr[1].setAnimationDelay(ErrorCode.STARTDOWNLOAD_1);
        spriteArr[2].setAnimationDelay(320);
    }

    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        rect = clipSquare(rect);
        int width = rect.width() / 8;
        int centerY = rect.centerY() - width;
        int centerY2 = rect.centerY() + width;
        for (int i = 0; i < getChildCount(); i++) {
            int width2 = ((rect.width() * i) / 3) + rect.left;
            getChildAt(i).setDrawBounds(width2, centerY, (width * 2) + width2, centerY2);
        }
    }
}
