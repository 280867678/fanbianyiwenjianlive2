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
/* loaded from: classes5.dex */
public class Explode extends Visibility {

    /* renamed from: O */
    private static final String f49165O = "android:explode:screenBounds";

    /* renamed from: a */
    private static final TimeInterpolator f49166a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final TimeInterpolator f49167b = new AccelerateInterpolator();

    /* renamed from: c */
    private static final String f49168c = "Explode";

    /* renamed from: P */
    private int[] f49169P;

    public Explode() {
        this.f49169P = new int[2];
        mo25052a(new C15871c());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49169P = new int[2];
        mo25052a(new C15871c());
    }

    /* renamed from: e */
    private void m25124e(C15891n nVar) {
        View view = nVar.f49397a;
        view.getLocationOnScreen(this.f49169P);
        int[] iArr = this.f49169P;
        int i = iArr[0];
        int i2 = iArr[1];
        nVar.f49398b.put(f49165O, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        super.mo24956a(nVar);
        m25124e(nVar);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        super.mo24955b(nVar);
        m25124e(nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo24979a(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        if (nVar2 == null) {
            return null;
        }
        Rect rect = (Rect) nVar2.f49398b.get(f49165O);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m25125a(viewGroup, rect, this.f49169P);
        int[] iArr = this.f49169P;
        return C15893p.m24904a(view, nVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f49166a, this);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo24978b(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        float f;
        float f2;
        if (nVar == null) {
            return null;
        }
        Rect rect = (Rect) nVar.f49398b.get(f49165O);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) nVar.f49397a.getTag(C15837R.C15838id.transitionPosition);
        if (iArr != null) {
            f2 = (iArr[0] - rect.left) + translationX;
            f = (iArr[1] - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f2 = translationX;
            f = translationY;
        }
        m25125a(viewGroup, rect, this.f49169P);
        int[] iArr2 = this.f49169P;
        return C15893p.m24904a(view, nVar, i, i2, translationX, translationY, f2 + iArr2[0], f + iArr2[1], f49167b, this);
    }

    /* renamed from: a */
    private void m25125a(View view, Rect rect, int[] iArr) {
        int i;
        int i2;
        double d;
        double d2;
        view.getLocationOnScreen(this.f49169P);
        int[] iArr2 = this.f49169P;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect r = m25071r();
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
        double a = m25126a(view, i2 - i3, i - i4);
        iArr[0] = (int) Math.round((d2 / hypot) * a);
        iArr[1] = (int) Math.round(a * (d / hypot));
    }

    /* renamed from: a */
    private static double m25126a(View view, int i, int i2) {
        return Math.hypot(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }
}
