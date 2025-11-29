package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

@TargetApi(14)
/* loaded from: classes5.dex */
public class ChangeScroll extends Transition {

    /* renamed from: a */
    private static final String f49133a = "android:changeScroll:x";

    /* renamed from: b */
    private static final String f49134b = "android:changeScroll:y";

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m25146d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m25146d(nVar);
    }

    /* renamed from: d */
    private void m25146d(C15891n nVar) {
        nVar.f49398b.put(f49133a, Integer.valueOf(nVar.f49397a.getScrollX()));
        nVar.f49398b.put(f49134b, Integer.valueOf(nVar.f49397a.getScrollY()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 14) {
            return null;
        }
        View view = nVar2.f49397a;
        int intValue = ((Integer) nVar.f49398b.get(f49133a)).intValue();
        int intValue2 = ((Integer) nVar2.f49398b.get(f49133a)).intValue();
        int intValue3 = ((Integer) nVar.f49398b.get(f49134b)).intValue();
        int intValue4 = ((Integer) nVar2.f49398b.get(f49134b)).intValue();
        if (intValue != intValue2) {
            view.setScrollX(intValue);
            objectAnimator = ObjectAnimator.ofInt(view, "scrollX", intValue, intValue2);
        } else {
            objectAnimator = null;
        }
        if (intValue3 != intValue4) {
            view.setScrollY(intValue3);
            objectAnimator2 = ObjectAnimator.ofInt(view, "scrollY", intValue3, intValue4);
        }
        return C15890m.m24909a(objectAnimator, objectAnimator2);
    }
}
