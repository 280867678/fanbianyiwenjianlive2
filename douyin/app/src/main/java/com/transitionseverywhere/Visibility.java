package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.k;
import com.transitionseverywhere.utils.l;
import com.transitionseverywhere.utils.n;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Visibility extends Transition {
    protected static final String p1 = "android:visibility:screenLocation";
    public static final int q1 = 1;
    public static final int r1 = 2;
    private int k1 = 3;
    private int l1 = -1;
    private int m1 = -1;
    static final String n1 = "android:visibility:visibility";
    private static final String o1 = "android:visibility:parent";
    private static final String[] s1 = {n1, o1};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends Transition.g {
        final /* synthetic */ View o0;
        final /* synthetic */ ViewGroup p0;
        final /* synthetic */ View q0;

        a(View view, ViewGroup viewGroup, View view2) {
            this.o0 = view;
            this.p0 = viewGroup;
            this.q0 = view2;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            View view = this.o0;
            if (view != null) {
                view.setTag(R.id.overlay_view, null);
            }
            k.b(this.p0, this.q0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        boolean f9652a;

        /* renamed from: b  reason: collision with root package name */
        boolean f9653b;

        /* renamed from: c  reason: collision with root package name */
        int f9654c;

        /* renamed from: d  reason: collision with root package name */
        int f9655d;
        ViewGroup e;
        ViewGroup f;

        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public Visibility() {
    }

    private void a(n nVar, int i) {
        if (i == -1) {
            i = nVar.f9679a.getVisibility();
        }
        nVar.f9680b.put(n1, Integer.valueOf(i));
        nVar.f9680b.put(o1, nVar.f9679a.getParent());
        int[] iArr = new int[2];
        nVar.f9679a.getLocationOnScreen(iArr);
        nVar.f9680b.put(p1, iArr);
    }

    private static c b(n nVar, n nVar2) {
        c cVar = new c(null);
        cVar.f9652a = false;
        cVar.f9653b = false;
        if (nVar == null || !nVar.f9680b.containsKey(n1)) {
            cVar.f9654c = -1;
            cVar.e = null;
        } else {
            cVar.f9654c = ((Integer) nVar.f9680b.get(n1)).intValue();
            cVar.e = (ViewGroup) nVar.f9680b.get(o1);
        }
        if (nVar2 == null || !nVar2.f9680b.containsKey(n1)) {
            cVar.f9655d = -1;
            cVar.f = null;
        } else {
            cVar.f9655d = ((Integer) nVar2.f9680b.get(n1)).intValue();
            cVar.f = (ViewGroup) nVar2.f9680b.get(o1);
        }
        if (nVar == null || nVar2 == null) {
            if (nVar == null && cVar.f9655d == 0) {
                cVar.f9653b = true;
                cVar.f9652a = true;
            } else if (nVar2 == null && cVar.f9654c == 0) {
                cVar.f9653b = false;
                cVar.f9652a = true;
            }
        } else if (cVar.f9654c == cVar.f9655d && cVar.e == cVar.f) {
            return cVar;
        } else {
            int i = cVar.f9654c;
            int i2 = cVar.f9655d;
            if (i == i2) {
                ViewGroup viewGroup = cVar.e;
                ViewGroup viewGroup2 = cVar.f;
                if (viewGroup != viewGroup2) {
                    if (viewGroup2 == null) {
                        cVar.f9653b = false;
                        cVar.f9652a = true;
                    } else if (viewGroup == null) {
                        cVar.f9653b = true;
                        cVar.f9652a = true;
                    }
                }
            } else if (i == 0) {
                cVar.f9653b = false;
                cVar.f9652a = true;
            } else if (i2 == 0) {
                cVar.f9653b = true;
                cVar.f9652a = true;
            }
        }
        return cVar;
    }

    public int A() {
        return this.k1;
    }

    public Animator a(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        return null;
    }

    public Animator b(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        return null;
    }

    public Visibility c(int i) {
        if ((i & (-4)) == 0) {
            this.k1 = i;
            return this;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    public boolean d(n nVar) {
        if (nVar == null) {
            return false;
        }
        return ((Integer) nVar.f9680b.get(n1)).intValue() == 0 && ((View) nVar.f9680b.get(o1)) != null;
    }

    @Override // com.transitionseverywhere.Transition
    public String[] s() {
        return s1;
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        a(nVar, this.l1);
    }

    @Override // com.transitionseverywhere.Transition
    public void c(int i, boolean z) {
        if (z) {
            this.l1 = i;
        } else {
            this.m1 = i;
        }
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.VisibilityTransition);
        int i = obtainStyledAttributes.getInt(R.styleable.VisibilityTransition_transitionVisibilityMode, 0);
        obtainStyledAttributes.recycle();
        if (i != 0) {
            c(i);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        a(nVar, this.m1);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        c b2 = b(nVar, nVar2);
        if (!b2.f9652a) {
            return null;
        }
        if (b2.e == null && b2.f == null) {
            return null;
        }
        if (b2.f9653b) {
            return a(viewGroup, nVar, b2.f9654c, nVar2, b2.f9655d);
        }
        return b(viewGroup, nVar, b2.f9654c, nVar2, b2.f9655d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class b extends AnimatorListenerAdapter implements Transition.f {
        private final boolean o0;
        private final View p0;
        private final int q0;
        private final ViewGroup r0;
        private boolean s0;
        private boolean t0;
        boolean u0 = false;

        public b(View view, int i, boolean z) {
            this.p0 = view;
            this.o0 = z;
            this.q0 = i;
            this.r0 = (ViewGroup) view.getParent();
            a(true);
        }

        private void a() {
            if (!this.u0) {
                if (this.o0) {
                    View view = this.p0;
                    view.setTag(R.id.transitionAlpha, Float.valueOf(view.getAlpha()));
                    this.p0.setAlpha(0.0f);
                } else if (!this.t0) {
                    n.a(this.p0, this.q0);
                    ViewGroup viewGroup = this.r0;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                    this.t0 = true;
                }
            }
            a(false);
        }

        @Override // com.transitionseverywhere.Transition.f
        public void a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            a();
        }

        @Override // com.transitionseverywhere.Transition.f
        public void c(Transition transition) {
            a(false);
        }

        @Override // com.transitionseverywhere.Transition.f
        public void d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void e(Transition transition) {
            a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.u0 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.u0 && !this.o0) {
                n.a(this.p0, this.q0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.u0 && !this.o0) {
                n.a(this.p0, 0);
            }
        }

        private void a(boolean z) {
            ViewGroup viewGroup;
            if (this.s0 != z && (viewGroup = this.r0) != null && !this.o0) {
                this.s0 = z;
                l.a(viewGroup, z);
            }
        }
    }

    public Animator a(ViewGroup viewGroup, n nVar, int i, n nVar2, int i2) {
        if ((this.k1 & 1) != 1 || nVar2 == null) {
            return null;
        }
        boolean z = false;
        if (nVar == null) {
            View view = (View) nVar2.f9679a.getParent();
            if (b(c(view, false), d(view, false)).f9652a) {
                return null;
            }
        }
        if (!(this.l1 == -1 && this.m1 == -1)) {
            z = true;
        }
        if (z) {
            Object tag = nVar2.f9679a.getTag(R.id.transitionAlpha);
            if (tag instanceof Float) {
                nVar2.f9679a.setAlpha(((Float) tag).floatValue());
                nVar2.f9679a.setTag(R.id.transitionAlpha, null);
            }
        }
        return a(viewGroup, nVar2.f9679a, nVar, nVar2);
    }

    @Override // com.transitionseverywhere.Transition
    public boolean a(n nVar, n nVar2) {
        if (nVar == null && nVar2 == null) {
            return false;
        }
        if (nVar != null && nVar2 != null && nVar2.f9680b.containsKey(n1) != nVar.f9680b.containsKey(n1)) {
            return false;
        }
        c b2 = b(nVar, nVar2);
        if (b2.f9652a) {
            return b2.f9654c == 0 || b2.f9655d == 0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator b(android.view.ViewGroup r8, com.transitionseverywhere.n r9, int r10, com.transitionseverywhere.n r11, int r12) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.Visibility.b(android.view.ViewGroup, com.transitionseverywhere.n, int, com.transitionseverywhere.n, int):android.animation.Animator");
    }
}
