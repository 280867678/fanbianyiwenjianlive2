package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewParent;

/* renamed from: b.g.l.l */
/* loaded from: classes.dex */
public class C1147l {

    /* renamed from: a */
    private ViewParent f5756a;

    /* renamed from: b */
    private ViewParent f5757b;

    /* renamed from: c */
    private final View f5758c;

    /* renamed from: d */
    private boolean f5759d;

    /* renamed from: e */
    private int[] f5760e;

    public C1147l(View view) {
        this.f5758c = view;
    }

    /* renamed from: g */
    private boolean m22674g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent m22673h;
        int i6;
        int i7;
        int[] iArr3;
        if (!m22669l() || (m22673h = m22673h(i5)) == null) {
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
            this.f5758c.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] m22672i = m22672i();
            m22672i[0] = 0;
            m22672i[1] = 0;
            iArr3 = m22672i;
        } else {
            iArr3 = iArr2;
        }
        C1172z.m22510d(m22673h, this.f5758c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f5758c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    /* renamed from: h */
    private ViewParent m22673h(int i) {
        if (i != 0) {
            if (i == 1) {
                return this.f5757b;
            }
            return null;
        }
        return this.f5756a;
    }

    /* renamed from: i */
    private int[] m22672i() {
        if (this.f5760e == null) {
            this.f5760e = new int[2];
        }
        return this.f5760e;
    }

    /* renamed from: n */
    private void m22667n(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f5756a = viewParent;
        } else if (i != 1) {
        } else {
            this.f5757b = viewParent;
        }
    }

    /* renamed from: a */
    public boolean m22680a(float f, float f2, boolean z) {
        ViewParent m22673h;
        if (!m22669l() || (m22673h = m22673h(0)) == null) {
            return false;
        }
        return C1172z.m22513a(m22673h, this.f5758c, f, f2, z);
    }

    /* renamed from: b */
    public boolean m22679b(float f, float f2) {
        ViewParent m22673h;
        if (!m22669l() || (m22673h = m22673h(0)) == null) {
            return false;
        }
        return C1172z.m22512b(m22673h, this.f5758c, f, f2);
    }

    /* renamed from: c */
    public boolean m22678c(int i, int i2, int[] iArr, int[] iArr2) {
        return m22677d(i, i2, iArr, iArr2, 0);
    }

    /* renamed from: d */
    public boolean m22677d(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent m22673h;
        int i4;
        int i5;
        if (!m22669l() || (m22673h = m22673h(i3)) == null) {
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
            this.f5758c.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = m22672i();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        C1172z.m22511c(m22673h, this.f5758c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f5758c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: e */
    public void m22676e(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        m22674g(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: f */
    public boolean m22675f(int i, int i2, int i3, int i4, int[] iArr) {
        return m22674g(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: j */
    public boolean m22671j() {
        return m22670k(0);
    }

    /* renamed from: k */
    public boolean m22670k(int i) {
        return m22673h(i) != null;
    }

    /* renamed from: l */
    public boolean m22669l() {
        return this.f5759d;
    }

    /* renamed from: m */
    public void m22668m(boolean z) {
        if (this.f5759d) {
            C1158w.m22611R0(this.f5758c);
        }
        this.f5759d = z;
    }

    /* renamed from: o */
    public boolean m22666o(int i) {
        return m22665p(i, 0);
    }

    /* renamed from: p */
    public boolean m22665p(int i, int i2) {
        if (m22670k(i2)) {
            return true;
        }
        if (!m22669l()) {
            return false;
        }
        View view = this.f5758c;
        for (ViewParent parent = this.f5758c.getParent(); parent != null; parent = parent.getParent()) {
            if (C1172z.m22508f(parent, view, this.f5758c, i, i2)) {
                m22667n(i2, parent);
                C1172z.m22509e(parent, view, this.f5758c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: q */
    public void m22664q() {
        m22663r(0);
    }

    /* renamed from: r */
    public void m22663r(int i) {
        ViewParent m22673h = m22673h(i);
        if (m22673h != null) {
            C1172z.m22507g(m22673h, this.f5758c, i);
            m22667n(i, null);
        }
    }
}
