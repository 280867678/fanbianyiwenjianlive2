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
import com.transitionseverywhere.utils.C6902i;
import com.transitionseverywhere.utils.C6912n;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: a */
    public static final Property<View, Rect> f34452a;

    /* renamed from: b */
    private static final String f34453b = "ChangeTransform";

    /* renamed from: d */
    private static final String f34455d = "android:clipBounds:bounds";

    /* renamed from: c */
    private static final String f34454c = "android:clipBounds:clip";

    /* renamed from: e */
    private static final String[] f34456e = {f34454c};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f34452a = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: com.transitionseverywhere.ChangeClipBounds.1
                /* renamed from: a */
                public void set(View view, Rect rect) {
                    C6912n.m4407a(view, rect);
                }

                /* renamed from: a */
                public Rect get(View view) {
                    return C6912n.m4402b(view);
                }
            };
        } else {
            f34452a = null;
        }
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4594a() {
        return f34456e;
    }

    /* renamed from: d */
    private void m4752d(C6883n nVar) {
        View view = nVar.f34726a;
        if (view.getVisibility() != 8) {
            Rect b = C6912n.m4402b(view);
            nVar.f34727b.put(f34454c, b);
            if (b == null) {
                nVar.f34727b.put(f34455d, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4752d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4752d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        if (nVar == null || nVar2 == null || !nVar.f34727b.containsKey(f34454c) || !nVar2.f34727b.containsKey(f34454c)) {
            return null;
        }
        Rect rect = (Rect) nVar.f34727b.get(f34454c);
        Rect rect2 = (Rect) nVar2.f34727b.get(f34454c);
        if (rect == null && rect2 == null) {
            return null;
        }
        if (rect == null) {
            rect = (Rect) nVar.f34727b.get(f34455d);
        } else if (rect2 == null) {
            rect2 = (Rect) nVar2.f34727b.get(f34455d);
        }
        if (rect.equals(rect2)) {
            return null;
        }
        C6912n.m4407a(nVar2.f34726a, rect);
        return ObjectAnimator.ofObject(nVar2.f34726a, (Property<View, V>) f34452a, (TypeEvaluator) new C6902i(new Rect()), (Object[]) new Rect[]{rect, rect2});
    }
}
