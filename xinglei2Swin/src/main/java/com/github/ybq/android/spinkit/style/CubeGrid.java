package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

public class CubeGrid extends SpriteContainer {

    private class GridItem extends RectSprite {
        private GridItem() {
        }

        public ValueAnimator onCreateAnimation() {
            float[] fArr = new float[]{0.0f, 0.35f, 0.7f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            r0 = new Float[4];
            Float valueOf = Float.valueOf(1.0f);
            r0[0] = valueOf;
            r0[1] = Float.valueOf(0.0f);
            r0[2] = valueOf;
            r0[3] = valueOf;
            return spriteAnimatorBuilder.scale(fArr, r0).duration(1300).easeInOut(fArr).build();
        }
    }

    public Sprite[] onCreateChild() {
        int[] iArr = new int[]{200, 300, 400, 100, 200, 300, 0, 100, 200};
        Sprite[] spriteArr = new GridItem[9];
        for (int i = 0; i < spriteArr.length; i++) {
            spriteArr[i] = new GridItem();
            spriteArr[i].setAnimationDelay(iArr[i]);
        }
        return spriteArr;
    }

    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        rect = clipSquare(rect);
        int width = (int) (((float) rect.width()) * 0.33f);
        int height = (int) (((float) rect.height()) * 0.33f);
        for (int i = 0; i < getChildCount(); i++) {
            int i2 = rect.left + ((i % 3) * width);
            int i3 = rect.top + ((i / 3) * height);
            getChildAt(i).setDrawBounds(i2, i3, i2 + width, i3 + height);
        }
    }
}
