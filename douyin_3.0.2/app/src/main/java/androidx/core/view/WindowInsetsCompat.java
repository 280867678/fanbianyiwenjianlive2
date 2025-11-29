package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.view.WindowInsets;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.view.am */
/* loaded from: classes.dex */
public class WindowInsetsCompat {

    /* renamed from: a */
    private final Object f3992a;

    private WindowInsetsCompat(Object obj) {
        this.f3992a = obj;
    }

    public WindowInsetsCompat(WindowInsetsCompat amVar) {
        WindowInsets windowInsets = null;
        if (Build.VERSION.SDK_INT >= 20) {
            this.f3992a = amVar != null ? new WindowInsets((WindowInsets) amVar.f3992a) : windowInsets;
        } else {
            this.f3992a = null;
        }
    }

    /* renamed from: a */
    public int m34790a() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3992a).getSystemWindowInsetLeft();
        }
        return 0;
    }

    /* renamed from: b */
    public int m34785b() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3992a).getSystemWindowInsetTop();
        }
        return 0;
    }

    /* renamed from: c */
    public int m34784c() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3992a).getSystemWindowInsetRight();
        }
        return 0;
    }

    /* renamed from: d */
    public int m34783d() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3992a).getSystemWindowInsetBottom();
        }
        return 0;
    }

    /* renamed from: e */
    public boolean m34782e() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3992a).hasSystemWindowInsets();
        }
        return false;
    }

    /* renamed from: f */
    public boolean m34781f() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3992a).hasInsets();
        }
        return false;
    }

    /* renamed from: g */
    public boolean m34780g() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f3992a).isConsumed();
        }
        return false;
    }

    /* renamed from: h */
    public boolean m34779h() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3992a).isRound();
        }
        return false;
    }

    /* renamed from: i */
    public WindowInsetsCompat m34778i() {
        if (Build.VERSION.SDK_INT >= 20) {
            return new WindowInsetsCompat(((WindowInsets) this.f3992a).consumeSystemWindowInsets());
        }
        return null;
    }

    /* renamed from: a */
    public WindowInsetsCompat m34789a(int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 20) {
            return new WindowInsetsCompat(((WindowInsets) this.f3992a).replaceSystemWindowInsets(i, i2, i3, i4));
        }
        return null;
    }

    /* renamed from: a */
    public WindowInsetsCompat m34788a(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new WindowInsetsCompat(((WindowInsets) this.f3992a).replaceSystemWindowInsets(rect));
        }
        return null;
    }

    /* renamed from: j */
    public int m34777j() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f3992a).getStableInsetTop();
        }
        return 0;
    }

    /* renamed from: k */
    public int m34776k() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f3992a).getStableInsetLeft();
        }
        return 0;
    }

    /* renamed from: l */
    public int m34775l() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f3992a).getStableInsetRight();
        }
        return 0;
    }

    /* renamed from: m */
    public int m34774m() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f3992a).getStableInsetBottom();
        }
        return 0;
    }

    /* renamed from: n */
    public boolean m34773n() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f3992a).hasStableInsets();
        }
        return false;
    }

    /* renamed from: o */
    public WindowInsetsCompat m34772o() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new WindowInsetsCompat(((WindowInsets) this.f3992a).consumeStableInsets());
        }
        return null;
    }

    @Nullable
    /* renamed from: p */
    public DisplayCutoutCompat m34771p() {
        if (Build.VERSION.SDK_INT >= 28) {
            return DisplayCutoutCompat.m34748a(((WindowInsets) this.f3992a).getDisplayCutout());
        }
        return null;
    }

    /* renamed from: q */
    public WindowInsetsCompat m34770q() {
        return Build.VERSION.SDK_INT >= 28 ? new WindowInsetsCompat(((WindowInsets) this.f3992a).consumeDisplayCutout()) : this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WindowInsetsCompat amVar = (WindowInsetsCompat) obj;
        Object obj2 = this.f3992a;
        return obj2 == null ? amVar.f3992a == null : obj2.equals(amVar.f3992a);
    }

    public int hashCode() {
        Object obj = this.f3992a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static WindowInsetsCompat m34786a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new WindowInsetsCompat(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m34787a(WindowInsetsCompat amVar) {
        if (amVar == null) {
            return null;
        }
        return amVar.f3992a;
    }
}
