package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build.VERSION;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

public class Wave extends SpriteContainer {

    private class WaveItem extends RectSprite {
        WaveItem() {
            setScaleY(0.4f);
        }

        public ValueAnimator onCreateAnimation() {
            float[] fArr = new float[]{0.0f, 0.2f, 0.4f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            r0 = new Float[4];
            Float valueOf = Float.valueOf(0.4f);
            r0[0] = valueOf;
            r0[1] = Float.valueOf(1.0f);
            r0[2] = valueOf;
            r0[3] = valueOf;
            return spriteAnimatorBuilder.scaleY(fArr, r0).duration(1200).easeInOut(fArr).build();
        }
    }

    public Sprite[] onCreateChild() {
        Sprite[] spriteArr = new WaveItem[5];
        for (int i = 0; i < spriteArr.length; i++) {
            spriteArr[i] = new WaveItem();
            if (VERSION.SDK_INT >= 24) {
                spriteArr[i].setAnimationDelay((i * 100) + 600);
            } else {
                spriteArr[i].setAnimationDelay((i * 100) - 1200);
            }
        }
        return spriteArr;
    }

    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        rect = clipSquare(rect);
        int width = rect.width() / getChildCount();
        int width2 = ((rect.width() / 5) * 3) / 5;
        for (int i = 0; i < getChildCount(); i++) {
            int i2 = (rect.left + (i * width)) + (width / 5);
            getChildAt(i).setDrawBounds(i2, rect.top, i2 + width2, rect.bottom);
        }
    }
}
