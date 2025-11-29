package tencent.p459o1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import tencent.p459o1.AbstractC3628h;

/* renamed from: tencent.o1.a0 */
/* loaded from: classes.dex */
public abstract class Visibility extends AbstractC3628h {

    /* renamed from: y */
    public static final String[] f15306y = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: x */
    public int f15307x = 3;

    /* compiled from: Visibility.java */
    /* renamed from: tencent.o1.a0$a */
    /* loaded from: classes.dex */
    public static class C3611a extends AnimatorListenerAdapter implements AbstractC3628h.AbstractC3632d {

        /* renamed from: a */
        public final View f15308a;

        /* renamed from: b */
        public final int f15309b;

        /* renamed from: c */
        public final ViewGroup f15310c;

        /* renamed from: d */
        public final boolean f15311d;

        /* renamed from: e */
        public boolean f15312e;

        /* renamed from: f */
        public boolean f15313f = false;

        public C3611a(View view, int i, boolean z) {
            this.f15308a = view;
            this.f15309b = i;
            this.f15310c = (ViewGroup) view.getParent();
            this.f15311d = z;
            m6496g(true);
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: a */
        public void mo6449a(AbstractC3628h hVar) {
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: b */
        public void mo6476b(AbstractC3628h hVar) {
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: c */
        public void mo6437c(AbstractC3628h hVar) {
            m6496g(false);
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: d */
        public void mo6436d(AbstractC3628h hVar) {
            m6496g(true);
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: e */
        public void mo6435e(AbstractC3628h hVar) {
            m6497f();
            hVar.mo6454v(this);
        }

        /* renamed from: f */
        public final void m6497f() {
            if (!this.f15313f) {
                C3640s.f15405a.mo6440f(this.f15308a, this.f15309b);
                ViewGroup viewGroup = this.f15310c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m6496g(false);
        }

        /* renamed from: g */
        public final void m6496g(boolean z) {
            ViewGroup viewGroup;
            if (this.f15311d && this.f15312e != z && (viewGroup = this.f15310c) != null) {
                this.f15312e = z;
                C3639r.m6448a(viewGroup, z);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15313f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m6497f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f15313f) {
                C3640s.f15405a.mo6440f(this.f15308a, this.f15309b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f15313f) {
                C3640s.f15405a.mo6440f(this.f15308a, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: Visibility.java */
    /* renamed from: tencent.o1.a0$b */
    /* loaded from: classes.dex */
    public static class C3612b {

        /* renamed from: a */
        public boolean f15314a;

        /* renamed from: b */
        public boolean f15315b;

        /* renamed from: c */
        public int f15316c;

        /* renamed from: d */
        public int f15317d;

        /* renamed from: e */
        public ViewGroup f15318e;

        /* renamed from: f */
        public ViewGroup f15319f;
    }

    /* renamed from: H */
    public final void m6499H(TransitionValues pVar) {
        pVar.f15397a.put("android:visibility:visibility", Integer.valueOf(pVar.f15398b.getVisibility()));
        pVar.f15397a.put("android:visibility:parent", pVar.f15398b.getParent());
        int[] iArr = new int[2];
        pVar.f15398b.getLocationOnScreen(iArr);
        pVar.f15397a.put("android:visibility:screenLocation", iArr);
    }

    /* renamed from: I */
    public final C3612b m6498I(TransitionValues pVar, TransitionValues pVar2) {
        C3612b bVar = new C3612b();
        bVar.f15314a = false;
        bVar.f15315b = false;
        if (pVar == null || !pVar.f15397a.containsKey("android:visibility:visibility")) {
            bVar.f15316c = -1;
            bVar.f15318e = null;
        } else {
            bVar.f15316c = ((Integer) pVar.f15397a.get("android:visibility:visibility")).intValue();
            bVar.f15318e = (ViewGroup) pVar.f15397a.get("android:visibility:parent");
        }
        if (pVar2 == null || !pVar2.f15397a.containsKey("android:visibility:visibility")) {
            bVar.f15317d = -1;
            bVar.f15319f = null;
        } else {
            bVar.f15317d = ((Integer) pVar2.f15397a.get("android:visibility:visibility")).intValue();
            bVar.f15319f = (ViewGroup) pVar2.f15397a.get("android:visibility:parent");
        }
        if (pVar != null && pVar2 != null) {
            int i = bVar.f15316c;
            int i2 = bVar.f15317d;
            if (i == i2 && bVar.f15318e == bVar.f15319f) {
                return bVar;
            }
            if (i != i2) {
                if (i == 0) {
                    bVar.f15315b = false;
                    bVar.f15314a = true;
                } else if (i2 == 0) {
                    bVar.f15315b = true;
                    bVar.f15314a = true;
                }
            } else if (bVar.f15319f == null) {
                bVar.f15315b = false;
                bVar.f15314a = true;
            } else if (bVar.f15318e == null) {
                bVar.f15315b = true;
                bVar.f15314a = true;
            }
        } else if (pVar == null && bVar.f15317d == 0) {
            bVar.f15315b = true;
            bVar.f15314a = true;
        } else if (pVar2 == null && bVar.f15316c == 0) {
            bVar.f15315b = false;
            bVar.f15314a = true;
        }
        return bVar;
    }

    /* renamed from: J */
    public abstract Animator mo6494J(ViewGroup viewGroup, View view, TransitionValues pVar, TransitionValues pVar2);

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: d */
    public void mo6460d(TransitionValues pVar) {
        m6499H(pVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
        if (m6498I(m6484n(r1, false), m6481q(r1, false)).f15314a != false) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01eb  */
    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator mo6486k(android.view.ViewGroup r22, tencent.p459o1.TransitionValues r23, tencent.p459o1.TransitionValues r24) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p459o1.Visibility.mo6486k(android.view.ViewGroup, tencent.o1.p, tencent.o1.p):android.animation.Animator");
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: p */
    public String[] mo6482p() {
        return f15306y;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: r */
    public boolean mo6480r(TransitionValues pVar, TransitionValues pVar2) {
        if (pVar == null && pVar2 == null) {
            return false;
        }
        if (pVar != null && pVar2 != null && pVar2.f15397a.containsKey("android:visibility:visibility") != pVar.f15397a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C3612b I = m6498I(pVar, pVar2);
        if (I.f15314a) {
            return I.f15316c == 0 || I.f15317d == 0;
        }
        return false;
    }
}
