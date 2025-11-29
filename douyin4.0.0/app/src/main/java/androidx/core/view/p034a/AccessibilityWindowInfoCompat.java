package androidx.core.view.p034a;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.view.a.h */
/* loaded from: classes.dex */
public class AccessibilityWindowInfoCompat {

    /* renamed from: a */
    public static final int f5345a = 1;

    /* renamed from: b */
    public static final int f5346b = 2;

    /* renamed from: c */
    public static final int f5347c = 3;

    /* renamed from: d */
    public static final int f5348d = 4;

    /* renamed from: e */
    public static final int f5349e = 5;

    /* renamed from: g */
    private static final int f5350g = -1;

    /* renamed from: f */
    private Object f5351f;

    /* renamed from: b */
    private static String m38635b(int i) {
        switch (i) {
            case 1:
                return "TYPE_APPLICATION";
            case 2:
                return "TYPE_INPUT_METHOD";
            case 3:
                return "TYPE_SYSTEM";
            case 4:
                return "TYPE_ACCESSIBILITY_OVERLAY";
            default:
                return "<UNKNOWN>";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AccessibilityWindowInfoCompat m38637a(Object obj) {
        if (obj != null) {
            return new AccessibilityWindowInfoCompat(obj);
        }
        return null;
    }

    private AccessibilityWindowInfoCompat(Object obj) {
        this.f5351f = obj;
    }

    /* renamed from: a */
    public int m38641a() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f5351f).getType();
        }
        return -1;
    }

    /* renamed from: b */
    public int m38636b() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f5351f).getLayer();
        }
        return -1;
    }

    /* renamed from: c */
    public AccessibilityNodeInfoCompat m38634c() {
        if (Build.VERSION.SDK_INT >= 21) {
            return AccessibilityNodeInfoCompat.m38841a((Object) ((AccessibilityWindowInfo) this.f5351f).getRoot());
        }
        return null;
    }

    /* renamed from: d */
    public AccessibilityWindowInfoCompat m38633d() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m38637a(((AccessibilityWindowInfo) this.f5351f).getParent());
        }
        return null;
    }

    /* renamed from: e */
    public int m38632e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f5351f).getId();
        }
        return -1;
    }

    /* renamed from: a */
    public void m38639a(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            ((AccessibilityWindowInfo) this.f5351f).getBoundsInScreen(rect);
        }
    }

    /* renamed from: f */
    public boolean m38631f() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f5351f).isActive();
        }
        return true;
    }

    /* renamed from: g */
    public boolean m38630g() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f5351f).isFocused();
        }
        return true;
    }

    /* renamed from: h */
    public boolean m38629h() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f5351f).isAccessibilityFocused();
        }
        return true;
    }

    /* renamed from: i */
    public int m38628i() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f5351f).getChildCount();
        }
        return 0;
    }

    /* renamed from: a */
    public AccessibilityWindowInfoCompat m38640a(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return m38637a(((AccessibilityWindowInfo) this.f5351f).getChild(i));
        }
        return null;
    }

    /* renamed from: j */
    public CharSequence m38627j() {
        if (Build.VERSION.SDK_INT >= 24) {
            return ((AccessibilityWindowInfo) this.f5351f).getTitle();
        }
        return null;
    }

    /* renamed from: k */
    public AccessibilityNodeInfoCompat m38626k() {
        if (Build.VERSION.SDK_INT >= 24) {
            return AccessibilityNodeInfoCompat.m38841a((Object) ((AccessibilityWindowInfo) this.f5351f).getAnchor());
        }
        return null;
    }

    /* renamed from: l */
    public static AccessibilityWindowInfoCompat m38625l() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m38637a(AccessibilityWindowInfo.obtain());
        }
        return null;
    }

    /* renamed from: a */
    public static AccessibilityWindowInfoCompat m38638a(AccessibilityWindowInfoCompat hVar) {
        if (Build.VERSION.SDK_INT < 21 || hVar == null) {
            return null;
        }
        return m38637a(AccessibilityWindowInfo.obtain((AccessibilityWindowInfo) hVar.f5351f));
    }

    /* renamed from: m */
    public void m38624m() {
        if (Build.VERSION.SDK_INT >= 21) {
            ((AccessibilityWindowInfo) this.f5351f).recycle();
        }
    }

    public int hashCode() {
        Object obj = this.f5351f;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityWindowInfoCompat)) {
            return false;
        }
        AccessibilityWindowInfoCompat hVar = (AccessibilityWindowInfoCompat) obj;
        Object obj2 = this.f5351f;
        if (obj2 == null) {
            if (hVar.f5351f != null) {
                return false;
            }
        } else if (!obj2.equals(hVar.f5351f)) {
            return false;
        }
        return true;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Rect rect = new Rect();
        m38639a(rect);
        sb.append("AccessibilityWindowInfo[");
        sb.append("id=");
        sb.append(m38632e());
        sb.append(", type=");
        sb.append(m38635b(m38641a()));
        sb.append(", layer=");
        sb.append(m38636b());
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(m38630g());
        sb.append(", active=");
        sb.append(m38631f());
        sb.append(", hasParent=");
        boolean z = true;
        sb.append(m38633d() != null);
        sb.append(", hasChildren=");
        if (m38628i() <= 0) {
            z = false;
        }
        sb.append(z);
        sb.append(']');
        return sb.toString();
    }
}
