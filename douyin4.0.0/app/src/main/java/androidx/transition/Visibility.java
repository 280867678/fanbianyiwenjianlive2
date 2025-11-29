package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.TypedArrayUtils;
import androidx.transition.AnimatorUtils;
import androidx.transition.Transition;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class Visibility extends Transition {

    /* renamed from: b */
    private static final String f8709b = "android:visibility:screenLocation";

    /* renamed from: p */
    public static final int f8711p = 1;

    /* renamed from: q */
    public static final int f8712q = 2;

    /* renamed from: s */
    private int f8714s = 3;

    /* renamed from: o */
    static final String f8710o = "android:visibility:visibility";

    /* renamed from: a */
    private static final String f8708a = "android:visibility:parent";

    /* renamed from: r */
    private static final String[] f8713r = {f8710o, f8708a};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* renamed from: a */
    public Animator mo35539a(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        return null;
    }

    /* renamed from: b */
    public Animator mo35536b(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Visibility$b */
    /* loaded from: classes.dex */
    public static class C1169b {

        /* renamed from: a */
        boolean f8724a;

        /* renamed from: b */
        boolean f8725b;

        /* renamed from: c */
        int f8726c;

        /* renamed from: d */
        int f8727d;

        /* renamed from: e */
        ViewGroup f8728e;

        /* renamed from: f */
        ViewGroup f8729f;

        C1169b() {
        }
    }

    public Visibility() {
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8834e);
        int a = TypedArrayUtils.m39584a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (a != 0) {
            m35532d(a);
        }
    }

    /* renamed from: d */
    public void m35532d(int i) {
        if ((i & (-4)) == 0) {
            this.f8714s = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    /* renamed from: c */
    public int m35533c() {
        return this.f8714s;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public String[] mo35540a() {
        return f8713r;
    }

    /* renamed from: e */
    private void m35530e(TransitionValues xVar) {
        xVar.f8885a.put(f8710o, Integer.valueOf(xVar.f8886b.getVisibility()));
        xVar.f8885a.put(f8708a, xVar.f8886b.getParent());
        int[] iArr = new int[2];
        xVar.f8886b.getLocationOnScreen(iArr);
        xVar.f8885a.put(f8709b, iArr);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        m35530e(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(@NonNull TransitionValues xVar) {
        m35530e(xVar);
    }

    /* renamed from: d */
    public boolean m35531d(TransitionValues xVar) {
        if (xVar == null) {
            return false;
        }
        return ((Integer) xVar.f8885a.get(f8710o)).intValue() == 0 && ((View) xVar.f8885a.get(f8708a)) != null;
    }

    /* renamed from: b */
    private C1169b m35534b(TransitionValues xVar, TransitionValues xVar2) {
        C1169b bVar = new C1169b();
        bVar.f8724a = false;
        bVar.f8725b = false;
        if (xVar == null || !xVar.f8885a.containsKey(f8710o)) {
            bVar.f8726c = -1;
            bVar.f8728e = null;
        } else {
            bVar.f8726c = ((Integer) xVar.f8885a.get(f8710o)).intValue();
            bVar.f8728e = (ViewGroup) xVar.f8885a.get(f8708a);
        }
        if (xVar2 == null || !xVar2.f8885a.containsKey(f8710o)) {
            bVar.f8727d = -1;
            bVar.f8729f = null;
        } else {
            bVar.f8727d = ((Integer) xVar2.f8885a.get(f8710o)).intValue();
            bVar.f8729f = (ViewGroup) xVar2.f8885a.get(f8708a);
        }
        if (xVar == null || xVar2 == null) {
            if (xVar == null && bVar.f8727d == 0) {
                bVar.f8725b = true;
                bVar.f8724a = true;
            } else if (xVar2 == null && bVar.f8726c == 0) {
                bVar.f8725b = false;
                bVar.f8724a = true;
            }
        } else if (bVar.f8726c == bVar.f8727d && bVar.f8728e == bVar.f8729f) {
            return bVar;
        } else {
            if (bVar.f8726c != bVar.f8727d) {
                if (bVar.f8726c == 0) {
                    bVar.f8725b = false;
                    bVar.f8724a = true;
                } else if (bVar.f8727d == 0) {
                    bVar.f8725b = true;
                    bVar.f8724a = true;
                }
            } else if (bVar.f8729f == null) {
                bVar.f8725b = false;
                bVar.f8724a = true;
            } else if (bVar.f8728e == null) {
                bVar.f8725b = true;
                bVar.f8724a = true;
            }
        }
        return bVar;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo17226a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        C1169b b = m35534b(xVar, xVar2);
        if (!b.f8724a) {
            return null;
        }
        if (b.f8728e == null && b.f8729f == null) {
            return null;
        }
        if (b.f8725b) {
            return m35538a(viewGroup, xVar, b.f8726c, xVar2, b.f8727d);
        }
        return m35535b(viewGroup, xVar, b.f8726c, xVar2, b.f8727d);
    }

    /* renamed from: a */
    public Animator m35538a(ViewGroup viewGroup, TransitionValues xVar, int i, TransitionValues xVar2, int i2) {
        if ((this.f8714s & 1) != 1 || xVar2 == null) {
            return null;
        }
        if (xVar == null) {
            View view = (View) xVar2.f8886b.getParent();
            if (m35534b(m35611d(view, false), m35614c(view, false)).f8724a) {
                return null;
            }
        }
        return mo35539a(viewGroup, xVar2.f8886b, xVar, xVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1 A[RETURN] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m35535b(android.view.ViewGroup r7, androidx.transition.TransitionValues r8, int r9, androidx.transition.TransitionValues r10, int r11) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.m35535b(android.view.ViewGroup, androidx.transition.x, int, androidx.transition.x, int):android.animation.Animator");
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public boolean mo35537a(TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null && xVar2 == null) {
            return false;
        }
        if (xVar != null && xVar2 != null && xVar2.f8885a.containsKey(f8710o) != xVar.f8885a.containsKey(f8710o)) {
            return false;
        }
        C1169b b = m35534b(xVar, xVar2);
        if (b.f8724a) {
            return b.f8726c == 0 || b.f8727d == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Visibility$a */
    /* loaded from: classes.dex */
    public static class C1168a extends AnimatorListenerAdapter implements Transition.AbstractC1164d, AnimatorUtils.AbstractC1170a {

        /* renamed from: a */
        boolean f8718a = false;

        /* renamed from: b */
        private final View f8719b;

        /* renamed from: c */
        private final int f8720c;

        /* renamed from: d */
        private final ViewGroup f8721d;

        /* renamed from: e */
        private final boolean f8722e;

        /* renamed from: f */
        private boolean f8723f;

        @Override // androidx.transition.Transition.AbstractC1164d
        /* renamed from: a */
        public void mo35400a(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.AbstractC1164d
        /* renamed from: e */
        public void mo35397e(@NonNull Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        C1168a(View view, int i, boolean z) {
            this.f8719b = view;
            this.f8720c = i;
            this.f8721d = (ViewGroup) view.getParent();
            this.f8722e = z;
            m35528a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.AnimatorUtils.AbstractC1170a
        public void onAnimationPause(Animator animator) {
            if (!this.f8718a) {
                C1175aj.m35496a(this.f8719b, this.f8720c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.AnimatorUtils.AbstractC1170a
        public void onAnimationResume(Animator animator) {
            if (!this.f8718a) {
                C1175aj.m35496a(this.f8719b, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8718a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m35529a();
        }

        @Override // androidx.transition.Transition.AbstractC1164d
        /* renamed from: b */
        public void mo6274b(@NonNull Transition transition) {
            m35529a();
            transition.mo35571b(this);
        }

        @Override // androidx.transition.Transition.AbstractC1164d
        /* renamed from: c */
        public void mo35399c(@NonNull Transition transition) {
            m35528a(false);
        }

        @Override // androidx.transition.Transition.AbstractC1164d
        /* renamed from: d */
        public void mo35398d(@NonNull Transition transition) {
            m35528a(true);
        }

        /* renamed from: a */
        private void m35529a() {
            if (!this.f8718a) {
                C1175aj.m35496a(this.f8719b, this.f8720c);
                ViewGroup viewGroup = this.f8721d;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m35528a(false);
        }

        /* renamed from: a */
        private void m35528a(boolean z) {
            ViewGroup viewGroup;
            if (this.f8722e && this.f8723f != z && (viewGroup = this.f8721d) != null) {
                this.f8723f = z;
                C1171ad.m35520a(viewGroup, z);
            }
        }
    }
}
