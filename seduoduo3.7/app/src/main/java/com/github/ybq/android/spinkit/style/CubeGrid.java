package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public class CubeGrid extends SpriteContainer {

    /* loaded from: classes.dex */
    private class GridItem extends RectSprite {
        public GridItem() {
        }

        @Override // com.github.ybq.android.spinkit.sprite.RectSprite, com.github.ybq.android.spinkit.sprite.Sprite
        /* renamed from: p */
        public ValueAnimator mo31184p() {
            float[] fArr = {0.0f, 0.35f, 0.7f, 1.0f};
            SpriteAnimatorBuilder spriteAnimatorBuilder = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(1.0f);
            return spriteAnimatorBuilder.m31266a(fArr, valueOf, Float.valueOf(0.0f), valueOf, valueOf).m31271a(1300L).m31269a(fArr).m31274a();
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer, com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m31245a(rect);
        int width = (int) (a.width() * 0.33f);
        int height = (int) (a.height() * 0.33f);
        for (int i = 0; i < m31189r(); i++) {
            int i2 = a.left + ((i % 3) * width);
            int i3 = a.top + ((i / 3) * height);
            m31190h(i).m31246a(i2, i3, i2 + width, i3 + height);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: t */
    public Sprite[] mo31185t() {
        int[] iArr = {200, 300, TbsListener.ErrorCode.INFO_CODE_BASE, 100, 200, 300, 0, 100, 200};
        GridItem[] gridItemArr = new GridItem[9];
        for (int i = 0; i < gridItemArr.length; i++) {
            gridItemArr[i] = new GridItem();
            gridItemArr[i].m31247a(iArr[i]);
        }
        return gridItemArr;
    }
}
