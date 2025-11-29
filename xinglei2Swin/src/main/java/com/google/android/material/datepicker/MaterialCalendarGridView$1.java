package com.google.android.material.datepicker;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

class MaterialCalendarGridView$1 extends AccessibilityDelegateCompat {
    final /* synthetic */ MaterialCalendarGridView this$0;

    MaterialCalendarGridView$1(MaterialCalendarGridView materialCalendarGridView) {
        this.this$0 = materialCalendarGridView;
    }

    public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCollectionInfo(null);
    }
}
