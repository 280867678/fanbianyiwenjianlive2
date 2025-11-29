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
public class C6874g extends Transition {

    /* renamed from: a */
    private static final String f34703a = "android:rotate:rotation";

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        nVar.f34727b.put(f34703a, Float.valueOf(nVar.f34726a.getRotation()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        nVar.f34727b.put(f34703a, Float.valueOf(nVar.f34726a.getRotation()));
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        if (nVar == null || nVar2 == null) {
            return null;
        }
        View view = nVar2.f34726a;
        float floatValue = ((Float) nVar.f34727b.get(f34703a)).floatValue();
        float floatValue2 = ((Float) nVar2.f34727b.get(f34703a)).floatValue();
        if (floatValue == floatValue2) {
            return null;
        }
        view.setRotation(floatValue);
        return ObjectAnimator.ofFloat(view, View.ROTATION, floatValue, floatValue2);
    }
}
