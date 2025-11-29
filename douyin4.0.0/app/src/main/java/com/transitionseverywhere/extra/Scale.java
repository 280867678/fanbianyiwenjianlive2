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
import com.transitionseverywhere.C6833R;
import com.transitionseverywhere.C6882m;
import com.transitionseverywhere.C6883n;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.Visibility;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Scale extends Visibility {

    /* renamed from: a */
    static final String f34688a = "scale:scaleX";

    /* renamed from: b */
    static final String f34689b = "scale:scaleY";

    /* renamed from: c */
    private float f34690c = 0.0f;

    public Scale() {
    }

    public Scale(float f) {
        m4579a(f);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        super.mo4554a(nVar);
        if (nVar.f34726a != null) {
            nVar.f34727b.put(f34688a, Float.valueOf(nVar.f34726a.getScaleX()));
            nVar.f34727b.put(f34689b, Float.valueOf(nVar.f34726a.getScaleY()));
        }
    }

    /* renamed from: a */
    public Scale m4579a(float f) {
        if (f >= 0.0f) {
            this.f34690c = f;
            return this;
        }
        throw new IllegalArgumentException("disappearedScale cannot be negative!");
    }

    public Scale(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.Scale);
        m4579a(obtainStyledAttributes.getFloat(C6833R.styleable.Scale_disappearedScale, this.f34690c));
        obtainStyledAttributes.recycle();
    }

    @Nullable
    /* renamed from: a */
    private Animator m4578a(final View view, float f, float f2, C6883n nVar) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        float f3 = scaleX * f;
        float f4 = scaleX * f2;
        float f5 = f * scaleY;
        float f6 = f2 * scaleY;
        if (nVar != null) {
            Float f7 = (Float) nVar.f34727b.get(f34688a);
            Float f8 = (Float) nVar.f34727b.get(f34689b);
            if (!(f7 == null || f7.floatValue() == scaleX)) {
                f3 = f7.floatValue();
            }
            if (!(f8 == null || f8.floatValue() == scaleY)) {
                f5 = f8.floatValue();
            }
        }
        view.setScaleX(f3);
        view.setScaleY(f5);
        Animator a = C6882m.m4507a(ObjectAnimator.ofFloat(view, View.SCALE_X, f3, f4), ObjectAnimator.ofFloat(view, View.SCALE_Y, f5, f6));
        mo4652a(new Transition.C6852e() { // from class: com.transitionseverywhere.extra.Scale.1
            @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
            /* renamed from: b */
            public void mo4499b(Transition transition) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
            }
        });
        return a;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo4577a(ViewGroup viewGroup, View view, C6883n nVar, C6883n nVar2) {
        return m4578a(view, this.f34690c, 1.0f, nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo4576b(ViewGroup viewGroup, View view, C6883n nVar, C6883n nVar2) {
        return m4578a(view, 1.0f, this.f34690c, nVar);
    }
}
