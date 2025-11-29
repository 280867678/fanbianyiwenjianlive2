package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

/* loaded from: classes.dex */
public class ChasingDots extends SpriteContainer {

    /* loaded from: classes.dex */
    private class Dot extends CircleSprite {
        public Dot() {
            m31240c(0.0f);
        }

        @Override // com.github.ybq.android.spinkit.sprite.CircleSprite, com.github.ybq.android.spinkit.sprite.Sprite
        /* renamed from: p */
        public ValueAnimator mo31184p() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(0.0f);
            return spriteAnimatorBuilder.m31266a(fArr, valueOf, Float.valueOf(1.0f), valueOf).m31271a(2000L).m31269a(fArr).m31274a();
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: a */
    public void mo31186a(Sprite... spriteArr) {
        super.mo31186a(spriteArr);
        if (Build.VERSION.SDK_INT >= 24) {
            spriteArr[1].m31247a(1000);
        } else {
            spriteArr[1].m31247a(-1000);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer, com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m31245a(rect);
        int width = (int) (a.width() * 0.6f);
        Sprite h = m31190h(0);
        int i = a.right;
        int i2 = a.top;
        h.m31246a(i - width, i2, i, i2 + width);
        Sprite h2 = m31190h(1);
        int i3 = a.right;
        int i4 = a.bottom;
        h2.m31246a(i3 - width, i4 - width, i3, i4);
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer, com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: p */
    public ValueAnimator mo31184p() {
        return new SpriteAnimatorBuilder(this).m31263b(new float[]{0.0f, 1.0f}, 0, 360).m31271a(2000L).m31270a(new LinearInterpolator()).m31274a();
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: t */
    public Sprite[] mo31185t() {
        return new Sprite[]{new Dot(), new Dot()};
    }
}
