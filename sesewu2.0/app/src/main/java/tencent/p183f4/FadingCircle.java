package tencent.p183f4;

import android.animation.ValueAnimator;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p087c4.SpriteAnimatorBuilder;
import tencent.p151e4.CircleLayoutContainer;
import tencent.p151e4.CircleSprite;
import tencent.p151e4.Sprite;

/* renamed from: tencent.f4.e */
/* loaded from: classes.dex */
public class FadingCircle extends CircleLayoutContainer {

    /* compiled from: FadingCircle.java */
    /* renamed from: tencent.f4.e$a */
    /* loaded from: classes.dex */
    public class C1835a extends CircleSprite {
        public C1835a(FadingCircle eVar) {
            this.f8232o = 0;
            m8948i();
        }

        @Override // tencent.p151e4.Sprite
        /* renamed from: d */
        public ValueAnimator mo8727d() {
            float[] fArr = {0.0f, 0.39f, 0.4f, 1.0f};
            SpriteAnimatorBuilder cVar = new SpriteAnimatorBuilder(this);
            cVar.m9523e(fArr, Sprite.f8209A, new Integer[]{0, 0, Integer.valueOf((int) NeuQuant.maxnetpos), 0});
            cVar.f6499c = 1200L;
            cVar.m9526b(fArr);
            return cVar.m9527a();
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        C1835a[] aVarArr = new C1835a[12];
        for (int i = 0; i < 12; i++) {
            aVarArr[i] = new C1835a(this);
            aVarArr[i].f8223f = i * 100;
        }
        return aVarArr;
    }
}
