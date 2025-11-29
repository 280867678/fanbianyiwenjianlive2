package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewParent;

/* renamed from: b.g.l.l */
/* loaded from: classes.dex */
public class C1121l {

    /* renamed from: a */
    private ViewParent f5765a;

    /* renamed from: b */
    private ViewParent f5766b;

    /* renamed from: c */
    private final View f5767c;

    /* renamed from: d */
    private boolean f5768d;

    /* renamed from: e */
    private int[] f5769e;

    public C1121l(View view) {
        this.f5767c = view;
    }

    /* renamed from: g */
    private boolean m6212g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent m6213h;
        int i6;
        int i7;
        int[] iArr3;
        if (!mo6083l() || (m6213h = m6213h(i5)) == null) {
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
            this.f5767c.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] m6214i = m6214i();
            m6214i[0] = 0;
            m6214i[1] = 0;
            iArr3 = m6214i;
        } else {
            iArr3 = iArr2;
        }
        C1146z.m6392d(m6213h, this.f5767c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f5767c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    /* renamed from: h */
    private ViewParent m6213h(int i) {
        if (i != 0) {
            if (i == 1) {
                return this.f5766b;
            }
            return null;
        }
        return this.f5765a;
    }

    /* renamed from: i */
    private int[] m6214i() {
        if (this.f5769e == null) {
            this.f5769e = new int[2];
        }
        return this.f5769e;
    }

    /* renamed from: n */
    private void m6215n(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f5765a = viewParent;
        } else if (i != 1) {
        } else {
            this.f5766b = viewParent;
        }
    }

    /* renamed from: a */
    public boolean mo6075a(float f, float f2, boolean z) {
        ViewParent m6213h;
        if (!mo6083l() || (m6213h = m6213h(0)) == null) {
            return false;
        }
        return C1146z.m6389a(m6213h, this.f5767c, f, f2, z);
    }

    /* renamed from: b */
    public boolean mo6076b(float f, float f2) {
        ViewParent m6213h;
        if (!mo6083l() || (m6213h = m6213h(0)) == null) {
            return false;
        }
        return C1146z.m6390b(m6213h, this.f5767c, f, f2);
    }

    /* renamed from: c */
    public boolean mo6077c(int i, int i2, int[] iArr, int[] iArr2) {
        return mo6078d(i, i2, iArr, iArr2, 0);
    }

    /* renamed from: d */
    public boolean mo6078d(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent m6213h;
        int i4;
        int i5;
        if (!mo6083l() || (m6213h = m6213h(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f5767c.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = m6214i();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        C1146z.m6391c(m6213h, this.f5767c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f5767c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: e */
    public void mo6079e(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        m6212g(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: f */
    public boolean mo6080f(int i, int i2, int i3, int i4, int[] iArr) {
        return m6212g(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: j */
    public boolean mo6081j() {
        return mo6082k(0);
    }

    /* renamed from: k */
    public boolean mo6082k(int i) {
        return m6213h(i) != null;
    }

    /* renamed from: l */
    public boolean mo6083l() {
        return this.f5768d;
    }

    /* renamed from: m */
    public void mo6084m(boolean z) {
        if (this.f5768d) {
            C1132w.m6282R0(this.f5767c);
        }
        this.f5768d = z;
    }

    /* renamed from: o */
    public boolean mo6085o(int i) {
        return mo6086p(i, 0);
    }

    /* renamed from: p */
    public boolean mo6086p(int i, int i2) {
        if (mo6082k(i2)) {
            return true;
        }
        if (!mo6083l()) {
            return false;
        }
        View view = this.f5767c;
        for (ViewParent parent = this.f5767c.getParent(); parent != null; parent = parent.getParent()) {
            if (C1146z.m6394f(parent, view, this.f5767c, i, i2)) {
                m6215n(i2, parent);
                C1146z.m6393e(parent, view, this.f5767c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: q */
    public void mo6087q() {
        mo6088r(0);
    }

    /* renamed from: r */
    public void mo6088r(int i) {
        ViewParent m6213h = m6213h(i);
        if (m6213h != null) {
            C1146z.m6395g(m6213h, this.f5767c, i);
            m6215n(i, null);
        }
    }
}
