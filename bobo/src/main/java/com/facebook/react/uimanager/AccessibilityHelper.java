package com.facebook.react.uimanager;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.RadioButton;

/* access modifiers changed from: package-private */
public class AccessibilityHelper {
    private static final String BUTTON = "button";
    private static final View.AccessibilityDelegate BUTTON_DELEGATE = new View.AccessibilityDelegate() {
        /* class com.facebook.react.uimanager.AccessibilityHelper.AnonymousClass1 */

        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(Button.class.getName());
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(Button.class.getName());
        }
    };
    private static final String RADIOBUTTON_CHECKED = "radiobutton_checked";
    private static final View.AccessibilityDelegate RADIOBUTTON_CHECKED_DELEGATE = new View.AccessibilityDelegate() {
        /* class com.facebook.react.uimanager.AccessibilityHelper.AnonymousClass2 */

        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(RadioButton.class.getName());
            accessibilityEvent.setChecked(true);
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(RadioButton.class.getName());
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    };
    private static final String RADIOBUTTON_UNCHECKED = "radiobutton_unchecked";
    private static final View.AccessibilityDelegate RADIOBUTTON_UNCHECKED_DELEGATE = new View.AccessibilityDelegate() {
        /* class com.facebook.react.uimanager.AccessibilityHelper.AnonymousClass3 */

        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(RadioButton.class.getName());
            accessibilityEvent.setChecked(false);
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(RadioButton.class.getName());
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(false);
        }
    };

    AccessibilityHelper() {
    }

    public static void updateAccessibilityComponentType(View view, String str) {
        if (str == null) {
            view.setAccessibilityDelegate(null);
            return;
        }
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -1377687758) {
            if (hashCode != -1320494052) {
                if (hashCode == -714126251 && str.equals(RADIOBUTTON_CHECKED)) {
                    c = 1;
                }
            } else if (str.equals(RADIOBUTTON_UNCHECKED)) {
                c = 2;
            }
        } else if (str.equals(BUTTON)) {
            c = 0;
        }
        if (c == 0) {
            view.setAccessibilityDelegate(BUTTON_DELEGATE);
        } else if (c == 1) {
            view.setAccessibilityDelegate(RADIOBUTTON_CHECKED_DELEGATE);
        } else if (c != 2) {
            view.setAccessibilityDelegate(null);
        } else {
            view.setAccessibilityDelegate(RADIOBUTTON_UNCHECKED_DELEGATE);
        }
    }

    public static void sendAccessibilityEvent(View view, int i) {
        view.sendAccessibilityEvent(i);
    }
}
