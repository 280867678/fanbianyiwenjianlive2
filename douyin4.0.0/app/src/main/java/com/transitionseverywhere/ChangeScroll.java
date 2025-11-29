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
    private static final String f34462a = "android:changeScroll:x";

    /* renamed from: b */
    private static final String f34463b = "android:changeScroll:y";

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4745d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4745d(nVar);
    }

    /* renamed from: d */
    private void m4745d(C6883n nVar) {
        nVar.f34727b.put(f34462a, Integer.valueOf(nVar.f34726a.getScrollX()));
        nVar.f34727b.put(f34463b, Integer.valueOf(nVar.f34726a.getScrollY()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 14) {
            return null;
        }
        View view = nVar2.f34726a;
        int intValue = ((Integer) nVar.f34727b.get(f34462a)).intValue();
        int intValue2 = ((Integer) nVar2.f34727b.get(f34462a)).intValue();
        int intValue3 = ((Integer) nVar.f34727b.get(f34463b)).intValue();
        int intValue4 = ((Integer) nVar2.f34727b.get(f34463b)).intValue();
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
        return C6882m.m4507a(objectAnimator, objectAnimator2);
    }
}
