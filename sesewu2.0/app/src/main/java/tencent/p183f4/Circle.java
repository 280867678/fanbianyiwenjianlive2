package tencent.p183f4;

import android.animation.ValueAnimator;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.CircleLayoutContainer;
import tencent.p151e4.CircleSprite;
import tencent.p151e4.Sprite;

/* renamed from: tencent.f4.b */
/* loaded from: classes.dex */
public class Circle extends CircleLayoutContainer {

    /* compiled from: Circle.java */
    /* renamed from: tencent.f4.b$a */
    /* loaded from: classes.dex */
    public class C1831a extends CircleSprite {
        public C1831a(Circle bVar) {
            m8945g(0.0f);
        }

        @Override // tencent.p151e4.Sprite
        /* renamed from: d */
        public ValueAnimator mo8727d() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
            Float valueOf = Float.valueOf(0.0f);
            cVar.m9524d(fArr, Sprite.f8217z, new Float[]{valueOf, Float.valueOf(1.0f), valueOf});
            cVar.f6499c = 1200L;
            cVar.m9526b(fArr);
            return cVar.m9527a();
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        C1831a[] aVarArr = new C1831a[12];
        for (int i = 0; i < 12; i++) {
            aVarArr[i] = new C1831a(this);
            aVarArr[i].f8223f = i * 100;
        }
        return aVarArr;
    }
}
