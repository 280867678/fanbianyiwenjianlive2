package android.support.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public class Explode extends Visibility {

    /* renamed from: a */
    private static final TimeInterpolator f2444a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final TimeInterpolator f2445b = new AccelerateInterpolator();

    /* renamed from: q */
    private static final String f2446q = "android:explode:screenBounds";

    /* renamed from: r */
    private int[] f2447r;

    public Explode() {
        this.f2447r = new int[2];
        mo70740a(new C0650e());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2447r = new int[2];
        mo70740a(new C0650e());
    }

    /* renamed from: e */
    private void m70812e(C0618ah ahVar) {
        View view = ahVar.f2643b;
        view.getLocationOnScreen(this.f2447r);
        int[] iArr = this.f2447r;
        int i = iArr[0];
        int i2 = iArr[1];
        ahVar.f2642a.put(f2446q, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        super.mo70680a(ahVar);
        m70812e(ahVar);
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        super.mo70675b(ahVar);
        m70812e(ahVar);
    }

    @Override // android.support.transition.Visibility
    /* renamed from: a */
    public Animator mo70676a(ViewGroup viewGroup, View view, C0618ah ahVar, C0618ah ahVar2) {
        if (ahVar2 == null) {
            return null;
        }
        Rect rect = (Rect) ahVar2.f2642a.get(f2446q);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m70813a(viewGroup, rect, this.f2447r);
        int[] iArr = this.f2447r;
        return C0620aj.m70626a(view, ahVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f2444a);
    }

    @Override // android.support.transition.Visibility
    /* renamed from: b */
    public Animator mo70672b(ViewGroup viewGroup, View view, C0618ah ahVar, C0618ah ahVar2) {
        float f;
        float f2;
        if (ahVar == null) {
            return null;
        }
        Rect rect = (Rect) ahVar.f2642a.get(f2446q);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) ahVar.f2643b.getTag(C0568R.C0570id.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - rect.left) + translationX;
            f = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f2 = translationX;
            f = translationY;
        }
        m70813a(viewGroup, rect, this.f2447r);
        int[] iArr2 = this.f2447r;
        return C0620aj.m70626a(view, ahVar, i, i2, translationX, translationY, f2 + iArr2[0], f + iArr2[1], f2445b);
    }

    /* renamed from: a */
    private void m70813a(View view, Rect rect, int[] iArr) {
        int i;
        int i2;
        view.getLocationOnScreen(this.f2447r);
        int[] iArr2 = this.f2447r;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect q = m70756q();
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
        float a = m70815a(centerX2, centerY);
        float a2 = m70814a(view, i2 - i3, i - i4);
        iArr[0] = Math.round((centerX2 / a) * a2);
        iArr[1] = Math.round(a2 * (centerY / a));
    }

    /* renamed from: a */
    private static float m70814a(View view, int i, int i2) {
        return m70815a(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    /* renamed from: a */
    private static float m70815a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
