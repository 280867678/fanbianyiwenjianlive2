package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.view.s */
/* loaded from: classes.dex */
public class NestedScrollingChildHelper {

    /* renamed from: a */
    private ViewParent f4163a;

    /* renamed from: b */
    private ViewParent f4164b;

    /* renamed from: c */
    private final View f4165c;

    /* renamed from: d */
    private boolean f4166d;

    /* renamed from: e */
    private int[] f4167e;

    public NestedScrollingChildHelper(@NonNull View view) {
        this.f4165c = view;
    }

    /* renamed from: a */
    public void m34628a(boolean z) {
        if (this.f4166d) {
            ViewCompat.m35277ab(this.f4165c);
        }
        this.f4166d = z;
    }

    /* renamed from: a */
    public boolean m34640a() {
        return this.f4166d;
    }

    /* renamed from: b */
    public boolean m34627b() {
        return m34637a(0);
    }

    /* renamed from: a */
    public boolean m34637a(int i) {
        return m34621d(i) != null;
    }

    /* renamed from: b */
    public boolean m34626b(int i) {
        return m34636a(i, 0);
    }

    /* renamed from: a */
    public boolean m34636a(int i, int i2) {
        if (m34637a(i2)) {
            return true;
        }
        if (!m34640a()) {
            return false;
        }
        View view = this.f4165c;
        for (ViewParent parent = this.f4165c.getParent(); parent != null; parent = parent.getParent()) {
            if (ViewParentCompat.m34836a(parent, view, this.f4165c, i, i2)) {
                m34630a(i2, parent);
                ViewParentCompat.m34833b(parent, view, this.f4165c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m34624c() {
        m34623c(0);
    }

    /* renamed from: c */
    public void m34623c(int i) {
        ViewParent d = m34621d(i);
        if (d != null) {
            ViewParentCompat.m34843a(d, this.f4165c, i);
            m34630a(i, (ViewParent) null);
        }
    }

    /* renamed from: a */
    public boolean m34635a(int i, int i2, int i3, int i4, @Nullable int[] iArr) {
        return m34625b(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: a */
    public boolean m34634a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5) {
        return m34625b(i, i2, i3, i4, iArr, i5, null);
    }

    /* renamed from: a */
    public void m34633a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @Nullable int[] iArr2) {
        m34625b(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: b */
    private boolean m34625b(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @Nullable int[] iArr2) {
        ViewParent d;
        int i6;
        int i7;
        int[] iArr3;
        if (!m34640a() || (d = m34621d(i5)) == null) {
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
            this.f4165c.getLocationInWindow(iArr);
            i7 = iArr[0];
            i6 = iArr[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        if (iArr2 == null) {
            int[] e = m34620e();
            e[0] = 0;
            e[1] = 0;
            iArr3 = e;
        } else {
            iArr3 = iArr2;
        }
        ViewParentCompat.m34840a(d, this.f4165c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f4165c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i6;
        }
        return true;
    }

    /* renamed from: a */
    public boolean m34632a(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return m34631a(i, i2, iArr, iArr2, 0);
    }

    /* renamed from: a */
    public boolean m34631a(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3) {
        ViewParent d;
        int i4;
        int i5;
        if (!m34640a() || (d = m34621d(i3)) == null) {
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
            this.f4165c.getLocationInWindow(iArr2);
            i5 = iArr2[0];
            i4 = iArr2[1];
        } else {
            i5 = 0;
            i4 = 0;
        }
        if (iArr == null) {
            iArr = m34620e();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        ViewParentCompat.m34838a(d, this.f4165c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f4165c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i5;
            iArr2[1] = iArr2[1] - i4;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: a */
    public boolean m34638a(float f, float f2, boolean z) {
        ViewParent d;
        if (!m34640a() || (d = m34621d(0)) == null) {
            return false;
        }
        return ViewParentCompat.m34844a(d, this.f4165c, f, f2, z);
    }

    /* renamed from: a */
    public boolean m34639a(float f, float f2) {
        ViewParent d;
        if (!m34640a() || (d = m34621d(0)) == null) {
            return false;
        }
        return ViewParentCompat.m34845a(d, this.f4165c, f, f2);
    }

    /* renamed from: d */
    public void m34622d() {
        ViewCompat.m35277ab(this.f4165c);
    }

    /* renamed from: a */
    public void m34629a(@NonNull View view) {
        ViewCompat.m35277ab(this.f4165c);
    }

    /* renamed from: d */
    private ViewParent m34621d(int i) {
        switch (i) {
            case 0:
                return this.f4163a;
            case 1:
                return this.f4164b;
            default:
                return null;
        }
    }

    /* renamed from: a */
    private void m34630a(int i, ViewParent viewParent) {
        switch (i) {
            case 0:
                this.f4163a = viewParent;
                return;
            case 1:
                this.f4164b = viewParent;
                return;
            default:
                return;
        }
    }

    /* renamed from: e */
    private int[] m34620e() {
        if (this.f4167e == null) {
            this.f4167e = new int[2];
        }
        return this.f4167e;
    }
}
