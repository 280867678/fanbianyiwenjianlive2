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

    /* renamed from: K */
    public static final String[] f5962K = {"android:clipBounds:clip"};

    public ChangeClipBounds() {
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m36625d(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m36625d(transitionValues);
    }

    /* renamed from: d */
    public final void m36625d(TransitionValues transitionValues) {
        View view = transitionValues.f6136b;
        if (view.getVisibility() != 8) {
            Rect k = ViewCompat.m39598k(view);
            transitionValues.f6135a.put("android:clipBounds:clip", k);
            if (k == null) {
                transitionValues.f6135a.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public String[] mo7447p() {
        return f5962K;
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ObjectAnimator objectAnimator = null;
        if (transitionValues != null && transitionValues2 != null && transitionValues.f6135a.containsKey("android:clipBounds:clip") && transitionValues2.f6135a.containsKey("android:clipBounds:clip")) {
            Rect rect = (Rect) transitionValues.f6135a.get("android:clipBounds:clip");
            Rect rect2 = (Rect) transitionValues2.f6135a.get("android:clipBounds:clip");
            boolean z = rect2 == null;
            if (rect == null && rect2 == null) {
                return null;
            }
            if (rect == null) {
                rect = (Rect) transitionValues.f6135a.get("android:clipBounds:bounds");
            } else if (rect2 == null) {
                rect2 = (Rect) transitionValues2.f6135a.get("android:clipBounds:bounds");
            }
            if (rect.equals(rect2)) {
                return null;
            }
            ViewCompat.m39645a(transitionValues2.f6136b, rect);
            objectAnimator = ObjectAnimator.ofObject(transitionValues2.f6136b, (Property<View, V>) ViewUtils.f6170c, (TypeEvaluator) new RectEvaluator(new Rect()), (Object[]) new Rect[]{rect, rect2});
            if (z) {
                final View view = transitionValues2.f6136b;
                objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeClipBounds.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewCompat.m39645a(view, (Rect) null);
                    }
                });
            }
        }
        return objectAnimator;
    }
}
