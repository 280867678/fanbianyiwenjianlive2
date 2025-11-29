package p006b.p058q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import p006b.p058q.AbstractC1297m;
import p006b.p058q.C1250a;

/* renamed from: b.q.j0 */
/* loaded from: classes.dex */
public abstract class AbstractC1289j0 extends AbstractC1297m {

    /* renamed from: M */
    private static final String[] f6208M = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: N */
    private int f6209N = 3;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.q.j0$a */
    /* loaded from: classes.dex */
    public class C1290a extends C1305n {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f6210a;

        /* renamed from: b */
        final /* synthetic */ View f6211b;

        /* renamed from: c */
        final /* synthetic */ View f6212c;

        C1290a(ViewGroup viewGroup, View view, View view2) {
            this.f6210a = viewGroup;
            this.f6211b = view;
            this.f6212c = view2;
        }

        @Override // p006b.p058q.C1305n, p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: b */
        public void mo6401b(AbstractC1297m abstractC1297m) {
            C1319x.m7070a(this.f6210a).mo6509d(this.f6211b);
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: c */
        public void mo6402c(AbstractC1297m abstractC1297m) {
            this.f6212c.setTag(C1288j.f6205b, null);
            C1319x.m7070a(this.f6210a).mo6509d(this.f6211b);
            abstractC1297m.mo6455P(this);
        }

        @Override // p006b.p058q.C1305n, p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: e */
        public void mo6404e(AbstractC1297m abstractC1297m) {
            if (this.f6211b.getParent() == null) {
                C1319x.m7070a(this.f6210a).mo6508c(this.f6211b);
            } else {
                AbstractC1289j0.this.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.q.j0$b */
    /* loaded from: classes.dex */
    public static class C1291b extends AnimatorListenerAdapter implements AbstractC1297m.AbstractC1303f, C1250a.AbstractC1251a {

        /* renamed from: a */
        private final View f6214a;

        /* renamed from: b */
        private final int f6215b;

        /* renamed from: c */
        private final ViewGroup f6216c;

        /* renamed from: d */
        private final boolean f6217d;

        /* renamed from: e */
        private boolean f6218e;

        /* renamed from: f */
        boolean f6219f = false;

        C1291b(View view, int i, boolean z) {
            this.f6214a = view;
            this.f6215b = i;
            this.f6216c = (ViewGroup) view.getParent();
            this.f6217d = z;
            m6943g(true);
        }

        /* renamed from: f */
        private void m6942f() {
            if (!this.f6219f) {
                C1267c0.m6862h(this.f6214a, this.f6215b);
                ViewGroup viewGroup = this.f6216c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m6943g(false);
        }

        /* renamed from: g */
        private void m6943g(boolean z) {
            ViewGroup viewGroup;
            if (!this.f6217d || this.f6218e == z || (viewGroup = this.f6216c) == null) {
                return;
            }
            this.f6218e = z;
            C1319x.m7072c(viewGroup, z);
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: a */
        public void mo6423a(AbstractC1297m abstractC1297m) {
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: b */
        public void mo6401b(AbstractC1297m abstractC1297m) {
            m6943g(false);
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: c */
        public void mo6402c(AbstractC1297m abstractC1297m) {
            m6942f();
            abstractC1297m.mo6455P(this);
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: d */
        public void mo6403d(AbstractC1297m abstractC1297m) {
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: e */
        public void mo6404e(AbstractC1297m abstractC1297m) {
            m6943g(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6219f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m6942f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, p006b.p058q.C1250a.AbstractC1251a
        public void onAnimationPause(Animator animator) {
            if (!this.f6219f) {
                C1267c0.m6862h(this.f6214a, this.f6215b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, p006b.p058q.C1250a.AbstractC1251a
        public void onAnimationResume(Animator animator) {
            if (!this.f6219f) {
                C1267c0.m6862h(this.f6214a, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.q.j0$c */
    /* loaded from: classes.dex */
    public static class C1292c {

        /* renamed from: a */
        boolean f6220a;

        /* renamed from: b */
        boolean f6221b;

        /* renamed from: c */
        int f6222c;

        /* renamed from: d */
        int f6223d;

        /* renamed from: e */
        ViewGroup f6224e;

        /* renamed from: f */
        ViewGroup f6225f;

        C1292c() {
        }
    }

    /* renamed from: h0 */
    private void m6927h0(C1314s c1314s) {
        c1314s.f6293a.put("android:visibility:visibility", Integer.valueOf(c1314s.f6294b.getVisibility()));
        c1314s.f6293a.put("android:visibility:parent", c1314s.f6294b.getParent());
        int[] iArr = new int[2];
        c1314s.f6294b.getLocationOnScreen(iArr);
        c1314s.f6293a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
        if (r9 == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
        if (r0.f6224e == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
        if (r0.f6222c == 0) goto L25;
     */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C1292c m6928i0(C1314s c1314s, C1314s c1314s2) {
        C1292c c1292c = new C1292c();
        c1292c.f6220a = false;
        c1292c.f6221b = false;
        if (c1314s == null || !c1314s.f6293a.containsKey("android:visibility:visibility")) {
            c1292c.f6222c = -1;
            c1292c.f6224e = null;
        } else {
            c1292c.f6222c = ((Integer) c1314s.f6293a.get("android:visibility:visibility")).intValue();
            c1292c.f6224e = (ViewGroup) c1314s.f6293a.get("android:visibility:parent");
        }
        if (c1314s2 == null || !c1314s2.f6293a.containsKey("android:visibility:visibility")) {
            c1292c.f6223d = -1;
            c1292c.f6225f = null;
        } else {
            c1292c.f6223d = ((Integer) c1314s2.f6293a.get("android:visibility:visibility")).intValue();
            c1292c.f6225f = (ViewGroup) c1314s2.f6293a.get("android:visibility:parent");
        }
        if (c1314s == null || c1314s2 == null) {
            if (c1314s != null || c1292c.f6223d != 0) {
                if (c1314s2 == null) {
                }
                return c1292c;
            }
            c1292c.f6221b = true;
        } else {
            int i = c1292c.f6222c;
            int i2 = c1292c.f6223d;
            if (i == i2 && c1292c.f6224e == c1292c.f6225f) {
                return c1292c;
            }
            if (i != i2) {
                if (i != 0) {
                }
                c1292c.f6221b = false;
            } else {
                if (c1292c.f6225f != null) {
                }
                c1292c.f6221b = false;
            }
        }
        c1292c.f6220a = true;
        return c1292c;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: D */
    public String[] mo6370D() {
        return f6208M;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: F */
    public boolean mo6433F(C1314s c1314s, C1314s c1314s2) {
        if (c1314s == null && c1314s2 == null) {
            return false;
        }
        if (c1314s != null && c1314s2 != null && c1314s2.f6293a.containsKey("android:visibility:visibility") != c1314s.f6293a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C1292c m6928i0 = m6928i0(c1314s, c1314s2);
        if (!m6928i0.f6220a) {
            return false;
        }
        return m6928i0.f6222c == 0 || m6928i0.f6223d == 0;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: f */
    public void mo6371f(C1314s c1314s) {
        m6927h0(c1314s);
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: i */
    public void mo6372i(C1314s c1314s) {
        m6927h0(c1314s);
    }

    /* renamed from: j0 */
    public abstract Animator mo6415j0(ViewGroup viewGroup, View view, C1314s c1314s, C1314s c1314s2);

    /* renamed from: k0 */
    public Animator mo6434k0(ViewGroup viewGroup, C1314s c1314s, int i, C1314s c1314s2, int i2) {
        if ((this.f6209N & 1) != 1 || c1314s2 == null) {
            return null;
        }
        if (c1314s == null) {
            View view = (View) c1314s2.f6294b.getParent();
            if (m6928i0(mo6481t(view, false), mo6451E(view, false)).f6220a) {
                return null;
            }
        }
        return mo6415j0(viewGroup, c1314s2.f6294b, c1314s, c1314s2);
    }

    /* renamed from: l0 */
    public abstract Animator mo6416l0(ViewGroup viewGroup, View view, C1314s c1314s, C1314s c1314s2);

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
        if (r17.f6266z != false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004a  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator mo6435m0(ViewGroup viewGroup, C1314s c1314s, int i, C1314s c1314s2, int i2) {
        View view;
        boolean z;
        boolean z2;
        View view2;
        if ((this.f6209N & 2) == 2 && c1314s != null) {
            View view3 = c1314s.f6294b;
            View view4 = c1314s2 != null ? c1314s2.f6294b : null;
            int i3 = C1288j.f6205b;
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
                                if (!m6928i0(mo6451E(view6, true), mo6481t(view6, true)).f6220a) {
                                    view4 = C1313r.m7058a(viewGroup, view3, view6);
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
                C1267c0.m6862h(view2, 0);
                Animator mo6416l0 = mo6416l0(viewGroup, view2, c1314s, c1314s2);
                if (mo6416l0 != null) {
                    C1291b c1291b = new C1291b(view2, i2, true);
                    mo6416l0.addListener(c1291b);
                    C1250a.m6822a(mo6416l0, c1291b);
                    mo6460a(c1291b);
                } else {
                    C1267c0.m6862h(view2, visibility);
                }
                return mo6416l0;
            }
            if (!z2) {
                int[] iArr = (int[]) c1314s.f6293a.get("android:visibility:screenLocation");
                int i4 = iArr[0];
                int i5 = iArr[1];
                int[] iArr2 = new int[2];
                viewGroup.getLocationOnScreen(iArr2);
                view5.offsetLeftAndRight((i4 - iArr2[0]) - view5.getLeft());
                view5.offsetTopAndBottom((i5 - iArr2[1]) - view5.getTop());
                C1319x.m7070a(viewGroup).mo6508c(view5);
            }
            Animator mo6416l02 = mo6416l0(viewGroup, view5, c1314s, c1314s2);
            if (!z2) {
                if (mo6416l02 == null) {
                    C1319x.m7070a(viewGroup).mo6509d(view5);
                } else {
                    view3.setTag(i3, view5);
                    mo6460a(new C1290a(viewGroup, view5, view3));
                }
            }
            return mo6416l02;
        }
        return null;
    }

    @Override // p006b.p058q.AbstractC1297m
    /* renamed from: n */
    public Animator mo6373n(ViewGroup viewGroup, C1314s c1314s, C1314s c1314s2) {
        C1292c m6928i0 = m6928i0(c1314s, c1314s2);
        if (m6928i0.f6220a) {
            if (m6928i0.f6224e == null && m6928i0.f6225f == null) {
                return null;
            }
            return m6928i0.f6221b ? mo6434k0(viewGroup, c1314s, m6928i0.f6222c, c1314s2, m6928i0.f6223d) : mo6435m0(viewGroup, c1314s, m6928i0.f6222c, c1314s2, m6928i0.f6223d);
        }
        return null;
    }

    /* renamed from: n0 */
    public void mo6436n0(int i) {
        if ((i & (-4)) == 0) {
            this.f6209N = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }
}
