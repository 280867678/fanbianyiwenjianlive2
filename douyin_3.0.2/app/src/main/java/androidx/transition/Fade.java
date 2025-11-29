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
    public static final int f7230a = 1;

    /* renamed from: b */
    public static final int f7231b = 2;

    /* renamed from: r */
    private static final String f7232r = "android:fade:transitionAlpha";

    /* renamed from: s */
    private static final String f7233s = "Fade";

    public Fade(int i) {
        m31546d(i);
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f7449f);
        m31546d(TypedArrayUtils.m35794a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "fadingMode", 0, m31547c()));
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        super.mo14640a(xVar);
        xVar.f7499a.put(f7232r, Float.valueOf(C1014aj.m31505c(xVar.f7500b)));
    }

    /* renamed from: a */
    private Animator m31662a(final View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C1014aj.m31511a(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C1014aj.f7362a, f2);
        ofFloat.addListener(new C0983a(view));
        mo31597a(new TransitionListenerAdapter() { // from class: androidx.transition.Fade.1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
            /* renamed from: b */
            public void mo10581b(@NonNull Transition transition) {
                C1014aj.m31511a(view, 1.0f);
                C1014aj.m31502e(view);
                transition.mo31585b(this);
            }
        });
        return ofFloat;
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo31553a(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        float f = 0.0f;
        float a = m31661a(xVar, 0.0f);
        if (a != 1.0f) {
            f = a;
        }
        return m31662a(view, f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo31550b(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        C1014aj.m31503d(view);
        return m31662a(view, m31661a(xVar, 1.0f), 0.0f);
    }

    /* renamed from: a */
    private static float m31661a(TransitionValues xVar, float f) {
        Float f2;
        return (xVar == null || (f2 = (Float) xVar.f7499a.get(f7232r)) == null) ? f : f2.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Fade$a */
    /* loaded from: classes.dex */
    public static class C0983a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f7236a;

        /* renamed from: b */
        private boolean f7237b = false;

        C0983a(View view) {
            this.f7236a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.m35327W(this.f7236a) && this.f7236a.getLayerType() == 0) {
                this.f7237b = true;
                this.f7236a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1014aj.m31511a(this.f7236a, 1.0f);
            if (this.f7237b) {
                this.f7236a.setLayerType(0, null);
            }
        }
    }
}
