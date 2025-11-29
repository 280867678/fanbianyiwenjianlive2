package p006b.p058q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import p006b.p058q.AbstractC1323m;
import p006b.p058q.C1276a;

/* renamed from: b.q.j0 */
/* loaded from: classes.dex */
public abstract class AbstractC1315j0 extends AbstractC1323m {

    /* renamed from: M */
    private static final String[] f6201M = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: N */
    private int f6202N = 3;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.q.j0$a */
    /* loaded from: classes.dex */
    public class C1316a extends C1331n {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f6203a;

        /* renamed from: b */
        final /* synthetic */ View f6204b;

        /* renamed from: c */
        final /* synthetic */ View f6205c;

        C1316a(ViewGroup viewGroup, View view, View view2) {
            this.f6203a = viewGroup;
            this.f6204b = view;
            this.f6205c = view2;
        }

        @Override // p006b.p058q.C1331n, p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: b */
        public void mo22046b(AbstractC1323m abstractC1323m) {
            C1345x.m21999a(this.f6203a).mo22000d(this.f6204b);
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: c */
        public void mo22006c(AbstractC1323m abstractC1323m) {
            this.f6205c.setTag(C1314j.f6198b, null);
            C1345x.m21999a(this.f6203a).mo22000d(this.f6204b);
            abstractC1323m.mo22036P(this);
        }

        @Override // p006b.p058q.C1331n, p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: e */
        public void mo22044e(AbstractC1323m abstractC1323m) {
            if (this.f6204b.getParent() == null) {
                C1345x.m21999a(this.f6203a).mo22001c(this.f6204b);
            } else {
                AbstractC1315j0.this.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.q.j0$b */
    /* loaded from: classes.dex */
    public static class C1317b extends AnimatorListenerAdapter implements AbstractC1323m.AbstractC1329f, C1276a.AbstractC1277a {

        /* renamed from: a */
        private final View f6207a;

        /* renamed from: b */
        private final int f6208b;

        /* renamed from: c */
        private final ViewGroup f6209c;

        /* renamed from: d */
        private final boolean f6210d;

        /* renamed from: e */
        private boolean f6211e;

        /* renamed from: f */
        boolean f6212f = false;

        C1317b(View view, int i, boolean z) {
            this.f6207a = view;
            this.f6208b = i;
            this.f6209c = (ViewGroup) view.getParent();
            this.f6210d = z;
            m22085g(true);
        }

        /* renamed from: f */
        private void m22086f() {
            if (!this.f6212f) {
                C1293c0.m22132h(this.f6207a, this.f6208b);
                ViewGroup viewGroup = this.f6209c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m22085g(false);
        }

        /* renamed from: g */
        private void m22085g(boolean z) {
            ViewGroup viewGroup;
            if (!this.f6210d || this.f6211e == z || (viewGroup = this.f6209c) == null) {
                return;
            }
            this.f6211e = z;
            C1345x.m21997c(viewGroup, z);
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: a */
        public void mo22007a(AbstractC1323m abstractC1323m) {
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: b */
        public void mo22046b(AbstractC1323m abstractC1323m) {
            m22085g(false);
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: c */
        public void mo22006c(AbstractC1323m abstractC1323m) {
            m22086f();
            abstractC1323m.mo22036P(this);
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: d */
        public void mo22045d(AbstractC1323m abstractC1323m) {
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: e */
        public void mo22044e(AbstractC1323m abstractC1323m) {
            m22085g(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6212f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m22086f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, p006b.p058q.C1276a.AbstractC1277a
        public void onAnimationPause(Animator animator) {
            if (!this.f6212f) {
                C1293c0.m22132h(this.f6207a, this.f6208b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, p006b.p058q.C1276a.AbstractC1277a
        public void onAnimationResume(Animator animator) {
            if (!this.f6212f) {
                C1293c0.m22132h(this.f6207a, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.q.j0$c */
    /* loaded from: classes.dex */
    public static class C1318c {

        /* renamed from: a */
        boolean f6213a;

        /* renamed from: b */
        boolean f6214b;

        /* renamed from: c */
        int f6215c;

        /* renamed from: d */
        int f6216d;

        /* renamed from: e */
        ViewGroup f6217e;

        /* renamed from: f */
        ViewGroup f6218f;

        C1318c() {
        }
    }

    /* renamed from: h0 */
    private void m22093h0(C1340s c1340s) {
        c1340s.f6286a.put("android:visibility:visibility", Integer.valueOf(c1340s.f6287b.getVisibility()));
        c1340s.f6286a.put("android:visibility:parent", c1340s.f6287b.getParent());
        int[] iArr = new int[2];
        c1340s.f6287b.getLocationOnScreen(iArr);
        c1340s.f6286a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
        if (r9 == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
        if (r0.f6217e == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
        if (r0.f6215c == 0) goto L25;
     */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C1318c m22092i0(C1340s c1340s, C1340s c1340s2) {
        C1318c c1318c = new C1318c();
        c1318c.f6213a = false;
        c1318c.f6214b = false;
        if (c1340s == null || !c1340s.f6286a.containsKey("android:visibility:visibility")) {
            c1318c.f6215c = -1;
            c1318c.f6217e = null;
        } else {
            c1318c.f6215c = ((Integer) c1340s.f6286a.get("android:visibility:visibility")).intValue();
            c1318c.f6217e = (ViewGroup) c1340s.f6286a.get("android:visibility:parent");
        }
        if (c1340s2 == null || !c1340s2.f6286a.containsKey("android:visibility:visibility")) {
            c1318c.f6216d = -1;
            c1318c.f6218f = null;
        } else {
            c1318c.f6216d = ((Integer) c1340s2.f6286a.get("android:visibility:visibility")).intValue();
            c1318c.f6218f = (ViewGroup) c1340s2.f6286a.get("android:visibility:parent");
        }
        if (c1340s == null || c1340s2 == null) {
            if (c1340s != null || c1318c.f6216d != 0) {
                if (c1340s2 == null) {
                }
                return c1318c;
            }
            c1318c.f6214b = true;
        } else {
            int i = c1318c.f6215c;
            int i2 = c1318c.f6216d;
            if (i == i2 && c1318c.f6217e == c1318c.f6218f) {
                return c1318c;
            }
            if (i != i2) {
                if (i != 0) {
                }
                c1318c.f6214b = false;
            } else {
                if (c1318c.f6218f != null) {
                }
                c1318c.f6214b = false;
            }
        }
        c1318c.f6213a = true;
        return c1318c;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: D */
    public String[] mo22077D() {
        return f6201M;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: F */
    public boolean mo22075F(C1340s c1340s, C1340s c1340s2) {
        if (c1340s == null && c1340s2 == null) {
            return false;
        }
        if (c1340s != null && c1340s2 != null && c1340s2.f6286a.containsKey("android:visibility:visibility") != c1340s.f6286a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C1318c m22092i0 = m22092i0(c1340s, c1340s2);
        if (!m22092i0.f6213a) {
            return false;
        }
        return m22092i0.f6215c == 0 || m22092i0.f6216d == 0;
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: f */
    public void mo10225f(C1340s c1340s) {
        m22093h0(c1340s);
    }

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: i */
    public void mo10223i(C1340s c1340s) {
        m22093h0(c1340s);
    }

    /* renamed from: j0 */
    public abstract Animator mo22091j0(ViewGroup viewGroup, View view, C1340s c1340s, C1340s c1340s2);

    /* renamed from: k0 */
    public Animator m22090k0(ViewGroup viewGroup, C1340s c1340s, int i, C1340s c1340s2, int i2) {
        if ((this.f6202N & 1) != 1 || c1340s2 == null) {
            return null;
        }
        if (c1340s == null) {
            View view = (View) c1340s2.f6287b.getParent();
            if (m22092i0(m22054t(view, false), m22076E(view, false)).f6213a) {
                return null;
            }
        }
        return mo22091j0(viewGroup, c1340s2.f6287b, c1340s, c1340s2);
    }

    /* renamed from: l0 */
    public abstract Animator mo22089l0(ViewGroup viewGroup, View view, C1340s c1340s, C1340s c1340s2);

    @Override // p006b.p058q.AbstractC1323m
    /* renamed from: m */
    public Animator mo10222m(ViewGroup viewGroup, C1340s c1340s, C1340s c1340s2) {
        C1318c m22092i0 = m22092i0(c1340s, c1340s2);
        if (m22092i0.f6213a) {
            if (m22092i0.f6217e == null && m22092i0.f6218f == null) {
                return null;
            }
            return m22092i0.f6214b ? m22090k0(viewGroup, c1340s, m22092i0.f6215c, c1340s2, m22092i0.f6216d) : m22088m0(viewGroup, c1340s, m22092i0.f6215c, c1340s2, m22092i0.f6216d);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
        if (r17.f6259z != false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004a  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator m22088m0(ViewGroup viewGroup, C1340s c1340s, int i, C1340s c1340s2, int i2) {
        View view;
        boolean z;
        boolean z2;
        View view2;
        if ((this.f6202N & 2) == 2 && c1340s != null) {
            View view3 = c1340s.f6287b;
            View view4 = c1340s2 != null ? c1340s2.f6287b : null;
            int i3 = C1314j.f6198b;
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
                                if (!m22092i0(m22076E(view6, true), m22054t(view6, true)).f6213a) {
                                    view4 = C1339r.m22005a(viewGroup, view3, view6);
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
                C1293c0.m22132h(view2, 0);
                Animator mo22089l0 = mo22089l0(viewGroup, view2, c1340s, c1340s2);
                if (mo22089l0 != null) {
                    C1317b c1317b = new C1317b(view2, i2, true);
                    mo22089l0.addListener(c1317b);
                    C1276a.m22160a(mo22089l0, c1317b);
                    mo22031a(c1317b);
                } else {
                    C1293c0.m22132h(view2, visibility);
                }
                return mo22089l0;
            }
            if (!z2) {
                int[] iArr = (int[]) c1340s.f6286a.get("android:visibility:screenLocation");
                int i4 = iArr[0];
                int i5 = iArr[1];
                int[] iArr2 = new int[2];
                viewGroup.getLocationOnScreen(iArr2);
                view5.offsetLeftAndRight((i4 - iArr2[0]) - view5.getLeft());
                view5.offsetTopAndBottom((i5 - iArr2[1]) - view5.getTop());
                C1345x.m21999a(viewGroup).mo22001c(view5);
            }
            Animator mo22089l02 = mo22089l0(viewGroup, view5, c1340s, c1340s2);
            if (!z2) {
                if (mo22089l02 == null) {
                    C1345x.m21999a(viewGroup).mo22000d(view5);
                } else {
                    view3.setTag(i3, view5);
                    mo22031a(new C1316a(viewGroup, view5, view3));
                }
            }
            return mo22089l02;
        }
        return null;
    }

    /* renamed from: n0 */
    public void m22087n0(int i) {
        if ((i & (-4)) == 0) {
            this.f6202N = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }
}
