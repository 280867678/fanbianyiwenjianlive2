package tencent.p489p0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: tencent.p0.a */
/* loaded from: classes.dex */
public final class AccessibilityClickableSpanCompat extends ClickableSpan {

    /* renamed from: a */
    public final int f16851a;

    /* renamed from: b */
    public final AccessibilityNodeInfoCompat f16852b;

    /* renamed from: c */
    public final int f16853c;

    public AccessibilityClickableSpanCompat(int i, AccessibilityNodeInfoCompat bVar, int i2) {
        this.f16851a = i;
        this.f16852b = bVar;
        this.f16853c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f16851a);
        AccessibilityNodeInfoCompat bVar = this.f16852b;
        bVar.f16854a.performAction(this.f16853c, bundle);
    }
}
