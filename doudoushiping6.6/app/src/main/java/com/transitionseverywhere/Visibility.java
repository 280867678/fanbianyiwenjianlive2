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
import com.transitionseverywhere.utils.C15919l;
import com.transitionseverywhere.utils.C15927n;

@TargetApi(14)
/* loaded from: classes5.dex */
public abstract class Visibility extends Transition {

    /* renamed from: M */
    public static final int f49262M = 1;

    /* renamed from: N */
    public static final int f49263N = 2;

    /* renamed from: e */
    protected static final String f49267e = "android:visibility:screenLocation";

    /* renamed from: d */
    static final String f49266d = "android:visibility:visibility";

    /* renamed from: a */
    private static final String f49264a = "android:visibility:parent";

    /* renamed from: b */
    private static final String[] f49265b = {f49266d, f49264a};

    /* renamed from: c */
    private int f49270c = 3;

    /* renamed from: O */
    private int f49268O = -1;

    /* renamed from: P */
    private int f49269P = -1;

    /* renamed from: a */
    public Animator mo24979a(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        return null;
    }

    /* renamed from: b */
    public Animator mo24978b(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Visibility$b */
    /* loaded from: classes5.dex */
    public static class C15862b {

        /* renamed from: a */
        boolean f49282a;

        /* renamed from: b */
        boolean f49283b;

        /* renamed from: c */
        int f49284c;

        /* renamed from: d */
        int f49285d;

        /* renamed from: e */
        ViewGroup f49286e;

        /* renamed from: f */
        ViewGroup f49287f;

        private C15862b() {
        }
    }

    public Visibility() {
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.VisibilityTransition);
        int i = obtainStyledAttributes.getInt(C15837R.styleable.VisibilityTransition_transitionVisibilityMode, 0);
        obtainStyledAttributes.recycle();
        if (i != 0) {
            m25004b(i);
        }
    }

