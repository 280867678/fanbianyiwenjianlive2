package android.support.design.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.RestrictTo;
import android.support.transition.C0618ah;
import android.support.transition.Transition;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;

@AbstractC0213ak(m72229a = 14)
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.support.design.internal.a */
/* loaded from: classes3.dex */
public class C0339a extends Transition {

    /* renamed from: a */
    private static final String f1061a = "android:textscale:scale";

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(C0618ah ahVar) {
        m71631d(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(C0618ah ahVar) {
        m71631d(ahVar);
    }

    /* renamed from: d */
    private void m71631d(C0618ah ahVar) {
        if (ahVar.f2643b instanceof TextView) {
            ahVar.f2642a.put(f1061a, Float.valueOf(((TextView) ahVar.f2643b).getScaleX()));
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public Animator mo70677a(ViewGroup viewGroup, C0618ah ahVar, C0618ah ahVar2) {
        if (ahVar == null || ahVar2 == null || !(ahVar.f2643b instanceof TextView) || !(ahVar2.f2643b instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) ahVar2.f2643b;
        Map<String, Object> map = ahVar.f2642a;
        Map<String, Object> map2 = ahVar2.f2642a;
        float f = 1.0f;
        float floatValue = map.get(f1061a) != null ? ((Float) map.get(f1061a)).floatValue() : 1.0f;
        if (map2.get(f1061a) != null) {
            f = ((Float) map2.get(f1061a)).floatValue();
        }
        if (floatValue == f) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.internal.a.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(floatValue2);
                textView.setScaleY(floatValue2);
            }
        });
        return ofFloat;
    }
}
