package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;
import p006b.p058q.AbstractC1323m;
import p006b.p058q.C1340s;

/* renamed from: com.google.android.material.internal.l */
/* loaded from: classes.dex */
public class C4953l extends AbstractC1323m {

    /* renamed from: com.google.android.material.internal.l$a */
    /* loaded from: classes.dex */
    class C4954a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ TextView f19110a;

        C4954a(TextView textView) {
            this.f19110a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f19110a.setScaleX(floatValue);
            this.f19110a.setScaleY(floatValue);
        }
    }

    /* renamed from: h0 */
    private void m10224h0(C1340s c1340s) {
        View view = c1340s.f6287b;
        if (view instanceof TextView) {
            c1340s.f6286a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: f */
    public void mo10225f(C1340s c1340s) {
        m10224h0(c1340s);
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: i */
    public void mo10223i(C1340s c1340s) {
        m10224h0(c1340s);
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: m */
    public Animator mo10222m(ViewGroup viewGroup, C1340s c1340s, C1340s c1340s2) {
        if (c1340s == null || c1340s2 == null || !(c1340s.f6287b instanceof TextView)) {
            return null;
        }
        View view = c1340s2.f6287b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = c1340s.f6286a;
        Map<String, Object> map2 = c1340s2.f6286a;
        float f = 1.0f;
        float floatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        if (map2.get("android:textscale:scale") != null) {
            f = ((Float) map2.get("android:textscale:scale")).floatValue();
        }
        if (floatValue == f) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, f);
        ofFloat.addUpdateListener(new C4954a(textView));
        return ofFloat;
    }
}
