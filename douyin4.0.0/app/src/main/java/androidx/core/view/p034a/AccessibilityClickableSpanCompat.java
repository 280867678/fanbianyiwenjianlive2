package androidx.core.view.p034a;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.core.view.a.a */
/* loaded from: classes.dex */
public final class AccessibilityClickableSpanCompat extends ClickableSpan {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a */
    public static final String f5198a = "ACCESSIBILITY_CLICKABLE_SPAN_ID";

    /* renamed from: b */
    private final int f5199b;

    /* renamed from: c */
    private final AccessibilityNodeInfoCompat f5200c;

    /* renamed from: d */
    private final int f5201d;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public AccessibilityClickableSpanCompat(int i, AccessibilityNodeInfoCompat dVar, int i2) {
        this.f5199b = i;
        this.f5200c = dVar;
        this.f5201d = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        Bundle bundle = new Bundle();
        bundle.putInt(f5198a, this.f5199b);
        this.f5200c.m38855a(this.f5201d, bundle);
    }
}
