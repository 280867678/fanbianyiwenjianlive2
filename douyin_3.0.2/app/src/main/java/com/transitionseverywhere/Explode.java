package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Explode extends Visibility {

    /* renamed from: O */
    private static final String f30861O = "android:explode:screenBounds";

    /* renamed from: a */
    private static final TimeInterpolator f30862a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final TimeInterpolator f30863b = new AccelerateInterpolator();

    /* renamed from: c */
    private static final String f30864c = "Explode";

    /* renamed from: P */
    private int[] f30865P;

    public Explode() {
        this.f30865P = new int[2];
        mo4735a(new C5793c());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30865P = new int[2];
        mo4735a(new C5793c());
    }

    /* renamed from: e */
    private void m4807e(C5811n nVar) {
        View view = nVar.f31093a;
        view.getLocationOnScreen(this.f30865P);
        int[] iArr = this.f30865P;
        int i = iArr[0];
        int i2 = iArr[1];
        nVar.f31094b.put(f30861O, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        super.mo4638a(nVar);
        m4807e(nVar);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        super.mo4637b(nVar);
        m4807e(nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo4661a(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        if (nVar2 == null) {
            return null;
        }
        Rect rect = (Rect) nVar2.f31094b.get(f30861O);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m4808a(viewGroup, rect, this.f30865P);
        int[] iArr = this.f30865P;
        return C5813p.m4586a(view, nVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f30862a, this);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo4660b(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        float f;
        float f2;
        if (nVar == null) {
            return null;
        }
        Rect rect = (Rect) nVar.f31094b.get(f30861O);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) nVar.f31093a.getTag(C5761R.C5762id.transitionPosition);
        if (iArr != null) {
            f2 = (iArr[0] - rect.left) + translationX;
            f = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f2 = translationX;
            f = translationY;
        }
        m4808a(viewGroup, rect, this.f30865P);
        int[] iArr2 = this.f30865P;
        return C5813p.m4586a(view, nVar, i, i2, translationX, translationY, f2 + iArr2[0], f + iArr2[1], f30863b, this);
    }

    /* renamed from: a */
    private void m4808a(View view, Rect rect, int[] iArr) {
        int i;
        int i2;
        double d;
        double d2;
        view.getLocationOnScreen(this.f30865P);
        int[] iArr2 = this.f30865P;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect r = m4754r();
        if (r == null) {
            i2 = (view.getWidth() / 2) + i3 + Math.round(view.getTranslationX());
            i = (view.getHeight() / 2) + i4 + Math.round(view.getTranslationY());
        } else {
            int centerX = r.centerX();
            i = r.centerY();
            i2 = centerX;
        }
        double centerX2 = rect.centerX() - i2;
        double centerY = rect.centerY() - i;
        if (centerX2 == 0.0d && centerY == 0.0d) {
            d2 = (Math.random() * 2.0d) - 1.0d;
            d = (Math.random() * 2.0d) - 1.0d;
        } else {
            d2 = centerX2;
            d = centerY;
        }
        double hypot = Math.hypot(d2, d);
        double a = m4809a(view, i2 - i3, i - i4);
        iArr[0] = (int) Math.round((d2 / hypot) * a);
        iArr[1] = (int) Math.round(a * (d / hypot));
    }

    /* renamed from: a */
    private static double m4809a(View view, int i, int i2) {
        return Math.hypot(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }
}
