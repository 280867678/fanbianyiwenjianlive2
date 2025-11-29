package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build.VERSION;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

public class WanderingCubes extends SpriteContainer {

    private class Cube extends RectSprite {
        int startFrame;

        public Cube(int i) {
            this.startFrame = i;
        }

        public ValueAnimator onCreateAnimation() {
            float[] fArr = new float[]{0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
            SpriteAnimatorBuilder rotate = new SpriteAnimatorBuilder(this).rotate(fArr, new Integer[]{Integer.valueOf(0), Integer.valueOf(-90), Integer.valueOf(-179), Integer.valueOf(-180), Integer.valueOf(-270), Integer.valueOf(-360)});
            r3 = new Float[6];
            Float valueOf = Float.valueOf(0.0f);
            r3[0] = valueOf;
            Float valueOf2 = Float.valueOf(0.75f);
            r3[1] = valueOf2;
            r3[2] = valueOf2;
            r3[3] = valueOf2;
            r3[4] = valueOf;
            r3[5] = valueOf;
            rotate = rotate.translateXPercentage(fArr, r3).translateYPercentage(fArr, new Float[]{valueOf, valueOf, valueOf2, valueOf2, valueOf2, valueOf});
            r0 = new Float[6];
            Float valueOf3 = Float.valueOf(1.0f);
            r0[0] = valueOf3;
            Float valueOf4 = Float.valueOf(0.5f);
            r0[1] = valueOf4;
            r0[2] = valueOf3;
            r0[3] = valueOf3;
            r0[4] = valueOf4;
            r0[5] = valueOf3;
            SpriteAnimatorBuilder easeInOut = rotate.scale(fArr, r0).duration(1800).easeInOut(fArr);
            if (VERSION.SDK_INT >= 24) {
                easeInOut.startFrame(this.startFrame);
            }
            return easeInOut.build();
        }
    }

    public Sprite[] onCreateChild() {
        return new Sprite[]{new Cube(0), new Cube(3)};
    }

    public void onChildCreated(Sprite... spriteArr) {
        super.onChildCreated(spriteArr);
        if (VERSION.SDK_INT < 24) {
            spriteArr[1].setAnimationDelay(-900);
        }
    }

    protected void onBoundsChange(Rect rect) {
        rect = clipSquare(rect);
        super.onBoundsChange(rect);
        for (int i = 0; i < getChildCount(); i++) {
            Sprite childAt = getChildAt(i);
            int i2 = rect.left;
            childAt.setDrawBounds(i2, rect.top, (rect.width() / 4) + i2, rect.top + (rect.height() / 4));
        }
    }
}
