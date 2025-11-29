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
    private static final String f7323b = "android:visibility:screenLocation";

    /* renamed from: p */
    public static final int f7325p = 1;

    /* renamed from: q */
    public static final int f7326q = 2;

    /* renamed from: s */
    private int f7328s = 3;

    /* renamed from: o */
    static final String f7324o = "android:visibility:visibility";

    /* renamed from: a */
    private static final String f7322a = "android:visibility:parent";

    /* renamed from: r */
    private static final String[] f7327r = {f7324o, f7322a};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* renamed from: a */
    public Animator mo31553a(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        return null;
    }

    /* renamed from: b */
    public Animator mo31550b(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Visibility$b */
    /* loaded from: classes.dex */
    public static class C1008b {

        /* renamed from: a */
        boolean f7338a;

        /* renamed from: b */
        boolean f7339b;

        /* renamed from: c */
        int f7340c;

        /* renamed from: d */
        int f7341d;

        /* renamed from: e */
        ViewGroup f7342e;

        /* renamed from: f */
        ViewGroup f7343f;

        C1008b() {
        }
    }

    public Visibility() {
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f7448e);
        int a = TypedArrayUtils.m35794a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (a != 0) {
            m31546d(a);
        }
    }

    /* renamed from: d */
    public void m31546d(int i) {
        if ((i & (-4)) == 0) {
            this.f7328s = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    /* renamed from: c */
    public int m31547c() {
        return this.f7328s;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public String[] mo31554a() {
        return f7327r;
    }

    /* renamed from: e */
    private void m31544e(TransitionValues xVar) {
        xVar.f7499a.put(f7324o, Integer.valueOf(xVar.f7500b.getVisibility()));
        xVar.f7499a.put(f7322a, xVar.f7500b.getParent());
        int[] iArr = new int[2];
        xVar.f7500b.getLocationOnScreen(iArr);
        xVar.f7499a.put(f7323b, iArr);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        m31544e(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        m31544e(xVar);
    }

    /* renamed from: d */
    public boolean m31545d(TransitionValues xVar) {
        if (xVar == null) {
            return false;
        }
        return ((Integer) xVar.f7499a.get(f7324o)).intValue() == 0 && ((View) xVar.f7499a.get(f7322a)) != null;
    }

    /* renamed from: b */
    private C1008b m31548b(TransitionValues xVar, TransitionValues xVar2) {
        C1008b bVar = new C1008b();
        bVar.f7338a = false;
        bVar.f7339b = false;
        if (xVar == null || !xVar.f7499a.containsKey(f7324o)) {
            bVar.f7340c = -1;
            bVar.f7342e = null;
        } else {
            bVar.f7340c = ((Integer) xVar.f7499a.get(f7324o)).intValue();
            bVar.f7342e = (ViewGroup) xVar.f7499a.get(f7322a);
        }
        if (xVar2 == null || !xVar2.f7499a.containsKey(f7324o)) {
            bVar.f7341d = -1;
            bVar.f7343f = null;
        } else {
            bVar.f7341d = ((Integer) xVar2.f7499a.get(f7324o)).intValue();
            bVar.f7343f = (ViewGroup) xVar2.f7499a.get(f7322a);
        }
        if (xVar == null || xVar2 == null) {
            if (xVar == null && bVar.f7341d == 0) {
                bVar.f7339b = true;
                bVar.f7338a = true;
            } else if (xVar2 == null && bVar.f7340c == 0) {
                bVar.f7339b = false;
                bVar.f7338a = true;
            }
        } else if (bVar.f7340c == bVar.f7341d && bVar.f7342e == bVar.f7343f) {
            return bVar;
        } else {
            if (bVar.f7340c != bVar.f7341d) {
                if (bVar.f7340c == 0) {
                    bVar.f7339b = false;
                    bVar.f7338a = true;
                } else if (bVar.f7341d == 0) {
                    bVar.f7339b = true;
                    bVar.f7338a = true;
                }
            } else if (bVar.f7343f == null) {
                bVar.f7339b = false;
                bVar.f7338a = true;
            } else if (bVar.f7342e == null) {
                bVar.f7339b = true;
                bVar.f7338a = true;
            }
        }
        return bVar;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo14641a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        C1008b b = m31548b(xVar, xVar2);
        if (!b.f7338a) {
            return null;
        }
        if (b.f7342e == null && b.f7343f == null) {
            return null;
        }
        if (b.f7339b) {
            return m31552a(viewGroup, xVar, b.f7340c, xVar2, b.f7341d);
        }
        return m31549b(viewGroup, xVar, b.f7340c, xVar2, b.f7341d);
    }

    /* renamed from: a */
    public Animator m31552a(ViewGroup viewGroup, TransitionValues xVar, int i, TransitionValues xVar2, int i2) {
        if ((this.f7328s & 1) != 1 || xVar2 == null) {
            return null;
        }
        if (xVar == null) {
            View view = (View) xVar2.f7500b.getParent();
            if (m31548b(m31625d(view, false), m31628c(view, false)).f7338a) {
                return null;
            }
        }
        return mo31553a(viewGroup, xVar2.f7500b, xVar, xVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1 A[RETURN] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m31549b(android.view.ViewGroup r7, androidx.transition.TransitionValues r8, int r9, androidx.transition.TransitionValues r10, int r11) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.m31549b(android.view.ViewGroup, androidx.transition.x, int, androidx.transition.x, int):android.animation.Animator");
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public boolean mo31551a(TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null && xVar2 == null) {
            return false;
        }
        if (xVar != null && xVar2 != null && xVar2.f7499a.containsKey(f7324o) != xVar.f7499a.containsKey(f7324o)) {
            return false;
        }
        C1008b b = m31548b(xVar, xVar2);
        if (b.f7338a) {
            return b.f7340c == 0 || b.f7341d == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Visibility$a */
    /* loaded from: classes.dex */
    public static class C1007a extends AnimatorListenerAdapter implements Transition.AbstractC1003d, AnimatorUtils.AbstractC1009a {

        /* renamed from: a */
        boolean f7332a = false;

        /* renamed from: b */
        private final View f7333b;

        /* renamed from: c */
        private final int f7334c;

        /* renamed from: d */
        private final ViewGroup f7335d;

        /* renamed from: e */
        private final boolean f7336e;

        /* renamed from: f */
        private boolean f7337f;

        @Override // androidx.transition.Transition.AbstractC1003d
        /* renamed from: a */
        public void mo31414a(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.AbstractC1003d
        /* renamed from: e */
        public void mo31411e(@NonNull Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        C1007a(View view, int i, boolean z) {
            this.f7333b = view;
            this.f7334c = i;
            this.f7335d = (ViewGroup) view.getParent();
            this.f7336e = z;
            m31542a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.AnimatorUtils.AbstractC1009a
        public void onAnimationPause(Animator animator) {
            if (!this.f7332a) {
                C1014aj.m31510a(this.f7333b, this.f7334c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.AnimatorUtils.AbstractC1009a
        public void onAnimationResume(Animator animator) {
            if (!this.f7332a) {
                C1014aj.m31510a(this.f7333b, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7332a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m31543a();
        }

        @Override // androidx.transition.Transition.AbstractC1003d
        /* renamed from: b */
        public void mo10581b(@NonNull Transition transition) {
            m31543a();
            transition.mo31585b(this);
        }

        @Override // androidx.transition.Transition.AbstractC1003d
        /* renamed from: c */
        public void mo31413c(@NonNull Transition transition) {
            m31542a(false);
        }

        @Override // androidx.transition.Transition.AbstractC1003d
        /* renamed from: d */
        public void mo31412d(@NonNull Transition transition) {
            m31542a(true);
        }

        /* renamed from: a */
        private void m31543a() {
            if (!this.f7332a) {
                C1014aj.m31510a(this.f7333b, this.f7334c);
                ViewGroup viewGroup = this.f7335d;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m31542a(false);
        }

        /* renamed from: a */
        private void m31542a(boolean z) {
            ViewGroup viewGroup;
            if (this.f7336e && this.f7337f != z && (viewGroup = this.f7335d) != null) {
                this.f7337f = z;
                C1010ad.m31534a(viewGroup, z);
            }
        }
    }
}
