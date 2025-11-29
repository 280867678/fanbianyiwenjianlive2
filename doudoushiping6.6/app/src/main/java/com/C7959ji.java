package com;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: ۢۖۢۖۢۢۖۢۖۢۖۢۢۢۖۖۢۖۢۢۢۢۖۖۖۢۢۖۢۢ */
/* renamed from: com.ji */
/* loaded from: classes6.dex */
public class C7959ji {

    /* renamed from: a */
    public final AccessibilityNodeInfo f26016a;

    public C7959ji(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f26016a = accessibilityNodeInfo;
    }

    /* renamed from: a */
    public int m43704a() {
        return this.f26016a.getActions();
    }

    /* renamed from: a */
    public boolean m43703a(C7958jh jhVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f26016a.removeAction((AccessibilityNodeInfo.AccessibilityAction) jhVar.f26015a);
        }
        return false;
    }

    /* renamed from: b */
    public CharSequence m43702b() {
        return this.f26016a.getClassName();
    }

    /* renamed from: c */
    public CharSequence m43701c() {
        return this.f26016a.getContentDescription();
    }

    /* renamed from: d */
    public CharSequence m43700d() {
        return this.f26016a.getPackageName();
    }

    /* renamed from: e */
    public boolean m43699e() {
        return this.f26016a.isClickable();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7959ji.class != obj.getClass()) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = this.f26016a;
        AccessibilityNodeInfo accessibilityNodeInfo2 = ((C7959ji) obj).f26016a;
        if (accessibilityNodeInfo == null) {
            if (accessibilityNodeInfo2 != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(accessibilityNodeInfo2)) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public boolean m43698f() {
        return this.f26016a.isEnabled();
    }

    /* renamed from: g */
    public boolean m43697g() {
        return this.f26016a.isFocusable();
    }

    /* renamed from: h */
    public boolean m43696h() {
        return this.f26016a.isFocused();
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f26016a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* renamed from: i */
    public boolean m43695i() {
        return this.f26016a.isLongClickable();
    }

    /* renamed from: j */
    public boolean m43694j() {
        return this.f26016a.isSelected();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        this.f26016a.getBoundsInParent(rect);
        sb.append("; boundsInParent: " + rect);
        this.f26016a.getBoundsInScreen(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m43700d());
        sb.append("; className: ");
        sb.append(m43702b());
        sb.append("; text: ");
        sb.append(this.f26016a.getText());
        sb.append("; contentDescription: ");
        sb.append(m43701c());
        sb.append("; viewId: ");
        sb.append(this.f26016a.getViewIdResourceName());
        sb.append("; checkable: ");
        sb.append(this.f26016a.isCheckable());
        sb.append("; checked: ");
        sb.append(this.f26016a.isChecked());
        sb.append("; focusable: ");
        sb.append(m43697g());
        sb.append("; focused: ");
        sb.append(m43696h());
        sb.append("; selected: ");
        sb.append(m43694j());
        sb.append("; clickable: ");
        sb.append(m43699e());
        sb.append("; longClickable: ");
        sb.append(m43695i());
        sb.append("; enabled: ");
        sb.append(m43698f());
        sb.append("; password: ");
        sb.append(this.f26016a.isPassword());
        sb.append("; scrollable: " + this.f26016a.isScrollable());
        sb.append("; [");
        int a = m43704a();
        while (a != 0) {
            int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(a);
            a &= numberOfTrailingZeros ^ (-1);
            if (numberOfTrailingZeros == 1) {
                str = "ACTION_FOCUS";
            } else if (numberOfTrailingZeros != 2) {
                switch (numberOfTrailingZeros) {
                    case 4:
                        str = "ACTION_SELECT";
                        break;
                    case 8:
                        str = "ACTION_CLEAR_SELECTION";
                        break;
                    case 16:
                        str = "ACTION_CLICK";
                        break;
                    case 32:
                        str = "ACTION_LONG_CLICK";
                        break;
                    case 64:
                        str = "ACTION_ACCESSIBILITY_FOCUS";
                        break;
                    case 128:
                        str = "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
                        break;
                    case 256:
                        str = "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
                        break;
                    case 512:
                        str = "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
                        break;
                    case 1024:
                        str = "ACTION_NEXT_HTML_ELEMENT";
                        break;
                    case 2048:
                        str = "ACTION_PREVIOUS_HTML_ELEMENT";
                        break;
                    case 4096:
                        str = "ACTION_SCROLL_FORWARD";
                        break;
                    case 8192:
                        str = "ACTION_SCROLL_BACKWARD";
                        break;
                    case 16384:
                        str = "ACTION_COPY";
                        break;
                    case 32768:
                        str = "ACTION_PASTE";
                        break;
                    case 65536:
                        str = "ACTION_CUT";
                        break;
                    case 131072:
                        str = "ACTION_SET_SELECTION";
                        break;
                    default:
                        str = "ACTION_UNKNOWN";
                        break;
                }
            } else {
                str = "ACTION_CLEAR_FOCUS";
            }
            sb.append(str);
            if (a != 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
