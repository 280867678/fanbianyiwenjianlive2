package tencent.p458o0;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;

/* renamed from: tencent.o0.g */
/* loaded from: classes.dex */
public class NestedScrollingChildHelper {

    /* renamed from: a */
    public ViewParent f15273a;

    /* renamed from: b */
    public ViewParent f15274b;

    /* renamed from: c */
    public final View f15275c;

    /* renamed from: d */
    public boolean f15276d;

    /* renamed from: e */
    public int[] f15277e;

    public NestedScrollingChildHelper(View view) {
        this.f15275c = view;
    }

    /* renamed from: a */
    public boolean m6561a(float f, float f2, boolean z) {
        ViewParent g;
        if (!this.f15276d || (g = m6555g(0)) == null) {
            return false;
        }
        return AppOpsManagerCompat.m8985w(g, this.f15275c, f, f2, z);
    }

    /* renamed from: b */
    public boolean m6560b(float f, float f2) {
        ViewParent g;
        if (!this.f15276d || (g = m6555g(0)) == null) {
            return false;
        }
        return AppOpsManagerCompat.m8984x(g, this.f15275c, f, f2);
    }

    /* renamed from: c */
    public boolean m6559c(int i, int i2, int[] iArr, int[] iArr2) {
        return m6558d(i, i2, iArr, iArr2, 0);
    }

    /* renamed from: d */
    public boolean m6558d(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent g;
        int i4;
        int i5;
        if (!this.f15276d || (g = m6555g(i3)) == null) {
            return false;
        }
        if (i != 0 || i2 != 0) {
            if (iArr2 != null) {
                this.f15275c.getLocationInWindow(iArr2);
                i5 = iArr2[0];
                i4 = iArr2[1];
            } else {
                i5 = 0;
                i4 = 0;
            }
            if (iArr == null) {
                if (this.f15277e == null) {
                    this.f15277e = new int[2];
                }
                iArr = this.f15277e;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            AppOpsManagerCompat.m8983y(g, this.f15275c, i, i2, iArr, i3);
            if (iArr2 != null) {
                this.f15275c.getLocationInWindow(iArr2);
                iArr2[0] = iArr2[0] - i5;
                iArr2[1] = iArr2[1] - i4;
            }
            return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
        } else if (iArr2 == null) {
            return false;
        } else {
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
    }

    /* renamed from: e */
    public boolean m6557e(int i, int i2, int i3, int i4, int[] iArr) {
        return m6556f(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: f */
    public final boolean m6556f(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent g;
        int i6;
        int i7;
        int[] iArr3;
        if (!this.f15276d || (g = m6555g(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f15275c.getLocationInWindow(iArr);
            i7 = iArr[0];
            i6 = iArr[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        if (iArr2 == null) {
            if (this.f15277e == null) {
                this.f15277e = new int[2];
            }
            int[] iArr4 = this.f15277e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        AppOpsManagerCompat.m8982z(g, this.f15275c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f15275c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i6;
        }
        return true;
    }

    /* renamed from: g */
    public final ViewParent m6555g(int i) {
        if (i == 0) {
            return this.f15273a;
        }
        if (i != 1) {
            return null;
        }
        return this.f15274b;
    }

    /* renamed from: h */
    public boolean m6554h(int i) {
        return m6555g(i) != null;
    }

    /* renamed from: i */
    public void m6553i(boolean z) {
        if (this.f15276d) {
            View view = this.f15275c;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.stopNestedScroll();
        }
        this.f15276d = z;
    }

    /* renamed from: j */
    public boolean m6552j(int i) {
        return m6551k(i, 0);
    }

    /* renamed from: k */
    public boolean m6551k(int i, int i2) {
        boolean z;
        if (m6555g(i2) != null) {
            return true;
        }
        if (this.f15276d) {
            View view = this.f15275c;
            for (ViewParent parent = this.f15275c.getParent(); parent != null; parent = parent.getParent()) {
                View view2 = this.f15275c;
                boolean z2 = parent instanceof NestedScrollingParent2;
                if (z2) {
                    z = ((NestedScrollingParent2) parent).mo6545o(view, view2, i, i2);
                } else {
                    if (i2 == 0) {
                        try {
                            z = parent.onStartNestedScroll(view, view2, i);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                        }
                    }
                    z = false;
                }
                if (z) {
                    if (i2 == 0) {
                        this.f15273a = parent;
                    } else if (i2 == 1) {
                        this.f15274b = parent;
                    }
                    View view3 = this.f15275c;
                    if (z2) {
                        ((NestedScrollingParent2) parent).mo6549c(view, view3, i, i2);
                    } else if (i2 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view, view3, i);
                        } catch (AbstractMethodError e2) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e2);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = parent;
                }
            }
        }
        return false;
    }

    /* renamed from: l */
    public void m6550l(int i) {
        ViewParent g = m6555g(i);
        if (g != null) {
            View view = this.f15275c;
            if (g instanceof NestedScrollingParent2) {
                ((NestedScrollingParent2) g).mo6548i(view, i);
            } else if (i == 0) {
                try {
                    g.onStopNestedScroll(view);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + g + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i == 0) {
                this.f15273a = null;
            } else if (i == 1) {
                this.f15274b = null;
            }
        }
    }
}
