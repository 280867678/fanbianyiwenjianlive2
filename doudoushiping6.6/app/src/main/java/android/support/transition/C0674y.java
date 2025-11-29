package android.support.transition;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import android.support.annotation.AbstractC0213ak;

@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.y */
/* loaded from: classes3.dex */
class C0674y implements TypeEvaluator<Rect> {

    /* renamed from: a */
    private Rect f2726a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0674y() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0674y(Rect rect) {
        this.f2726a = rect;
    }

    /* renamed from: a */
    public Rect evaluate(float f, Rect rect, Rect rect2) {
        int i = rect.left + ((int) ((rect2.left - rect.left) * f));
        int i2 = rect.top + ((int) ((rect2.top - rect.top) * f));
        int i3 = rect.right + ((int) ((rect2.right - rect.right) * f));
        int i4 = rect.bottom + ((int) ((rect2.bottom - rect.bottom) * f));
        Rect rect3 = this.f2726a;
        if (rect3 == null) {
            return new Rect(i, i2, i3, i4);
        }
        rect3.set(i, i2, i3, i4);
        return this.f2726a;
    }
}
