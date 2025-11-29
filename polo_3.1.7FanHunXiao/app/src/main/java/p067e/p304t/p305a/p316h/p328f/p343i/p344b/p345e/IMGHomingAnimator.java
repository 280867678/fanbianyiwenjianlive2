package p067e.p304t.p305a.p316h.p328f.p343i.p344b.p345e;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p347g.IMGHoming;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p347g.IMGHomingEvaluator;

/* renamed from: e.t.a.h.f.i.b.e.a */
/* loaded from: classes2.dex */
public class IMGHomingAnimator extends ValueAnimator {

    /* renamed from: b */
    public boolean f19024b = false;

    /* renamed from: c */
    public IMGHomingEvaluator f19025c;

    public IMGHomingAnimator() {
        setInterpolator(new AccelerateDecelerateInterpolator());
    }

    /* renamed from: a */
    public void m2885a(IMGHoming aVar, IMGHoming aVar2) {
        setObjectValues(aVar, aVar2);
        this.f19024b = IMGHoming.m2866a(aVar, aVar2);
    }

    @Override // android.animation.ValueAnimator
    public void setObjectValues(Object... objArr) {
        super.setObjectValues(objArr);
        if (this.f19025c == null) {
            this.f19025c = new IMGHomingEvaluator();
        }
        setEvaluator(this.f19025c);
    }

    /* renamed from: a */
    public boolean m2886a() {
        return this.f19024b;
    }
}
