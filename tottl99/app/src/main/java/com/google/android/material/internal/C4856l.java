package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;
import p006b.p058q.AbstractC1297m;
import p006b.p058q.C1314s;

/* renamed from: com.google.android.material.internal.l */
/* loaded from: classes.dex */
public class C4856l extends AbstractC1297m {

    /* renamed from: com.google.android.material.internal.l$a */
    /* loaded from: classes.dex */
    class C4857a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ TextView f18924a;

        C4857a(TextView textView) {
            this.f18924a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f18924a.setScaleX(floatValue);
            this.f18924a.setScaleY(floatValue);
        }
    }

    /* renamed from: h0 */
    private void m21706h0(C1314s c1314s) {
        View view = c1314s.f6294b;
        if (view instanceof TextView) {
            c1314s.f6293a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: f */
    public void mo6371f(C1314s c1314s) {
        m21706h0(c1314s);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: i */
    public void mo6372i(C1314s c1314s) {
        m21706h0(c1314s);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: n */
    public Animator mo6373n(ViewGroup viewGroup, C1314s c1314s, C1314s c1314s2) {
        if (c1314s == null || c1314s2 == null || !(c1314s.f6294b instanceof TextView)) {
            return null;
        }
        View view = c1314s2.f6294b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = c1314s.f6293a;
        Map<String, Object> map2 = c1314s2.f6293a;
        float f = 1.0f;
        float floatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        if (map2.get("android:textscale:scale") != null) {
            f = ((Float) map2.get("android:textscale:scale")).floatValue();
        }
        if (floatValue == f) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, f);
        ofFloat.addUpdateListener(new C4857a(textView));
        return ofFloat;
    }
}
