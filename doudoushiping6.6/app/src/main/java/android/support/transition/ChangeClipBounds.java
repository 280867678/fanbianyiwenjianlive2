package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: b */
    private static final String f2395b = "android:clipBounds:bounds";

    /* renamed from: a */
    private static final String f2394a = "android:clipBounds:clip";

    /* renamed from: n */
    private static final String[] f2396n = {f2394a};

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public String[] mo70681a() {
        return f2396n;
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m70850d(C0618ah ahVar) {
        View view = ahVar.f2643b;
        if (view.getVisibility() != 8) {
            Rect clipBounds = ViewCompat.getClipBounds(view);
            ahVar.f2642a.put(f2394a, clipBounds);
            if (clipBounds == null) {
                ahVar.f2642a.put(f2395b, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        m70850d(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        m70850d(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public Animator mo70677a(@AbstractC0208af ViewGroup viewGroup, C0618ah ahVar, C0618ah ahVar2) {
        ObjectAnimator objectAnimator = null;
        if (ahVar != null && ahVar2 != null && ahVar.f2642a.containsKey(f2394a) && ahVar2.f2642a.containsKey(f2394a)) {
            Rect rect = (Rect) ahVar.f2642a.get(f2394a);
            Rect rect2 = (Rect) ahVar2.f2642a.get(f2394a);
            boolean z = rect2 == null;
            if (rect == null && rect2 == null) {
                return null;
            }
            if (rect == null) {
                rect = (Rect) ahVar.f2642a.get(f2395b);
            } else if (rect2 == null) {
                rect2 = (Rect) ahVar2.f2642a.get(f2395b);
            }
            if (rect.equals(rect2)) {
                return null;
            }
            ViewCompat.setClipBounds(ahVar2.f2643b, rect);
            objectAnimator = ObjectAnimator.ofObject(ahVar2.f2643b, (Property<View, V>) C0633at.f2673b, (TypeEvaluator) new C0674y(new Rect()), (Object[]) new Rect[]{rect, rect2});
            if (z) {
                final View view = ahVar2.f2643b;
                objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeClipBounds.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewCompat.setClipBounds(view, null);
                    }
                });
            }
        }
        return objectAnimator;
    }
}
