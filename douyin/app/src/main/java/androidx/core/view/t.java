package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: NestedScrollingChildHelper.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private ViewParent f1203a;

    /* renamed from: b  reason: collision with root package name */
    private ViewParent f1204b;

    /* renamed from: c  reason: collision with root package name */
    private final View f1205c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1206d;
    private int[] e;

    public t(@NonNull View view) {
        this.f1205c = view;
    }

    private int[] e() {
        if (this.e == null) {
            this.e = new int[2];
        }
        return this.e;
    }

    public void a(boolean z) {
        if (this.f1206d) {
            ViewCompat.A0(this.f1205c);
        }
        this.f1206d = z;
    }

    public boolean b() {
        return this.f1206d;
    }

    public void c(int i) {
        ViewParent d2 = d(i);
        if (d2 != null) {
            h0.a(d2, this.f1205c, i);
            a(i, (ViewParent) null);
        }
    }

    public void d() {
        c(0);
    }

    private ViewParent d(int i) {
        if (i == 0) {
            return this.f1203a;
        }
        if (i != 1) {
            return null;
        }
        return this.f1204b;
    }

    public boolean b(int i) {
        return a(i, 0);
    }

    private boolean b(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @Nullable int[] iArr2) {
        ViewParent d2;
        int i6;
        int i7;
        int[] iArr3;
        if (!b() || (d2 = d(i5)) == null) {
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
            this.f1205c.getLocationInWindow(iArr);
            i7 = iArr[0];
            i6 = iArr[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        if (iArr2 == null) {
            int[] e = e();
            e[0] = 0;
            e[1] = 0;
            iArr3 = e;
        } else {
            iArr3 = iArr2;
        }
        h0.a(d2, this.f1205c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f1205c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i6;
        }
        return true;
    }

    public boolean a() {
        return a(0);
    }

    public void c() {
        ViewCompat.A0(this.f1205c);
    }

    public boolean a(int i) {
        return d(i) != null;
    }

    public boolean a(int i, int i2) {
        if (a(i2)) {
            return true;
        }
        if (!b()) {
            return false;
        }
        View view = this.f1205c;
        for (ViewParent parent = this.f1205c.getParent(); parent != null; parent = parent.getParent()) {
            if (h0.b(parent, view, this.f1205c, i, i2)) {
                a(i2, parent);
                h0.a(parent, view, this.f1205c, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public boolean a(int i, int i2, int i3, int i4, @Nullable int[] iArr) {
        return b(i, i2, i3, i4, iArr, 0, null);
    }

    public boolean a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5) {
        return b(i, i2, i3, i4, iArr, i5, null);
    }

    public void a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @Nullable int[] iArr2) {
        b(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public boolean a(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return a(i, i2, iArr, iArr2, 0);
    }

    public boolean a(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3) {
        ViewParent d2;
        int i4;
        int i5;
        if (!b() || (d2 = d(i3)) == null) {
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
            this.f1205c.getLocationInWindow(iArr2);
            i5 = iArr2[0];
            i4 = iArr2[1];
        } else {
            i5 = 0;
            i4 = 0;
        }
        if (iArr == null) {
            iArr = e();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        h0.a(d2, this.f1205c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f1205c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i5;
            iArr2[1] = iArr2[1] - i4;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public boolean a(float f, float f2, boolean z) {
        ViewParent d2;
        if (!b() || (d2 = d(0)) == null) {
            return false;
        }
        return h0.a(d2, this.f1205c, f, f2, z);
    }

    public boolean a(float f, float f2) {
        ViewParent d2;
        if (!b() || (d2 = d(0)) == null) {
            return false;
        }
        return h0.a(d2, this.f1205c, f, f2);
    }

    public void a(@NonNull View view) {
        ViewCompat.A0(this.f1205c);
    }

    private void a(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f1203a = viewParent;
        } else if (i == 1) {
            this.f1204b = viewParent;
        }
    }
}
