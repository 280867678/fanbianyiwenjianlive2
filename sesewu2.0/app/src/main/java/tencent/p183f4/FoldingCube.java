package tencent.p183f4;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.animation.LinearInterpolator;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.RectSprite;
import tencent.p151e4.Sprite;
import tencent.p151e4.SpriteContainer;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.f4.f */
/* loaded from: classes.dex */
public class FoldingCube extends SpriteContainer {

    /* compiled from: FoldingCube.java */
    /* renamed from: tencent.f4.f$a */
    /* loaded from: classes.dex */
    public class C1836a extends RectSprite {
        public C1836a(FoldingCube fVar) {
            this.f8232o = 0;
            m8948i();
            this.f8224g = -180;
        }

        @Override // tencent.p151e4.Sprite
        /* renamed from: d */
        public ValueAnimator mo8727d() {
            float[] fArr = {0.0f, 0.1f, 0.25f, 0.75f, 0.9f, 1.0f};
            SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
            Integer valueOf = Integer.valueOf((int) NeuQuant.maxnetpos);
            cVar.m9523e(fArr, Sprite.f8209A, new Integer[]{0, 0, valueOf, valueOf, 0, 0});
            cVar.m9523e(fArr, Sprite.f8211t, new Integer[]{-180, -180, 0, 0, 0, 0});
            cVar.m9523e(fArr, Sprite.f8213v, new Integer[]{0, 0, 0, 0, 180, 180});
            cVar.f6499c = 2400L;
            cVar.f6498b = new LinearInterpolator();
            return cVar.m9527a();
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: h */
    public void mo8730h(Canvas canvas) {
        Rect a = m8947a(getBounds());
        for (int i = 0; i < m8938j(); i++) {
            int save = canvas.save();
            canvas.rotate((i * 90) + 45, a.centerX(), a.centerY());
            m8939i(i).draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        C1836a[] aVarArr = new C1836a[4];
        for (int i = 0; i < 4; i++) {
            aVarArr[i] = new C1836a(this);
            aVarArr[i].f8223f = i * IjkMediaCodecInfo.RANK_SECURE;
        }
        return aVarArr;
    }

    @Override // tencent.p151e4.SpriteContainer, tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m8947a(rect);
        int min = Math.min(a.width(), a.height()) / 2;
        int i = a.left + min + 1;
        int i2 = a.top + min + 1;
        for (int i3 = 0; i3 < m8938j(); i3++) {
            Sprite i4 = m8939i(i3);
            i4.m8946f(a.left, a.top, i, i2);
            Rect rect2 = i4.f8233p;
            i4.f8221d = rect2.right;
            i4.f8222e = rect2.bottom;
        }
    }
}
