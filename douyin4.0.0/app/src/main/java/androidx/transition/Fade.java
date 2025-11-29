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
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class Fade extends Visibility {

    /* renamed from: a */
    public static final int f8616a = 1;

    /* renamed from: b */
    public static final int f8617b = 2;

    /* renamed from: r */
    private static final String f8618r = "android:fade:transitionAlpha";

    /* renamed from: s */
    private static final String f8619s = "Fade";

    public Fade(int i) {
        m35532d(i);
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8835f);
        m35532d(TypedArrayUtils.m39584a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "fadingMode", 0, m35533c()));
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        super.mo17225a(xVar);
        xVar.f8885a.put(f8618r, Float.valueOf(C1175aj.m35491c(xVar.f8886b)));
    }

    /* renamed from: a */
    private Animator m35648a(final View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C1175aj.m35497a(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C1175aj.f8748a, f2);
        ofFloat.addListener(new C1144a(view));
        mo35583a(new TransitionListenerAdapter() { // from class: androidx.transition.Fade.1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
            /* renamed from: b */
            public void mo6274b(@NonNull Transition transition) {
                C1175aj.m35497a(view, 1.0f);
                C1175aj.m35488e(view);
                transition.mo35571b(this);
            }
        });
        return ofFloat;
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo35539a(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        float f = 0.0f;
        float a = m35647a(xVar, 0.0f);
        if (a != 1.0f) {
            f = a;
        }
        return m35648a(view, f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo35536b(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        C1175aj.m35489d(view);
        return m35648a(view, m35647a(xVar, 1.0f), 0.0f);
    }

    /* renamed from: a */
    private static float m35647a(TransitionValues xVar, float f) {
        Float f2;
        return (xVar == null || (f2 = (Float) xVar.f8885a.get(f8618r)) == null) ? f : f2.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Fade$a */
    /* loaded from: classes.dex */
    public static class C1144a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f8622a;

        /* renamed from: b */
        private boolean f8623b = false;

        C1144a(View view) {
            this.f8622a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.m39093Y(this.f8622a) && this.f8622a.getLayerType() == 0) {
                this.f8623b = true;
                this.f8622a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1175aj.m35497a(this.f8622a, 1.0f);
            if (this.f8623b) {
                this.f8622a.setLayerType(0, null);
            }
        }
    }
}
