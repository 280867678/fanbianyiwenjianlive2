package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: b */
    private static final String f7177b = "android:clipBounds:bounds";

    /* renamed from: a */
    private static final String f7176a = "android:clipBounds:clip";

    /* renamed from: o */
    private static final String[] f7178o = {f7176a};

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public String[] mo31554a() {
        return f7178o;
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m31698d(TransitionValues xVar) {
        View view = xVar.f7500b;
        if (view.getVisibility() != 8) {
            Rect ah = ViewCompat.m35271ah(view);
            xVar.f7499a.put(f7176a, ah);
            if (ah == null) {
                xVar.f7499a.put(f7177b, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        m31698d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        m31698d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo14641a(@NonNull ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null || xVar2 == null || !xVar.f7499a.containsKey(f7176a) || !xVar2.f7499a.containsKey(f7176a)) {
            return null;
        }
        Rect rect = (Rect) xVar.f7499a.get(f7176a);
        Rect rect2 = (Rect) xVar2.f7499a.get(f7176a);
        boolean z = rect2 == null;
        if (rect == null && rect2 == null) {
            return null;
        }
        if (rect == null) {
            rect = (Rect) xVar.f7499a.get(f7177b);
        } else if (rect2 == null) {
            rect2 = (Rect) xVar2.f7499a.get(f7177b);
        }
        if (rect.equals(rect2)) {
            return null;
        }
        ViewCompat.m35301a(xVar2.f7500b, rect);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(xVar2.f7500b, (Property<View, V>) C1014aj.f7363b, (TypeEvaluator) new RectEvaluator(new Rect()), (Object[]) new Rect[]{rect, rect2});
        if (z) {
            final View view = xVar2.f7500b;
            ofObject.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeClipBounds.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ViewCompat.m35301a(view, (Rect) null);
                }
            });
        }
        return ofObject;
    }
}
