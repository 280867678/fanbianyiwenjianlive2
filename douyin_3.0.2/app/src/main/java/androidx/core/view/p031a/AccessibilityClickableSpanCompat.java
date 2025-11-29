package androidx.core.view.p031a;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.core.view.a.a */
/* loaded from: classes.dex */
public final class AccessibilityClickableSpanCompat extends ClickableSpan {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a */
    public static final String f3819a = "ACCESSIBILITY_CLICKABLE_SPAN_ID";

    /* renamed from: b */
    private final int f3820b;

    /* renamed from: c */
    private final AccessibilityNodeInfoCompat f3821c;

    /* renamed from: d */
    private final int f3822d;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public AccessibilityClickableSpanCompat(int i, AccessibilityNodeInfoCompat dVar, int i2) {
        this.f3820b = i;
        this.f3821c = dVar;
        this.f3822d = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt(f3819a, this.f3820b);
        this.f3821c.m35096a(this.f3822d, bundle);
    }
}
