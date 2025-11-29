package e.v.g;

import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Rect;

/* compiled from: RectEvaluator.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class f implements TypeEvaluator<Rect> {

    /* renamed from: a  reason: collision with root package name */
    public Rect f14183a;

    /* renamed from: a */
    public Rect evaluate(float f2, Rect rect, Rect rect2) {
        int i2 = rect.left;
        int i3 = i2 + ((int) ((rect2.left - i2) * f2));
        int i4 = rect.top;
        int i5 = i4 + ((int) ((rect2.top - i4) * f2));
        int i6 = rect.right;
        int i7 = i6 + ((int) ((rect2.right - i6) * f2));
        int i8 = rect.bottom;
        int i9 = i8 + ((int) ((rect2.bottom - i8) * f2));
        Rect rect3 = this.f14183a;
        if (rect3 == null) {
            return new Rect(i3, i5, i7, i9);
        }
        rect3.set(i3, i5, i7, i9);
        return this.f14183a;
    }
}
