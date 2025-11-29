package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import com.alipay.sdk.util.C1493g;
import java.util.List;

/* renamed from: androidx.core.view.c */
/* loaded from: classes.dex */
public final class DisplayCutoutCompat {

    /* renamed from: a */
    private final Object f4000a;

    public DisplayCutoutCompat(Rect rect, List<Rect> list) {
        this(Build.VERSION.SDK_INT >= 28 ? new DisplayCutout(rect, list) : null);
    }

    private DisplayCutoutCompat(Object obj) {
        this.f4000a = obj;
    }

    /* renamed from: a */
    public int m34749a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f4000a).getSafeInsetTop();
        }
        return 0;
    }

    /* renamed from: b */
    public int m34747b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f4000a).getSafeInsetBottom();
        }
        return 0;
    }

    /* renamed from: c */
    public int m34746c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f4000a).getSafeInsetLeft();
        }
        return 0;
    }

    /* renamed from: d */
    public int m34745d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f4000a).getSafeInsetRight();
        }
        return 0;
    }

    /* renamed from: e */
    public List<Rect> m34744e() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ((DisplayCutout) this.f4000a).getBoundingRects();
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
        DisplayCutoutCompat cVar = (DisplayCutoutCompat) obj;
        Object obj2 = this.f4000a;
        if (obj2 == null) {
            return cVar.f4000a == null;
        }
        return obj2.equals(cVar.f4000a);
    }

    public int hashCode() {
        Object obj = this.f4000a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f4000a + C1493g.f10008d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static DisplayCutoutCompat m34748a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new DisplayCutoutCompat(obj);
    }
}
