package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import e.v.e;
import e.v.g.h;
import e.v.g.i;
import e.v.g.k;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Visibility extends Transition {
    public static final String[] L = {android.support.transition.Visibility.PROPNAME_VISIBILITY, android.support.transition.Visibility.PROPNAME_PARENT};
    public int I = 3;
    public int J = -1;
    public int K = -1;

    /* loaded from: classes2.dex */
    public class a extends Transition.e {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f7445b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ViewGroup f7446c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ View f7447d;

        public a(Visibility visibility, View view, ViewGroup viewGroup, View view2) {
            this.f7445b = view;
            this.f7446c = viewGroup;
            this.f7447d = view2;
        }

        @Override // com.transitionseverywhere.Transition.d
        public void a(Transition transition) {
            View view = this.f7445b;
            if (view != null) {
                view.setTag(R$id.overlay_view, null);
            }
            h.a(this.f7446c, this.f7447d);
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends AnimatorListenerAdapter implements Transition.d {

        /* renamed from: b  reason: collision with root package name */
        public final boolean f7448b;

        /* renamed from: c  reason: collision with root package name */
        public final View f7449c;

        /* renamed from: d  reason: collision with root package name */
        public final int f7450d;

        /* renamed from: e  reason: collision with root package name */
        public final ViewGroup f7451e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f7452f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f7453g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f7454h = false;

        public b(View view, int i2, boolean z) {
            this.f7449c = view;
            this.f7448b = z;
            this.f7450d = i2;
            this.f7451e = (ViewGroup) view.getParent();
            a(true);
        }

        @Override // com.transitionseverywhere.Transition.d
        public void a(Transition transition) {
            a();
        }

        @Override // com.transitionseverywhere.Transition.d
        public void b(Transition transition) {
            a(false);
        }

        @Override // com.transitionseverywhere.Transition.d
        public void c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.d
        public void d(Transition transition) {
            a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7454h = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f7454h && !this.f7448b) {
                k.a(this.f7449c, this.f7450d);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f7454h && !this.f7448b) {
                k.a(this.f7449c, 0);
            }
        }

        public final void a() {
            if (!this.f7454h) {
                if (this.f7448b) {
                    View view = this.f7449c;
                    view.setTag(R$id.transitionAlpha, Float.valueOf(view.getAlpha()));
                    this.f7449c.setAlpha(0.0f);
                } else if (!this.f7453g) {
                    k.a(this.f7449c, this.f7450d);
                    ViewGroup viewGroup = this.f7451e;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                    this.f7453g = true;
                }
            }
            a(false);
        }

        public final void a(boolean z) {
            ViewGroup viewGroup;
            if (this.f7452f != z && (viewGroup = this.f7451e) != null && !this.f7448b) {
                this.f7452f = z;
                i.a(viewGroup, z);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f7455a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f7456b;

        /* renamed from: c  reason: collision with root package name */
        public int f7457c;

        /* renamed from: d  reason: collision with root package name */
        public int f7458d;

        /* renamed from: e  reason: collision with root package name */
        public ViewGroup f7459e;

        /* renamed from: f  reason: collision with root package name */
        public ViewGroup f7460f;

        public c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    public static c b(e eVar, e eVar2) {
        c cVar = new c(null);
        cVar.f7455a = false;
        cVar.f7456b = false;
        if (eVar == null || !eVar.f14166b.containsKey(android.support.transition.Visibility.PROPNAME_VISIBILITY)) {
            cVar.f7457c = -1;
            cVar.f7459e = null;
        } else {
            cVar.f7457c = ((Integer) eVar.f14166b.get(android.support.transition.Visibility.PROPNAME_VISIBILITY)).intValue();
            cVar.f7459e = (ViewGroup) eVar.f14166b.get(android.support.transition.Visibility.PROPNAME_PARENT);
        }
        if (eVar2 == null || !eVar2.f14166b.containsKey(android.support.transition.Visibility.PROPNAME_VISIBILITY)) {
            cVar.f7458d = -1;
            cVar.f7460f = null;
        } else {
            cVar.f7458d = ((Integer) eVar2.f14166b.get(android.support.transition.Visibility.PROPNAME_VISIBILITY)).intValue();
            cVar.f7460f = (ViewGroup) eVar2.f14166b.get(android.support.transition.Visibility.PROPNAME_PARENT);
        }
        if (eVar == null || eVar2 == null) {
            if (eVar == null && cVar.f7458d == 0) {
                cVar.f7456b = true;
                cVar.f7455a = true;
            } else if (eVar2 == null && cVar.f7457c == 0) {
                cVar.f7456b = false;
                cVar.f7455a = true;
            }
        } else if (cVar.f7457c == cVar.f7458d && cVar.f7459e == cVar.f7460f) {
            return cVar;
        } else {
            int i2 = cVar.f7457c;
            int i3 = cVar.f7458d;
            if (i2 == i3) {
                ViewGroup viewGroup = cVar.f7459e;
                ViewGroup viewGroup2 = cVar.f7460f;
                if (viewGroup != viewGroup2) {
                    if (viewGroup2 == null) {
                        cVar.f7456b = false;
                        cVar.f7455a = true;
                    } else if (viewGroup == null) {
                        cVar.f7456b = true;
                        cVar.f7455a = true;
                    }
                }
            } else if (i2 == 0) {
                cVar.f7456b = false;
                cVar.f7455a = true;
            } else if (i3 == 0) {
                cVar.f7456b = true;
                cVar.f7455a = true;
            }
        }
        return cVar;
    }

    public abstract Animator a(ViewGroup viewGroup, View view, e eVar, e eVar2);

    public Visibility a(int i2) {
        if ((i2 & (-4)) == 0) {
            this.I = i2;
            return this;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    public abstract Animator b(ViewGroup viewGroup, View view, e eVar, e eVar2);

    @Override // com.transitionseverywhere.Transition
    public void c(e eVar) {
        a(eVar, this.J);
    }

    @Override // com.transitionseverywhere.Transition
    public String[] g() {
        return L;
    }

    public final void a(e eVar, int i2) {
        if (i2 == -1) {
            i2 = eVar.f14165a.getVisibility();
        }
        eVar.f14166b.put(android.support.transition.Visibility.PROPNAME_VISIBILITY, Integer.valueOf(i2));
        eVar.f14166b.put(android.support.transition.Visibility.PROPNAME_PARENT, eVar.f14165a.getParent());
        int[] iArr = new int[2];
        eVar.f14165a.getLocationOnScreen(iArr);
        eVar.f14166b.put(android.support.transition.Visibility.PROPNAME_SCREEN_LOCATION, iArr);
    }

    @Override // com.transitionseverywhere.Transition
    public void a(e eVar) {
        a(eVar, this.K);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, e eVar, e eVar2) {
        c b2 = b(eVar, eVar2);
        if (!b2.f7455a) {
            return null;
        }
        if (b2.f7459e == null && b2.f7460f == null) {
            return null;
        }
        if (b2.f7456b) {
            return a(viewGroup, eVar, b2.f7457c, eVar2, b2.f7458d);
        }
        return b(viewGroup, eVar, b2.f7457c, eVar2, b2.f7458d);
    }

    public Animator a(ViewGroup viewGroup, e eVar, int i2, e eVar2, int i3) {
        if ((this.I & 1) != 1 || eVar2 == null) {
            return null;
        }
        boolean z = false;
        if (eVar == null) {
            View view = (View) eVar2.f14165a.getParent();
            if (b(b(view, false), c(view, false)).f7455a) {
                return null;
            }
        }
        if (!(this.J == -1 && this.K == -1)) {
            z = true;
        }
        if (z) {
            Object tag = eVar2.f14165a.getTag(R$id.transitionAlpha);
            if (tag instanceof Float) {
                eVar2.f14165a.setAlpha(((Float) tag).floatValue());
                eVar2.f14165a.setTag(R$id.transitionAlpha, null);
            }
        }
        return a(viewGroup, eVar2.f14165a, eVar, eVar2);
    }

    @Override // com.transitionseverywhere.Transition
    public boolean a(e eVar, e eVar2) {
        if (eVar == null && eVar2 == null) {
            return false;
        }
        if (eVar != null && eVar2 != null && eVar2.f14166b.containsKey(android.support.transition.Visibility.PROPNAME_VISIBILITY) != eVar.f14166b.containsKey(android.support.transition.Visibility.PROPNAME_VISIBILITY)) {
            return false;
        }
        c b2 = b(eVar, eVar2);
        if (b2.f7455a) {
            return b2.f7457c == 0 || b2.f7458d == 0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator b(android.view.ViewGroup r8, e.v.e r9, int r10, e.v.e r11, int r12) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.Visibility.b(android.view.ViewGroup, e.v.e, int, e.v.e, int):android.animation.Animator");
    }
}
