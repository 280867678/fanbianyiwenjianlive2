package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class AccessibilityWindowInfoCompat {

    /* renamed from: a */
    public Object f3755a;

    public AccessibilityWindowInfoCompat(Object obj) {
        this.f3755a = obj;
    }

    /* renamed from: a */
    public static AccessibilityWindowInfoCompat m39330a(Object obj) {
        if (obj != null) {
            return new AccessibilityWindowInfoCompat(obj);
        }
        return null;
    }

    /* renamed from: a */
    public static String m39332a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "<UNKNOWN>" : "TYPE_ACCESSIBILITY_OVERLAY" : "TYPE_SYSTEM" : "TYPE_INPUT_METHOD" : "TYPE_APPLICATION";
    }

    /* renamed from: b */
    public int m39329b() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3755a).getId();
        }
        return -1;
    }

    /* renamed from: c */
    public int m39328c() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3755a).getLayer();
        }
        return -1;
    }

    /* renamed from: d */
    public AccessibilityWindowInfoCompat m39327d() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m39330a(((AccessibilityWindowInfo) this.f3755a).getParent());
        }
        return null;
    }

    /* renamed from: e */
    public int m39326e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3755a).getType();
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityWindowInfoCompat)) {
            return false;
        }
        AccessibilityWindowInfoCompat accessibilityWindowInfoCompat = (AccessibilityWindowInfoCompat) obj;
        Object obj2 = this.f3755a;
        if (obj2 == null) {
            if (accessibilityWindowInfoCompat.f3755a != null) {
                return false;
            }
        } else if (!obj2.equals(accessibilityWindowInfoCompat.f3755a)) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public boolean m39325f() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3755a).isActive();
        }
        return true;
    }

    /* renamed from: g */
    public boolean m39324g() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3755a).isFocused();
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.f3755a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Rect rect = new Rect();
        m39331a(rect);
        sb.append("AccessibilityWindowInfo[");
        sb.append("id=");
        sb.append(m39329b());
        sb.append(", type=");
        sb.append(m39332a(m39326e()));
        sb.append(", layer=");
        sb.append(m39328c());
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(m39324g());
        sb.append(", active=");
        sb.append(m39325f());
        sb.append(", hasParent=");
        boolean z = true;
        sb.append(m39327d() != null);
        sb.append(", hasChildren=");
        if (m39333a() <= 0) {
            z = false;
        }
        sb.append(z);
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: a */
    public void m39331a(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            ((AccessibilityWindowInfo) this.f3755a).getBoundsInScreen(rect);
        }
    }

    /* renamed from: a */
    public int m39333a() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3755a).getChildCount();
        }
        return 0;
    }
}
