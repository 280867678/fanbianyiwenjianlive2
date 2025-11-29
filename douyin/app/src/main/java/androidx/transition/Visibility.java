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
import androidx.core.content.res.g;
import androidx.transition.Transition;
import androidx.transition.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class Visibility extends Transition {
    private static final String n1 = "android:visibility:screenLocation";
    public static final int o1 = 1;
    public static final int p1 = 2;
    private int k1 = 3;
    static final String l1 = "android:visibility:visibility";
    private static final String m1 = "android:visibility:parent";
    private static final String[] q1 = {l1, m1};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        final /* synthetic */ b0 o0;
        final /* synthetic */ View p0;

        a(b0 b0Var, View view) {
            this.o0 = b0Var;
            this.p0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.o0.b(this.p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        boolean f1982a;

        /* renamed from: b  reason: collision with root package name */
        boolean f1983b;

        /* renamed from: c  reason: collision with root package name */
        int f1984c;

        /* renamed from: d  reason: collision with root package name */
        int f1985d;
        ViewGroup e;
        ViewGroup f;

        c() {
        }
    }

    public Visibility() {
    }

    private c b(w wVar, w wVar2) {
        c cVar = new c();
        cVar.f1982a = false;
        cVar.f1983b = false;
        if (wVar == null || !wVar.f2069a.containsKey(l1)) {
            cVar.f1984c = -1;
            cVar.e = null;
        } else {
            cVar.f1984c = ((Integer) wVar.f2069a.get(l1)).intValue();
            cVar.e = (ViewGroup) wVar.f2069a.get(m1);
        }
        if (wVar2 == null || !wVar2.f2069a.containsKey(l1)) {
            cVar.f1985d = -1;
            cVar.f = null;
        } else {
            cVar.f1985d = ((Integer) wVar2.f2069a.get(l1)).intValue();
            cVar.f = (ViewGroup) wVar2.f2069a.get(m1);
        }
        if (wVar == null || wVar2 == null) {
            if (wVar == null && cVar.f1985d == 0) {
                cVar.f1983b = true;
                cVar.f1982a = true;
            } else if (wVar2 == null && cVar.f1984c == 0) {
                cVar.f1983b = false;
                cVar.f1982a = true;
            }
        } else if (cVar.f1984c == cVar.f1985d && cVar.e == cVar.f) {
            return cVar;
        } else {
            int i = cVar.f1984c;
            int i2 = cVar.f1985d;
            if (i != i2) {
                if (i == 0) {
                    cVar.f1983b = false;
                    cVar.f1982a = true;
                } else if (i2 == 0) {
                    cVar.f1983b = true;
                    cVar.f1982a = true;
                }
            } else if (cVar.f == null) {
                cVar.f1983b = false;
                cVar.f1982a = true;
            } else if (cVar.e == null) {
                cVar.f1983b = true;
                cVar.f1982a = true;
            }
        }
        return cVar;
    }

    private void e(w wVar) {
        wVar.f2069a.put(l1, Integer.valueOf(wVar.f2070b.getVisibility()));
        wVar.f2069a.put(m1, wVar.f2070b.getParent());
        int[] iArr = new int[2];
        wVar.f2070b.getLocationOnScreen(iArr);
        wVar.f2069a.put(n1, iArr);
    }

    public Animator a(ViewGroup viewGroup, View view, w wVar, w wVar2) {
        return null;
    }

    @Override // androidx.transition.Transition
    public void a(@NonNull w wVar) {
        e(wVar);
    }

    public Animator b(ViewGroup viewGroup, View view, w wVar, w wVar2) {
        return null;
    }

    public void c(int i) {
        if ((i & (-4)) == 0) {
            this.k1 = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    public boolean d(w wVar) {
        if (wVar == null) {
            return false;
        }
        return ((Integer) wVar.f2069a.get(l1)).intValue() == 0 && ((View) wVar.f2069a.get(m1)) != null;
    }

    @Override // androidx.transition.Transition
    @Nullable
    public String[] p() {
        return q1;
    }

    public int s() {
        return this.k1;
    }

    @Override // androidx.transition.Transition
    @Nullable
    public Animator a(@NonNull ViewGroup viewGroup, @Nullable w wVar, @Nullable w wVar2) {
        c b2 = b(wVar, wVar2);
        if (!b2.f1982a) {
            return null;
        }
        if (b2.e == null && b2.f == null) {
            return null;
        }
        if (b2.f1983b) {
            return a(viewGroup, wVar, b2.f1984c, wVar2, b2.f1985d);
        }
        return b(viewGroup, wVar, b2.f1984c, wVar2, b2.f1985d);
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.e);
        int b2 = g.b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (b2 != 0) {
            c(b2);
        }
    }

    @Override // androidx.transition.Transition
    public void c(@NonNull w wVar) {
        e(wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter implements Transition.g, a.AbstractC0058a {
        private final View o0;
        private final int p0;
        private final ViewGroup q0;
        private final boolean r0;
        private boolean s0;
        boolean t0 = false;

        b(View view, int i, boolean z) {
            this.o0 = view;
            this.p0 = i;
            this.q0 = (ViewGroup) view.getParent();
            this.r0 = z;
            a(true);
        }

        private void a() {
            if (!this.t0) {
                i0.a(this.o0, this.p0);
                ViewGroup viewGroup = this.q0;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            a(false);
        }

        @Override // androidx.transition.Transition.g
        public void a(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void b(@NonNull Transition transition) {
            a(false);
        }

        @Override // androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            a();
            transition.b(this);
        }

        @Override // androidx.transition.Transition.g
        public void d(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void e(@NonNull Transition transition) {
            a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.t0 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.AbstractC0058a
        public void onAnimationPause(Animator animator) {
            if (!this.t0) {
                i0.a(this.o0, this.p0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.AbstractC0058a
        public void onAnimationResume(Animator animator) {
            if (!this.t0) {
                i0.a(this.o0, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        private void a(boolean z) {
            ViewGroup viewGroup;
            if (this.r0 && this.s0 != z && (viewGroup = this.q0) != null) {
                this.s0 = z;
                c0.a(viewGroup, z);
            }
        }
    }

    public Animator a(ViewGroup viewGroup, w wVar, int i, w wVar2, int i2) {
        if ((this.k1 & 1) != 1 || wVar2 == null) {
            return null;
        }
        if (wVar == null) {
            View view = (View) wVar2.f2070b.getParent();
            if (b(c(view, false), d(view, false)).f1982a) {
                return null;
            }
        }
        return a(viewGroup, wVar2.f2070b, wVar, wVar2);
    }

    @Override // androidx.transition.Transition
    public boolean a(w wVar, w wVar2) {
        if (wVar == null && wVar2 == null) {
            return false;
        }
        if (wVar != null && wVar2 != null && wVar2.f2069a.containsKey(l1) != wVar.f2069a.containsKey(l1)) {
            return false;
        }
        c b2 = b(wVar, wVar2);
        if (b2.f1982a) {
            return b2.f1984c == 0 || b2.f1985d == 0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0087 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator b(android.view.ViewGroup r7, androidx.transition.w r8, int r9, androidx.transition.w r10, int r11) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.b(android.view.ViewGroup, androidx.transition.w, int, androidx.transition.w, int):android.animation.Animator");
    }
}
