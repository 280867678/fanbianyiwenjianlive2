package e.t.a.h.f.i.b.e;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import e.t.a.h.f.i.b.g.b;

/* compiled from: IMGHomingAnimator.java */
/* loaded from: classes2.dex */
public class a extends ValueAnimator {

    /* renamed from: b  reason: collision with root package name */
    public boolean f13109b = false;

    /* renamed from: c  reason: collision with root package name */
    public b f13110c;

    public a() {
        setInterpolator(new AccelerateDecelerateInterpolator());
    }

    public void a(e.t.a.h.f.i.b.g.a aVar, e.t.a.h.f.i.b.g.a aVar2) {
        setObjectValues(aVar, aVar2);
        this.f13109b = e.t.a.h.f.i.b.g.a.a(aVar, aVar2);
    }

    @Override // android.animation.ValueAnimator
    public void setObjectValues(Object... objArr) {
        super.setObjectValues(objArr);
        if (this.f13110c == null) {
            this.f13110c = new b();
        }
        setEvaluator(this.f13110c);
    }

    public boolean a() {
        return this.f13109b;
    }
}
