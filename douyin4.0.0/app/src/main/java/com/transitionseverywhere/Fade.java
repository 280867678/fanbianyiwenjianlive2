package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C6889a;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Fade extends Visibility {

    /* renamed from: a */
    static final String f34499a = "fade:alpha";

    /* renamed from: b */
    public static final int f34500b = 1;

    /* renamed from: c */
    public static final int f34501c = 2;

    public Fade() {
    }

    public Fade(int i) {
        m4602b(i);
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.Fade);
        int i = obtainStyledAttributes.getInt(C6833R.styleable.Fade_fadingMode, m4599c());
        obtainStyledAttributes.recycle();
        m4602b(i);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        super.mo4554a(nVar);
        if (nVar.f34726a != null) {
            nVar.f34727b.put(f34499a, Float.valueOf(nVar.f34726a.getAlpha()));
        }
    }

    /* renamed from: a */
    private Animator m4722a(final View view, float f, float f2, C6883n nVar) {
        final float alpha = view.getAlpha();
        float f3 = f * alpha;
        float f4 = f2 * alpha;
        if (nVar != null && nVar.f34727b.containsKey(f34499a)) {
            float floatValue = ((Float) nVar.f34727b.get(f34499a)).floatValue();
            if (floatValue != alpha) {
                f3 = floatValue;
            }
        }
        view.setAlpha(f3);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, f4);
        ofFloat.addListener(new C6831a(view, alpha));
        mo4652a(new Transition.C6852e() { // from class: com.transitionseverywhere.Fade.1
            @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
            /* renamed from: b */
            public void mo4499b(Transition transition) {
                view.setAlpha(alpha);
            }
        });
        return ofFloat;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo4577a(ViewGroup viewGroup, View view, C6883n nVar, C6883n nVar2) {
        return m4722a(view, 0.0f, 1.0f, nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo4576b(ViewGroup viewGroup, View view, C6883n nVar, C6883n nVar2) {
        return m4722a(view, 1.0f, 0.0f, nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Fade$a */
    /* loaded from: classes2.dex */
    public static class C6831a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f34505a;

        /* renamed from: b */
        private float f34506b;

        /* renamed from: c */
        private boolean f34507c = false;

        public C6831a(View view, float f) {
            this.f34505a = view;
            this.f34506b = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C6889a.m4481a(this.f34505a) && this.f34505a.getLayerType() == 0) {
                this.f34507c = true;
                this.f34505a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f34505a.setAlpha(this.f34506b);
            if (this.f34507c) {
                this.f34505a.setLayerType(0, null);
            }
        }
    }
}
