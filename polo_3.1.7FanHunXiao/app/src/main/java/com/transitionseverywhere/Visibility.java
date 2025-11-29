package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import p067e.p471v.TransitionValues;
import p067e.p471v.p472g.ViewGroupOverlayUtils;
import p067e.p471v.p472g.ViewGroupUtils;
import p067e.p471v.p472g.ViewUtils;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Visibility extends Transition {

    /* renamed from: L */
    public static final String[] f11628L = {android.support.transition.Visibility.PROPNAME_VISIBILITY, android.support.transition.Visibility.PROPNAME_PARENT};

    /* renamed from: I */
    public int f11629I = 3;

    /* renamed from: J */
    public int f11630J = -1;

    /* renamed from: K */
    public int f11631K = -1;

    /* renamed from: com.transitionseverywhere.Visibility$a */
    /* loaded from: classes2.dex */
    public class C3866a extends Transition.C3863e {

        /* renamed from: b */
        public final /* synthetic */ View f11632b;

        /* renamed from: c */
        public final /* synthetic */ ViewGroup f11633c;

        /* renamed from: d */
        public final /* synthetic */ View f11634d;

        public C3866a(Visibility visibility, View view, ViewGroup viewGroup, View view2) {
            this.f11632b = view;
            this.f11633c = viewGroup;
            this.f11634d = view2;
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: a */
        public void mo916a(Transition transition) {
            View view = this.f11632b;
            if (view != null) {
                view.setTag(R$id.overlay_view, null);
            }
            ViewGroupOverlayUtils.m878a(this.f11633c, this.f11634d);
        }
    }

    /* renamed from: com.transitionseverywhere.Visibility$b */
    /* loaded from: classes2.dex */
    public static class C3867b extends AnimatorListenerAdapter implements Transition.AbstractC3862d {

        /* renamed from: b */
        public final boolean f11635b;

        /* renamed from: c */
        public final View f11636c;

        /* renamed from: d */
        public final int f11637d;

        /* renamed from: e */
        public final ViewGroup f11638e;

        /* renamed from: f */
        public boolean f11639f;

        /* renamed from: g */
        public boolean f11640g;

        /* renamed from: h */
        public boolean f11641h = false;

        public C3867b(View view, int i, boolean z) {
            this.f11636c = view;
            this.f11635b = z;
            this.f11637d = i;
            this.f11638e = (ViewGroup) view.getParent();
            m11106a(true);
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: a */
        public void mo916a(Transition transition) {
            m11107a();
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: b */
        public void mo11105b(Transition transition) {
            m11106a(false);
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: c */
        public void mo11104c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: d */
        public void mo11103d(Transition transition) {
            m11106a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f11641h = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m11107a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f11641h && !this.f11635b) {
                ViewUtils.m863a(this.f11636c, this.f11637d);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f11641h && !this.f11635b) {
                ViewUtils.m863a(this.f11636c, 0);
            }
        }

        /* renamed from: a */
        public final void m11107a() {
            if (!this.f11641h) {
                if (this.f11635b) {
                    View view = this.f11636c;
                    view.setTag(R$id.transitionAlpha, Float.valueOf(view.getAlpha()));
                    this.f11636c.setAlpha(0.0f);
                } else if (!this.f11640g) {
                    ViewUtils.m863a(this.f11636c, this.f11637d);
                    ViewGroup viewGroup = this.f11638e;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                    this.f11640g = true;
                }
            }
            m11106a(false);
        }

        /* renamed from: a */
        public final void m11106a(boolean z) {
            ViewGroup viewGroup;
            if (this.f11639f != z && (viewGroup = this.f11638e) != null && !this.f11635b) {
                this.f11639f = z;
                ViewGroupUtils.m871a(viewGroup, z);
            }
        }
    }

    /* renamed from: com.transitionseverywhere.Visibility$c */
    /* loaded from: classes2.dex */
    public static class C3868c {

        /* renamed from: a */
        public boolean f11642a;

        /* renamed from: b */
        public boolean f11643b;

        /* renamed from: c */
        public int f11644c;

        /* renamed from: d */
        public int f11645d;

        /* renamed from: e */
        public ViewGroup f11646e;

        /* renamed from: f */
        public ViewGroup f11647f;

        public C3868c() {
        }

        public /* synthetic */ C3868c(C3866a aVar) {
            this();
        }
    }

    /* renamed from: b */
    public static C3868c m11110b(TransitionValues eVar, TransitionValues eVar2) {
        C3868c cVar = new C3868c(null);
        cVar.f11642a = false;
        cVar.f11643b = false;
        if (eVar == null || !eVar.f20429b.containsKey(android.support.transition.Visibility.PROPNAME_VISIBILITY)) {
            cVar.f11644c = -1;
            cVar.f11646e = null;
        } else {
            cVar.f11644c = ((Integer) eVar.f20429b.get(android.support.transition.Visibility.PROPNAME_VISIBILITY)).intValue();
            cVar.f11646e = (ViewGroup) eVar.f20429b.get(android.support.transition.Visibility.PROPNAME_PARENT);
        }
        if (eVar2 == null || !eVar2.f20429b.containsKey(android.support.transition.Visibility.PROPNAME_VISIBILITY)) {
            cVar.f11645d = -1;
            cVar.f11647f = null;
        } else {
            cVar.f11645d = ((Integer) eVar2.f20429b.get(android.support.transition.Visibility.PROPNAME_VISIBILITY)).intValue();
            cVar.f11647f = (ViewGroup) eVar2.f20429b.get(android.support.transition.Visibility.PROPNAME_PARENT);
        }
        if (eVar == null || eVar2 == null) {
            if (eVar == null && cVar.f11645d == 0) {
                cVar.f11643b = true;
                cVar.f11642a = true;
            } else if (eVar2 == null && cVar.f11644c == 0) {
                cVar.f11643b = false;
                cVar.f11642a = true;
            }
        } else if (cVar.f11644c == cVar.f11645d && cVar.f11646e == cVar.f11647f) {
            return cVar;
        } else {
            int i = cVar.f11644c;
            int i2 = cVar.f11645d;
            if (i == i2) {
                ViewGroup viewGroup = cVar.f11646e;
                ViewGroup viewGroup2 = cVar.f11647f;
                if (viewGroup != viewGroup2) {
                    if (viewGroup2 == null) {
                        cVar.f11643b = false;
                        cVar.f11642a = true;
                    } else if (viewGroup == null) {
                        cVar.f11643b = true;
                        cVar.f11642a = true;
                    }
                }
            } else if (i == 0) {
                cVar.f11643b = false;
                cVar.f11642a = true;
            } else if (i2 == 0) {
                cVar.f11643b = true;
                cVar.f11642a = true;
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public abstract Animator mo11118a(ViewGroup viewGroup, View view, TransitionValues eVar, TransitionValues eVar2);

    /* renamed from: a */
    public Visibility m11119a(int i) {
        if ((i & (-4)) == 0) {
            this.f11629I = i;
            return this;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    /* renamed from: b */
    public abstract Animator mo11112b(ViewGroup viewGroup, View view, TransitionValues eVar, TransitionValues eVar2);

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo11109c(TransitionValues eVar) {
        m11114a(eVar, this.f11630J);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: g */
    public String[] mo11108g() {
        return f11628L;
    }

    /* renamed from: a */
    public final void m11114a(TransitionValues eVar, int i) {
        if (i == -1) {
            i = eVar.f20428a.getVisibility();
        }
        eVar.f20429b.put(android.support.transition.Visibility.PROPNAME_VISIBILITY, Integer.valueOf(i));
        eVar.f20429b.put(android.support.transition.Visibility.PROPNAME_PARENT, eVar.f20428a.getParent());
        int[] iArr = new int[2];
        eVar.f20428a.getLocationOnScreen(iArr);
        eVar.f20429b.put(android.support.transition.Visibility.PROPNAME_SCREEN_LOCATION, iArr);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo11115a(TransitionValues eVar) {
        m11114a(eVar, this.f11631K);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo11116a(ViewGroup viewGroup, TransitionValues eVar, TransitionValues eVar2) {
        C3868c b = m11110b(eVar, eVar2);
        if (!b.f11642a) {
            return null;
        }
        if (b.f11646e == null && b.f11647f == null) {
            return null;
        }
        if (b.f11643b) {
            return m11117a(viewGroup, eVar, b.f11644c, eVar2, b.f11645d);
        }
        return m11111b(viewGroup, eVar, b.f11644c, eVar2, b.f11645d);
    }

    /* renamed from: a */
    public Animator m11117a(ViewGroup viewGroup, TransitionValues eVar, int i, TransitionValues eVar2, int i2) {
        if ((this.f11629I & 1) != 1 || eVar2 == null) {
            return null;
        }
        boolean z = false;
        if (eVar == null) {
            View view = (View) eVar2.f20428a.getParent();
            if (m11110b(m11142b(view, false), m11140c(view, false)).f11642a) {
                return null;
            }
        }
        if (!(this.f11630J == -1 && this.f11631K == -1)) {
            z = true;
        }
        if (z) {
            Object tag = eVar2.f20428a.getTag(R$id.transitionAlpha);
            if (tag instanceof Float) {
                eVar2.f20428a.setAlpha(((Float) tag).floatValue());
                eVar2.f20428a.setTag(R$id.transitionAlpha, null);
            }
        }
        return mo11118a(viewGroup, eVar2.f20428a, eVar, eVar2);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public boolean mo11113a(TransitionValues eVar, TransitionValues eVar2) {
        if (eVar == null && eVar2 == null) {
            return false;
        }
        if (eVar != null && eVar2 != null && eVar2.f20429b.containsKey(android.support.transition.Visibility.PROPNAME_VISIBILITY) != eVar.f20429b.containsKey(android.support.transition.Visibility.PROPNAME_VISIBILITY)) {
            return false;
        }
        C3868c b = m11110b(eVar, eVar2);
        if (b.f11642a) {
            return b.f11644c == 0 || b.f11645d == 0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m11111b(android.view.ViewGroup r8, p067e.p471v.TransitionValues r9, int r10, p067e.p471v.TransitionValues r11, int r12) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.Visibility.m11111b(android.view.ViewGroup, e.v.e, int, e.v.e, int):android.animation.Animator");
    }
}