    /* renamed from: b */
    public Visibility m25004b(int i) {
        if ((i & (-4)) == 0) {
            this.f49270c = i;
            return this;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    /* renamed from: c */
    public int m25001c() {
        return this.f49270c;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo24996a() {
        return f49265b;
    }

    /* renamed from: a */
    private void m25006a(C15891n nVar, int i) {
        if (i == -1) {
            i = nVar.f49397a.getVisibility();
        }
        nVar.f49398b.put(f49266d, Integer.valueOf(i));
        nVar.f49398b.put(f49264a, nVar.f49397a.getParent());
        int[] iArr = new int[2];
        nVar.f49397a.getLocationOnScreen(iArr);
        nVar.f49398b.put(f49267e, iArr);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m25006a(nVar, this.f49268O);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m25006a(nVar, this.f49269P);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo25000c(int i, boolean z) {
        if (z) {
            this.f49268O = i;
        } else {
            this.f49269P = i;
        }
    }

    /* renamed from: d */
    public boolean m24999d(C15891n nVar) {
        if (nVar == null) {
            return false;
        }
        return ((Integer) nVar.f49398b.get(f49266d)).intValue() == 0 && ((View) nVar.f49398b.get(f49264a)) != null;
    }

    /* renamed from: b */
    private static C15862b m25002b(C15891n nVar, C15891n nVar2) {
        C15862b bVar = new C15862b();
        bVar.f49282a = false;
        bVar.f49283b = false;
        if (nVar == null || !nVar.f49398b.containsKey(f49266d)) {
            bVar.f49284c = -1;
            bVar.f49286e = null;
        } else {
            bVar.f49284c = ((Integer) nVar.f49398b.get(f49266d)).intValue();
            bVar.f49286e = (ViewGroup) nVar.f49398b.get(f49264a);
        }
        if (nVar2 == null || !nVar2.f49398b.containsKey(f49266d)) {
            bVar.f49285d = -1;
            bVar.f49287f = null;
        } else {
            bVar.f49285d = ((Integer) nVar2.f49398b.get(f49266d)).intValue();
            bVar.f49287f = (ViewGroup) nVar2.f49398b.get(f49264a);
        }
        if (nVar == null || nVar2 == null) {
            if (nVar == null && bVar.f49285d == 0) {
                bVar.f49283b = true;
                bVar.f49282a = true;
            } else if (nVar2 == null && bVar.f49284c == 0) {
                bVar.f49283b = false;
                bVar.f49282a = true;
            }
        } else if (bVar.f49284c == bVar.f49285d && bVar.f49286e == bVar.f49287f) {
            return bVar;
        } else {
            if (bVar.f49284c != bVar.f49285d) {
                if (bVar.f49284c == 0) {
                    bVar.f49283b = false;
                    bVar.f49282a = true;
                } else if (bVar.f49285d == 0) {
                    bVar.f49283b = true;
                    bVar.f49282a = true;
                }
            } else if (bVar.f49286e != bVar.f49287f) {
                if (bVar.f49287f == null) {
                    bVar.f49283b = false;
                    bVar.f49282a = true;
                } else if (bVar.f49286e == null) {
                    bVar.f49283b = true;
                    bVar.f49282a = true;
                }
            }
        }
        return bVar;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        C15862b b = m25002b(nVar, nVar2);
        if (!b.f49282a) {
            return null;
        }
        if (b.f49286e == null && b.f49287f == null) {
            return null;
        }
        if (b.f49283b) {
            return m25007a(viewGroup, nVar, b.f49284c, nVar2, b.f49285d);
        }
        return m25003b(viewGroup, nVar, b.f49284c, nVar2, b.f49285d);
    }

    /* renamed from: a */
    public Animator m25007a(ViewGroup viewGroup, C15891n nVar, int i, C15891n nVar2, int i2) {
        if ((this.f49270c & 1) != 1 || nVar2 == null) {
            return null;
        }
        boolean z = false;
        if (nVar == null) {
            View view = (View) nVar2.f49397a.getParent();
            if (m25002b(m25085d(view, false), m25087c(view, false)).f49282a) {
                return null;
            }
        }
        if (!(this.f49268O == -1 && this.f49269P == -1)) {
            z = true;
        }
        if (z) {
            Object tag = nVar2.f49397a.getTag(C15837R.C15838id.transitionAlpha);
            if (tag instanceof Float) {
                nVar2.f49397a.setAlpha(((Float) tag).floatValue());
                nVar2.f49397a.setTag(C15837R.C15838id.transitionAlpha, null);
            }
        }
        return mo24979a(viewGroup, nVar2.f49397a, nVar, nVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m25003b(final android.view.ViewGroup r8, com.transitionseverywhere.C15891n r9, int r10, com.transitionseverywhere.C15891n r11, int r12) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.Visibility.m25003b(android.view.ViewGroup, com.transitionseverywhere.n, int, com.transitionseverywhere.n, int):android.animation.Animator");
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public boolean mo25005a(C15891n nVar, C15891n nVar2) {
        if (nVar == null && nVar2 == null) {
            return false;
        }
        if (nVar != null && nVar2 != null && nVar2.f49398b.containsKey(f49266d) != nVar.f49398b.containsKey(f49266d)) {
            return false;
        }
        C15862b b = m25002b(nVar, nVar2);
        if (b.f49282a) {
            return b.f49284c == 0 || b.f49285d == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Visibility$a */
    /* loaded from: classes5.dex */
    public static class C15861a extends AnimatorListenerAdapter implements Transition.AbstractC15856d {

        /* renamed from: a */
        boolean f49275a = false;

        /* renamed from: b */
        private final boolean f49276b;

        /* renamed from: c */
        private final View f49277c;

        /* renamed from: d */
        private final int f49278d;

        /* renamed from: e */
        private final ViewGroup f49279e;

        /* renamed from: f */
        private boolean f49280f;

        /* renamed from: g */
        private boolean f49281g;

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: a */
        public void mo24902a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: e */
        public void mo24898e(Transition transition) {
        }

        public C15861a(View view, int i, boolean z) {
            this.f49277c = view;
            this.f49276b = z;
            this.f49278d = i;
            this.f49279e = (ViewGroup) view.getParent();
            m24997a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f49275a && !this.f49276b) {
                C15927n.m24812a(this.f49277c, this.f49278d);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f49275a && !this.f49276b) {
                C15927n.m24812a(this.f49277c, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f49275a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m24998a();
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: b */
        public void mo24901b(Transition transition) {
            m24998a();
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: c */
        public void mo24900c(Transition transition) {
            m24997a(false);
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: d */
        public void mo24899d(Transition transition) {
            m24997a(true);
        }

        /* renamed from: a */
        private void m24998a() {
            if (!this.f49275a) {
                if (this.f49276b) {
                    this.f49277c.setTag(C15837R.C15838id.transitionAlpha, Float.valueOf(this.f49277c.getAlpha()));
                    this.f49277c.setAlpha(0.0f);
                } else if (!this.f49281g) {
                    C15927n.m24812a(this.f49277c, this.f49278d);
                    ViewGroup viewGroup = this.f49279e;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                    this.f49281g = true;
                }
            }
            m24997a(false);
        }

        /* renamed from: a */
        private void m24997a(boolean z) {
            ViewGroup viewGroup;
            if (this.f49280f != z && (viewGroup = this.f49279e) != null && !this.f49276b) {
                this.f49280f = z;
                C15919l.m24821a(viewGroup, z);
            }
        }
    }
}
