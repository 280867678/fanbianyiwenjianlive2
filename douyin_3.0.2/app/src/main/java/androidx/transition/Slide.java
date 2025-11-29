package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class Slide extends Visibility {

    /* renamed from: r */
    private static final String f7243r = "android:slide:screenPosition";

    /* renamed from: s */
    private AbstractC0994a f7250s = f7249z;

    /* renamed from: t */
    private int f7251t = 80;

    /* renamed from: a */
    private static final TimeInterpolator f7241a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final TimeInterpolator f7242b = new AccelerateInterpolator();

    /* renamed from: u */
    private static final AbstractC0994a f7244u = new AbstractC0995b() { // from class: androidx.transition.Slide.1
        @Override // androidx.transition.Slide.AbstractC0994a
        /* renamed from: a */
        public float mo31653a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: v */
    private static final AbstractC0994a f7245v = new AbstractC0995b() { // from class: androidx.transition.Slide.2
        @Override // androidx.transition.Slide.AbstractC0994a
        /* renamed from: a */
        public float mo31653a(ViewGroup viewGroup, View view) {
            boolean z = true;
            if (ViewCompat.m35191p(viewGroup) != 1) {
                z = false;
            }
            if (z) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: w */
    private static final AbstractC0994a f7246w = new AbstractC0996c() { // from class: androidx.transition.Slide.3
        @Override // androidx.transition.Slide.AbstractC0994a
        /* renamed from: b */
        public float mo31654b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* renamed from: x */
    private static final AbstractC0994a f7247x = new AbstractC0995b() { // from class: androidx.transition.Slide.4
        @Override // androidx.transition.Slide.AbstractC0994a
        /* renamed from: a */
        public float mo31653a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: y */
    private static final AbstractC0994a f7248y = new AbstractC0995b() { // from class: androidx.transition.Slide.5
        @Override // androidx.transition.Slide.AbstractC0994a
        /* renamed from: a */
        public float mo31653a(ViewGroup viewGroup, View view) {
            boolean z = true;
            if (ViewCompat.m35191p(viewGroup) != 1) {
                z = false;
            }
            if (z) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: z */
    private static final AbstractC0994a f7249z = new AbstractC0996c() { // from class: androidx.transition.Slide.6
        @Override // androidx.transition.Slide.AbstractC0994a
        /* renamed from: b */
        public float mo31654b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface GravityFlag {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Slide$a */
    /* loaded from: classes.dex */
    public interface AbstractC0994a {
        /* renamed from: a */
        float mo31653a(ViewGroup viewGroup, View view);

        /* renamed from: b */
        float mo31654b(ViewGroup viewGroup, View view);
    }

    /* renamed from: androidx.transition.Slide$b */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0995b implements AbstractC0994a {
        private AbstractC0995b() {
        }

        @Override // androidx.transition.Slide.AbstractC0994a
        /* renamed from: b */
        public float mo31654b(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* renamed from: androidx.transition.Slide$c */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0996c implements AbstractC0994a {
        private AbstractC0996c() {
        }

        @Override // androidx.transition.Slide.AbstractC0994a
        /* renamed from: a */
        public float mo31653a(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        m31657a(80);
    }

    public Slide(int i) {
        m31657a(i);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f7451h);
        int a = TypedArrayUtils.m35794a(obtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        obtainStyledAttributes.recycle();
        m31657a(a);
    }

    /* renamed from: e */
    private void m31655e(TransitionValues xVar) {
        int[] iArr = new int[2];
        xVar.f7500b.getLocationOnScreen(iArr);
        xVar.f7499a.put(f7243r, iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        super.mo14640a(xVar);
        m31655e(xVar);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        super.mo14639b(xVar);
        m31655e(xVar);
    }

    /* renamed from: a */
    public void m31657a(int i) {
        if (i == 3) {
            this.f7250s = f7244u;
        } else if (i == 5) {
            this.f7250s = f7247x;
        } else if (i == 48) {
            this.f7250s = f7246w;
        } else if (i == 80) {
            this.f7250s = f7249z;
        } else if (i == 8388611) {
            this.f7250s = f7245v;
        } else if (i == 8388613) {
            this.f7250s = f7248y;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.f7251t = i;
        SidePropagation pVar = new SidePropagation();
        pVar.m31425a(i);
        mo31595a(pVar);
    }

    /* renamed from: b */
    public int m31656b() {
        return this.f7251t;
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo31553a(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) xVar2.f7499a.get(f7243r);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return TranslationAnimationCreator.m31389a(view, xVar2, iArr[0], iArr[1], this.f7250s.mo31653a(viewGroup, view), this.f7250s.mo31654b(viewGroup, view), translationX, translationY, f7241a);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo31550b(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null) {
            return null;
        }
        int[] iArr = (int[]) xVar.f7499a.get(f7243r);
        return TranslationAnimationCreator.m31389a(view, xVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f7250s.mo31653a(viewGroup, view), this.f7250s.mo31654b(viewGroup, view), f7242b);
    }
}
