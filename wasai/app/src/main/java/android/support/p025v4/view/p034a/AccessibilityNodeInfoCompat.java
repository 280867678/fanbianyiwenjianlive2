package android.support.p025v4.view.p034a;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: android.support.v4.view.a.c */
/* loaded from: classes.dex */
public class AccessibilityNodeInfoCompat {

    /* renamed from: a */
    public int f2414a = -1;

    /* renamed from: b */
    private final AccessibilityNodeInfo f2415b;

    /* renamed from: b */
    private static String m23806b(int i) {
        switch (i) {
            case 1:
                return "ACTION_FOCUS";
            case 2:
                return "ACTION_CLEAR_FOCUS";
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            default:
                return "ACTION_UNKNOWN";
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: android.support.v4.view.a.c$a */
    /* loaded from: classes.dex */
    public static class C0478a {

        /* renamed from: a */
        final Object f2416a;

        /* renamed from: a */
        public static C0478a m23785a(int i, int i2, boolean z, int i3) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new C0478a(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0478a(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new C0478a(null);
        }

        C0478a(Object obj) {
            this.f2416a = obj;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: android.support.v4.view.a.c$b */
    /* loaded from: classes.dex */
    public static class C0479b {

        /* renamed from: a */
        final Object f2417a;

        /* renamed from: a */
        public static C0479b m23784a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new C0479b(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0479b(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new C0479b(null);
        }

        C0479b(Object obj) {
            this.f2417a = obj;
        }
    }

    private AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f2415b = accessibilityNodeInfo;
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m23811a(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
    }

    /* renamed from: a */
    public AccessibilityNodeInfo m23815a() {
        return this.f2415b;
    }

    /* renamed from: b */
    public int m23807b() {
        return this.f2415b.getActions();
    }

    /* renamed from: a */
    public void m23814a(int i) {
        this.f2415b.addAction(i);
    }

    /* renamed from: a */
    public void m23812a(View view) {
        this.f2415b.setParent(view);
    }

    /* renamed from: a */
    public void m23813a(Rect rect) {
        this.f2415b.getBoundsInParent(rect);
    }

    /* renamed from: b */
    public void m23805b(Rect rect) {
        this.f2415b.getBoundsInScreen(rect);
    }

    /* renamed from: c */
    public boolean m23802c() {
        return this.f2415b.isCheckable();
    }

    /* renamed from: a */
    public void m23808a(boolean z) {
        this.f2415b.setCheckable(z);
    }

    /* renamed from: d */
    public boolean m23800d() {
        return this.f2415b.isChecked();
    }

    /* renamed from: b */
    public void m23803b(boolean z) {
        this.f2415b.setChecked(z);
    }

    /* renamed from: e */
    public boolean m23798e() {
        return this.f2415b.isFocusable();
    }

    /* renamed from: f */
    public boolean m23797f() {
        return this.f2415b.isFocused();
    }

    /* renamed from: g */
    public boolean m23796g() {
        return this.f2415b.isSelected();
    }

    /* renamed from: h */
    public boolean m23795h() {
        return this.f2415b.isClickable();
    }

    /* renamed from: i */
    public boolean m23794i() {
        return this.f2415b.isLongClickable();
    }

    /* renamed from: j */
    public boolean m23793j() {
        return this.f2415b.isEnabled();
    }

    /* renamed from: k */
    public boolean m23792k() {
        return this.f2415b.isPassword();
    }

    /* renamed from: l */
    public boolean m23791l() {
        return this.f2415b.isScrollable();
    }

    /* renamed from: c */
    public void m23801c(boolean z) {
        this.f2415b.setScrollable(z);
    }

    /* renamed from: m */
    public CharSequence m23790m() {
        return this.f2415b.getPackageName();
    }

    /* renamed from: n */
    public CharSequence m23789n() {
        return this.f2415b.getClassName();
    }

    /* renamed from: a */
    public void m23810a(CharSequence charSequence) {
        this.f2415b.setClassName(charSequence);
    }

    /* renamed from: o */
    public CharSequence m23788o() {
        return this.f2415b.getText();
    }

    /* renamed from: p */
    public CharSequence m23787p() {
        return this.f2415b.getContentDescription();
    }

    /* renamed from: q */
    public String m23786q() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f2415b.getViewIdResourceName();
        }
        return null;
    }

    /* renamed from: a */
    public void m23809a(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f2415b.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C0478a) obj).f2416a);
        }
    }

    /* renamed from: b */
    public void m23804b(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f2415b.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C0479b) obj).f2417a);
        }
    }

    /* renamed from: d */
    public void m23799d(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f2415b.setDismissable(z);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f2415b;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccessibilityNodeInfoCompat cVar = (AccessibilityNodeInfoCompat) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f2415b;
        if (accessibilityNodeInfo == null) {
            if (cVar.f2415b != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(cVar.f2415b)) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m23813a(rect);
        sb.append("; boundsInParent: " + rect);
        m23805b(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m23790m());
        sb.append("; className: ");
        sb.append(m23789n());
        sb.append("; text: ");
        sb.append(m23788o());
        sb.append("; contentDescription: ");
        sb.append(m23787p());
        sb.append("; viewId: ");
        sb.append(m23786q());
        sb.append("; checkable: ");
        sb.append(m23802c());
        sb.append("; checked: ");
        sb.append(m23800d());
        sb.append("; focusable: ");
        sb.append(m23798e());
        sb.append("; focused: ");
        sb.append(m23797f());
        sb.append("; selected: ");
        sb.append(m23796g());
        sb.append("; clickable: ");
        sb.append(m23795h());
        sb.append("; longClickable: ");
        sb.append(m23794i());
        sb.append("; enabled: ");
        sb.append(m23793j());
        sb.append("; password: ");
        sb.append(m23792k());
        sb.append("; scrollable: " + m23791l());
        sb.append("; [");
        int b = m23807b();
        while (b != 0) {
            int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(b);
            b &= ~numberOfTrailingZeros;
            sb.append(m23806b(numberOfTrailingZeros));
            if (b != 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
