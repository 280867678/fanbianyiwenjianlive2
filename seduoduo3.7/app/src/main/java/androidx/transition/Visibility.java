package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.TypedArrayUtils;
import androidx.transition.AnimatorUtils;
import androidx.transition.Transition;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class Visibility extends Transition {

    /* renamed from: K */
    public static final String[] f6182K = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: L */
    public int f6183L = 3;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class DisappearListener extends AnimatorListenerAdapter implements Transition.TransitionListener, AnimatorUtils.AnimatorPauseListenerCompat {

        /* renamed from: a */
        public final View f6187a;

        /* renamed from: b */
        public final int f6188b;

        /* renamed from: c */
        public final ViewGroup f6189c;

        /* renamed from: d */
        public final boolean f6190d;

        /* renamed from: e */
        public boolean f6191e;

        /* renamed from: f */
        public boolean f6192f = false;

        public DisappearListener(View view, int i, boolean z) {
            this.f6187a = view;
            this.f6188b = i;
            this.f6189c = (ViewGroup) view.getParent();
            this.f6190d = z;
            m36407a(true);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: a */
        public void mo7465a(@NonNull Transition transition) {
            m36407a(true);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: b */
        public void mo19290b(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: c */
        public void mo7464c(@NonNull Transition transition) {
            m36407a(false);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: d */
        public void mo7452d(@NonNull Transition transition) {
            m36408a();
            transition.mo36476b(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: e */
        public void mo19289e(@NonNull Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6192f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m36408a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.AnimatorUtils.AnimatorPauseListenerCompat
        public void onAnimationPause(Animator animator) {
            if (!this.f6192f) {
                ViewUtils.m36438a(this.f6187a, this.f6188b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.AnimatorUtils.AnimatorPauseListenerCompat
        public void onAnimationResume(Animator animator) {
            if (!this.f6192f) {
                ViewUtils.m36438a(this.f6187a, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        /* renamed from: a */
        public final void m36408a() {
            if (!this.f6192f) {
                ViewUtils.m36438a(this.f6187a, this.f6188b);
                ViewGroup viewGroup = this.f6189c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m36407a(false);
        }

        /* renamed from: a */
        public final void m36407a(boolean z) {
            ViewGroup viewGroup;
            if (this.f6190d && this.f6191e != z && (viewGroup = this.f6189c) != null) {
                this.f6191e = z;
                ViewGroupUtils.m36454b(viewGroup, z);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @SuppressLint({"UniqueConstants"})
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class VisibilityInfo {

        /* renamed from: a */
        public boolean f6193a;

        /* renamed from: b */
        public boolean f6194b;

        /* renamed from: c */
        public int f6195c;

        /* renamed from: d */
        public int f6196d;

        /* renamed from: e */
        public ViewGroup f6197e;

        /* renamed from: f */
        public ViewGroup f6198f;
    }

    public Visibility() {
    }

    /* renamed from: a */
    public Animator mo7454a(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m36410d(transitionValues);
    }

    /* renamed from: b */
    public Animator mo7453b(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    /* renamed from: b */
    public void m36413b(int i) {
        if ((i & (-4)) == 0) {
            this.f6183L = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m36410d(transitionValues);
    }

    /* renamed from: d */
    public final void m36410d(TransitionValues transitionValues) {
        transitionValues.f6135a.put("android:visibility:visibility", Integer.valueOf(transitionValues.f6136b.getVisibility()));
        transitionValues.f6135a.put("android:visibility:parent", transitionValues.f6136b.getParent());
        int[] iArr = new int[2];
        transitionValues.f6136b.getLocationOnScreen(iArr);
        transitionValues.f6135a.put("android:visibility:screenLocation", iArr);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: p */
    public String[] mo7447p() {
        return f6182K;
    }

    /* renamed from: s */
    public int m36409s() {
        return this.f6183L;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        VisibilityInfo b = m36411b(transitionValues, transitionValues2);
        if (!b.f6193a) {
            return null;
        }
        if (b.f6197e == null && b.f6198f == null) {
            return null;
        }
        if (b.f6194b) {
            return m36415a(viewGroup, transitionValues, b.f6195c, transitionValues2, b.f6196d);
        }
        return m36412b(viewGroup, transitionValues, b.f6195c, transitionValues2, b.f6196d);
    }

    @SuppressLint({"RestrictedApi"})
    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6063e);
        int b = TypedArrayUtils.m40058b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (b != 0) {
            m36413b(b);
        }
    }

    /* renamed from: b */
    public final VisibilityInfo m36411b(TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityInfo = new VisibilityInfo();
        visibilityInfo.f6193a = false;
        visibilityInfo.f6194b = false;
        if (transitionValues == null || !transitionValues.f6135a.containsKey("android:visibility:visibility")) {
            visibilityInfo.f6195c = -1;
            visibilityInfo.f6197e = null;
        } else {
            visibilityInfo.f6195c = ((Integer) transitionValues.f6135a.get("android:visibility:visibility")).intValue();
            visibilityInfo.f6197e = (ViewGroup) transitionValues.f6135a.get("android:visibility:parent");
        }
        if (transitionValues2 == null || !transitionValues2.f6135a.containsKey("android:visibility:visibility")) {
            visibilityInfo.f6196d = -1;
            visibilityInfo.f6198f = null;
        } else {
            visibilityInfo.f6196d = ((Integer) transitionValues2.f6135a.get("android:visibility:visibility")).intValue();
            visibilityInfo.f6198f = (ViewGroup) transitionValues2.f6135a.get("android:visibility:parent");
        }
        if (transitionValues == null || transitionValues2 == null) {
            if (transitionValues == null && visibilityInfo.f6196d == 0) {
                visibilityInfo.f6194b = true;
                visibilityInfo.f6193a = true;
            } else if (transitionValues2 == null && visibilityInfo.f6195c == 0) {
                visibilityInfo.f6194b = false;
                visibilityInfo.f6193a = true;
            }
        } else if (visibilityInfo.f6195c == visibilityInfo.f6196d && visibilityInfo.f6197e == visibilityInfo.f6198f) {
            return visibilityInfo;
        } else {
            int i = visibilityInfo.f6195c;
            int i2 = visibilityInfo.f6196d;
            if (i != i2) {
                if (i == 0) {
                    visibilityInfo.f6194b = false;
                    visibilityInfo.f6193a = true;
                } else if (i2 == 0) {
                    visibilityInfo.f6194b = true;
                    visibilityInfo.f6193a = true;
                }
            } else if (visibilityInfo.f6198f == null) {
                visibilityInfo.f6194b = false;
                visibilityInfo.f6193a = true;
            } else if (visibilityInfo.f6197e == null) {
                visibilityInfo.f6194b = true;
                visibilityInfo.f6193a = true;
            }
        }
        return visibilityInfo;
    }

    /* renamed from: a */
    public Animator m36415a(ViewGroup viewGroup, TransitionValues transitionValues, int i, TransitionValues transitionValues2, int i2) {
        if ((this.f6183L & 1) != 1 || transitionValues2 == null) {
            return null;
        }
        if (transitionValues == null) {
            View view = (View) transitionValues2.f6136b.getParent();
            if (m36411b(m36511b(view, false), m36508c(view, false)).f6193a) {
                return null;
            }
        }
        return mo7454a(viewGroup, transitionValues2.f6136b, transitionValues, transitionValues2);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public boolean mo36414a(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null && transitionValues2 == null) {
            return false;
        }
        if (transitionValues != null && transitionValues2 != null && transitionValues2.f6135a.containsKey("android:visibility:visibility") != transitionValues.f6135a.containsKey("android:visibility:visibility")) {
            return false;
        }
        VisibilityInfo b = m36411b(transitionValues, transitionValues2);
        if (b.f6193a) {
            return b.f6195c == 0 || b.f6196d == 0;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
        if (r9.f6105z != false) goto L41;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m36412b(final android.view.ViewGroup r10, androidx.transition.TransitionValues r11, int r12, androidx.transition.TransitionValues r13, int r14) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.m36412b(android.view.ViewGroup, androidx.transition.TransitionValues, int, androidx.transition.TransitionValues, int):android.animation.Animator");
    }
}
