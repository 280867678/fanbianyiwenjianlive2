package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.annotation.RequiresApi;
import com.alipay.sdk.util.C1705g;
import java.util.List;

/* renamed from: androidx.core.view.d */
/* loaded from: classes.dex */
public final class DisplayCutoutCompat {

    /* renamed from: a */
    private final Object f5455a;

    public DisplayCutoutCompat(Rect rect, List<Rect> list) {
        this(Build.VERSION.SDK_INT >= 28 ? new DisplayCutout(rect, list) : null);
    }

    private DisplayCutoutCompat(Object obj) {
        this.f5455a = obj;
    }

    /* renamed from: a */
    public int m38434a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f5455a).getSafeInsetTop();
        }
        return 0;
    }

    /* renamed from: b */
    public int m38432b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f5455a).getSafeInsetBottom();
        }
        return 0;
    }

    /* renamed from: c */
    public int m38431c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f5455a).getSafeInsetLeft();
        }
        return 0;
    }

    /* renamed from: d */
    public int m38430d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f5455a).getSafeInsetRight();
        }
        return 0;
    }

    /* renamed from: e */
    public List<Rect> m38429e() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f5455a).getBoundingRects();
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
        DisplayCutoutCompat dVar = (DisplayCutoutCompat) obj;
        Object obj2 = this.f5455a;
        if (obj2 == null) {
            return dVar.f5455a == null;
        }
        return obj2.equals(dVar.f5455a);
    }

    public int hashCode() {
        Object obj = this.f5455a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f5455a + C1705g.f11538d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static DisplayCutoutCompat m38433a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new DisplayCutoutCompat(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(api = 28)
    /* renamed from: f */
    public DisplayCutout m38428f() {
        return (DisplayCutout) this.f5455a;
    }
}
