package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class Slide extends Visibility {

    /* renamed from: M */
    public static final TimeInterpolator f6049M = new DecelerateInterpolator();

    /* renamed from: N */
    public static final TimeInterpolator f6050N = new AccelerateInterpolator();

    /* renamed from: O */
    public static final CalculateSlide f6051O = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.1
        @Override // androidx.transition.Slide.CalculateSlide
        /* renamed from: b */
        public float mo36531b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: P */
    public static final CalculateSlide f6052P = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.2
        @Override // androidx.transition.Slide.CalculateSlide
        /* renamed from: b */
        public float mo36531b(ViewGroup viewGroup, View view) {
            boolean z = true;
            if (ViewCompat.m39591r(viewGroup) != 1) {
                z = false;
            }
            if (z) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: Q */
    public static final CalculateSlide f6053Q = new CalculateSlideVertical() { // from class: androidx.transition.Slide.3
        @Override // androidx.transition.Slide.CalculateSlide
        /* renamed from: a */
        public float mo36532a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* renamed from: R */
    public static final CalculateSlide f6054R = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.4
        @Override // androidx.transition.Slide.CalculateSlide
        /* renamed from: b */
        public float mo36531b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: S */
    public static final CalculateSlide f6055S = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.5
        @Override // androidx.transition.Slide.CalculateSlide
        /* renamed from: b */
        public float mo36531b(ViewGroup viewGroup, View view) {
            boolean z = true;
            if (ViewCompat.m39591r(viewGroup) != 1) {
                z = false;
            }
            if (z) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: T */
    public static final CalculateSlide f6056T = new CalculateSlideVertical() { // from class: androidx.transition.Slide.6
        @Override // androidx.transition.Slide.CalculateSlide
        /* renamed from: a */
        public float mo36532a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    /* renamed from: U */
    public CalculateSlide f6057U = f6056T;

    /* renamed from: V */
    public int f6058V = 80;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface CalculateSlide {
        /* renamed from: a */
        float mo36532a(ViewGroup viewGroup, View view);

        /* renamed from: b */
        float mo36531b(ViewGroup viewGroup, View view);
    }

    /* loaded from: classes.dex */
    private static abstract class CalculateSlideHorizontal implements CalculateSlide {
        public CalculateSlideHorizontal() {
        }

        @Override // androidx.transition.Slide.CalculateSlide
        /* renamed from: a */
        public float mo36532a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* loaded from: classes.dex */
    private static abstract class CalculateSlideVertical implements CalculateSlide {
        public CalculateSlideVertical() {
        }

        @Override // androidx.transition.Slide.CalculateSlide
        /* renamed from: b */
        public float mo36531b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface GravityFlag {
    }

    public Slide() {
        m36534c(80);
    }

    /* renamed from: d */
    private void m36533d(TransitionValues transitionValues) {
        int[] iArr = new int[2];
        transitionValues.f6136b.getLocationOnScreen(iArr);
        transitionValues.f6135a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        super.mo7450a(transitionValues);
        m36533d(transitionValues);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo7453b(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null) {
            return null;
        }
        int[] iArr = (int[]) transitionValues.f6135a.get("android:slide:screenPosition");
        return TranslationAnimationCreator.m36461a(view, transitionValues, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f6057U.mo36531b(viewGroup, view), this.f6057U.mo36532a(viewGroup, view), f6050N, this);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        super.mo7449c(transitionValues);
        m36533d(transitionValues);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo7454a(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        int[] iArr = (int[]) transitionValues2.f6135a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return TranslationAnimationCreator.m36461a(view, transitionValues2, iArr[0], iArr[1], this.f6057U.mo36531b(viewGroup, view), this.f6057U.mo36532a(viewGroup, view), translationX, translationY, f6049M, this);
    }

    /* renamed from: c */
    public void m36534c(int i) {
        if (i == 3) {
            this.f6057U = f6051O;
        } else if (i == 5) {
            this.f6057U = f6054R;
        } else if (i == 48) {
            this.f6057U = f6053Q;
        } else if (i == 80) {
            this.f6057U = f6056T;
        } else if (i == 8388611) {
            this.f6057U = f6052P;
        } else if (i == 8388613) {
            this.f6057U = f6055S;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.f6058V = i;
        SidePropagation sidePropagation = new SidePropagation();
        sidePropagation.m36537a(i);
        mo36479a(sidePropagation);
    }

    @SuppressLint({"RestrictedApi"})
    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6066h);
        int b = TypedArrayUtils.m40058b(obtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        obtainStyledAttributes.recycle();
        m36534c(b);
    }
}
