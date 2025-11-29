package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

/* loaded from: classes.dex */
public class FoldingCube extends SpriteContainer {

    /* renamed from: G */
    public boolean f13296G = false;

    /* loaded from: classes.dex */
    private class Cube extends RectSprite {
        public Cube() {
            setAlpha(0);
            m31236d(-180);
        }

        @Override // com.github.ybq.android.spinkit.sprite.RectSprite, com.github.ybq.android.spinkit.sprite.Sprite
        /* renamed from: p */
        public ValueAnimator mo31184p() {
            float[] fArr = {0.0f, 0.1f, 0.25f, 0.75f, 0.9f, 1.0f};
            return new SpriteAnimatorBuilder(this).m31265a(fArr, 0, 0, 255, 255, 0, 0).m31261c(fArr, -180, -180, 0, 0, 0, 0).m31259d(fArr, 0, 0, 0, 0, 180, 180).m31271a(2400L).m31270a(new LinearInterpolator()).m31274a();
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: b */
    public void mo31187b(Canvas canvas) {
        Rect a = m31245a(getBounds());
        for (int i = 0; i < m31189r(); i++) {
            int save = canvas.save();
            canvas.rotate((i * 90) + 45, a.centerX(), a.centerY());
            m31190h(i).draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer, com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m31245a(rect);
        int min = Math.min(a.width(), a.height());
        if (this.f13296G) {
            min = (int) Math.sqrt((min * min) / 2);
            int width = (a.width() - min) / 2;
            int height = (a.height() - min) / 2;
            a = new Rect(a.left + width, a.top + height, a.right - width, a.bottom - height);
        }
        int i = min / 2;
        int i2 = a.left + i + 1;
        int i3 = a.top + i + 1;
        for (int i4 = 0; i4 < m31189r(); i4++) {
            Sprite h = m31190h(i4);
            h.m31246a(a.left, a.top, i2, i3);
            h.m31248a(h.m31244b().right);
            h.m31243b(h.m31244b().bottom);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: t */
    public Sprite[] mo31185t() {
        Cube[] cubeArr = new Cube[4];
        for (int i = 0; i < cubeArr.length; i++) {
            cubeArr[i] = new Cube();
            if (Build.VERSION.SDK_INT >= 24) {
                cubeArr[i].m31247a(i * 300);
            } else {
                cubeArr[i].m31247a((i * 300) - 1200);
            }
        }
        return cubeArr;
    }
}
