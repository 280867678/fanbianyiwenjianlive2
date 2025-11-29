package tencent.p183f4;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.Log;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.RectSprite;
import tencent.p151e4.Sprite;
import tencent.p151e4.SpriteContainer;

/* renamed from: tencent.f4.n */
/* loaded from: classes.dex */
public class WanderingCubes extends SpriteContainer {

    /* compiled from: WanderingCubes.java */
    /* renamed from: tencent.f4.n$a */
    /* loaded from: classes.dex */
    public class C1838a extends RectSprite {

        /* renamed from: O */
        public int f8771O;

        public C1838a(WanderingCubes nVar, int i) {
            this.f8771O = i;
        }

        @Override // tencent.p151e4.Sprite
        /* renamed from: d */
        public ValueAnimator mo8727d() {
            float[] fArr = {0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
            SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
            int i = 0;
            cVar.m9523e(fArr, Sprite.f8212u, new Integer[]{0, -90, -179, -180, -270, -360});
            Float valueOf = Float.valueOf(0.0f);
            Float valueOf2 = Float.valueOf(0.75f);
            cVar.m9524d(fArr, Sprite.f8214w, new Float[]{valueOf, valueOf2, valueOf2, valueOf2, valueOf, valueOf});
            cVar.m9524d(fArr, Sprite.f8215x, new Float[]{valueOf, valueOf, valueOf2, valueOf2, valueOf2, valueOf});
            Float valueOf3 = Float.valueOf(1.0f);
            Float valueOf4 = Float.valueOf(0.5f);
            cVar.m9524d(fArr, Sprite.f8217z, new Float[]{valueOf3, valueOf4, valueOf3, valueOf3, valueOf4, valueOf3});
            cVar.f6499c = 1800L;
            cVar.m9526b(fArr);
            int i2 = this.f8771O;
            if (i2 < 0) {
                Log.w("SpriteAnimatorBuilder", "startFrame should always be non-negative");
            } else {
                i = i2;
            }
            cVar.f6500d = i;
            return cVar.m9527a();
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: k */
    public void mo8729k(Sprite... fVarArr) {
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        return new Sprite[]{new C1838a(this, 0), new C1838a(this, 3)};
    }

    @Override // tencent.p151e4.SpriteContainer, tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Rect a = m8947a(rect);
        super.onBoundsChange(a);
        for (int i = 0; i < m8938j(); i++) {
            Sprite i2 = m8939i(i);
            int i3 = a.left;
            i2.m8946f(i3, a.top, (a.width() / 4) + i3, (a.height() / 4) + a.top);
        }
    }
}
