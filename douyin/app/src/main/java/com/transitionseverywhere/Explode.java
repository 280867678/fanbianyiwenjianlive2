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
    private static final TimeInterpolator u1 = new DecelerateInterpolator();
    private static final TimeInterpolator v1 = new AccelerateInterpolator();
    private static final String w1 = "Explode";
    private static final String x1 = "android:explode:screenBounds";
    private int[] t1;

    public Explode() {
        this.t1 = new int[2];
        a(new c());
    }

    private void e(n nVar) {
        View view = nVar.f9679a;
        view.getLocationOnScreen(this.t1);
        int[] iArr = this.t1;
        int i = iArr[0];
        int i2 = iArr[1];
        nVar.f9680b.put(x1, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    public void a(n nVar) {
        super.a(nVar);
        e(nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    public Animator b(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        float f;
        float f2;
        if (nVar == null) {
            return null;
        }
        Rect rect = (Rect) nVar.f9680b.get(x1);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) nVar.f9679a.getTag(R.id.transitionPosition);
        if (iArr != null) {
            f2 = (iArr[0] - rect.left) + translationX;
            f = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f2 = translationX;
            f = translationY;
        }
        a(viewGroup, rect, this.t1);
        int[] iArr2 = this.t1;
        return p.a(view, nVar, i, i2, translationX, translationY, f2 + iArr2[0], f + iArr2[1], v1, this);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    public void c(n nVar) {
        super.c(nVar);
        e(nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    public Animator a(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        if (nVar2 == null) {
            return null;
        }
        Rect rect = (Rect) nVar2.f9680b.get(x1);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        a(viewGroup, rect, this.t1);
        int[] iArr = this.t1;
        return p.a(view, nVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, u1, this);
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.t1 = new int[2];
        a(new c());
    }

    private void a(View view, Rect rect, int[] iArr) {
        int i;
        int i2;
        double d2;
        double d3;
        view.getLocationOnScreen(this.t1);
        int[] iArr2 = this.t1;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect f = f();
        if (f == null) {
            i2 = (view.getWidth() / 2) + i3 + Math.round(view.getTranslationX());
            i = (view.getHeight() / 2) + i4 + Math.round(view.getTranslationY());
        } else {
            int centerX = f.centerX();
            i = f.centerY();
            i2 = centerX;
        }
        double centerX2 = rect.centerX() - i2;
        double centerY = rect.centerY() - i;
        if (centerX2 == 0.0d && centerY == 0.0d) {
            d3 = (Math.random() * 2.0d) - 1.0d;
            d2 = (Math.random() * 2.0d) - 1.0d;
        } else {
            d3 = centerX2;
            d2 = centerY;
        }
        double hypot = Math.hypot(d3, d2);
        double a2 = a(view, i2 - i3, i - i4);
        iArr[0] = (int) Math.round((d3 / hypot) * a2);
        iArr[1] = (int) Math.round(a2 * (d2 / hypot));
    }

    private static double a(View view, int i, int i2) {
        return Math.hypot(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }
}
