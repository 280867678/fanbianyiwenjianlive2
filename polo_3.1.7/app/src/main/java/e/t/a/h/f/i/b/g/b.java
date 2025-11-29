package e.t.a.h.f.i.b.g;

import android.animation.TypeEvaluator;

/* compiled from: IMGHomingEvaluator.java */
/* loaded from: classes2.dex */
public class b implements TypeEvaluator<a> {

    /* renamed from: a  reason: collision with root package name */
    public a f13120a;

    /* renamed from: a */
    public a evaluate(float f2, a aVar, a aVar2) {
        float f3 = aVar.f13116a;
        float f4 = f3 + ((aVar2.f13116a - f3) * f2);
        float f5 = aVar.f13117b;
        float f6 = f5 + ((aVar2.f13117b - f5) * f2);
        float f7 = aVar.f13118c;
        float f8 = f7 + ((aVar2.f13118c - f7) * f2);
        float f9 = aVar.f13119d;
        float f10 = f9 + (f2 * (aVar2.f13119d - f9));
        a aVar3 = this.f13120a;
        if (aVar3 == null) {
            this.f13120a = new a(f4, f6, f8, f10);
        } else {
            aVar3.a(f4, f6, f8, f10);
        }
        return this.f13120a;
    }
}
