package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.C15837R;
import com.transitionseverywhere.C15890m;
import com.transitionseverywhere.C15891n;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.Visibility;

@TargetApi(14)
/* loaded from: classes5.dex */
public class Scale extends Visibility {

    /* renamed from: a */
    static final String f49359a = "scale:scaleX";

    /* renamed from: b */
    static final String f49360b = "scale:scaleY";

    /* renamed from: c */
    private float f49361c = 0.0f;

    public Scale() {
    }

    public Scale(float f) {
        m24981a(f);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        super.mo24956a(nVar);
        if (nVar.f49397a != null) {
            nVar.f49398b.put(f49359a, Float.valueOf(nVar.f49397a.getScaleX()));
            nVar.f49398b.put(f49360b, Float.valueOf(nVar.f49397a.getScaleY()));
        }
    }

    /* renamed from: a */
    public Scale m24981a(float f) {
        if (f >= 0.0f) {
            this.f49361c = f;
            return this;
        }
        throw new IllegalArgumentException("disappearedScale cannot be negative!");
    }

    public Scale(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.Scale);
        m24981a(obtainStyledAttributes.getFloat(C15837R.styleable.Scale_disappearedScale, this.f49361c));
        obtainStyledAttributes.recycle();
    }

    @AbstractC0209ag
    /* renamed from: a */
    private Animator m24980a(final View view, float f, float f2, C15891n nVar) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        float f3 = scaleX * f;
        float f4 = scaleX * f2;
        float f5 = f * scaleY;
        float f6 = f2 * scaleY;
        if (nVar != null) {
            Float f7 = (Float) nVar.f49398b.get(f49359a);
            Float f8 = (Float) nVar.f49398b.get(f49360b);
            if (!(f7 == null || f7.floatValue() == scaleX)) {
                f3 = f7.floatValue();
            }
            if (!(f8 == null || f8.floatValue() == scaleY)) {
                f5 = f8.floatValue();
            }
        }
        view.setScaleX(f3);
        view.setScaleY(f5);
        Animator a = C15890m.m24909a(ObjectAnimator.ofFloat(view, View.SCALE_X, f3, f4), ObjectAnimator.ofFloat(view, View.SCALE_Y, f5, f6));
        mo25053a(new Transition.C15857e() { // from class: com.transitionseverywhere.extra.Scale.1
            @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
            /* renamed from: b */
            public void mo24901b(Transition transition) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
            }
        });
        return a;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo24979a(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        return m24980a(view, this.f49361c, 1.0f, nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo24978b(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        return m24980a(view, 1.0f, this.f49361c, nVar);
    }
}
