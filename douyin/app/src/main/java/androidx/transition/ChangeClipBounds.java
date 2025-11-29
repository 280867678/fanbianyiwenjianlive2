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
    private static final String l1 = "android:clipBounds:bounds";
    private static final String k1 = "android:clipBounds:clip";
    private static final String[] m1 = {k1};

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ View o0;

        a(View view) {
            this.o0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewCompat.a(this.o0, (Rect) null);
        }
    }

    public ChangeClipBounds() {
    }

    private void d(w wVar) {
        View view = wVar.f2070b;
        if (view.getVisibility() != 8) {
            Rect q = ViewCompat.q(view);
            wVar.f2069a.put(k1, q);
            if (q == null) {
                wVar.f2069a.put(l1, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // androidx.transition.Transition
    public void a(@NonNull w wVar) {
        d(wVar);
    }

    @Override // androidx.transition.Transition
    public void c(@NonNull w wVar) {
        d(wVar);
    }

    @Override // androidx.transition.Transition
    public String[] p() {
        return m1;
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    public Animator a(@NonNull ViewGroup viewGroup, w wVar, w wVar2) {
        ObjectAnimator objectAnimator = null;
        if (wVar != null && wVar2 != null && wVar.f2069a.containsKey(k1) && wVar2.f2069a.containsKey(k1)) {
            Rect rect = (Rect) wVar.f2069a.get(k1);
            Rect rect2 = (Rect) wVar2.f2069a.get(k1);
            boolean z = rect2 == null;
            if (rect == null && rect2 == null) {
                return null;
            }
            if (rect == null) {
                rect = (Rect) wVar.f2069a.get(l1);
            } else if (rect2 == null) {
                rect2 = (Rect) wVar2.f2069a.get(l1);
            }
            if (rect.equals(rect2)) {
                return null;
            }
            ViewCompat.a(wVar2.f2070b, rect);
            objectAnimator = ObjectAnimator.ofObject(wVar2.f2070b, (Property<View, V>) i0.g, (TypeEvaluator) new n(new Rect()), (Object[]) new Rect[]{rect, rect2});
            if (z) {
                objectAnimator.addListener(new a(wVar2.f2070b));
            }
        }
        return objectAnimator;
    }
}
