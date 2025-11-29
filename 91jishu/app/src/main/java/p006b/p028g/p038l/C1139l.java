package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewParent;

/* renamed from: b.g.l.l */
/* loaded from: classes.dex */
public class C1139l {

    /* renamed from: a */
    private ViewParent f5771a;

    /* renamed from: b */
    private ViewParent f5772b;

    /* renamed from: c */
    private final View f5773c;

    /* renamed from: d */
    private boolean f5774d;

    /* renamed from: e */
    private int[] f5775e;

    public C1139l(View view) {
        this.f5773c = view;
    }

    /* renamed from: g */
    private boolean m21629g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent m21628h;
        int i6;
        int i7;
        int[] iArr3;
        if (!m21624l() || (m21628h = m21628h(i5)) == null) {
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
            this.f5773c.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] m21627i = m21627i();
            m21627i[0] = 0;
            m21627i[1] = 0;
            iArr3 = m21627i;
        } else {
            iArr3 = iArr2;
        }
        C1164z.m21465d(m21628h, this.f5773c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f5773c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    /* renamed from: h */
    private ViewParent m21628h(int i) {
        if (i != 0) {
            if (i == 1) {
                return this.f5772b;
            }
            return null;
        }
        return this.f5771a;
    }

    /* renamed from: i */
    private int[] m21627i() {
        if (this.f5775e == null) {
            this.f5775e = new int[2];
        }
        return this.f5775e;
    }

    /* renamed from: n */
    private void m21622n(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f5771a = viewParent;
        } else if (i != 1) {
        } else {
            this.f5772b = viewParent;
        }
    }

    /* renamed from: a */
    public boolean m21635a(float f, float f2, boolean z) {
        ViewParent m21628h;
        if (!m21624l() || (m21628h = m21628h(0)) == null) {
            return false;
        }
        return C1164z.m21468a(m21628h, this.f5773c, f, f2, z);
    }

    /* renamed from: b */
    public boolean m21634b(float f, float f2) {
        ViewParent m21628h;
        if (!m21624l() || (m21628h = m21628h(0)) == null) {
            return false;
        }
        return C1164z.m21467b(m21628h, this.f5773c, f, f2);
    }

    /* renamed from: c */
    public boolean m21633c(int i, int i2, int[] iArr, int[] iArr2) {
        return m21632d(i, i2, iArr, iArr2, 0);
    }

    /* renamed from: d */
    public boolean m21632d(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent m21628h;
        int i4;
        int i5;
        if (!m21624l() || (m21628h = m21628h(i3)) == null) {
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
            this.f5773c.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = m21627i();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        C1164z.m21466c(m21628h, this.f5773c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f5773c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: e */
    public void m21631e(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        m21629g(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: f */
    public boolean m21630f(int i, int i2, int i3, int i4, int[] iArr) {
        return m21629g(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: j */
    public boolean m21626j() {
        return m21625k(0);
    }

    /* renamed from: k */
    public boolean m21625k(int i) {
        return m21628h(i) != null;
    }

    /* renamed from: l */
    public boolean m21624l() {
        return this.f5774d;
    }

    /* renamed from: m */
    public void m21623m(boolean z) {
        if (this.f5774d) {
            C1150w.m21566R0(this.f5773c);
        }
        this.f5774d = z;
    }

    /* renamed from: o */
    public boolean m21621o(int i) {
        return m21620p(i, 0);
    }

    /* renamed from: p */
    public boolean m21620p(int i, int i2) {
        if (m21625k(i2)) {
            return true;
        }
        if (!m21624l()) {
            return false;
        }
        View view = this.f5773c;
        for (ViewParent parent = this.f5773c.getParent(); parent != null; parent = parent.getParent()) {
            if (C1164z.m21463f(parent, view, this.f5773c, i, i2)) {
                m21622n(i2, parent);
                C1164z.m21464e(parent, view, this.f5773c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: q */
    public void m21619q() {
        m21618r(0);
    }

    /* renamed from: r */
    public void m21618r(int i) {
        ViewParent m21628h = m21628h(i);
        if (m21628h != null) {
            C1164z.m21462g(m21628h, this.f5773c, i);
            m21622n(i, null);
        }
    }
}
