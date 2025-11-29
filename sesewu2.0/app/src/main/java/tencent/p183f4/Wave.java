package tencent.p183f4;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.RectSprite;
import tencent.p151e4.Sprite;
import tencent.p151e4.SpriteContainer;

/* renamed from: tencent.f4.o */
/* loaded from: classes.dex */
public class Wave extends SpriteContainer {

    /* compiled from: Wave.java */
    /* renamed from: tencent.f4.o$a */
    /* loaded from: classes.dex */
    public class C1839a extends RectSprite {
        public C1839a(Wave oVar) {
            this.f8220c = 0.4f;
        }

        @Override // tencent.p151e4.Sprite
        /* renamed from: d */
        public ValueAnimator mo8727d() {
            float[] fArr = {0.0f, 0.2f, 0.4f, 1.0f};
            SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(0.4f);
            cVar.m9524d(fArr, Sprite.f8216y, new Float[]{valueOf, Float.valueOf(1.0f), valueOf, valueOf});
            cVar.f6499c = 1200L;
            cVar.m9526b(fArr);
            return cVar.m9527a();
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        C1839a[] aVarArr = new C1839a[5];
        for (int i = 0; i < 5; i++) {
            aVarArr[i] = new C1839a(this);
            aVarArr[i].f8223f = (i * 100) + 600;
        }
        return aVarArr;
    }

    @Override // tencent.p151e4.SpriteContainer, tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m8947a(rect);
        int width = a.width() / m8938j();
        int width2 = ((a.width() / 5) * 3) / 5;
        for (int i = 0; i < m8938j(); i++) {
            Sprite i2 = m8939i(i);
            int i3 = (width / 5) + (i * width) + a.left;
            i2.m8946f(i3, a.top, i3 + width2, a.bottom);
        }
    }
}
