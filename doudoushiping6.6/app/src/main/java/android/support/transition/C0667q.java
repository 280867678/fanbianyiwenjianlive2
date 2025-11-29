package android.support.transition;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.AbstractC0213ak;
import android.util.Property;

@AbstractC0213ak(m72229a = 21)
/* renamed from: android.support.transition.q */
/* loaded from: classes3.dex */
class C0667q implements AbstractC0668s {
    @Override // android.support.transition.AbstractC0668s
    /* renamed from: a */
    public <T> ObjectAnimator mo70547a(T t, Property<T, PointF> property, Path path) {
        return ObjectAnimator.ofObject(t, property, (TypeConverter) null, path);
    }
}
