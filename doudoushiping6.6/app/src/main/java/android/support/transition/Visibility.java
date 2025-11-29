package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.transition.C0642b;
import android.support.transition.Transition;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class Visibility extends Transition {

    /* renamed from: b */
    private static final String f2566b = "android:visibility:screenLocation";

    /* renamed from: o */
    public static final int f2568o = 1;

    /* renamed from: p */
    public static final int f2569p = 2;

    /* renamed from: r */
    private int f2571r = 3;

    /* renamed from: n */
    static final String f2567n = "android:visibility:visibility";

    /* renamed from: a */
    private static final String f2565a = "android:visibility:parent";

    /* renamed from: q */
    private static final String[] f2570q = {f2567n, f2565a};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.transition.Visibility$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC0594b {
    }

    /* renamed from: a */
    public Animator mo70676a(ViewGroup viewGroup, View view, C0618ah ahVar, C0618ah ahVar2) {
        return null;
    }

    /* renamed from: b */
    public Animator mo70672b(ViewGroup viewGroup, View view, C0618ah ahVar, C0618ah ahVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.Visibility$c */
    /* loaded from: classes3.dex */
    public static class C0595c {

        /* renamed from: a */
        boolean f2581a;

        /* renamed from: b */
        boolean f2582b;

        /* renamed from: c */
        int f2583c;

        /* renamed from: d */
        int f2584d;

        /* renamed from: e */
        ViewGroup f2585e;

        /* renamed from: f */
        ViewGroup f2586f;

        private C0595c() {
        }
    }

    public Visibility() {
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2594e);
        int namedInt = TypedArrayUtils.getNamedInt(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (namedInt != 0) {
            m70670d(namedInt);
        }
    }

    /* renamed from: d */
    public void m70670d(int i) {
        if ((i & (-4)) == 0) {
            this.f2571r = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    /* renamed from: c */
    public int m70671c() {
        return this.f2571r;
    }

    @Override // android.support.transition.Transition
    @AbstractC0209ag
    /* renamed from: a */
    public String[] mo70681a() {
        return f2570q;
    }

    /* renamed from: e */
    private void m70668e(C0618ah ahVar) {
        ahVar.f2642a.put(f2567n, Integer.valueOf(ahVar.f2643b.getVisibility()));
        ahVar.f2642a.put(f2565a, ahVar.f2643b.getParent());
        int[] iArr = new int[2];
        ahVar.f2643b.getLocationOnScreen(iArr);
        ahVar.f2642a.put(f2566b, iArr);
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        m70668e(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        m70668e(ahVar);
    }

    /* renamed from: d */
    public boolean m70669d(C0618ah ahVar) {
        if (ahVar == null) {
            return false;
        }
        return ((Integer) ahVar.f2642a.get(f2567n)).intValue() == 0 && ((View) ahVar.f2642a.get(f2565a)) != null;
    }

    /* renamed from: b */
    private C0595c m70674b(C0618ah ahVar, C0618ah ahVar2) {
        C0595c cVar = new C0595c();
        cVar.f2581a = false;
        cVar.f2582b = false;
        if (ahVar == null || !ahVar.f2642a.containsKey(f2567n)) {
            cVar.f2583c = -1;
            cVar.f2585e = null;
        } else {
            cVar.f2583c = ((Integer) ahVar.f2642a.get(f2567n)).intValue();
            cVar.f2585e = (ViewGroup) ahVar.f2642a.get(f2565a);
        }
        if (ahVar2 == null || !ahVar2.f2642a.containsKey(f2567n)) {
            cVar.f2584d = -1;
            cVar.f2586f = null;
        } else {
            cVar.f2584d = ((Integer) ahVar2.f2642a.get(f2567n)).intValue();
            cVar.f2586f = (ViewGroup) ahVar2.f2642a.get(f2565a);
        }
        if (ahVar == null || ahVar2 == null) {
            if (ahVar == null && cVar.f2584d == 0) {
                cVar.f2582b = true;
                cVar.f2581a = true;
            } else if (ahVar2 == null && cVar.f2583c == 0) {
                cVar.f2582b = false;
                cVar.f2581a = true;
            }
        } else if (cVar.f2583c == cVar.f2584d && cVar.f2585e == cVar.f2586f) {
            return cVar;
        } else {
            if (cVar.f2583c != cVar.f2584d) {
                if (cVar.f2583c == 0) {
                    cVar.f2582b = false;
                    cVar.f2581a = true;
                } else if (cVar.f2584d == 0) {
                    cVar.f2582b = true;
                    cVar.f2581a = true;
                }
            } else if (cVar.f2586f == null) {
                cVar.f2582b = false;
                cVar.f2581a = true;
            } else if (cVar.f2585e == null) {
                cVar.f2582b = true;
                cVar.f2581a = true;
            }
        }
        return cVar;
    }

    @Override // android.support.transition.Transition
    @AbstractC0209ag
    /* renamed from: a */
    public Animator mo70677a(@AbstractC0208af ViewGroup viewGroup, @AbstractC0209ag C0618ah ahVar, @AbstractC0209ag C0618ah ahVar2) {
        C0595c b = m70674b(ahVar, ahVar2);
        if (!b.f2581a) {
            return null;
        }
        if (b.f2585e == null && b.f2586f == null) {
            return null;
        }
        if (b.f2582b) {
            return m70678a(viewGroup, ahVar, b.f2583c, ahVar2, b.f2584d);
        }
        return m70673b(viewGroup, ahVar, b.f2583c, ahVar2, b.f2584d);
    }

    /* renamed from: a */
    public Animator m70678a(ViewGroup viewGroup, C0618ah ahVar, int i, C0618ah ahVar2, int i2) {
        if ((this.f2571r & 1) != 1 || ahVar2 == null) {
            return null;
        }
        if (ahVar == null) {
            View view = (View) ahVar2.f2643b.getParent();
            if (m70674b(m70769d(view, false), m70772c(view, false)).f2581a) {
                return null;
            }
        }
        return mo70676a(viewGroup, ahVar2.f2643b, ahVar, ahVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0076 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df A[RETURN] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m70673b(android.view.ViewGroup r7, android.support.transition.C0618ah r8, int r9, android.support.transition.C0618ah r10, int r11) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.transition.Visibility.m70673b(android.view.ViewGroup, android.support.transition.ah, int, android.support.transition.ah, int):android.animation.Animator");
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public boolean mo70679a(C0618ah ahVar, C0618ah ahVar2) {
        if (ahVar == null && ahVar2 == null) {
            return false;
        }
        if (ahVar != null && ahVar2 != null && ahVar2.f2642a.containsKey(f2567n) != ahVar.f2642a.containsKey(f2567n)) {
            return false;
        }
        C0595c b = m70674b(ahVar, ahVar2);
        if (b.f2581a) {
            return b.f2583c == 0 || b.f2584d == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.Visibility$a */
    /* loaded from: classes3.dex */
    public static class C0593a extends AnimatorListenerAdapter implements Transition.AbstractC0589e, C0642b.AbstractC0643a {

        /* renamed from: a */
        boolean f2575a = false;

        /* renamed from: b */
        private final View f2576b;

        /* renamed from: c */
        private final int f2577c;

        /* renamed from: d */
        private final ViewGroup f2578d;

        /* renamed from: e */
        private final boolean f2579e;

        /* renamed from: f */
        private boolean f2580f;

        @Override // android.support.transition.Transition.AbstractC0589e
        /* renamed from: a */
        public void mo70650a(@AbstractC0208af Transition transition) {
        }

        @Override // android.support.transition.Transition.AbstractC0589e
        /* renamed from: e */
        public void mo70647e(@AbstractC0208af Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        C0593a(View view, int i, boolean z) {
            this.f2576b = view;
            this.f2577c = i;
            this.f2578d = (ViewGroup) view.getParent();
            this.f2579e = z;
            m70666a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, android.support.transition.C0642b.AbstractC0643a
        public void onAnimationPause(Animator animator) {
            if (!this.f2575a) {
                C0633at.m70610a(this.f2576b, this.f2577c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, android.support.transition.C0642b.AbstractC0643a
        public void onAnimationResume(Animator animator) {
            if (!this.f2575a) {
                C0633at.m70610a(this.f2576b, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2575a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m70667a();
        }

        @Override // android.support.transition.Transition.AbstractC0589e
        /* renamed from: b */
        public void mo70631b(@AbstractC0208af Transition transition) {
            m70667a();
            transition.mo70728b(this);
        }

        @Override // android.support.transition.Transition.AbstractC0589e
        /* renamed from: c */
        public void mo70649c(@AbstractC0208af Transition transition) {
            m70666a(false);
        }

        @Override // android.support.transition.Transition.AbstractC0589e
        /* renamed from: d */
        public void mo70648d(@AbstractC0208af Transition transition) {
            m70666a(true);
        }

        /* renamed from: a */
        private void m70667a() {
            if (!this.f2575a) {
                C0633at.m70610a(this.f2576b, this.f2577c);
                ViewGroup viewGroup = this.f2578d;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m70666a(false);
        }

        /* renamed from: a */
        private void m70666a(boolean z) {
            ViewGroup viewGroup;
            if (this.f2579e && this.f2580f != z && (viewGroup = this.f2578d) != null) {
                this.f2580f = z;
                C0626an.m70621a(viewGroup, z);
            }
        }
    }
}
