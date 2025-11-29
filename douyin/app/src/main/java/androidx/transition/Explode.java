package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class Explode extends Visibility {
    private static final TimeInterpolator s1 = new DecelerateInterpolator();
    private static final TimeInterpolator t1 = new AccelerateInterpolator();
    private static final String u1 = "android:explode:screenBounds";
    private int[] r1;

    public Explode() {
        this.r1 = new int[2];
        a(new b());
    }

    private void e(w wVar) {
        View view = wVar.f2070b;
        view.getLocationOnScreen(this.r1);
        int[] iArr = this.r1;
        int i = iArr[0];
        int i2 = iArr[1];
        wVar.f2069a.put(u1, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void a(@NonNull w wVar) {
        super.a(wVar);
        e(wVar);
    }

    @Override // androidx.transition.Visibility
    public Animator b(ViewGroup viewGroup, View view, w wVar, w wVar2) {
        float f;
        float f2;
        if (wVar == null) {
            return null;
        }
        Rect rect = (Rect) wVar.f2069a.get(u1);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) wVar.f2070b.getTag(R.id.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - rect.left) + translationX;
            f = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f2 = translationX;
            f = translationY;
        }
        a(viewGroup, rect, this.r1);
        int[] iArr2 = this.r1;
        return y.a(view, wVar, i, i2, translationX, translationY, f2 + iArr2[0], f + iArr2[1], t1);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void c(@NonNull w wVar) {
        super.c(wVar);
        e(wVar);
    }

    @Override // androidx.transition.Visibility
    public Animator a(ViewGroup viewGroup, View view, w wVar, w wVar2) {
        if (wVar2 == null) {
            return null;
        }
        Rect rect = (Rect) wVar2.f2069a.get(u1);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        a(viewGroup, rect, this.r1);
        int[] iArr = this.r1;
        return y.a(view, wVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, s1);
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r1 = new int[2];
        a(new b());
    }

    private void a(View view, Rect rect, int[] iArr) {
        int i;
        int i2;
        view.getLocationOnScreen(this.r1);
        int[] iArr2 = this.r1;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect e = e();
        if (e == null) {
            i2 = (view.getWidth() / 2) + i3 + Math.round(view.getTranslationX());
            i = (view.getHeight() / 2) + i4 + Math.round(view.getTranslationY());
        } else {
            int centerX = e.centerX();
            i = e.centerY();
            i2 = centerX;
        }
        float centerX2 = rect.centerX() - i2;
        float centerY = rect.centerY() - i;
        if (centerX2 == 0.0f && centerY == 0.0f) {
            centerX2 = ((float) (Math.random() * 2.0d)) - 1.0f;
            centerY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float a2 = a(centerX2, centerY);
        float a3 = a(view, i2 - i3, i - i4);
        iArr[0] = Math.round((centerX2 / a2) * a3);
        iArr[1] = Math.round(a3 * (centerY / a2));
    }

    private static float a(View view, int i, int i2) {
        return a(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    private static float a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
