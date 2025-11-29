package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.C6883n;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C6889a;
import com.transitionseverywhere.utils.PointFProperty;

@TargetApi(14)
/* loaded from: classes2.dex */
public class TranslationTransition extends Transition {

    /* renamed from: a */
    private static final String f34695a = "TranslationTransition:translationX";

    /* renamed from: b */
    private static final String f34696b = "TranslationTransition:translationY";

    /* renamed from: c */
    private static final PointFProperty<View> f34697c;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f34697c = new PointFProperty<View>() { // from class: com.transitionseverywhere.extra.TranslationTransition.1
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
            f34697c = null;
        }
    }

    public TranslationTransition() {
    }

    public TranslationTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m4575d(C6883n nVar) {
        if (nVar.f34726a != null) {
            nVar.f34727b.put(f34695a, Float.valueOf(nVar.f34726a.getTranslationX()));
            nVar.f34727b.put(f34696b, Float.valueOf(nVar.f34726a.getTranslationY()));
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4575d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4575d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        if (nVar == null || nVar2 == null || f34697c == null) {
            return null;
        }
        return C6889a.m4477a(nVar2.f34726a, f34697c, m4669s(), ((Float) nVar.f34727b.get(f34695a)).floatValue(), ((Float) nVar.f34727b.get(f34696b)).floatValue(), ((Float) nVar2.f34727b.get(f34695a)).floatValue(), ((Float) nVar2.f34727b.get(f34696b)).floatValue());
    }
}
