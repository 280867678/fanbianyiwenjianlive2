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

    /* renamed from: M */
    public static final TimeInterpolator f5999M = new DecelerateInterpolator();

    /* renamed from: N */
    public static final TimeInterpolator f6000N = new AccelerateInterpolator();

    /* renamed from: O */
    public int[] f6001O;

    public Explode() {
        this.f6001O = new int[2];
        mo36479a(new CircularPropagation());
    }

    /* renamed from: d */
    private void m36593d(TransitionValues transitionValues) {
        View view = transitionValues.f6136b;
        view.getLocationOnScreen(this.f6001O);
        int[] iArr = this.f6001O;
        int i = iArr[0];
        int i2 = iArr[1];
        transitionValues.f6135a.put("android:explode:screenBounds", new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        super.mo7450a(transitionValues);
        m36593d(transitionValues);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo7453b(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        float f;
        float f2;
        if (transitionValues == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues.f6135a.get("android:explode:screenBounds");
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.f6136b.getTag(C0661R.C0664id.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - rect.left) + translationX;
            f = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f2 = translationX;
            f = translationY;
        }
        m36594a(viewGroup, rect, this.f6001O);
        int[] iArr2 = this.f6001O;
        return TranslationAnimationCreator.m36461a(view, transitionValues, i, i2, translationX, translationY, f2 + iArr2[0], f + iArr2[1], f6000N, this);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        super.mo7449c(transitionValues);
        m36593d(transitionValues);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo7454a(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues2.f6135a.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m36594a(viewGroup, rect, this.f6001O);
        int[] iArr = this.f6001O;
        return TranslationAnimationCreator.m36461a(view, transitionValues2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f5999M, this);
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6001O = new int[2];
        mo36479a(new CircularPropagation());
    }

    /* renamed from: a */
    public final void m36594a(View view, Rect rect, int[] iArr) {
        int i;
        int i2;
        view.getLocationOnScreen(this.f6001O);
        int[] iArr2 = this.f6001O;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect d = m36507d();
        if (d == null) {
            i2 = (view.getWidth() / 2) + i3 + Math.round(view.getTranslationX());
            i = (view.getHeight() / 2) + i4 + Math.round(view.getTranslationY());
        } else {
            int centerX = d.centerX();
            i = d.centerY();
            i2 = centerX;
        }
        float centerX2 = rect.centerX() - i2;
        float centerY = rect.centerY() - i;
        if (centerX2 == 0.0f && centerY == 0.0f) {
            centerX2 = ((float) (Math.random() * 2.0d)) - 1.0f;
            centerY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float a = m36596a(centerX2, centerY);
        float a2 = m36595a(view, i2 - i3, i - i4);
        iArr[0] = Math.round((centerX2 / a) * a2);
        iArr[1] = Math.round(a2 * (centerY / a));
    }

    /* renamed from: a */
    public static float m36595a(View view, int i, int i2) {
        return m36596a(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    /* renamed from: a */
    public static float m36596a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
