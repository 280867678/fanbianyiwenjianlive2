package tencent.p183f4;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.RectSprite;
import tencent.p151e4.Sprite;
import tencent.p151e4.SpriteContainer;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.f4.c */
/* loaded from: classes.dex */
public class CubeGrid extends SpriteContainer {

    /* compiled from: CubeGrid.java */
    /* renamed from: tencent.f4.c$b */
    /* loaded from: classes.dex */
    public class C1833b extends RectSprite {
        public C1833b(CubeGrid cVar, C1832a aVar) {
        }

        @Override // tencent.p151e4.Sprite
        /* renamed from: d */
        public ValueAnimator mo8727d() {
            float[] fArr = {0.0f, 0.35f, 0.7f, 1.0f};
            SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(1.0f);
            cVar.m9524d(fArr, Sprite.f8217z, new Float[]{valueOf, Float.valueOf(0.0f), valueOf, valueOf});
            cVar.f6499c = 1300L;
            cVar.m9526b(fArr);
            return cVar.m9527a();
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        int[] iArr = {200, IjkMediaCodecInfo.RANK_SECURE, 400, 100, 200, IjkMediaCodecInfo.RANK_SECURE, 0, 100, 200};
        C1833b[] bVarArr = new C1833b[9];
        for (int i = 0; i < 9; i++) {
            bVarArr[i] = new C1833b(this, null);
            bVarArr[i].f8223f = iArr[i];
        }
        return bVarArr;
    }

    @Override // tencent.p151e4.SpriteContainer, tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m8947a(rect);
        int width = (int) (a.width() * 0.33f);
        int height = (int) (a.height() * 0.33f);
        for (int i = 0; i < m8938j(); i++) {
            int i2 = ((i % 3) * width) + a.left;
            int i3 = ((i / 3) * height) + a.top;
            m8939i(i).m8946f(i2, i3, i2 + width, i3 + height);
        }
    }
}
