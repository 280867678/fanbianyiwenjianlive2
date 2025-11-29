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
/* loaded from: classes2.dex */
public class ChangeScroll extends Transition {

    /* renamed from: a */
    private static final String f30829a = "android:changeScroll:x";

    /* renamed from: b */
    private static final String f30830b = "android:changeScroll:y";

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4829d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4829d(nVar);
    }

    /* renamed from: d */
    private void m4829d(C5811n nVar) {
        nVar.f31094b.put(f30829a, Integer.valueOf(nVar.f31093a.getScrollX()));
        nVar.f31094b.put(f30830b, Integer.valueOf(nVar.f31093a.getScrollY()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 14) {
            return null;
        }
        View view = nVar2.f31093a;
        int intValue = ((Integer) nVar.f31094b.get(f30829a)).intValue();
        int intValue2 = ((Integer) nVar2.f31094b.get(f30829a)).intValue();
        int intValue3 = ((Integer) nVar.f31094b.get(f30830b)).intValue();
        int intValue4 = ((Integer) nVar2.f31094b.get(f30830b)).intValue();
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
        return C5810m.m4591a(objectAnimator, objectAnimator2);
    }
}
