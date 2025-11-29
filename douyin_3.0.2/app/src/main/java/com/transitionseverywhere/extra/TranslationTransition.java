package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.C5811n;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C5817a;
import com.transitionseverywhere.utils.PointFProperty;

@TargetApi(14)
/* loaded from: classes2.dex */
public class TranslationTransition extends Transition {

    /* renamed from: a */
    private static final String f31062a = "TranslationTransition:translationX";

    /* renamed from: b */
    private static final String f31063b = "TranslationTransition:translationY";

    /* renamed from: c */
    private static final PointFProperty<View> f31064c;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f31064c = new PointFProperty<View>() { // from class: com.transitionseverywhere.extra.TranslationTransition.1
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    view.setTranslationX(pointF.x);
                    view.setTranslationY(pointF.y);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public PointF get(View view) {
                    return new PointF(view.getTranslationX(), view.getTranslationY());
                }
            };
        } else {
            f31064c = null;
        }
    }

    public TranslationTransition() {
    }

    public TranslationTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m4659d(C5811n nVar) {
        if (nVar.f31093a != null) {
            nVar.f31094b.put(f31062a, Float.valueOf(nVar.f31093a.getTranslationX()));
            nVar.f31094b.put(f31063b, Float.valueOf(nVar.f31093a.getTranslationY()));
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4659d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4659d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        if (nVar == null || nVar2 == null || f31064c == null) {
            return null;
        }
        return C5817a.m4561a(nVar2.f31093a, f31064c, m4753s(), ((Float) nVar.f31094b.get(f31062a)).floatValue(), ((Float) nVar.f31094b.get(f31063b)).floatValue(), ((Float) nVar2.f31094b.get(f31062a)).floatValue(), ((Float) nVar2.f31094b.get(f31063b)).floatValue());
    }
}
