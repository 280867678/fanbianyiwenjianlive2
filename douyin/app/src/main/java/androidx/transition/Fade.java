package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.res.g;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class Fade extends Visibility {
    private static final String r1 = "android:fade:transitionAlpha";
    private static final String s1 = "Fade";
    public static final int t1 = 1;
    public static final int u1 = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends s {
        final /* synthetic */ View o0;

        a(View view) {
            this.o0 = view;
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            i0.a(this.o0, 1.0f);
            i0.a(this.o0);
            transition.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter {
        private final View o0;
        private boolean p0 = false;

        b(View view) {
            this.o0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i0.a(this.o0, 1.0f);
            if (this.p0) {
                this.o0.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.h0(this.o0) && this.o0.getLayerType() == 0) {
                this.p0 = true;
                this.o0.setLayerType(2, null);
            }
        }
    }

    public Fade(int i) {
        c(i);
    }

    private Animator a(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        i0.a(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, i0.f, f2);
        ofFloat.addListener(new b(view));
        a(new a(view));
        return ofFloat;
    }

    @Override // androidx.transition.Visibility
    public Animator b(ViewGroup viewGroup, View view, w wVar, w wVar2) {
        i0.e(view);
        return a(view, a(wVar, 1.0f), 0.0f);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void c(@NonNull w wVar) {
        super.c(wVar);
        wVar.f2069a.put(r1, Float.valueOf(i0.c(wVar.f2070b)));
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f);
        c(g.b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, s()));
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Visibility
    public Animator a(ViewGroup viewGroup, View view, w wVar, w wVar2) {
        float f = 0.0f;
        float a2 = a(wVar, 0.0f);
        if (a2 != 1.0f) {
            f = a2;
        }
        return a(view, f, 1.0f);
    }

    private static float a(w wVar, float f) {
        Float f2;
        return (wVar == null || (f2 = (Float) wVar.f2069a.get(r1)) == null) ? f : f2.floatValue();
    }
}
