package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.C15891n;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.AbstractC15913h;
import com.transitionseverywhere.utils.C15897a;

@TargetApi(14)
/* loaded from: classes5.dex */
public class TranslationTransition extends Transition {

    /* renamed from: a */
    private static final String f49366a = "TranslationTransition:translationX";

    /* renamed from: b */
    private static final String f49367b = "TranslationTransition:translationY";

    /* renamed from: c */
    private static final AbstractC15913h<View> f49368c;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f49368c = new AbstractC15913h<View>() { // from class: com.transitionseverywhere.extra.TranslationTransition.1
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
            f49368c = null;
        }
    }

    public TranslationTransition() {
    }

    public TranslationTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m24977d(C15891n nVar) {
        if (nVar.f49397a != null) {
            nVar.f49398b.put(f49366a, Float.valueOf(nVar.f49397a.getTranslationX()));
            nVar.f49398b.put(f49367b, Float.valueOf(nVar.f49397a.getTranslationY()));
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m24977d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m24977d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        if (nVar == null || nVar2 == null || f49368c == null) {
            return null;
        }
        return C15897a.m24879a(nVar2.f49397a, f49368c, m25070s(), ((Float) nVar.f49398b.get(f49366a)).floatValue(), ((Float) nVar.f49398b.get(f49367b)).floatValue(), ((Float) nVar2.f49398b.get(f49366a)).floatValue(), ((Float) nVar2.f49398b.get(f49367b)).floatValue());
    }
}
