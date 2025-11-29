package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class AccessibilityClickableSpanCompat extends ClickableSpan {

    /* renamed from: a */
    public final int f3696a;

    /* renamed from: b */
    public final AccessibilityNodeInfoCompat f3697b;

    /* renamed from: c */
    public final int f3698c;

    public AccessibilityClickableSpanCompat(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i2) {
        this.f3696a = i;
        this.f3697b = accessibilityNodeInfoCompat;
        this.f3698c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f3696a);
        this.f3697b.m39431a(this.f3698c, bundle);
    }
}
