package android.support.transition;

import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.AbstractC0213ak;
import android.util.Property;

@AbstractC0213ak(m72229a = 21)
/* renamed from: android.support.transition.w */
/* loaded from: classes3.dex */
class C0672w implements AbstractC0673x {
    @Override // android.support.transition.AbstractC0673x
    /* renamed from: a */
    public PropertyValuesHolder mo70543a(Property<?, PointF> property, Path path) {
        return PropertyValuesHolder.ofObject(property, (TypeConverter) null, path);
    }
}
