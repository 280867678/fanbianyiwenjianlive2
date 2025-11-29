package androidx.transition;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

class RectEvaluator implements TypeEvaluator<Rect> {
    private Rect mRect;

    RectEvaluator() {
    }

    RectEvaluator(Rect rect) {
        this.mRect = rect;
    }

    public Rect evaluate(float f, Rect rect, Rect rect2) {
        int i = rect.left;
        i += (int) (((float) (rect2.left - i)) * f);
        int i2 = rect.top;
        i2 += (int) (((float) (rect2.top - i2)) * f);
        int i3 = rect.right;
        i3 += (int) (((float) (rect2.right - i3)) * f);
        rect = rect.bottom;
        rect += (int) (((float) (rect2.bottom - rect)) * f);
        f = this.mRect;
        if (f == null) {
            return new Rect(i, i2, i3, rect);
        }
        f.set(i, i2, i3, rect);
        return this.mRect;
    }
}
