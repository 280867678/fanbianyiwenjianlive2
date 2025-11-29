package android.support.p025v4.view;

import android.os.Build;
import android.view.WindowInsets;

/* renamed from: android.support.v4.view.ad */
/* loaded from: classes.dex */
public class WindowInsetsCompat {

    /* renamed from: a */
    private final Object f2421a;

    private WindowInsetsCompat(Object obj) {
        this.f2421a = obj;
    }

    /* renamed from: a */
    public int m23772a() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f2421a).getSystemWindowInsetLeft();
        }
        return 0;
    }

    /* renamed from: b */
    public int m23768b() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f2421a).getSystemWindowInsetTop();
        }
        return 0;
    }

    /* renamed from: c */
    public int m23767c() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f2421a).getSystemWindowInsetRight();
        }
        return 0;
    }

    /* renamed from: d */
    public int m23766d() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f2421a).getSystemWindowInsetBottom();
        }
        return 0;
    }

    /* renamed from: e */
    public boolean m23765e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f2421a).isConsumed();
        }
        return false;
    }

    /* renamed from: f */
    public WindowInsetsCompat m23764f() {
        if (Build.VERSION.SDK_INT >= 20) {
            return new WindowInsetsCompat(((WindowInsets) this.f2421a).consumeSystemWindowInsets());
        }
        return null;
    }

    /* renamed from: a */
    public WindowInsetsCompat m23771a(int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 20) {
            return new WindowInsetsCompat(((WindowInsets) this.f2421a).replaceSystemWindowInsets(i, i2, i3, i4));
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WindowInsetsCompat adVar = (WindowInsetsCompat) obj;
        Object obj2 = this.f2421a;
        return obj2 == null ? adVar.f2421a == null : obj2.equals(adVar.f2421a);
    }

    public int hashCode() {
        Object obj = this.f2421a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static WindowInsetsCompat m23769a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new WindowInsetsCompat(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m23770a(WindowInsetsCompat adVar) {
        if (adVar == null) {
            return null;
        }
        return adVar.f2421a;
    }
}
