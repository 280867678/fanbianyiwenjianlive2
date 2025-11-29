package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Rotate.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class g extends Transition {
    private static final String k1 = "android:rotate:rotation";

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        nVar.f9680b.put(k1, Float.valueOf(nVar.f9679a.getRotation()));
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        nVar.f9680b.put(k1, Float.valueOf(nVar.f9679a.getRotation()));
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        if (nVar == null || nVar2 == null) {
            return null;
        }
        View view = nVar2.f9679a;
        float floatValue = ((Float) nVar.f9680b.get(k1)).floatValue();
        float floatValue2 = ((Float) nVar2.f9680b.get(k1)).floatValue();
        if (floatValue == floatValue2) {
            return null;
        }
        view.setRotation(floatValue);
        return ObjectAnimator.ofFloat(view, View.ROTATION, floatValue, floatValue2);
    }
}
