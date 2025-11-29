package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;

public class RotatingPlane extends RectSprite {
    protected void onBoundsChange(Rect rect) {
        setDrawBounds(clipSquare(rect));
    }

    public ValueAnimator onCreateAnimation() {
        float[] fArr = new float[]{0.0f, 0.5f, 1.0f};
        SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
        Integer[] numArr = new Integer[3];
        numArr[0] = Integer.valueOf(0);
        Integer valueOf = Integer.valueOf(-180);
        numArr[1] = valueOf;
        numArr[2] = valueOf;
        return spriteAnimatorBuilder.rotateX(fArr, numArr).rotateY(fArr, new Integer[]{r5, r5, valueOf}).duration(1200).easeInOut(fArr).build();
    }
}
