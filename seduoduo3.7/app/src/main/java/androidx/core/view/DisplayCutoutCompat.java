package androidx.core.view;

import android.os.Build;
import android.view.DisplayCutout;
import androidx.core.util.ObjectsCompat;

/* loaded from: classes.dex */
public final class DisplayCutoutCompat {

    /* renamed from: a */
    public final Object f3550a;

    public DisplayCutoutCompat(Object obj) {
        this.f3550a = obj;
    }

    /* renamed from: a */
    public int m39749a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f3550a).getSafeInsetBottom();
        }
        return 0;
    }

    /* renamed from: b */
    public int m39747b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f3550a).getSafeInsetLeft();
        }
        return 0;
    }

    /* renamed from: c */
    public int m39746c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f3550a).getSafeInsetRight();
        }
        return 0;
    }

    /* renamed from: d */
    public int m39745d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f3550a).getSafeInsetTop();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DisplayCutoutCompat.class != obj.getClass()) {
            return false;
        }
        return ObjectsCompat.m39792a(this.f3550a, ((DisplayCutoutCompat) obj).f3550a);
    }

    public int hashCode() {
        Object obj = this.f3550a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f3550a + "}";
    }

    /* renamed from: a */
    public static DisplayCutoutCompat m39748a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new DisplayCutoutCompat(obj);
    }
}
