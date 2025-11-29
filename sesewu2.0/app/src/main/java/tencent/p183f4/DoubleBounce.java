package tencent.p183f4;

import android.animation.ValueAnimator;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.CircleSprite;
import tencent.p151e4.Sprite;
import tencent.p151e4.SpriteContainer;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.f4.d */
/* loaded from: classes.dex */
public class DoubleBounce extends SpriteContainer {

    /* compiled from: DoubleBounce.java */
    /* renamed from: tencent.f4.d$a */
    /* loaded from: classes.dex */
    public class C1834a extends CircleSprite {
        public C1834a(DoubleBounce dVar) {
            this.f8232o = 153;
            m8948i();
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

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: k */
    public void mo8729k(Sprite... fVarArr) {
        fVarArr[1].f8223f = IjkMediaCodecInfo.RANK_MAX;
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        return new Sprite[]{new C1834a(this), new C1834a(this)};
    }
}
