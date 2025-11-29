package android.support.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public class Slide extends Visibility {

    /* renamed from: q */
    private static final String f2485q = "android:slide:screenPosition";

    /* renamed from: r */
    private AbstractC0578a f2492r = f2491y;

    /* renamed from: s */
    private int f2493s = 80;

    /* renamed from: a */
    private static final TimeInterpolator f2483a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final TimeInterpolator f2484b = new AccelerateInterpolator();

    /* renamed from: t */
    private static final AbstractC0578a f2486t = new AbstractC0579b() { // from class: android.support.transition.Slide.1
        @Override // android.support.transition.Slide.AbstractC0578a
        /* renamed from: a */
        public float mo70798a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: u */
    private static final AbstractC0578a f2487u = new AbstractC0579b() { // from class: android.support.transition.Slide.2
        @Override // android.support.transition.Slide.AbstractC0578a
        /* renamed from: a */
        public float mo70798a(ViewGroup viewGroup, View view) {
            boolean z = true;
            if (ViewCompat.getLayoutDirection(viewGroup) != 1) {
                z = false;
            }
            if (z) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: v */
    private static final AbstractC0578a f2488v = new AbstractC0580c() { // from class: android.support.transition.Slide.3
        @Override // android.support.transition.Slide.AbstractC0578a
        /* renamed from: b */
        public float mo70799b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* renamed from: w */
    private static final AbstractC0578a f2489w = new AbstractC0579b() { // from class: android.support.transition.Slide.4
        @Override // android.support.transition.Slide.AbstractC0578a
        /* renamed from: a */
        public float mo70798a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: x */
    private static final AbstractC0578a f2490x = new AbstractC0579b() { // from class: android.support.transition.Slide.5
        @Override // android.support.transition.Slide.AbstractC0578a
        /* renamed from: a */
        public float mo70798a(ViewGroup viewGroup, View view) {
            boolean z = true;
            if (ViewCompat.getLayoutDirection(viewGroup) != 1) {
                z = false;
            }
            if (z) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: y */
    private static final AbstractC0578a f2491y = new AbstractC0580c() { // from class: android.support.transition.Slide.6
        @Override // android.support.transition.Slide.AbstractC0578a
        /* renamed from: b */
        public float mo70799b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.Slide$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0578a {
        /* renamed from: a */
        float mo70798a(ViewGroup viewGroup, View view);

        /* renamed from: b */
        float mo70799b(ViewGroup viewGroup, View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.transition.Slide$d */
    /* loaded from: classes3.dex */
    public @interface AbstractC0581d {
    }

    /* renamed from: android.support.transition.Slide$b */
    /* loaded from: classes3.dex */
    private static abstract class AbstractC0579b implements AbstractC0578a {
        private AbstractC0579b() {
        }

        @Override // android.support.transition.Slide.AbstractC0578a
        /* renamed from: b */
        public float mo70799b(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* renamed from: android.support.transition.Slide$c */
    /* loaded from: classes3.dex */
    private static abstract class AbstractC0580c implements AbstractC0578a {
        private AbstractC0580c() {
        }

        @Override // android.support.transition.Slide.AbstractC0578a
        /* renamed from: a */
        public float mo70798a(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        m70802a(80);
    }

    public Slide(int i) {
        m70802a(i);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2597h);
        int namedInt = TypedArrayUtils.getNamedInt(obtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        obtainStyledAttributes.recycle();
        m70802a(namedInt);
    }

    /* renamed from: e */
    private void m70800e(C0618ah ahVar) {
        int[] iArr = new int[2];
        ahVar.f2643b.getLocationOnScreen(iArr);
        ahVar.f2642a.put(f2485q, iArr);
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        super.mo70680a(ahVar);
        m70800e(ahVar);
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        super.mo70675b(ahVar);
        m70800e(ahVar);
    }

    /* renamed from: a */
    public void m70802a(int i) {
        if (i == 3) {
            this.f2492r = f2486t;
        } else if (i == 5) {
            this.f2492r = f2489w;
        } else if (i == 48) {
            this.f2492r = f2488v;
        } else if (i == 80) {
            this.f2492r = f2491y;
        } else if (i == 8388611) {
            this.f2492r = f2487u;
        } else if (i == 8388613) {
            this.f2492r = f2490x;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.f2493s = i;
        C0597aa aaVar = new C0597aa();
        aaVar.m70661a(i);
        mo70740a(aaVar);
    }

    /* renamed from: b */
    public int m70801b() {
        return this.f2493s;
    }

    @Override // android.support.transition.Visibility
    /* renamed from: a */
    public Animator mo70676a(ViewGroup viewGroup, View view, C0618ah ahVar, C0618ah ahVar2) {
        if (ahVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) ahVar2.f2642a.get(f2485q);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return C0620aj.m70626a(view, ahVar2, iArr[0], iArr[1], this.f2492r.mo70798a(viewGroup, view), this.f2492r.mo70799b(viewGroup, view), translationX, translationY, f2483a);
    }

    @Override // android.support.transition.Visibility
    /* renamed from: b */
    public Animator mo70672b(ViewGroup viewGroup, View view, C0618ah ahVar, C0618ah ahVar2) {
        if (ahVar == null) {
            return null;
        }
        int[] iArr = (int[]) ahVar.f2642a.get(f2485q);
        return C0620aj.m70626a(view, ahVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f2492r.mo70798a(viewGroup, view), this.f2492r.mo70799b(viewGroup, view), f2484b);
    }
}
