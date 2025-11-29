package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.transitionseverywhere.C5761R;
import com.transitionseverywhere.C5810m;
import com.transitionseverywhere.C5811n;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.Visibility;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Scale extends Visibility {

    /* renamed from: a */
    static final String f31055a = "scale:scaleX";

    /* renamed from: b */
    static final String f31056b = "scale:scaleY";

    /* renamed from: c */
    private float f31057c = 0.0f;

    public Scale() {
    }

    public Scale(float f) {
        m4663a(f);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        super.mo4638a(nVar);
        if (nVar.f31093a != null) {
            nVar.f31094b.put(f31055a, Float.valueOf(nVar.f31093a.getScaleX()));
            nVar.f31094b.put(f31056b, Float.valueOf(nVar.f31093a.getScaleY()));
        }
    }

    /* renamed from: a */
    public Scale m4663a(float f) {
        if (f >= 0.0f) {
            this.f31057c = f;
            return this;
        }
        throw new IllegalArgumentException("disappearedScale cannot be negative!");
    }

    public Scale(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.Scale);
        m4663a(obtainStyledAttributes.getFloat(C5761R.styleable.Scale_disappearedScale, this.f31057c));
        obtainStyledAttributes.recycle();
    }

    @Nullable
    /* renamed from: a */
    private Animator m4662a(final View view, float f, float f2, C5811n nVar) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        float f3 = scaleX * f;
        float f4 = scaleX * f2;
        float f5 = f * scaleY;
        float f6 = f2 * scaleY;
        if (nVar != null) {
            Float f7 = (Float) nVar.f31094b.get(f31055a);
            Float f8 = (Float) nVar.f31094b.get(f31056b);
            if (!(f7 == null || f7.floatValue() == scaleX)) {
                f3 = f7.floatValue();
            }
            if (!(f8 == null || f8.floatValue() == scaleY)) {
                f5 = f8.floatValue();
            }
        }
        view.setScaleX(f3);
        view.setScaleY(f5);
        Animator a = C5810m.m4591a(ObjectAnimator.ofFloat(view, View.SCALE_X, f3, f4), ObjectAnimator.ofFloat(view, View.SCALE_Y, f5, f6));
        mo4736a(new Transition.C5780e() { // from class: com.transitionseverywhere.extra.Scale.1
            @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
            /* renamed from: b */
            public void mo4583b(Transition transition) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
            }
        });
        return a;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo4661a(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        return m4662a(view, this.f31057c, 1.0f, nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo4660b(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        return m4662a(view, 1.0f, this.f31057c, nVar);
    }
}
