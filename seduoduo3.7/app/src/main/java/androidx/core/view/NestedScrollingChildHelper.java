package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class NestedScrollingChildHelper {

    /* renamed from: a */
    public ViewParent f3589a;

    /* renamed from: b */
    public ViewParent f3590b;

    /* renamed from: c */
    public final View f3591c;

    /* renamed from: d */
    public boolean f3592d;

    /* renamed from: e */
    public int[] f3593e;

    public NestedScrollingChildHelper(@NonNull View view) {
        this.f3591c = view;
    }

    /* renamed from: a */
    public void m39695a(boolean z) {
        if (this.f3592d) {
            ViewCompat.m39659R(this.f3591c);
        }
        this.f3592d = z;
    }

    /* renamed from: b */
    public boolean m39694b() {
        return m39693b(0);
    }

    /* renamed from: c */
    public boolean m39691c() {
        return this.f3592d;
    }

    /* renamed from: d */
    public void m39689d() {
        m39688d(0);
    }

    /* renamed from: b */
    public boolean m39693b(int i) {
        return m39702a(i) != null;
    }

    /* renamed from: c */
    public boolean m39690c(int i) {
        return m39701a(i, 0);
    }

    /* renamed from: d */
    public void m39688d(int i) {
        ViewParent a = m39702a(i);
        if (a != null) {
            ViewParentCompat.m39542a(a, this.f3591c, i);
            m39696a(i, (ViewParent) null);
        }
    }

    /* renamed from: b */
    public final boolean m39692b(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @Nullable int[] iArr2) {
        ViewParent a;
        int i6;
        int i7;
        int[] iArr3;
        if (!m39691c() || (a = m39702a(i5)) == null) {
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
            this.f3591c.getLocationInWindow(iArr);
            i7 = iArr[0];
            i6 = iArr[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        if (iArr2 == null) {
            int[] a2 = m39705a();
            a2[0] = 0;
            a2[1] = 0;
            iArr3 = a2;
        } else {
            iArr3 = iArr2;
        }
        ViewParentCompat.m39541a(a, this.f3591c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f3591c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i6;
        }
        return true;
    }

    /* renamed from: a */
    public boolean m39701a(int i, int i2) {
        if (m39693b(i2)) {
            return true;
        }
        if (!m39691c()) {
            return false;
        }
        View view = this.f3591c;
        for (ViewParent parent = this.f3591c.getParent(); parent != null; parent = parent.getParent()) {
            if (ViewParentCompat.m39537b(parent, view, this.f3591c, i, i2)) {
                m39696a(i2, parent);
                ViewParentCompat.m39539a(parent, view, this.f3591c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m39700a(int i, int i2, int i3, int i4, @Nullable int[] iArr) {
        return m39692b(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: a */
    public void m39699a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @Nullable int[] iArr2) {
        m39692b(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: a */
    public boolean m39698a(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return m39697a(i, i2, iArr, iArr2, 0);
    }

    /* renamed from: a */
    public boolean m39697a(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3) {
        ViewParent a;
        int i4;
        int i5;
        if (!m39691c() || (a = m39702a(i3)) == null) {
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
            this.f3591c.getLocationInWindow(iArr2);
            i5 = iArr2[0];
            i4 = iArr2[1];
        } else {
            i5 = 0;
            i4 = 0;
        }
        if (iArr == null) {
            iArr = m39705a();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        ViewParentCompat.m39540a(a, this.f3591c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f3591c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i5;
            iArr2[1] = iArr2[1] - i4;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: a */
    public boolean m39703a(float f, float f2, boolean z) {
        ViewParent a;
        if (!m39691c() || (a = m39702a(0)) == null) {
            return false;
        }
        return ViewParentCompat.m39543a(a, this.f3591c, f, f2, z);
    }

    /* renamed from: a */
    public boolean m39704a(float f, float f2) {
        ViewParent a;
        if (!m39691c() || (a = m39702a(0)) == null) {
            return false;
        }
        return ViewParentCompat.m39544a(a, this.f3591c, f, f2);
    }

    /* renamed from: a */
    public final ViewParent m39702a(int i) {
        if (i == 0) {
            return this.f3589a;
        }
        if (i != 1) {
            return null;
        }
        return this.f3590b;
    }

    /* renamed from: a */
    public final void m39696a(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f3589a = viewParent;
        } else if (i == 1) {
            this.f3590b = viewParent;
        }
    }

    /* renamed from: a */
    public final int[] m39705a() {
        if (this.f3593e == null) {
            this.f3593e = new int[2];
        }
        return this.f3593e;
    }
}
