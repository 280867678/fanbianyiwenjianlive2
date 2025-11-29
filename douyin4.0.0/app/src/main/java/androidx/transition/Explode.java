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
    private static final TimeInterpolator f8612a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final TimeInterpolator f8613b = new AccelerateInterpolator();

    /* renamed from: r */
    private static final String f8614r = "android:explode:screenBounds";

    /* renamed from: s */
    private int[] f8615s;

    public Explode() {
        this.f8615s = new int[2];
        mo35581a(new CircularPropagation());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8615s = new int[2];
        mo35581a(new CircularPropagation());
    }

    /* renamed from: e */
    private void m35649e(TransitionValues xVar) {
        View view = xVar.f8886b;
        view.getLocationOnScreen(this.f8615s);
        int[] iArr = this.f8615s;
        int i = iArr[0];
        int i2 = iArr[1];
        xVar.f8885a.put(f8614r, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        super.mo17225a(xVar);
        m35649e(xVar);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(@NonNull TransitionValues xVar) {
        super.mo17224b(xVar);
        m35649e(xVar);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo35539a(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar2 == null) {
            return null;
        }
        Rect rect = (Rect) xVar2.f8885a.get(f8614r);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m35650a(viewGroup, rect, this.f8615s);
        int[] iArr = this.f8615s;
        return TranslationAnimationCreator.m35375a(view, xVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f8612a);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo35536b(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        float f;
        float f2;
        if (xVar == null) {
            return null;
        }
        Rect rect = (Rect) xVar.f8885a.get(f8614r);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) xVar.f8886b.getTag(C1145R.C1147id.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - rect.left) + translationX;
            f = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f2 = translationX;
            f = translationY;
        }
        m35650a(viewGroup, rect, this.f8615s);
        int[] iArr2 = this.f8615s;
        return TranslationAnimationCreator.m35375a(view, xVar, i, i2, translationX, translationY, f2 + iArr2[0], f + iArr2[1], f8613b);
    }

    /* renamed from: a */
    private void m35650a(View view, Rect rect, int[] iArr) {
        int i;
        int i2;
        view.getLocationOnScreen(this.f8615s);
        int[] iArr2 = this.f8615s;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect q = m35598q();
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
        float a = m35652a(centerX2, centerY);
        float a2 = m35651a(view, i2 - i3, i - i4);
        iArr[0] = Math.round((centerX2 / a) * a2);
        iArr[1] = Math.round(a2 * (centerY / a));
    }

    /* renamed from: a */
    private static float m35651a(View view, int i, int i2) {
        return m35652a(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    /* renamed from: a */
    private static float m35652a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
