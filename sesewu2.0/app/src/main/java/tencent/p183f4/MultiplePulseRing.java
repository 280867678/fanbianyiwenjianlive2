package tencent.p183f4;

import tencent.p151e4.Sprite;
import tencent.p151e4.SpriteContainer;

/* renamed from: tencent.f4.h */
/* loaded from: classes.dex */
public class MultiplePulseRing extends SpriteContainer {
    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: k */
    public void mo8729k(Sprite... fVarArr) {
        int i = 0;
        while (i < fVarArr.length) {
            Sprite fVar = fVarArr[i];
            i++;
            fVar.f8223f = i * 200;
        }
    }

    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: l */
    public Sprite[] mo8728l() {
        return new Sprite[]{new PulseRing(), new PulseRing(), new PulseRing()};
    }
}
