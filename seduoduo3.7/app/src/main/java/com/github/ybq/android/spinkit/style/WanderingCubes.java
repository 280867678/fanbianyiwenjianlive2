package com.github.ybq.android.spinkit.style;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import com.github.ybq.android.spinkit.animation.SpriteAnimatorBuilder;
import com.github.ybq.android.spinkit.sprite.RectSprite;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.sprite.SpriteContainer;

/* loaded from: classes.dex */
public class WanderingCubes extends SpriteContainer {

    /* loaded from: classes.dex */
    private class Cube extends RectSprite {

        /* renamed from: H */
        public int f13297H;

        public Cube(int i) {
            this.f13297H = i;
        }

        @Override // com.github.ybq.android.spinkit.sprite.RectSprite, com.github.ybq.android.spinkit.sprite.Sprite
        /* renamed from: p */
        public ValueAnimator mo31184p() {
            float[] fArr = {0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
            SpriteAnimatorBuilder b = new SpriteAnimatorBuilder(this).m31263b(fArr, 0, -90, -179, -180, -270, -360);
            Float valueOf = Float.valueOf(0.0f);
            Float valueOf2 = Float.valueOf(0.75f);
            SpriteAnimatorBuilder d = b.m31262c(fArr, valueOf, valueOf2, valueOf2, valueOf2, valueOf, valueOf).m31260d(fArr, valueOf, valueOf, valueOf2, valueOf2, valueOf2, valueOf);
            Float valueOf3 = Float.valueOf(1.0f);
            Float valueOf4 = Float.valueOf(0.5f);
            SpriteAnimatorBuilder a = d.m31266a(fArr, valueOf3, valueOf4, valueOf3, valueOf3, valueOf4, valueOf3).m31271a(1800L).m31269a(fArr);
            if (Build.VERSION.SDK_INT >= 24) {
                a.m31273a(this.f13297H);
            }
            return a.m31274a();
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: a */
    public void mo31186a(Sprite... spriteArr) {
        super.mo31186a(spriteArr);
        if (Build.VERSION.SDK_INT < 24) {
            spriteArr[1].m31247a(-900);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer, com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Rect a = m31245a(rect);
        super.onBoundsChange(a);
        for (int i = 0; i < m31189r(); i++) {
            Sprite h = m31190h(i);
            int i2 = a.left;
            h.m31246a(i2, a.top, (a.width() / 4) + i2, a.top + (a.height() / 4));
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: t */
    public Sprite[] mo31185t() {
        return new Sprite[]{new Cube(0), new Cube(3)};
    }
}
