package p006b.p058q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import p006b.p058q.AbstractC1315m;
import p006b.p058q.C1268a;

/* renamed from: b.q.j0 */
/* loaded from: classes.dex */
public abstract class AbstractC1307j0 extends AbstractC1315m {

    /* renamed from: M */
    private static final String[] f6214M = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: N */
    private int f6215N = 3;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.q.j0$a */
    /* loaded from: classes.dex */
    public class C1308a extends C1323n {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f6216a;

        /* renamed from: b */
        final /* synthetic */ View f6217b;

        /* renamed from: c */
        final /* synthetic */ View f6218c;

        C1308a(ViewGroup viewGroup, View view, View view2) {
            this.f6216a = viewGroup;
            this.f6217b = view;
            this.f6218c = view2;
        }

        @Override // p006b.p058q.C1323n, p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: b */
        public void mo21001b(AbstractC1315m abstractC1315m) {
            C1337x.m20954a(this.f6216a).mo20955d(this.f6217b);
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: c */
        public void mo20961c(AbstractC1315m abstractC1315m) {
            this.f6218c.setTag(C1306j.f6211b, null);
            C1337x.m20954a(this.f6216a).mo20955d(this.f6217b);
            abstractC1315m.mo20991P(this);
        }

        @Override // p006b.p058q.C1323n, p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: e */
        public void mo20999e(AbstractC1315m abstractC1315m) {
            if (this.f6217b.getParent() == null) {
                C1337x.m20954a(this.f6216a).mo20956c(this.f6217b);
            } else {
                AbstractC1307j0.this.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.q.j0$b */
    /* loaded from: classes.dex */
    public static class C1309b extends AnimatorListenerAdapter implements AbstractC1315m.AbstractC1321f, C1268a.AbstractC1269a {

        /* renamed from: a */
        private final View f6220a;

        /* renamed from: b */
        private final int f6221b;

        /* renamed from: c */
        private final ViewGroup f6222c;

        /* renamed from: d */
        private final boolean f6223d;

        /* renamed from: e */
        private boolean f6224e;

        /* renamed from: f */
        boolean f6225f = false;

        C1309b(View view, int i, boolean z) {
            this.f6220a = view;
            this.f6221b = i;
            this.f6222c = (ViewGroup) view.getParent();
            this.f6223d = z;
            m21040g(true);
        }

        /* renamed from: f */
        private void m21041f() {
            if (!this.f6225f) {
                C1285c0.m21087h(this.f6220a, this.f6221b);
                ViewGroup viewGroup = this.f6222c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m21040g(false);
        }

        /* renamed from: g */
        private void m21040g(boolean z) {
            ViewGroup viewGroup;
            if (!this.f6223d || this.f6224e == z || (viewGroup = this.f6222c) == null) {
                return;
            }
            this.f6224e = z;
            C1337x.m20952c(viewGroup, z);
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: a */
        public void mo20962a(AbstractC1315m abstractC1315m) {
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: b */
        public void mo21001b(AbstractC1315m abstractC1315m) {
            m21040g(false);
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: c */
        public void mo20961c(AbstractC1315m abstractC1315m) {
            m21041f();
            abstractC1315m.mo20991P(this);
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: d */
        public void mo21000d(AbstractC1315m abstractC1315m) {
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: e */
        public void mo20999e(AbstractC1315m abstractC1315m) {
            m21040g(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6225f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m21041f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, p006b.p058q.C1268a.AbstractC1269a
        public void onAnimationPause(Animator animator) {
            if (!this.f6225f) {
                C1285c0.m21087h(this.f6220a, this.f6221b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, p006b.p058q.C1268a.AbstractC1269a
        public void onAnimationResume(Animator animator) {
            if (!this.f6225f) {
                C1285c0.m21087h(this.f6220a, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.q.j0$c */
    /* loaded from: classes.dex */
    public static class C1310c {

        /* renamed from: a */
        boolean f6226a;

        /* renamed from: b */
        boolean f6227b;

        /* renamed from: c */
        int f6228c;

        /* renamed from: d */
        int f6229d;

        /* renamed from: e */
        ViewGroup f6230e;

        /* renamed from: f */
        ViewGroup f6231f;

        C1310c() {
        }
    }

    /* renamed from: h0 */
    private void m21048h0(C1332s c1332s) {
        c1332s.f6299a.put("android:visibility:visibility", Integer.valueOf(c1332s.f6300b.getVisibility()));
        c1332s.f6299a.put("android:visibility:parent", c1332s.f6300b.getParent());
        int[] iArr = new int[2];
        c1332s.f6300b.getLocationOnScreen(iArr);
        c1332s.f6299a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
        if (r9 == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
        if (r0.f6230e == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
        if (r0.f6228c == 0) goto L25;
     */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C1310c m21047i0(C1332s c1332s, C1332s c1332s2) {
        C1310c c1310c = new C1310c();
        c1310c.f6226a = false;
        c1310c.f6227b = false;
        if (c1332s == null || !c1332s.f6299a.containsKey("android:visibility:visibility")) {
            c1310c.f6228c = -1;
            c1310c.f6230e = null;
        } else {
            c1310c.f6228c = ((Integer) c1332s.f6299a.get("android:visibility:visibility")).intValue();
            c1310c.f6230e = (ViewGroup) c1332s.f6299a.get("android:visibility:parent");
        }
        if (c1332s2 == null || !c1332s2.f6299a.containsKey("android:visibility:visibility")) {
            c1310c.f6229d = -1;
            c1310c.f6231f = null;
        } else {
            c1310c.f6229d = ((Integer) c1332s2.f6299a.get("android:visibility:visibility")).intValue();
            c1310c.f6231f = (ViewGroup) c1332s2.f6299a.get("android:visibility:parent");
        }
        if (c1332s == null || c1332s2 == null) {
            if (c1332s != null || c1310c.f6229d != 0) {
                if (c1332s2 == null) {
                }
                return c1310c;
            }
            c1310c.f6227b = true;
        } else {
            int i = c1310c.f6228c;
            int i2 = c1310c.f6229d;
            if (i == i2 && c1310c.f6230e == c1310c.f6231f) {
                return c1310c;
            }
            if (i != i2) {
                if (i != 0) {
                }
                c1310c.f6227b = false;
            } else {
                if (c1310c.f6231f != null) {
                }
                c1310c.f6227b = false;
            }
        }
        c1310c.f6226a = true;
        return c1310c;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: D */
    public String[] mo21032D() {
        return f6214M;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: F */
    public boolean mo21030F(C1332s c1332s, C1332s c1332s2) {
        if (c1332s == null && c1332s2 == null) {
            return false;
        }
        if (c1332s != null && c1332s2 != null && c1332s2.f6299a.containsKey("android:visibility:visibility") != c1332s.f6299a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C1310c m21047i0 = m21047i0(c1332s, c1332s2);
        if (!m21047i0.f6226a) {
            return false;
        }
        return m21047i0.f6228c == 0 || m21047i0.f6229d == 0;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: f */
    public void mo9315f(C1332s c1332s) {
        m21048h0(c1332s);
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: i */
    public void mo9313i(C1332s c1332s) {
        m21048h0(c1332s);
    }

    /* renamed from: j0 */
    public abstract Animator mo21046j0(ViewGroup viewGroup, View view, C1332s c1332s, C1332s c1332s2);

    /* renamed from: k0 */
    public Animator m21045k0(ViewGroup viewGroup, C1332s c1332s, int i, C1332s c1332s2, int i2) {
        if ((this.f6215N & 1) != 1 || c1332s2 == null) {
            return null;
        }
        if (c1332s == null) {
            View view = (View) c1332s2.f6300b.getParent();
            if (m21047i0(m21009t(view, false), m21031E(view, false)).f6226a) {
                return null;
            }
        }
        return mo21046j0(viewGroup, c1332s2.f6300b, c1332s, c1332s2);
    }

    /* renamed from: l0 */
    public abstract Animator mo21044l0(ViewGroup viewGroup, View view, C1332s c1332s, C1332s c1332s2);

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
        if (r17.f6272z != false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004a  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator m21043m0(ViewGroup viewGroup, C1332s c1332s, int i, C1332s c1332s2, int i2) {
        View view;
        boolean z;
        boolean z2;
        View view2;
        if ((this.f6215N & 2) == 2 && c1332s != null) {
            View view3 = c1332s.f6300b;
            View view4 = c1332s2 != null ? c1332s2.f6300b : null;
            int i3 = C1306j.f6211b;
            View view5 = (View) view3.getTag(i3);
            if (view5 != null) {
                view2 = null;
                z2 = true;
            } else if (view4 == null || view4.getParent() == null) {
                if (view4 != null) {
                    view = null;
                    z = false;
                    if (z) {
                        if (view3.getParent() != null) {
                            if (view3.getParent() instanceof View) {
                                View view6 = (View) view3.getParent();
                                if (!m21047i0(m21031E(view6, true), m21009t(view6, true)).f6226a) {
                                    view4 = C1331r.m20960a(viewGroup, view3, view6);
                                } else {
                                    int id = view6.getId();
                                    if (view6.getParent() == null) {
                                        if (id != -1) {
                                            if (viewGroup.findViewById(id) != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        view2 = view;
                        z2 = false;
                        view5 = view3;
                    }
                    z2 = false;
                    View view7 = view;
                    view5 = view4;
                    view2 = view7;
                }
                view4 = null;
                view = null;
                z = true;
                if (z) {
                }
                z2 = false;
                View view72 = view;
                view5 = view4;
                view2 = view72;
            } else {
                if (i2 == 4 || view3 == view4) {
                    view = view4;
                    z = false;
                    view4 = null;
                    if (z) {
                    }
                    z2 = false;
                    View view722 = view;
                    view5 = view4;
                    view2 = view722;
                }
                view4 = null;
                view = null;
                z = true;
                if (z) {
                }
                z2 = false;
                View view7222 = view;
                view5 = view4;
                view2 = view7222;
            }
            if (view5 == null) {
                if (view2 == null) {
                    return null;
                }
                int visibility = view2.getVisibility();
                C1285c0.m21087h(view2, 0);
                Animator mo21044l0 = mo21044l0(viewGroup, view2, c1332s, c1332s2);
                if (mo21044l0 != null) {
                    C1309b c1309b = new C1309b(view2, i2, true);
                    mo21044l0.addListener(c1309b);
                    C1268a.m21115a(mo21044l0, c1309b);
                    mo20986a(c1309b);
                } else {
                    C1285c0.m21087h(view2, visibility);
                }
                return mo21044l0;
            }
            if (!z2) {
                int[] iArr = (int[]) c1332s.f6299a.get("android:visibility:screenLocation");
                int i4 = iArr[0];
                int i5 = iArr[1];
                int[] iArr2 = new int[2];
                viewGroup.getLocationOnScreen(iArr2);
                view5.offsetLeftAndRight((i4 - iArr2[0]) - view5.getLeft());
                view5.offsetTopAndBottom((i5 - iArr2[1]) - view5.getTop());
                C1337x.m20954a(viewGroup).mo20956c(view5);
            }
            Animator mo21044l02 = mo21044l0(viewGroup, view5, c1332s, c1332s2);
            if (!z2) {
                if (mo21044l02 == null) {
                    C1337x.m20954a(viewGroup).mo20955d(view5);
                } else {
                    view3.setTag(i3, view5);
                    mo20986a(new C1308a(viewGroup, view5, view3));
                }
            }
            return mo21044l02;
        }
        return null;
    }

    @Override // p006b.p058q.AbstractC1315m
    /* renamed from: n */
    public Animator mo9312n(ViewGroup viewGroup, C1332s c1332s, C1332s c1332s2) {
        C1310c m21047i0 = m21047i0(c1332s, c1332s2);
        if (m21047i0.f6226a) {
            if (m21047i0.f6230e == null && m21047i0.f6231f == null) {
                return null;
            }
            return m21047i0.f6227b ? m21045k0(viewGroup, c1332s, m21047i0.f6228c, c1332s2, m21047i0.f6229d) : m21043m0(viewGroup, c1332s, m21047i0.f6228c, c1332s2, m21047i0.f6229d);
        }
        return null;
    }

    /* renamed from: n0 */
    public void m21042n0(int i) {
        if ((i & (-4)) == 0) {
            this.f6215N = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }
}
