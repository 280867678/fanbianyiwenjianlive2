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
    private static final String k1 = "android:changeScroll:x";
    private static final String l1 = "android:changeScroll:y";

    public ChangeScroll() {
    }

    private void d(n nVar) {
        nVar.f9680b.put(k1, Integer.valueOf(nVar.f9679a.getScrollX()));
        nVar.f9680b.put(l1, Integer.valueOf(nVar.f9679a.getScrollY()));
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        d(nVar);
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 14) {
            return null;
        }
        View view = nVar2.f9679a;
        int intValue = ((Integer) nVar.f9680b.get(k1)).intValue();
        int intValue2 = ((Integer) nVar2.f9680b.get(k1)).intValue();
        int intValue3 = ((Integer) nVar.f9680b.get(l1)).intValue();
        int intValue4 = ((Integer) nVar2.f9680b.get(l1)).intValue();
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
        return m.a(objectAnimator, objectAnimator2);
    }
}
