package android.support.p014d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.support.p014d.AnimatorUtils;
import android.support.p014d.Transition;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.d.ai */
/* loaded from: classes.dex */
public abstract class Visibility extends Transition {

    /* renamed from: h */
    private static final String[] f661h = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: i */
    private int f662i = 3;

    /* renamed from: a */
    public Animator mo25755a(ViewGroup viewGroup, View view, TransitionValues sVar, TransitionValues sVar2) {
        return null;
    }

    /* renamed from: b */
    public Animator mo25754b(ViewGroup viewGroup, View view, TransitionValues sVar, TransitionValues sVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Visibility.java */
    /* renamed from: android.support.d.ai$b */
    /* loaded from: classes.dex */
    public static class C0070b {

        /* renamed from: a */
        boolean f672a;

        /* renamed from: b */
        boolean f673b;

        /* renamed from: c */
        int f674c;

        /* renamed from: d */
        int f675d;

        /* renamed from: e */
        ViewGroup f676e;

        /* renamed from: f */
        ViewGroup f677f;

        C0070b() {
        }
    }

    /* renamed from: a */
    public void m25782a(int i) {
        if ((i & (-4)) == 0) {
            this.f662i = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public String[] mo25744a() {
        return f661h;
    }

    /* renamed from: d */
    private void m25778d(TransitionValues sVar) {
        sVar.f806a.put("android:visibility:visibility", Integer.valueOf(sVar.f807b.getVisibility()));
        sVar.f806a.put("android:visibility:parent", sVar.f807b.getParent());
        int[] iArr = new int[2];
        sVar.f807b.getLocationOnScreen(iArr);
        sVar.f806a.put("android:visibility:screenLocation", iArr);
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public void mo25691a(TransitionValues sVar) {
        m25778d(sVar);
    }

    @Override // android.support.p014d.Transition
    /* renamed from: b */
    public void mo25684b(TransitionValues sVar) {
        m25778d(sVar);
    }

    /* renamed from: b */
    private C0070b m25780b(TransitionValues sVar, TransitionValues sVar2) {
        C0070b bVar = new C0070b();
        bVar.f672a = false;
        bVar.f673b = false;
        if (sVar == null || !sVar.f806a.containsKey("android:visibility:visibility")) {
            bVar.f674c = -1;
            bVar.f676e = null;
        } else {
            bVar.f674c = ((Integer) sVar.f806a.get("android:visibility:visibility")).intValue();
            bVar.f676e = (ViewGroup) sVar.f806a.get("android:visibility:parent");
        }
        if (sVar2 == null || !sVar2.f806a.containsKey("android:visibility:visibility")) {
            bVar.f675d = -1;
            bVar.f677f = null;
        } else {
            bVar.f675d = ((Integer) sVar2.f806a.get("android:visibility:visibility")).intValue();
            bVar.f677f = (ViewGroup) sVar2.f806a.get("android:visibility:parent");
        }
        if (sVar == null || sVar2 == null) {
            if (sVar == null && bVar.f675d == 0) {
                bVar.f673b = true;
                bVar.f672a = true;
            } else if (sVar2 == null && bVar.f674c == 0) {
                bVar.f673b = false;
                bVar.f672a = true;
            }
        } else if (bVar.f674c == bVar.f675d && bVar.f676e == bVar.f677f) {
            return bVar;
        } else {
            if (bVar.f674c != bVar.f675d) {
                if (bVar.f674c == 0) {
                    bVar.f673b = false;
                    bVar.f672a = true;
                } else if (bVar.f675d == 0) {
                    bVar.f673b = true;
                    bVar.f672a = true;
                }
            } else if (bVar.f677f == null) {
                bVar.f673b = false;
                bVar.f672a = true;
            } else if (bVar.f676e == null) {
                bVar.f673b = true;
                bVar.f672a = true;
            }
        }
        return bVar;
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public Animator mo25730a(ViewGroup viewGroup, TransitionValues sVar, TransitionValues sVar2) {
        C0070b b = m25780b(sVar, sVar2);
        if (!b.f672a) {
            return null;
        }
        if (b.f676e == null && b.f677f == null) {
            return null;
        }
        if (b.f673b) {
            return m25781a(viewGroup, sVar, b.f674c, sVar2, b.f675d);
        }
        return m25779b(viewGroup, sVar, b.f674c, sVar2, b.f675d);
    }

    /* renamed from: a */
    public Animator m25781a(ViewGroup viewGroup, TransitionValues sVar, int i, TransitionValues sVar2, int i2) {
        if ((this.f662i & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f807b.getParent();
            if (m25780b(m25725b(view, false), m25732a(view, false)).f672a) {
                return null;
            }
        }
        return mo25755a(viewGroup, sVar2.f807b, sVar, sVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1 A[RETURN] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m25779b(android.view.ViewGroup r7, android.support.p014d.TransitionValues r8, int r9, android.support.p014d.TransitionValues r10, int r11) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p014d.Visibility.m25779b(android.view.ViewGroup, android.support.d.s, int, android.support.d.s, int):android.animation.Animator");
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public boolean mo25741a(TransitionValues sVar, TransitionValues sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f806a.containsKey("android:visibility:visibility") != sVar.f806a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C0070b b = m25780b(sVar, sVar2);
        if (b.f672a) {
            return b.f674c == 0 || b.f675d == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Visibility.java */
    /* renamed from: android.support.d.ai$a */
    /* loaded from: classes.dex */
    public static class C0069a extends AnimatorListenerAdapter implements AnimatorUtils.AbstractC0064a, Transition.AbstractC0095c {

        /* renamed from: a */
        boolean f666a = false;

        /* renamed from: b */
        private final View f667b;

        /* renamed from: c */
        private final int f668c;

        /* renamed from: d */
        private final ViewGroup f669d;

        /* renamed from: e */
        private final boolean f670e;

        /* renamed from: f */
        private boolean f671f;

        @Override // android.support.p014d.Transition.AbstractC0095c
        /* renamed from: d */
        public void mo25667d(Transition mVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        C0069a(View view, int i, boolean z) {
            this.f667b = view;
            this.f668c = i;
            this.f669d = (ViewGroup) view.getParent();
            this.f670e = z;
            m25776a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, android.support.p014d.AnimatorUtils.AbstractC0064a
        public void onAnimationPause(Animator animator) {
            if (!this.f666a) {
                ViewUtils.m25806a(this.f667b, this.f668c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, android.support.p014d.AnimatorUtils.AbstractC0064a
        public void onAnimationResume(Animator animator) {
            if (!this.f666a) {
                ViewUtils.m25806a(this.f667b, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f666a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m25777a();
        }

        @Override // android.support.p014d.Transition.AbstractC0095c
        /* renamed from: a */
        public void mo25668a(Transition mVar) {
            m25777a();
            mVar.mo25685b(this);
        }

        @Override // android.support.p014d.Transition.AbstractC0095c
        /* renamed from: b */
        public void mo25709b(Transition mVar) {
            m25776a(false);
        }

        @Override // android.support.p014d.Transition.AbstractC0095c
        /* renamed from: c */
        public void mo25708c(Transition mVar) {
            m25776a(true);
        }

        /* renamed from: a */
        private void m25777a() {
            if (!this.f666a) {
                ViewUtils.m25806a(this.f667b, this.f668c);
                ViewGroup viewGroup = this.f669d;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m25776a(false);
        }

        /* renamed from: a */
        private void m25776a(boolean z) {
            ViewGroup viewGroup;
            if (this.f670e && this.f671f != z && (viewGroup = this.f669d) != null) {
                this.f671f = z;
                ViewGroupUtils.m25657a(viewGroup, z);
            }
        }
    }
}
