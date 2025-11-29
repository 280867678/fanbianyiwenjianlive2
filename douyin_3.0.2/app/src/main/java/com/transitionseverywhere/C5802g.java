package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Rotate.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.g */
/* loaded from: classes2.dex */
public class C5802g extends Transition {

    /* renamed from: a */
    private static final String f31070a = "android:rotate:rotation";

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        nVar.f31094b.put(f31070a, Float.valueOf(nVar.f31093a.getRotation()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        nVar.f31094b.put(f31070a, Float.valueOf(nVar.f31093a.getRotation()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        if (nVar == null || nVar2 == null) {
            return null;
        }
        View view = nVar2.f31093a;
        float floatValue = ((Float) nVar.f31094b.get(f31070a)).floatValue();
        float floatValue2 = ((Float) nVar2.f31094b.get(f31070a)).floatValue();
        if (floatValue == floatValue2) {
            return null;
        }
        view.setRotation(floatValue);
        return ObjectAnimator.ofFloat(view, View.ROTATION, floatValue, floatValue2);
    }
}
