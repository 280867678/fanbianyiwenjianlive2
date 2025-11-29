package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;
import p006b.p058q.AbstractC1315m;
import p006b.p058q.C1332s;

/* renamed from: com.google.android.material.internal.l */
/* loaded from: classes.dex */
public class C4880l extends AbstractC1315m {

    /* renamed from: com.google.android.material.internal.l$a */
    /* loaded from: classes.dex */
    class C4881a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ TextView f18937a;

        C4881a(TextView textView) {
            this.f18937a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f18937a.setScaleX(floatValue);
            this.f18937a.setScaleY(floatValue);
        }
    }

    /* renamed from: h0 */
    private void m9314h0(C1332s c1332s) {
        View view = c1332s.f6300b;
        if (view instanceof TextView) {
            c1332s.f6299a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: f */
    public void mo9315f(C1332s c1332s) {
        m9314h0(c1332s);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: i */
    public void mo9313i(C1332s c1332s) {
        m9314h0(c1332s);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: n */
    public Animator mo9312n(ViewGroup viewGroup, C1332s c1332s, C1332s c1332s2) {
        if (c1332s == null || c1332s2 == null || !(c1332s.f6300b instanceof TextView)) {
            return null;
        }
        View view = c1332s2.f6300b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = c1332s.f6299a;
        Map<String, Object> map2 = c1332s2.f6299a;
        float f = 1.0f;
        float floatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        if (map2.get("android:textscale:scale") != null) {
            f = ((Float) map2.get("android:textscale:scale")).floatValue();
        }
        if (floatValue == f) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, f);
        ofFloat.addUpdateListener(new C4881a(textView));
        return ofFloat;
    }
}
