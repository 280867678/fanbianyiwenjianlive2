package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class Wave extends SpriteContainer {

    /* loaded from: classes.dex */
    private class WaveItem extends RectSprite {
        public WaveItem() {
            m31234e(0.4f);
        }

        @Override // com.github.ybq.android.spinkit.sprite.RectSprite, com.github.ybq.android.spinkit.sprite.Sprite
        /* renamed from: p */
        public ValueAnimator mo31184p() {
            float[] fArr = {0.0f, 0.2f, 0.4f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(0.4f);
            return spriteAnimatorBuilder.m31264b(fArr, valueOf, Float.valueOf(1.0f), valueOf, valueOf).m31271a(1200L).m31269a(fArr).m31274a();
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer, com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m31245a(rect);
        int width = a.width() / m31189r();
        int width2 = ((a.width() / 5) * 3) / 5;
        for (int i = 0; i < m31189r(); i++) {
            Sprite h = m31190h(i);
            int i2 = a.left + (i * width) + (width / 5);
            h.m31246a(i2, a.top, i2 + width2, a.bottom);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: t */
    public Sprite[] mo31185t() {
        WaveItem[] waveItemArr = new WaveItem[5];
        for (int i = 0; i < waveItemArr.length; i++) {
            waveItemArr[i] = new WaveItem();
            if (Build.VERSION.SDK_INT >= 24) {
                waveItemArr[i].m31247a((i * 100) + IjkMediaCodecInfo.RANK_LAST_CHANCE);
            } else {
                waveItemArr[i].m31247a((i * 100) - 1200);
            }
        }
        return waveItemArr;
    }
}
