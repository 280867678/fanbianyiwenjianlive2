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
import com.transitionseverywhere.utils.C5817a;
import com.transitionseverywhere.utils.C5833l;
import com.transitionseverywhere.utils.C5840n;
import com.transitionseverywhere.utils.ViewGroupOverlayUtils;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Visibility extends Transition {

    /* renamed from: M */
    public static final int f30958M = 1;

    /* renamed from: N */
    public static final int f30959N = 2;

    /* renamed from: e */
    protected static final String f30963e = "android:visibility:screenLocation";

    /* renamed from: d */
    static final String f30962d = "android:visibility:visibility";

    /* renamed from: a */
    private static final String f30960a = "android:visibility:parent";

    /* renamed from: b */
    private static final String[] f30961b = {f30962d, f30960a};

    /* renamed from: c */
    private int f30966c = 3;

    /* renamed from: O */
    private int f30964O = -1;

    /* renamed from: P */
    private int f30965P = -1;

    /* renamed from: a */
    public Animator mo4661a(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        return null;
    }

    /* renamed from: b */
    public Animator mo4660b(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Visibility$b */
    /* loaded from: classes2.dex */
    public static class C5785b {

        /* renamed from: a */
        boolean f30978a;

        /* renamed from: b */
        boolean f30979b;

        /* renamed from: c */
        int f30980c;

        /* renamed from: d */
        int f30981d;

        /* renamed from: e */
        ViewGroup f30982e;

        /* renamed from: f */
        ViewGroup f30983f;

        private C5785b() {
        }
    }

    public Visibility() {
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.VisibilityTransition);
        int i = obtainStyledAttributes.getInt(C5761R.styleable.VisibilityTransition_transitionVisibilityMode, 0);
        obtainStyledAttributes.recycle();
        if (i != 0) {
            m4686b(i);
        }
    }

    /* renamed from: b */
    public Visibility m4686b(int i) {
        if ((i & (-4)) == 0) {
            this.f30966c = i;
            return this;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    /* renamed from: c */
    public int m4683c() {
        return this.f30966c;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4678a() {
        return f30961b;
    }

    /* renamed from: a */
    private void m4688a(C5811n nVar, int i) {
        if (i == -1) {
            i = nVar.f31093a.getVisibility();
        }
        nVar.f31094b.put(f30962d, Integer.valueOf(i));
        nVar.f31094b.put(f30960a, nVar.f31093a.getParent());
        int[] iArr = new int[2];
        nVar.f31093a.getLocationOnScreen(iArr);
        nVar.f31094b.put(f30963e, iArr);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4688a(nVar, this.f30964O);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4688a(nVar, this.f30965P);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo4682c(int i, boolean z) {
        if (z) {
            this.f30964O = i;
        } else {
            this.f30965P = i;
        }
    }

    /* renamed from: d */
    public boolean m4681d(C5811n nVar) {
        if (nVar == null) {
            return false;
        }
        return ((Integer) nVar.f31094b.get(f30962d)).intValue() == 0 && ((View) nVar.f31094b.get(f30960a)) != null;
    }

    /* renamed from: b */
    private static C5785b m4684b(C5811n nVar, C5811n nVar2) {
        C5785b bVar = new C5785b();
        bVar.f30978a = false;
        bVar.f30979b = false;
        if (nVar == null || !nVar.f31094b.containsKey(f30962d)) {
            bVar.f30980c = -1;
            bVar.f30982e = null;
        } else {
            bVar.f30980c = ((Integer) nVar.f31094b.get(f30962d)).intValue();
            bVar.f30982e = (ViewGroup) nVar.f31094b.get(f30960a);
        }
        if (nVar2 == null || !nVar2.f31094b.containsKey(f30962d)) {
            bVar.f30981d = -1;
            bVar.f30983f = null;
        } else {
            bVar.f30981d = ((Integer) nVar2.f31094b.get(f30962d)).intValue();
            bVar.f30983f = (ViewGroup) nVar2.f31094b.get(f30960a);
        }
        if (nVar == null || nVar2 == null) {
            if (nVar == null && bVar.f30981d == 0) {
                bVar.f30979b = true;
                bVar.f30978a = true;
            } else if (nVar2 == null && bVar.f30980c == 0) {
                bVar.f30979b = false;
                bVar.f30978a = true;
            }
        } else if (bVar.f30980c == bVar.f30981d && bVar.f30982e == bVar.f30983f) {
            return bVar;
        } else {
            if (bVar.f30980c != bVar.f30981d) {
                if (bVar.f30980c == 0) {
                    bVar.f30979b = false;
                    bVar.f30978a = true;
                } else if (bVar.f30981d == 0) {
                    bVar.f30979b = true;
                    bVar.f30978a = true;
                }
            } else if (bVar.f30982e != bVar.f30983f) {
                if (bVar.f30983f == null) {
                    bVar.f30979b = false;
                    bVar.f30978a = true;
                } else if (bVar.f30982e == null) {
                    bVar.f30979b = true;
                    bVar.f30978a = true;
                }
            }
        }
        return bVar;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        C5785b b = m4684b(nVar, nVar2);
        if (!b.f30978a) {
            return null;
        }
        if (b.f30982e == null && b.f30983f == null) {
            return null;
        }
        if (b.f30979b) {
            return m4689a(viewGroup, nVar, b.f30980c, nVar2, b.f30981d);
        }
        return m4685b(viewGroup, nVar, b.f30980c, nVar2, b.f30981d);
    }

    /* renamed from: a */
    public Animator m4689a(ViewGroup viewGroup, C5811n nVar, int i, C5811n nVar2, int i2) {
        if ((this.f30966c & 1) != 1 || nVar2 == null) {
            return null;
        }
        boolean z = false;
        if (nVar == null) {
            View view = (View) nVar2.f31093a.getParent();
            if (m4684b(m4768d(view, false), m4770c(view, false)).f30978a) {
                return null;
            }
        }
        if (!(this.f30964O == -1 && this.f30965P == -1)) {
            z = true;
        }
        if (z) {
            Object tag = nVar2.f31093a.getTag(C5761R.C5762id.transitionAlpha);
            if (tag instanceof Float) {
                nVar2.f31093a.setAlpha(((Float) tag).floatValue());
                nVar2.f31093a.setTag(C5761R.C5762id.transitionAlpha, null);
            }
        }
        return mo4661a(viewGroup, nVar2.f31093a, nVar, nVar2);
    }

    /* renamed from: b */
    public Animator m4685b(final ViewGroup viewGroup, C5811n nVar, int i, C5811n nVar2, int i2) {
        boolean z;
        View view;
        int id;
        if ((this.f30966c & 2) != 2) {
            return null;
        }
        final View view2 = nVar != null ? nVar.f31093a : null;
        final View view3 = nVar2 != null ? nVar2.f31093a : null;
        int i3 = -1;
        boolean z2 = true;
        if (view3 != null && view3.getParent() != null) {
            if (i2 == 4 || view2 == view3) {
                view = view3;
                view3 = null;
                z = false;
            }
            view3 = view2;
            view = null;
            z = false;
        } else if (view3 != null) {
            view = null;
            z = false;
        } else {
            if (view2 != null) {
                if (view2.getTag(C5761R.C5762id.overlay_view) != null) {
                    view3 = (View) view2.getTag(C5761R.C5762id.overlay_view);
                    view = null;
                    z = true;
                } else {
                    if (view2.getParent() != null) {
                        if (view2.getParent() instanceof View) {
                            View view4 = (View) view2.getParent();
                            if (!m4684b(m4770c(view4, true), m4768d(view4, true)).f30978a) {
                                view3 = C5810m.m4588a(viewGroup, view2, view4);
                            } else {
                                view3 = (view4.getParent() != null || (id = view4.getId()) == -1 || viewGroup.findViewById(id) == null || !this.f30911D) ? null : view2;
                            }
                            view = null;
                            z = false;
                        }
                    }
                    view3 = view2;
                    view = null;
                    z = false;
                }
            }
            view3 = null;
            view = null;
            z = false;
        }
        if (view3 != null) {
            int[] iArr = (int[]) nVar.f31094b.get(f30963e);
            if (!z) {
                ViewGroupOverlayUtils.m4517a(viewGroup, view3, iArr[0], iArr[1]);
            }
            Animator b = mo4660b(viewGroup, view3, nVar, nVar2);
            if (b == null) {
                ViewGroupOverlayUtils.m4518a(viewGroup, view3);
            } else if (!z) {
                if (view2 != null) {
                    view2.setTag(C5761R.C5762id.overlay_view, view3);
                }
                mo4736a(new Transition.C5780e() { // from class: com.transitionseverywhere.Visibility.1
                    @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
                    /* renamed from: b */
                    public void mo4583b(Transition transition) {
                        View view5 = view2;
                        if (view5 != null) {
                            view5.setTag(C5761R.C5762id.overlay_view, null);
                        }
                        ViewGroupOverlayUtils.m4518a(viewGroup, view3);
                    }
                });
            }
            return b;
        } else if (view == null) {
            return null;
        } else {
            if (this.f30964O == -1 && this.f30965P == -1) {
                z2 = false;
            }
            if (!z2) {
                i3 = view.getVisibility();
                C5840n.m4494a(view, 0);
            }
            Animator b2 = mo4660b(viewGroup, view, nVar, nVar2);
            if (b2 != null) {
                C5784a aVar = new C5784a(view, i2, z2);
                b2.addListener(aVar);
                C5817a.m4566a(b2, aVar);
                mo4736a(aVar);
            } else if (!z2) {
                C5840n.m4494a(view, i3);
            }
            return b2;
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public boolean mo4687a(C5811n nVar, C5811n nVar2) {
        if (nVar == null && nVar2 == null) {
            return false;
        }
        if (nVar != null && nVar2 != null && nVar2.f31094b.containsKey(f30962d) != nVar.f31094b.containsKey(f30962d)) {
            return false;
        }
        C5785b b = m4684b(nVar, nVar2);
        if (b.f30978a) {
            return b.f30980c == 0 || b.f30981d == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Visibility$a */
    /* loaded from: classes2.dex */
    public static class C5784a extends AnimatorListenerAdapter implements Transition.AbstractC5779d {

        /* renamed from: a */
        boolean f30971a = false;

        /* renamed from: b */
        private final boolean f30972b;

        /* renamed from: c */
        private final View f30973c;

        /* renamed from: d */
        private final int f30974d;

        /* renamed from: e */
        private final ViewGroup f30975e;

        /* renamed from: f */
        private boolean f30976f;

        /* renamed from: g */
        private boolean f30977g;

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: a */
        public void mo4584a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: e */
        public void mo4580e(Transition transition) {
        }

        public C5784a(View view, int i, boolean z) {
            this.f30973c = view;
            this.f30972b = z;
            this.f30974d = i;
            this.f30975e = (ViewGroup) view.getParent();
            m4679a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f30971a && !this.f30972b) {
                C5840n.m4494a(this.f30973c, this.f30974d);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f30971a && !this.f30972b) {
                C5840n.m4494a(this.f30973c, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f30971a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m4680a();
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: b */
        public void mo4583b(Transition transition) {
            m4680a();
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: c */
        public void mo4582c(Transition transition) {
            m4679a(false);
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: d */
        public void mo4581d(Transition transition) {
            m4679a(true);
        }

        /* renamed from: a */
        private void m4680a() {
            if (!this.f30971a) {
                if (this.f30972b) {
                    this.f30973c.setTag(C5761R.C5762id.transitionAlpha, Float.valueOf(this.f30973c.getAlpha()));
                    this.f30973c.setAlpha(0.0f);
                } else if (!this.f30977g) {
                    C5840n.m4494a(this.f30973c, this.f30974d);
                    ViewGroup viewGroup = this.f30975e;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                    this.f30977g = true;
                }
            }
            m4679a(false);
        }

        /* renamed from: a */
        private void m4679a(boolean z) {
            ViewGroup viewGroup;
            if (this.f30976f != z && (viewGroup = this.f30975e) != null && !this.f30972b) {
                this.f30976f = z;
                C5833l.m4503a(viewGroup, z);
            }
        }
    }
}
