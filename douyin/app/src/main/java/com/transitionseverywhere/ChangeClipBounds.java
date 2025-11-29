package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.i;
import com.transitionseverywhere.utils.n;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeClipBounds extends Transition {
    private static final String k1 = "ChangeTransform";
    private static final String m1 = "android:clipBounds:bounds";
    public static final Property<View, Rect> o1;
    private static final String l1 = "android:clipBounds:clip";
    private static final String[] n1 = {l1};

    /* loaded from: classes2.dex */
    static class a extends Property<View, Rect> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public void set(View view, Rect rect) {
            n.a(view, rect);
        }

        /* renamed from: a */
        public Rect get(View view) {
            return n.a(view);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            o1 = new a(Rect.class, "clipBounds");
        } else {
            o1 = null;
        }
    }

    public ChangeClipBounds() {
    }

    private void d(n nVar) {
        View view = nVar.f9679a;
        if (view.getVisibility() != 8) {
            Rect a2 = n.a(view);
            nVar.f9680b.put(l1, a2);
            if (a2 == null) {
                nVar.f9680b.put(m1, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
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

    @Override // com.transitionseverywhere.Transition
    public String[] s() {
        return n1;
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        if (nVar == null || nVar2 == null || !nVar.f9680b.containsKey(l1) || !nVar2.f9680b.containsKey(l1)) {
            return null;
        }
        Rect rect = (Rect) nVar.f9680b.get(l1);
        Rect rect2 = (Rect) nVar2.f9680b.get(l1);
        if (rect == null && rect2 == null) {
            return null;
        }
        if (rect == null) {
            rect = (Rect) nVar.f9680b.get(m1);
        } else if (rect2 == null) {
            rect2 = (Rect) nVar2.f9680b.get(m1);
        }
        if (rect.equals(rect2)) {
            return null;
        }
        n.a(nVar2.f9679a, rect);
        return ObjectAnimator.ofObject(nVar2.f9679a, (Property<View, V>) o1, (TypeEvaluator) new i(new Rect()), (Object[]) new Rect[]{rect, rect2});
    }
}
