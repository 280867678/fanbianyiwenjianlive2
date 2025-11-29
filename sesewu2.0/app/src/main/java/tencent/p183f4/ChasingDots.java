package tencent.p183f4;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.animation.LinearInterpolator;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.CircleSprite;
import tencent.p151e4.Sprite;
import tencent.p151e4.SpriteContainer;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.f4.a */
/* loaded from: classes.dex */
public class ChasingDots extends SpriteContainer {

    /* compiled from: ChasingDots.java */
    /* renamed from: tencent.f4.a$a */
    /* loaded from: classes.dex */
    public class C1830a extends CircleSprite {
        public C1830a(ChasingDots aVar) {
            m8945g(0.0f);
        }

        @Override // tencent.p151e4.Sprite
        /* renamed from: d */
        public ValueAnimator mo8727d() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(0.0f);
            cVar.m9524d(fArr, Sprite.f8217z, new Float[]{valueOf, Float.valueOf(1.0f), valueOf});
            cVar.f6499c = 2000L;
            cVar.m9526b(fArr);
            return cVar.m9527a();
        }
    }

    @Override // tencent.p151e4.SpriteContainer, tencent.p151e4.Sprite
    /* renamed from: d */
    public ValueAnimator mo8727d() {
        SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
        cVar.m9523e(new float[]{0.0f, 1.0f}, Sprite.f8212u, new Integer[]{0, 360});
        cVar.f6499c = 2000L;
        cVar.f6498b = new LinearInterpolator();
        return cVar.m9527a();
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: k */
    public void mo8729k(Sprite... fVarArr) {
        fVarArr[1].f8223f = IjkMediaCodecInfo.RANK_MAX;
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        return new Sprite[]{new C1830a(this), new C1830a(this)};
    }

    @Override // tencent.p151e4.SpriteContainer, tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m8947a(rect);
        int width = (int) (a.width() * 0.6f);
        Sprite i = m8939i(0);
        int i2 = a.right;
        int i3 = a.top;
        i.m8946f(i2 - width, i3, i2, i3 + width);
        Sprite i4 = m8939i(1);
        int i5 = a.right;
        int i6 = a.bottom;
        i4.m8946f(i5 - width, i6 - width, i5, i6);
    }
}
