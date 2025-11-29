package android.support.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class ChangeScroll extends Transition {

    /* renamed from: a */
    private static final String f2405a = "android:changeScroll:x";

    /* renamed from: b */
    private static final String f2406b = "android:changeScroll:y";

    /* renamed from: n */
    private static final String[] f2407n = {f2405a, f2406b};

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        m70840d(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        m70840d(ahVar);
    }

    @Override // android.support.transition.Transition
    @AbstractC0209ag
    /* renamed from: a */
    public String[] mo70681a() {
        return f2407n;
    }

    /* renamed from: d */
    private void m70840d(C0618ah ahVar) {
        ahVar.f2642a.put(f2405a, Integer.valueOf(ahVar.f2643b.getScrollX()));
        ahVar.f2642a.put(f2406b, Integer.valueOf(ahVar.f2643b.getScrollY()));
    }

    @Override // android.support.transition.Transition
    @AbstractC0209ag
    /* renamed from: a */
    public Animator mo70677a(@AbstractC0208af ViewGroup viewGroup, @AbstractC0209ag C0618ah ahVar, @AbstractC0209ag C0618ah ahVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (ahVar == null || ahVar2 == null) {
            return null;
        }
        View view = ahVar2.f2643b;
        int intValue = ((Integer) ahVar.f2642a.get(f2405a)).intValue();
        int intValue2 = ((Integer) ahVar2.f2642a.get(f2405a)).intValue();
        int intValue3 = ((Integer) ahVar.f2642a.get(f2406b)).intValue();
        int intValue4 = ((Integer) ahVar2.f2642a.get(f2406b)).intValue();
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
        return C0616ag.m70630a(objectAnimator, objectAnimator2);
    }
}
