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
import com.transitionseverywhere.utils.C6889a;
import com.transitionseverywhere.utils.C6905l;
import com.transitionseverywhere.utils.C6912n;
import com.transitionseverywhere.utils.ViewGroupOverlayUtils;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Visibility extends Transition {

    /* renamed from: M */
    public static final int f34591M = 1;

    /* renamed from: N */
    public static final int f34592N = 2;

    /* renamed from: e */
    protected static final String f34596e = "android:visibility:screenLocation";

    /* renamed from: d */
    static final String f34595d = "android:visibility:visibility";

    /* renamed from: a */
    private static final String f34593a = "android:visibility:parent";

    /* renamed from: b */
    private static final String[] f34594b = {f34595d, f34593a};

    /* renamed from: c */
    private int f34599c = 3;

    /* renamed from: O */
    private int f34597O = -1;

    /* renamed from: P */
    private int f34598P = -1;

    /* renamed from: a */
    public Animator mo4577a(ViewGroup viewGroup, View view, C6883n nVar, C6883n nVar2) {
        return null;
    }

    /* renamed from: b */
    public Animator mo4576b(ViewGroup viewGroup, View view, C6883n nVar, C6883n nVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Visibility$b */
    /* loaded from: classes2.dex */
    public static class C6857b {

        /* renamed from: a */
        boolean f34611a;

        /* renamed from: b */
        boolean f34612b;

        /* renamed from: c */
        int f34613c;

        /* renamed from: d */
        int f34614d;

        /* renamed from: e */
        ViewGroup f34615e;

        /* renamed from: f */
        ViewGroup f34616f;

        private C6857b() {
        }
    }

    public Visibility() {
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.VisibilityTransition);
        int i = obtainStyledAttributes.getInt(C6833R.styleable.VisibilityTransition_transitionVisibilityMode, 0);
        obtainStyledAttributes.recycle();
        if (i != 0) {
            m4602b(i);
        }
    }

    /* renamed from: b */
    public Visibility m4602b(int i) {
        if ((i & (-4)) == 0) {
            this.f34599c = i;
            return this;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    /* renamed from: c */
    public int m4599c() {
        return this.f34599c;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4594a() {
        return f34594b;
    }

    /* renamed from: a */
    private void m4604a(C6883n nVar, int i) {
        if (i == -1) {
            i = nVar.f34726a.getVisibility();
        }
        nVar.f34727b.put(f34595d, Integer.valueOf(i));
        nVar.f34727b.put(f34593a, nVar.f34726a.getParent());
        int[] iArr = new int[2];
        nVar.f34726a.getLocationOnScreen(iArr);
        nVar.f34727b.put(f34596e, iArr);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4604a(nVar, this.f34597O);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4604a(nVar, this.f34598P);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo4598c(int i, boolean z) {
        if (z) {
            this.f34597O = i;
        } else {
            this.f34598P = i;
        }
    }

    /* renamed from: d */
    public boolean m4597d(C6883n nVar) {
        if (nVar == null) {
            return false;
        }
        return ((Integer) nVar.f34727b.get(f34595d)).intValue() == 0 && ((View) nVar.f34727b.get(f34593a)) != null;
    }

    /* renamed from: b */
    private static C6857b m4600b(C6883n nVar, C6883n nVar2) {
        C6857b bVar = new C6857b();
        bVar.f34611a = false;
        bVar.f34612b = false;
        if (nVar == null || !nVar.f34727b.containsKey(f34595d)) {
            bVar.f34613c = -1;
            bVar.f34615e = null;
        } else {
            bVar.f34613c = ((Integer) nVar.f34727b.get(f34595d)).intValue();
            bVar.f34615e = (ViewGroup) nVar.f34727b.get(f34593a);
        }
        if (nVar2 == null || !nVar2.f34727b.containsKey(f34595d)) {
            bVar.f34614d = -1;
            bVar.f34616f = null;
        } else {
            bVar.f34614d = ((Integer) nVar2.f34727b.get(f34595d)).intValue();
            bVar.f34616f = (ViewGroup) nVar2.f34727b.get(f34593a);
        }
        if (nVar == null || nVar2 == null) {
            if (nVar == null && bVar.f34614d == 0) {
                bVar.f34612b = true;
                bVar.f34611a = true;
            } else if (nVar2 == null && bVar.f34613c == 0) {
                bVar.f34612b = false;
                bVar.f34611a = true;
            }
        } else if (bVar.f34613c == bVar.f34614d && bVar.f34615e == bVar.f34616f) {
            return bVar;
        } else {
            if (bVar.f34613c != bVar.f34614d) {
                if (bVar.f34613c == 0) {
                    bVar.f34612b = false;
                    bVar.f34611a = true;
                } else if (bVar.f34614d == 0) {
                    bVar.f34612b = true;
                    bVar.f34611a = true;
                }
            } else if (bVar.f34615e != bVar.f34616f) {
                if (bVar.f34616f == null) {
                    bVar.f34612b = false;
                    bVar.f34611a = true;
                } else if (bVar.f34615e == null) {
                    bVar.f34612b = true;
                    bVar.f34611a = true;
                }
            }
        }
        return bVar;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        C6857b b = m4600b(nVar, nVar2);
        if (!b.f34611a) {
            return null;
        }
        if (b.f34615e == null && b.f34616f == null) {
            return null;
        }
        if (b.f34612b) {
            return m4605a(viewGroup, nVar, b.f34613c, nVar2, b.f34614d);
        }
        return m4601b(viewGroup, nVar, b.f34613c, nVar2, b.f34614d);
    }

    /* renamed from: a */
    public Animator m4605a(ViewGroup viewGroup, C6883n nVar, int i, C6883n nVar2, int i2) {
        if ((this.f34599c & 1) != 1 || nVar2 == null) {
            return null;
        }
        boolean z = false;
        if (nVar == null) {
            View view = (View) nVar2.f34726a.getParent();
            if (m4600b(m4684d(view, false), m4686c(view, false)).f34611a) {
                return null;
            }
        }
        if (!(this.f34597O == -1 && this.f34598P == -1)) {
            z = true;
        }
        if (z) {
            Object tag = nVar2.f34726a.getTag(C6833R.C6834id.transitionAlpha);
            if (tag instanceof Float) {
                nVar2.f34726a.setAlpha(((Float) tag).floatValue());
                nVar2.f34726a.setTag(C6833R.C6834id.transitionAlpha, null);
            }
        }
        return mo4577a(viewGroup, nVar2.f34726a, nVar, nVar2);
    }

    /* renamed from: b */
    public Animator m4601b(final ViewGroup viewGroup, C6883n nVar, int i, C6883n nVar2, int i2) {
        boolean z;
        View view;
        int id;
        if ((this.f34599c & 2) != 2) {
            return null;
        }
        final View view2 = nVar != null ? nVar.f34726a : null;
        final View view3 = nVar2 != null ? nVar2.f34726a : null;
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
                if (view2.getTag(C6833R.C6834id.overlay_view) != null) {
                    view3 = (View) view2.getTag(C6833R.C6834id.overlay_view);
                    view = null;
                    z = true;
                } else {
                    if (view2.getParent() != null) {
                        if (view2.getParent() instanceof View) {
                            View view4 = (View) view2.getParent();
                            if (!m4600b(m4686c(view4, true), m4684d(view4, true)).f34611a) {
                                view3 = C6882m.m4504a(viewGroup, view2, view4);
                            } else {
                                view3 = (view4.getParent() != null || (id = view4.getId()) == -1 || viewGroup.findViewById(id) == null || !this.f34544D) ? null : view2;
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
            int[] iArr = (int[]) nVar.f34727b.get(f34596e);
            if (!z) {
                ViewGroupOverlayUtils.m4433a(viewGroup, view3, iArr[0], iArr[1]);
            }
            Animator b = mo4576b(viewGroup, view3, nVar, nVar2);
            if (b == null) {
                ViewGroupOverlayUtils.m4434a(viewGroup, view3);
            } else if (!z) {
                if (view2 != null) {
                    view2.setTag(C6833R.C6834id.overlay_view, view3);
                }
                mo4652a(new Transition.C6852e() { // from class: com.transitionseverywhere.Visibility.1
                    @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
                    /* renamed from: b */
                    public void mo4499b(Transition transition) {
                        View view5 = view2;
                        if (view5 != null) {
                            view5.setTag(C6833R.C6834id.overlay_view, null);
                        }
                        ViewGroupOverlayUtils.m4434a(viewGroup, view3);
                    }
                });
            }
            return b;
        } else if (view == null) {
            return null;
        } else {
            if (this.f34597O == -1 && this.f34598P == -1) {
                z2 = false;
            }
            if (!z2) {
                i3 = view.getVisibility();
                C6912n.m4410a(view, 0);
            }
            Animator b2 = mo4576b(viewGroup, view, nVar, nVar2);
            if (b2 != null) {
                C6856a aVar = new C6856a(view, i2, z2);
                b2.addListener(aVar);
                C6889a.m4482a(b2, aVar);
                mo4652a(aVar);
            } else if (!z2) {
                C6912n.m4410a(view, i3);
            }
            return b2;
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public boolean mo4603a(C6883n nVar, C6883n nVar2) {
        if (nVar == null && nVar2 == null) {
            return false;
        }
        if (nVar != null && nVar2 != null && nVar2.f34727b.containsKey(f34595d) != nVar.f34727b.containsKey(f34595d)) {
            return false;
        }
        C6857b b = m4600b(nVar, nVar2);
        if (b.f34611a) {
            return b.f34613c == 0 || b.f34614d == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Visibility$a */
    /* loaded from: classes2.dex */
    public static class C6856a extends AnimatorListenerAdapter implements Transition.AbstractC6851d {

        /* renamed from: a */
        boolean f34604a = false;

        /* renamed from: b */
        private final boolean f34605b;

        /* renamed from: c */
        private final View f34606c;

        /* renamed from: d */
        private final int f34607d;

        /* renamed from: e */
        private final ViewGroup f34608e;

        /* renamed from: f */
        private boolean f34609f;

        /* renamed from: g */
        private boolean f34610g;

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: a */
        public void mo4500a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: e */
        public void mo4496e(Transition transition) {
        }

        public C6856a(View view, int i, boolean z) {
            this.f34606c = view;
            this.f34605b = z;
            this.f34607d = i;
            this.f34608e = (ViewGroup) view.getParent();
            m4595a(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f34604a && !this.f34605b) {
                C6912n.m4410a(this.f34606c, this.f34607d);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f34604a && !this.f34605b) {
                C6912n.m4410a(this.f34606c, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f34604a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m4596a();
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: b */
        public void mo4499b(Transition transition) {
            m4596a();
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: c */
        public void mo4498c(Transition transition) {
            m4595a(false);
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: d */
        public void mo4497d(Transition transition) {
            m4595a(true);
        }

        /* renamed from: a */
        private void m4596a() {
            if (!this.f34604a) {
                if (this.f34605b) {
                    this.f34606c.setTag(C6833R.C6834id.transitionAlpha, Float.valueOf(this.f34606c.getAlpha()));
                    this.f34606c.setAlpha(0.0f);
                } else if (!this.f34610g) {
                    C6912n.m4410a(this.f34606c, this.f34607d);
                    ViewGroup viewGroup = this.f34608e;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                    this.f34610g = true;
                }
            }
            m4595a(false);
        }

        /* renamed from: a */
        private void m4595a(boolean z) {
            ViewGroup viewGroup;
            if (this.f34609f != z && (viewGroup = this.f34608e) != null && !this.f34605b) {
                this.f34609f = z;
                C6905l.m4419a(viewGroup, z);
            }
        }
    }
}
