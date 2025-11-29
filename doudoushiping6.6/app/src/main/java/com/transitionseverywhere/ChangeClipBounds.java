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
import com.transitionseverywhere.utils.C15914i;
import com.transitionseverywhere.utils.C15927n;

@TargetApi(14)
/* loaded from: classes5.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: a */
    public static final Property<View, Rect> f49123a;

    /* renamed from: b */
    private static final String f49124b = "ChangeTransform";

    /* renamed from: d */
    private static final String f49126d = "android:clipBounds:bounds";

    /* renamed from: c */
    private static final String f49125c = "android:clipBounds:clip";

    /* renamed from: e */
    private static final String[] f49127e = {f49125c};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f49123a = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: com.transitionseverywhere.ChangeClipBounds.1
                /* renamed from: a */
                public void set(View view, Rect rect) {
                    C15927n.m24809a(view, rect);
                }

                /* renamed from: a */
                public Rect get(View view) {
                    return C15927n.m24804b(view);
                }
            };
        } else {
            f49123a = null;
        }
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo24996a() {
        return f49127e;
    }

    /* renamed from: d */
    private void m25153d(C15891n nVar) {
        View view = nVar.f49397a;
        if (view.getVisibility() != 8) {
            Rect b = C15927n.m24804b(view);
            nVar.f49398b.put(f49125c, b);
            if (b == null) {
                nVar.f49398b.put(f49126d, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m25153d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m25153d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        if (nVar == null || nVar2 == null || !nVar.f49398b.containsKey(f49125c) || !nVar2.f49398b.containsKey(f49125c)) {
            return null;
        }
        Rect rect = (Rect) nVar.f49398b.get(f49125c);
        Rect rect2 = (Rect) nVar2.f49398b.get(f49125c);
        if (rect == null && rect2 == null) {
            return null;
        }
        if (rect == null) {
            rect = (Rect) nVar.f49398b.get(f49126d);
        } else if (rect2 == null) {
            rect2 = (Rect) nVar2.f49398b.get(f49126d);
        }
        if (rect.equals(rect2)) {
            return null;
        }
        C15927n.m24809a(nVar2.f49397a, rect);
        return ObjectAnimator.ofObject(nVar2.f49397a, (Property<View, V>) f49123a, (TypeEvaluator) new C15914i(new Rect()), (Object[]) new Rect[]{rect, rect2});
    }
}
