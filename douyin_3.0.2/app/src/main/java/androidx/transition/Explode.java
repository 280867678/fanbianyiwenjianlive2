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

    /* renamed from: a */
    private static final TimeInterpolator f7226a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final TimeInterpolator f7227b = new AccelerateInterpolator();

    /* renamed from: r */
    private static final String f7228r = "android:explode:screenBounds";

    /* renamed from: s */
    private int[] f7229s;

    public Explode() {
        this.f7229s = new int[2];
        mo31595a(new CircularPropagation());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7229s = new int[2];
        mo31595a(new CircularPropagation());
    }

    /* renamed from: e */
    private void m31663e(TransitionValues xVar) {
        View view = xVar.f7500b;
        view.getLocationOnScreen(this.f7229s);
        int[] iArr = this.f7229s;
        int i = iArr[0];
        int i2 = iArr[1];
        xVar.f7499a.put(f7228r, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        super.mo14640a(xVar);
        m31663e(xVar);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        super.mo14639b(xVar);
        m31663e(xVar);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo31553a(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar2 == null) {
            return null;
        }
        Rect rect = (Rect) xVar2.f7499a.get(f7228r);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m31664a(viewGroup, rect, this.f7229s);
        int[] iArr = this.f7229s;
        return TranslationAnimationCreator.m31389a(view, xVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f7226a);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo31550b(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        float f;
        float f2;
        if (xVar == null) {
            return null;
        }
        Rect rect = (Rect) xVar.f7499a.get(f7228r);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) xVar.f7500b.getTag(C0984R.C0986id.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - rect.left) + translationX;
            f = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f2 = translationX;
            f = translationY;
        }
        m31664a(viewGroup, rect, this.f7229s);
        int[] iArr2 = this.f7229s;
        return TranslationAnimationCreator.m31389a(view, xVar, i, i2, translationX, translationY, f2 + iArr2[0], f + iArr2[1], f7227b);
    }

    /* renamed from: a */
    private void m31664a(View view, Rect rect, int[] iArr) {
        int i;
        int i2;
        view.getLocationOnScreen(this.f7229s);
        int[] iArr2 = this.f7229s;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect q = m31612q();
        if (q == null) {
            i2 = (view.getWidth() / 2) + i3 + Math.round(view.getTranslationX());
            i = (view.getHeight() / 2) + i4 + Math.round(view.getTranslationY());
        } else {
            int centerX = q.centerX();
            i = q.centerY();
            i2 = centerX;
        }
        float centerX2 = rect.centerX() - i2;
        float centerY = rect.centerY() - i;
        if (centerX2 == 0.0f && centerY == 0.0f) {
            centerX2 = ((float) (Math.random() * 2.0d)) - 1.0f;
            centerY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float a = m31666a(centerX2, centerY);
        float a2 = m31665a(view, i2 - i3, i - i4);
        iArr[0] = Math.round((centerX2 / a) * a2);
        iArr[1] = Math.round(a2 * (centerY / a));
    }

    /* renamed from: a */
    private static float m31665a(View view, int i, int i2) {
        return m31666a(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    /* renamed from: a */
    private static float m31666a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
