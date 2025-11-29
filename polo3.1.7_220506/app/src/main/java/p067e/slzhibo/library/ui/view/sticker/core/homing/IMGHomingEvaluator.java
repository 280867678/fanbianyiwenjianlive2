package p067e.slzhibo.library.ui.view.sticker.core.homing;

import android.animation.TypeEvaluator;

/* renamed from: e.t.a.h.f.i.b.g.b */
/* loaded from: classes2.dex */
public class IMGHomingEvaluator implements TypeEvaluator<IMGHoming> {

    /* renamed from: a */
    public IMGHoming f19043a;

    /* renamed from: a */
    public IMGHoming evaluate(float f, IMGHoming aVar, IMGHoming aVar2) {
        float f2 = aVar.f19039a;
        float f3 = f2 + ((aVar2.f19039a - f2) * f);
        float f4 = aVar.f19040b;
        float f5 = f4 + ((aVar2.f19040b - f4) * f);
        float f6 = aVar.f19041c;
        float f7 = f6 + ((aVar2.f19041c - f6) * f);
        float f8 = aVar.f19042d;
        float f9 = f8 + (f * (aVar2.f19042d - f8));
        IMGHoming aVar3 = this.f19043a;
        if (aVar3 == null) {
            this.f19043a = new IMGHoming(f3, f5, f7, f9);
        } else {
            aVar3.m2868a(f3, f5, f7, f9);
        }
        return this.f19043a;
    }
}
