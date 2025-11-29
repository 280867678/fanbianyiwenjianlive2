package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.view.t */
/* loaded from: classes.dex */
public class NestedScrollingChildHelper {

    /* renamed from: a */
    private ViewParent f5591a;

    /* renamed from: b */
    private ViewParent f5592b;

    /* renamed from: c */
    private final View f5593c;

    /* renamed from: d */
    private boolean f5594d;

    /* renamed from: e */
    private int[] f5595e;

    public NestedScrollingChildHelper(@NonNull View view) {
        this.f5593c = view;
    }

    /* renamed from: a */
    public void m38332a(boolean z) {
        if (this.f5594d) {
            ViewCompat.m39038ad(this.f5593c);
        }
        this.f5594d = z;
    }

    /* renamed from: a */
    public boolean m38344a() {
        return this.f5594d;
    }

    /* renamed from: b */
    public boolean m38331b() {
        return m38341a(0);
    }

    /* renamed from: a */
    public boolean m38341a(int i) {
        return m38325d(i) != null;
    }

    /* renamed from: b */
    public boolean m38330b(int i) {
        return m38340a(i, 0);
    }

    /* renamed from: a */
    public boolean m38340a(int i, int i2) {
        if (m38341a(i2)) {
            return true;
        }
        if (!m38344a()) {
            return false;
        }
        View view = this.f5593c;
        for (ViewParent parent = this.f5593c.getParent(); parent != null; parent = parent.getParent()) {
            if (ViewParentCompat.m38588a(parent, view, this.f5593c, i, i2)) {
                m38334a(i2, parent);
                ViewParentCompat.m38585b(parent, view, this.f5593c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m38328c() {
        m38327c(0);
    }

    /* renamed from: c */
    public void m38327c(int i) {
        ViewParent d = m38325d(i);
        if (d != null) {
            ViewParentCompat.m38595a(d, this.f5593c, i);
            m38334a(i, (ViewParent) null);
        }
    }

    /* renamed from: a */
    public boolean m38339a(int i, int i2, int i3, int i4, @Nullable int[] iArr) {
        return m38329b(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: a */
    public boolean m38338a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5) {
        return m38329b(i, i2, i3, i4, iArr, i5, null);
    }

    /* renamed from: a */
    public void m38337a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @Nullable int[] iArr2) {
        m38329b(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: b */
    private boolean m38329b(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @Nullable int[] iArr2) {
        ViewParent d;
        int i6;
        int i7;
        int[] iArr3;
        if (!m38344a() || (d = m38325d(i5)) == null) {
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
            this.f5593c.getLocationInWindow(iArr);
            i7 = iArr[0];
            i6 = iArr[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        if (iArr2 == null) {
            int[] e = m38324e();
            e[0] = 0;
            e[1] = 0;
            iArr3 = e;
        } else {
            iArr3 = iArr2;
        }
        ViewParentCompat.m38592a(d, this.f5593c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f5593c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i6;
        }
        return true;
    }

    /* renamed from: a */
    public boolean m38336a(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return m38335a(i, i2, iArr, iArr2, 0);
    }

    /* renamed from: a */
    public boolean m38335a(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3) {
        ViewParent d;
        int i4;
        int i5;
        if (!m38344a() || (d = m38325d(i3)) == null) {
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
            this.f5593c.getLocationInWindow(iArr2);
            i5 = iArr2[0];
            i4 = iArr2[1];
        } else {
            i5 = 0;
            i4 = 0;
        }
        if (iArr == null) {
            iArr = m38324e();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        ViewParentCompat.m38590a(d, this.f5593c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f5593c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i5;
            iArr2[1] = iArr2[1] - i4;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: a */
    public boolean m38342a(float f, float f2, boolean z) {
        ViewParent d;
        if (!m38344a() || (d = m38325d(0)) == null) {
            return false;
        }
        return ViewParentCompat.m38596a(d, this.f5593c, f, f2, z);
    }

    /* renamed from: a */
    public boolean m38343a(float f, float f2) {
        ViewParent d;
        if (!m38344a() || (d = m38325d(0)) == null) {
            return false;
        }
        return ViewParentCompat.m38597a(d, this.f5593c, f, f2);
    }

    /* renamed from: d */
    public void m38326d() {
        ViewCompat.m39038ad(this.f5593c);
    }

    /* renamed from: a */
    public void m38333a(@NonNull View view) {
        ViewCompat.m39038ad(this.f5593c);
    }

    /* renamed from: d */
    private ViewParent m38325d(int i) {
        switch (i) {
            case 0:
                return this.f5591a;
            case 1:
                return this.f5592b;
            default:
                return null;
        }
    }

    /* renamed from: a */
    private void m38334a(int i, ViewParent viewParent) {
        switch (i) {
            case 0:
                this.f5591a = viewParent;
                return;
            case 1:
                this.f5592b = viewParent;
                return;
            default:
                return;
        }
    }

    /* renamed from: e */
    private int[] m38324e() {
        if (this.f5595e == null) {
            this.f5595e = new int[2];
        }
        return this.f5595e;
    }
}
