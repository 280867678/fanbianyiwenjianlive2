package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.support.p004v4.media.session.MediaSessionCompat;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.CircleSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public class ThreeBounce extends SpriteContainer {

    /* loaded from: classes.dex */
    private class Bounce extends CircleSprite {
        public Bounce() {
            m31240c(0.0f);
        }

        @Override // com.github.ybq.android.spinkit.sprite.CircleSprite, com.github.ybq.android.spinkit.sprite.Sprite
        /* renamed from: p */
        public ValueAnimator mo31184p() {
            float[] fArr = {0.0f, 0.4f, 0.8f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(0.0f);
            return spriteAnimatorBuilder.m31266a(fArr, valueOf, Float.valueOf(1.0f), valueOf, valueOf).m31271a(1400L).m31269a(fArr).m31274a();
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: a */
    public void mo31186a(Sprite... spriteArr) {
        super.mo31186a(spriteArr);
        spriteArr[1].m31247a(TbsListener.ErrorCode.STARTDOWNLOAD_1);
        spriteArr[2].m31247a(MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer, com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m31245a(rect);
        int width = a.width() / 8;
        int centerY = a.centerY() - width;
        int centerY2 = a.centerY() + width;
        for (int i = 0; i < m31189r(); i++) {
            int width2 = ((a.width() * i) / 3) + a.left;
            m31190h(i).m31246a(width2, centerY, (width * 2) + width2, centerY2);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: t */
    public Sprite[] mo31185t() {
        return new Sprite[]{new Bounce(), new Bounce(), new Bounce()};
    }
}
