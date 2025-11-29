package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.n;
import com.transitionseverywhere.utils.h;

@TargetApi(14)
/* loaded from: classes2.dex */
public class TranslationTransition extends Transition {
    private static final String k1 = "TranslationTransition:translationX";
    private static final String l1 = "TranslationTransition:translationY";
    private static final h<View> m1;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            m1 = new a();
        } else {
            m1 = null;
        }
    }

    public TranslationTransition() {
    }

    private void d(n nVar) {
        View view = nVar.f9679a;
        if (view != null) {
            nVar.f9680b.put(k1, Float.valueOf(view.getTranslationX()));
            nVar.f9680b.put(l1, Float.valueOf(nVar.f9679a.getTranslationY()));
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        d(nVar);
    }

    /* loaded from: classes2.dex */
    static class a extends h<View> {
        a() {
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            view.setTranslationX(pointF.x);
            view.setTranslationY(pointF.y);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return new PointF(view.getTranslationX(), view.getTranslationY());
        }
    }

    public TranslationTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        h<View> hVar;
        if (nVar == null || nVar2 == null || (hVar = m1) == null) {
            return null;
        }
        return com.transitionseverywhere.utils.a.a(nVar2.f9679a, hVar, k(), ((Float) nVar.f9680b.get(k1)).floatValue(), ((Float) nVar.f9680b.get(l1)).floatValue(), ((Float) nVar2.f9680b.get(k1)).floatValue(), ((Float) nVar2.f9680b.get(l1)).floatValue());
    }
}
