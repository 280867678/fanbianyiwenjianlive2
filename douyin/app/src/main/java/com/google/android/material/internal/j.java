package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.transition.Transition;
import androidx.transition.w;
import java.util.Map;

/* compiled from: TextScale.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class j extends Transition {
    private static final String k1 = "android:textscale:scale";

    /* compiled from: TextScale.java */
    /* loaded from: classes.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ TextView o0;

        a(TextView textView) {
            this.o0 = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.o0.setScaleX(floatValue);
            this.o0.setScaleY(floatValue);
        }
    }

    private void d(w wVar) {
        View view = wVar.f2070b;
        if (view instanceof TextView) {
            wVar.f2069a.put(k1, Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    public void a(w wVar) {
        d(wVar);
    }

    @Override // androidx.transition.Transition
    public void c(w wVar) {
        d(wVar);
    }

    @Override // androidx.transition.Transition
    public Animator a(ViewGroup viewGroup, w wVar, w wVar2) {
        if (wVar == null || wVar2 == null || !(wVar.f2070b instanceof TextView)) {
            return null;
        }
        View view = wVar2.f2070b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = wVar.f2069a;
        Map<String, Object> map2 = wVar2.f2069a;
        float f = 1.0f;
        float floatValue = map.get(k1) != null ? ((Float) map.get(k1)).floatValue() : 1.0f;
        if (map2.get(k1) != null) {
            f = ((Float) map2.get(k1)).floatValue();
        }
        if (floatValue == f) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, f);
        ofFloat.addUpdateListener(new a(textView));
        return ofFloat;
    }
}
