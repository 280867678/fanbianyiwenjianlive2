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
    private static final String f8563b = "android:clipBounds:bounds";

    /* renamed from: a */
    private static final String f8562a = "android:clipBounds:clip";

    /* renamed from: o */
    private static final String[] f8564o = {f8562a};

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public String[] mo35540a() {
        return f8564o;
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m35684d(TransitionValues xVar) {
        View view = xVar.f8886b;
        if (view.getVisibility() != 8) {
            Rect aj = ViewCompat.m39032aj(view);
            xVar.f8885a.put(f8562a, aj);
            if (aj == null) {
                xVar.f8885a.put(f8563b, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        m35684d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(@NonNull TransitionValues xVar) {
        m35684d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo17226a(@NonNull ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null || xVar2 == null || !xVar.f8885a.containsKey(f8562a) || !xVar2.f8885a.containsKey(f8562a)) {
            return null;
        }
        Rect rect = (Rect) xVar.f8885a.get(f8562a);
        Rect rect2 = (Rect) xVar2.f8885a.get(f8562a);
        boolean z = rect2 == null;
        if (rect == null && rect2 == null) {
            return null;
        }
        if (rect == null) {
            rect = (Rect) xVar.f8885a.get(f8563b);
        } else if (rect2 == null) {
            rect2 = (Rect) xVar2.f8885a.get(f8563b);
        }
        if (rect.equals(rect2)) {
            return null;
        }
        ViewCompat.m39068a(xVar2.f8886b, rect);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(xVar2.f8886b, (Property<View, V>) C1175aj.f8749b, (TypeEvaluator) new RectEvaluator(new Rect()), (Object[]) new Rect[]{rect, rect2});
        if (z) {
            final View view = xVar2.f8886b;
            ofObject.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeClipBounds.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ViewCompat.m39068a(view, (Rect) null);
                }
            });
        }
        return ofObject;
    }
}
