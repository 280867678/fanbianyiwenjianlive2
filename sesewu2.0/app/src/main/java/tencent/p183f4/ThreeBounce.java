package tencent.p183f4;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.CircleSprite;
import tencent.p151e4.Sprite;
import tencent.p151e4.SpriteContainer;

/* renamed from: tencent.f4.m */
/* loaded from: classes.dex */
public class ThreeBounce extends SpriteContainer {

    /* compiled from: ThreeBounce.java */
    /* renamed from: tencent.f4.m$a */
    /* loaded from: classes.dex */
    public class C1837a extends CircleSprite {
        public C1837a(ThreeBounce mVar) {
            m8945g(0.0f);
        }

        @Override // tencent.p151e4.Sprite
        /* renamed from: d */
        public ValueAnimator mo8727d() {
            float[] fArr = {0.0f, 0.4f, 0.8f, 1.0f};
            SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(0.0f);
            cVar.m9524d(fArr, Sprite.f8217z, new Float[]{valueOf, Float.valueOf(1.0f), valueOf, valueOf});
            cVar.f6499c = 1400L;
            cVar.m9526b(fArr);
            return cVar.m9527a();
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: k */
    public void mo8729k(Sprite... fVarArr) {
        fVarArr[1].f8223f = 160;
        fVarArr[2].f8223f = 320;
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        return new Sprite[]{new C1837a(this), new C1837a(this), new C1837a(this)};
    }

    @Override // tencent.p151e4.SpriteContainer, tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m8947a(rect);
        int width = a.width() / 8;
        int centerY = a.centerY() - width;
        int centerY2 = a.centerY() + width;
        for (int i = 0; i < m8938j(); i++) {
            int width2 = ((a.width() * i) / 3) + a.left;
            m8939i(i).m8946f(width2, centerY, (width * 2) + width2, centerY2);
        }
    }
}
