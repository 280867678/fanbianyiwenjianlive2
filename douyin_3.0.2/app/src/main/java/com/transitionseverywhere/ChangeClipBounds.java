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
import com.transitionseverywhere.utils.C5830i;
import com.transitionseverywhere.utils.C5840n;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: a */
    public static final Property<View, Rect> f30819a;

    /* renamed from: b */
    private static final String f30820b = "ChangeTransform";

    /* renamed from: d */
    private static final String f30822d = "android:clipBounds:bounds";

    /* renamed from: c */
    private static final String f30821c = "android:clipBounds:clip";

    /* renamed from: e */
    private static final String[] f30823e = {f30821c};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f30819a = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: com.transitionseverywhere.ChangeClipBounds.1
                /* renamed from: a */
                public void set(View view, Rect rect) {
                    C5840n.m4491a(view, rect);
                }

                /* renamed from: a */
                public Rect get(View view) {
                    return C5840n.m4486b(view);
                }
            };
        } else {
            f30819a = null;
        }
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4678a() {
        return f30823e;
    }

    /* renamed from: d */
    private void m4836d(C5811n nVar) {
        View view = nVar.f31093a;
        if (view.getVisibility() != 8) {
            Rect b = C5840n.m4486b(view);
            nVar.f31094b.put(f30821c, b);
            if (b == null) {
                nVar.f31094b.put(f30822d, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4836d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4836d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        if (nVar == null || nVar2 == null || !nVar.f31094b.containsKey(f30821c) || !nVar2.f31094b.containsKey(f30821c)) {
            return null;
        }
        Rect rect = (Rect) nVar.f31094b.get(f30821c);
        Rect rect2 = (Rect) nVar2.f31094b.get(f30821c);
        if (rect == null && rect2 == null) {
            return null;
        }
        if (rect == null) {
            rect = (Rect) nVar.f31094b.get(f30822d);
        } else if (rect2 == null) {
            rect2 = (Rect) nVar2.f31094b.get(f30822d);
        }
        if (rect.equals(rect2)) {
            return null;
        }
        C5840n.m4491a(nVar2.f31093a, rect);
        return ObjectAnimator.ofObject(nVar2.f31093a, (Property<View, V>) f30819a, (TypeEvaluator) new C5830i(new Rect()), (Object[]) new Rect[]{rect, rect2});
    }
}
