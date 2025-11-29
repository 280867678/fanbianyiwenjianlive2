package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* loaded from: classes.dex */
public class ClickActionDelegate extends AccessibilityDelegateCompat {

    /* renamed from: d */
    public final AccessibilityNodeInfoCompat.AccessibilityActionCompat f23891d;

    public ClickActionDelegate(Context context, int i) {
        this.f23891d = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, context.getString(i));
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* renamed from: a */
    public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.mo19505a(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.m39423a(this.f23891d);
    }
}
