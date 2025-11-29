package androidx.core.view.p031a;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityWindowInfo;

/* renamed from: androidx.core.view.a.h */
/* loaded from: classes.dex */
public class AccessibilityWindowInfoCompat {

    /* renamed from: a */
    public static final int f3963a = 1;

    /* renamed from: b */
    public static final int f3964b = 2;

    /* renamed from: c */
    public static final int f3965c = 3;

    /* renamed from: d */
    public static final int f3966d = 4;

    /* renamed from: e */
    public static final int f3967e = 5;

    /* renamed from: g */
    private static final int f3968g = -1;

    /* renamed from: f */
    private Object f3969f;

    /* renamed from: b */
    private static String m34879b(int i) {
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
    public static AccessibilityWindowInfoCompat m34881a(Object obj) {
        if (obj != null) {
            return new AccessibilityWindowInfoCompat(obj);
        }
        return null;
    }

    private AccessibilityWindowInfoCompat(Object obj) {
        this.f3969f = obj;
    }

    /* renamed from: a */
    public int m34885a() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3969f).getType();
        }
        return -1;
    }

    /* renamed from: b */
    public int m34880b() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3969f).getLayer();
        }
        return -1;
    }

    /* renamed from: c */
    public AccessibilityNodeInfoCompat m34878c() {
        if (Build.VERSION.SDK_INT >= 21) {
            return AccessibilityNodeInfoCompat.m35083a((Object) ((AccessibilityWindowInfo) this.f3969f).getRoot());
        }
        return null;
    }

    /* renamed from: d */
    public AccessibilityWindowInfoCompat m34877d() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m34881a(((AccessibilityWindowInfo) this.f3969f).getParent());
        }
        return null;
    }

    /* renamed from: e */
    public int m34876e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3969f).getId();
        }
        return -1;
    }

    /* renamed from: a */
    public void m34883a(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            ((AccessibilityWindowInfo) this.f3969f).getBoundsInScreen(rect);
        }
    }

    /* renamed from: f */
    public boolean m34875f() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3969f).isActive();
        }
        return true;
    }

    /* renamed from: g */
    public boolean m34874g() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3969f).isFocused();
        }
        return true;
    }

    /* renamed from: h */
    public boolean m34873h() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3969f).isAccessibilityFocused();
        }
        return true;
    }

    /* renamed from: i */
    public int m34872i() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((AccessibilityWindowInfo) this.f3969f).getChildCount();
        }
        return 0;
    }

    /* renamed from: a */
    public AccessibilityWindowInfoCompat m34884a(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return m34881a(((AccessibilityWindowInfo) this.f3969f).getChild(i));
        }
        return null;
    }

    /* renamed from: j */
    public CharSequence m34871j() {
        if (Build.VERSION.SDK_INT >= 24) {
            return ((AccessibilityWindowInfo) this.f3969f).getTitle();
        }
        return null;
    }

    /* renamed from: k */
    public AccessibilityNodeInfoCompat m34870k() {
        if (Build.VERSION.SDK_INT >= 24) {
            return AccessibilityNodeInfoCompat.m35083a((Object) ((AccessibilityWindowInfo) this.f3969f).getAnchor());
        }
        return null;
    }

    /* renamed from: l */
    public static AccessibilityWindowInfoCompat m34869l() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m34881a(AccessibilityWindowInfo.obtain());
        }
        return null;
    }

    /* renamed from: a */
    public static AccessibilityWindowInfoCompat m34882a(AccessibilityWindowInfoCompat hVar) {
        if (Build.VERSION.SDK_INT < 21 || hVar == null) {
            return null;
        }
        return m34881a(AccessibilityWindowInfo.obtain((AccessibilityWindowInfo) hVar.f3969f));
    }

    /* renamed from: m */
    public void m34868m() {
        if (Build.VERSION.SDK_INT >= 21) {
            ((AccessibilityWindowInfo) this.f3969f).recycle();
        }
    }

    public int hashCode() {
        Object obj = this.f3969f;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccessibilityWindowInfoCompat hVar = (AccessibilityWindowInfoCompat) obj;
        Object obj2 = this.f3969f;
        if (obj2 == null) {
            if (hVar.f3969f != null) {
                return false;
            }
        } else if (!obj2.equals(hVar.f3969f)) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Rect rect = new Rect();
        m34883a(rect);
        sb.append("AccessibilityWindowInfo[");
        sb.append("id=");
        sb.append(m34876e());
        sb.append(", type=");
        sb.append(m34879b(m34885a()));
        sb.append(", layer=");
        sb.append(m34880b());
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(m34874g());
        sb.append(", active=");
        sb.append(m34875f());
        sb.append(", hasParent=");
        boolean z = true;
        sb.append(m34877d() != null);
        sb.append(", hasChildren=");
        if (m34872i() <= 0) {
            z = false;
        }
        sb.append(z);
        sb.append(']');
        return sb.toString();
    }
}
