package android.support.transition;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.AbstractC0213ak;
import android.util.Property;

@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.p */
/* loaded from: classes3.dex */
class C0666p implements AbstractC0668s {
    @Override // android.support.transition.AbstractC0668s
    /* renamed from: a */
    public <T> ObjectAnimator mo70547a(T t, Property<T, PointF> property, Path path) {
        return ObjectAnimator.ofFloat(t, new C0669t(property, path), 0.0f, 1.0f);
    }
}
