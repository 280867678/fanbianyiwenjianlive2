package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.g */
/* loaded from: classes5.dex */
public class C15882g extends Transition {

    /* renamed from: a */
    private static final String f49374a = "android:rotate:rotation";

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        nVar.f49398b.put(f49374a, Float.valueOf(nVar.f49397a.getRotation()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        nVar.f49398b.put(f49374a, Float.valueOf(nVar.f49397a.getRotation()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        if (nVar == null || nVar2 == null) {
            return null;
        }
        View view = nVar2.f49397a;
        float floatValue = ((Float) nVar.f49398b.get(f49374a)).floatValue();
        float floatValue2 = ((Float) nVar2.f49398b.get(f49374a)).floatValue();
        if (floatValue == floatValue2) {
            return null;
        }
        view.setRotation(floatValue);
        return ObjectAnimator.ofFloat(view, View.ROTATION, floatValue, floatValue2);
    }
}
