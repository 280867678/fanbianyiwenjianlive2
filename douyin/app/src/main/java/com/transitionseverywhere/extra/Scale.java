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
import com.transitionseverywhere.R;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.Visibility;
import com.transitionseverywhere.m;
import com.transitionseverywhere.n;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Scale extends Visibility {
    static final String u1 = "scale:scaleX";
    static final String v1 = "scale:scaleY";
    private float t1 = 0.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends Transition.g {
        final /* synthetic */ View o0;
        final /* synthetic */ float p0;
        final /* synthetic */ float q0;

        a(View view, float f, float f2) {
            this.o0 = view;
            this.p0 = f;
            this.q0 = f2;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            this.o0.setScaleX(this.p0);
            this.o0.setScaleY(this.q0);
        }
    }

    public Scale() {
    }

    public Scale a(float f) {
        if (f >= 0.0f) {
            this.t1 = f;
            return this;
        }
        throw new IllegalArgumentException("disappearedScale cannot be negative!");
    }

    @Override // com.transitionseverywhere.Visibility
    public Animator b(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        return a(view, 1.0f, this.t1, nVar);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    public void c(n nVar) {
        super.c(nVar);
        View view = nVar.f9679a;
        if (view != null) {
            nVar.f9680b.put(u1, Float.valueOf(view.getScaleX()));
            nVar.f9680b.put(v1, Float.valueOf(nVar.f9679a.getScaleY()));
        }
    }

    public Scale(float f) {
        a(f);
    }

    @Nullable
    private Animator a(View view, float f, float f2, n nVar) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        float f3 = scaleX * f;
        float f4 = scaleX * f2;
        float f5 = f * scaleY;
        float f6 = f2 * scaleY;
        if (nVar != null) {
            Float f7 = (Float) nVar.f9680b.get(u1);
            Float f8 = (Float) nVar.f9680b.get(v1);
            if (!(f7 == null || f7.floatValue() == scaleX)) {
                f3 = f7.floatValue();
            }
            if (!(f8 == null || f8.floatValue() == scaleY)) {
                f5 = f8.floatValue();
            }
        }
        view.setScaleX(f3);
        view.setScaleY(f5);
        Animator a2 = m.a(ObjectAnimator.ofFloat(view, View.SCALE_X, f3, f4), ObjectAnimator.ofFloat(view, View.SCALE_Y, f5, f6));
        a(new a(view, scaleX, scaleY));
        return a2;
    }

    public Scale(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Scale);
        a(obtainStyledAttributes.getFloat(R.styleable.Scale_disappearedScale, this.t1));
        obtainStyledAttributes.recycle();
    }

    @Override // com.transitionseverywhere.Visibility
    public Animator a(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        return a(view, this.t1, 1.0f, nVar);
    }
}
