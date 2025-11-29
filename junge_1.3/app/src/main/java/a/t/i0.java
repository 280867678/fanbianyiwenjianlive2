package a.t;

import a.t.j;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class i0 extends j {
    public static final String[] z = {"android:visibility:visibility", "android:visibility:parent"};
    public int y = 3;

    /* loaded from: classes.dex */
    public static class a extends AnimatorListenerAdapter implements j.d, a.t.a {

        /* renamed from: a  reason: collision with root package name */
        public final View f1413a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1414b;

        /* renamed from: c  reason: collision with root package name */
        public final ViewGroup f1415c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f1416d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f1417e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f1418f = false;

        public a(View view, int i, boolean z) {
            this.f1413a = view;
            this.f1414b = i;
            this.f1415c = (ViewGroup) view.getParent();
            this.f1416d = z;
            g(true);
        }

        @Override // a.t.j.d
        public void a(j jVar) {
            g(false);
        }

        @Override // a.t.j.d
        public void b(j jVar) {
            g(true);
        }

        @Override // a.t.j.d
        public void c(j jVar) {
        }

        @Override // a.t.j.d
        public void d(j jVar) {
        }

        @Override // a.t.j.d
        public void e(j jVar) {
            f();
            jVar.v(this);
        }

        public final void f() {
            if (!this.f1418f) {
                a0.f1371a.f(this.f1413a, this.f1414b);
                ViewGroup viewGroup = this.f1415c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        public final void g(boolean z) {
            ViewGroup viewGroup;
            if (this.f1416d && this.f1417e != z && (viewGroup = this.f1415c) != null) {
                this.f1417e = z;
                w.b(viewGroup, z);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1418f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, a.t.a
        public void onAnimationPause(Animator animator) {
            if (!this.f1418f) {
                a0.f1371a.f(this.f1413a, this.f1414b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, a.t.a
        public void onAnimationResume(Animator animator) {
            if (!this.f1418f) {
                a0.f1371a.f(this.f1413a, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1419a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1420b;

        /* renamed from: c  reason: collision with root package name */
        public int f1421c;

        /* renamed from: d  reason: collision with root package name */
        public int f1422d;

        /* renamed from: e  reason: collision with root package name */
        public ViewGroup f1423e;

        /* renamed from: f  reason: collision with root package name */
        public ViewGroup f1424f;
    }

    public final void H(r rVar) {
        rVar.f1453a.put("android:visibility:visibility", Integer.valueOf(rVar.f1454b.getVisibility()));
        rVar.f1453a.put("android:visibility:parent", rVar.f1454b.getParent());
        int[] iArr = new int[2];
        rVar.f1454b.getLocationOnScreen(iArr);
        rVar.f1453a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
        if (r9 == 0) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
        if (r0.f1423e == null) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
        if (r0.f1421c == 0) goto L_0x0093;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final a.t.i0.b I(a.t.r r8, a.t.r r9) {
        /*
            r7 = this;
            a.t.i0$b r0 = new a.t.i0$b
            r0.<init>()
            r1 = 0
            r0.f1419a = r1
            r0.f1420b = r1
            java.lang.String r2 = "android:visibility:parent"
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L_0x0033
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f1453a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L_0x0033
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f1453a
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0.f1421c = r6
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f1453a
            java.lang.Object r6 = r6.get(r2)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f1423e = r6
            goto L_0x0037
        L_0x0033:
            r0.f1421c = r4
            r0.f1423e = r3
        L_0x0037:
            if (r9 == 0) goto L_0x005a
            java.util.Map<java.lang.String, java.lang.Object> r6 = r9.f1453a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L_0x005a
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f1453a
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.f1422d = r3
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f1453a
            java.lang.Object r2 = r3.get(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f1424f = r2
            goto L_0x005e
        L_0x005a:
            r0.f1422d = r4
            r0.f1424f = r3
        L_0x005e:
            r2 = 1
            if (r8 == 0) goto L_0x0082
            if (r9 == 0) goto L_0x0082
            int r8 = r0.f1421c
            int r9 = r0.f1422d
            if (r8 != r9) goto L_0x0070
            android.view.ViewGroup r3 = r0.f1423e
            android.view.ViewGroup r4 = r0.f1424f
            if (r3 != r4) goto L_0x0070
            return r0
        L_0x0070:
            if (r8 == r9) goto L_0x0078
            if (r8 != 0) goto L_0x0075
            goto L_0x0093
        L_0x0075:
            if (r9 != 0) goto L_0x0096
            goto L_0x0088
        L_0x0078:
            android.view.ViewGroup r8 = r0.f1424f
            if (r8 != 0) goto L_0x007d
            goto L_0x0093
        L_0x007d:
            android.view.ViewGroup r8 = r0.f1423e
            if (r8 != 0) goto L_0x0096
            goto L_0x0088
        L_0x0082:
            if (r8 != 0) goto L_0x008d
            int r8 = r0.f1422d
            if (r8 != 0) goto L_0x008d
        L_0x0088:
            r0.f1420b = r2
        L_0x008a:
            r0.f1419a = r2
            goto L_0x0096
        L_0x008d:
            if (r9 != 0) goto L_0x0096
            int r8 = r0.f1421c
            if (r8 != 0) goto L_0x0096
        L_0x0093:
            r0.f1420b = r1
            goto L_0x008a
        L_0x0096:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.t.i0.I(a.t.r, a.t.r):a.t.i0$b");
    }

    public abstract Animator J(ViewGroup viewGroup, View view, r rVar, r rVar2);

    @Override // a.t.j
    public void d(r rVar) {
        H(rVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
        if (I(n(r1, false), q(r1, false)).f1419a != false) goto L_0x0068;
     */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ed  */
    @Override // a.t.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator k(android.view.ViewGroup r22, a.t.r r23, a.t.r r24) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.t.i0.k(android.view.ViewGroup, a.t.r, a.t.r):android.animation.Animator");
    }

    @Override // a.t.j
    public String[] p() {
        return z;
    }

    @Override // a.t.j
    public boolean r(r rVar, r rVar2) {
        if (rVar == null && rVar2 == null) {
            return false;
        }
        if (rVar != null && rVar2 != null && rVar2.f1453a.containsKey("android:visibility:visibility") != rVar.f1453a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b I = I(rVar, rVar2);
        if (I.f1419a) {
            return I.f1421c == 0 || I.f1422d == 0;
        }
        return false;
    }
}
