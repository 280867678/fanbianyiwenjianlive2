package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.animation.LinearInterpolator;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

public class ChasingDots extends SpriteContainer {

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
            return spriteAnimatorBuilder.scale(fArr, r0).duration(2000).easeInOut(fArr).build();
        }
    }

    public Sprite[] onCreateChild() {
        return new Sprite[]{new Dot(), new Dot()};
    }

    public void onChildCreated(Sprite... spriteArr) {
        super.onChildCreated(spriteArr);
        if (VERSION.SDK_INT >= 24) {
            spriteArr[1].setAnimationDelay(1000);
        } else {
            spriteArr[1].setAnimationDelay(-1000);
        }
    }

    public ValueAnimator onCreateAnimation() {
        float[] fArr = new float[]{0.0f, 1.0f};
        return new SpriteAnimatorBuilder(this).rotate(fArr, new Integer[]{Integer.valueOf(0), Integer.valueOf(360)}).duration(2000).interpolator(new LinearInterpolator()).build();
    }

    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        rect = clipSquare(rect);
        int width = (int) (((float) rect.width()) * 0.6f);
        Sprite childAt = getChildAt(0);
        int i = rect.right;
        int i2 = i - width;
        int i3 = rect.top;
        childAt.setDrawBounds(i2, i3, i, i3 + width);
        childAt = getChildAt(1);
        i = rect.right;
        i2 = i - width;
        rect = rect.bottom;
        childAt.setDrawBounds(i2, rect - width, i, rect);
    }
}
