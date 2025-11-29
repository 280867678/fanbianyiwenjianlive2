package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.animation.LinearInterpolator;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

public class FoldingCube extends SpriteContainer {
    private boolean wrapContent = false;

    private class Cube extends RectSprite {
        Cube() {
            setAlpha(null);
            setRotateX(-180);
        }

        public ValueAnimator onCreateAnimation() {
            float[] fArr = new float[]{0.0f, 0.1f, 0.25f, 0.75f, 0.9f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            r3 = new Integer[6];
            Integer valueOf = Integer.valueOf(0);
            r3[0] = valueOf;
            r3[1] = valueOf;
            Integer valueOf2 = Integer.valueOf(255);
            r3[2] = valueOf2;
            r3[3] = valueOf2;
            r3[4] = valueOf;
            r3[5] = valueOf;
            spriteAnimatorBuilder = spriteAnimatorBuilder.alpha(fArr, r3);
            r3 = new Integer[6];
            Integer valueOf3 = Integer.valueOf(-180);
            r3[0] = valueOf3;
            r3[1] = valueOf3;
            r3[2] = valueOf;
            r3[3] = valueOf;
            r3[4] = valueOf;
            r3[5] = valueOf;
            spriteAnimatorBuilder = spriteAnimatorBuilder.rotateX(fArr, r3);
            r0 = new Integer[6];
            Integer valueOf4 = Integer.valueOf(180);
            r0[4] = valueOf4;
            r0[5] = valueOf4;
            return spriteAnimatorBuilder.rotateY(fArr, r0).duration(2400).interpolator(new LinearInterpolator()).build();
        }
    }

    public Sprite[] onCreateChild() {
        Sprite[] spriteArr = new Cube[4];
        for (int i = 0; i < spriteArr.length; i++) {
            spriteArr[i] = new Cube();
            if (VERSION.SDK_INT >= 24) {
                spriteArr[i].setAnimationDelay(i * 300);
            } else {
                spriteArr[i].setAnimationDelay((i * 300) - 1200);
            }
        }
        return spriteArr;
    }

    protected void onBoundsChange(Rect rect) {
        int width;
        int height;
        super.onBoundsChange(rect);
        rect = clipSquare(rect);
        int min = Math.min(rect.width(), rect.height());
        if (this.wrapContent) {
            min = (int) Math.sqrt((double) ((min * min) / 2));
            width = (rect.width() - min) / 2;
            height = (rect.height() - min) / 2;
            rect = new Rect(rect.left + width, rect.top + height, rect.right - width, rect.bottom - height);
        }
        min /= 2;
        width = (rect.left + min) + 1;
        height = (rect.top + min) + 1;
        for (min = 0; min < getChildCount(); min++) {
            Sprite childAt = getChildAt(min);
            childAt.setDrawBounds(rect.left, rect.top, width, height);
            childAt.setPivotX((float) childAt.getDrawBounds().right);
            childAt.setPivotY((float) childAt.getDrawBounds().bottom);
        }
    }

    public void drawChild(Canvas canvas) {
        Rect clipSquare = clipSquare(getBounds());
        for (int i = 0; i < getChildCount(); i++) {
            int save = canvas.save();
            canvas.rotate((float) ((i * 90) + 45), (float) clipSquare.centerX(), (float) clipSquare.centerY());
            getChildAt(i).draw(canvas);
            canvas.restoreToCount(save);
        }
    }
}
