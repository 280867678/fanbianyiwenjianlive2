package android.support.p025v4.view;

import android.view.View;
import android.view.ViewParent;

/* renamed from: android.support.v4.view.l */
/* loaded from: classes.dex */
public class NestedScrollingChildHelper {

    /* renamed from: a */
    private ViewParent f2439a;

    /* renamed from: b */
    private ViewParent f2440b;

    /* renamed from: c */
    private final View f2441c;

    /* renamed from: d */
    private boolean f2442d;

    /* renamed from: e */
    private int[] f2443e;

    public NestedScrollingChildHelper(View view) {
        this.f2441c = view;
    }

    /* renamed from: a */
    public void m23720a(boolean z) {
        if (this.f2442d) {
            ViewCompat.m23652v(this.f2441c);
        }
        this.f2442d = z;
    }

    /* renamed from: a */
    public boolean m23730a() {
        return this.f2442d;
    }

    /* renamed from: b */
    public boolean m23719b() {
        return m23727a(0);
    }

    /* renamed from: a */
    public boolean m23727a(int i) {
        return m23715d(i) != null;
    }

    /* renamed from: b */
    public boolean m23718b(int i) {
        return m23726a(i, 0);
    }

    /* renamed from: a */
    public boolean m23726a(int i, int i2) {
        if (m23727a(i2)) {
            return true;
        }
        if (!m23730a()) {
            return false;
        }
        View view = this.f2441c;
        for (ViewParent parent = this.f2441c.getParent(); parent != null; parent = parent.getParent()) {
            if (ViewParentCompat.m23628a(parent, view, this.f2441c, i, i2)) {
                m23721a(i2, parent);
                ViewParentCompat.m23627b(parent, view, this.f2441c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m23717c() {
        m23716c(0);
    }

    /* renamed from: c */
    public void m23716c(int i) {
        ViewParent d = m23715d(i);
        if (d != null) {
            ViewParentCompat.m23631a(d, this.f2441c, i);
            m23721a(i, (ViewParent) null);
        }
    }

    /* renamed from: a */
    public boolean m23725a(int i, int i2, int i3, int i4, int[] iArr) {
        return m23724a(i, i2, i3, i4, iArr, 0);
    }

    /* renamed from: a */
    public boolean m23724a(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        ViewParent d;
        int i6;
        int i7;
        if (!m23730a() || (d = m23715d(i5)) == null) {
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
            this.f2441c.getLocationInWindow(iArr);
            i7 = iArr[0];
            i6 = iArr[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        ViewParentCompat.m23630a(d, this.f2441c, i, i2, i3, i4, i5);
        if (iArr != null) {
            this.f2441c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i6;
        }
        return true;
    }

    /* renamed from: a */
    public boolean m23723a(int i, int i2, int[] iArr, int[] iArr2) {
        return m23722a(i, i2, iArr, iArr2, 0);
    }

    /* renamed from: a */
    public boolean m23722a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent d;
        int i4;
        int i5;
        if (!m23730a() || (d = m23715d(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f2441c.getLocationInWindow(iArr2);
            i5 = iArr2[0];
            i4 = iArr2[1];
        } else {
            i5 = 0;
            i4 = 0;
        }
        if (iArr == null) {
            if (this.f2443e == null) {
                this.f2443e = new int[2];
            }
            iArr = this.f2443e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        ViewParentCompat.m23629a(d, this.f2441c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f2441c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i5;
            iArr2[1] = iArr2[1] - i4;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: a */
    public boolean m23728a(float f, float f2, boolean z) {
        ViewParent d;
        if (!m23730a() || (d = m23715d(0)) == null) {
            return false;
        }
        return ViewParentCompat.m23632a(d, this.f2441c, f, f2, z);
    }

    /* renamed from: a */
    public boolean m23729a(float f, float f2) {
        ViewParent d;
        if (!m23730a() || (d = m23715d(0)) == null) {
            return false;
        }
        return ViewParentCompat.m23633a(d, this.f2441c, f, f2);
    }

    /* renamed from: d */
    private ViewParent m23715d(int i) {
        switch (i) {
            case 0:
                return this.f2439a;
            case 1:
                return this.f2440b;
            default:
                return null;
        }
    }

    /* renamed from: a */
    private void m23721a(int i, ViewParent viewParent) {
        switch (i) {
            case 0:
                this.f2439a = viewParent;
                return;
            case 1:
                this.f2440b = viewParent;
                return;
            default:
                return;
        }
    }
}
