package tencent.p187f8;

import android.view.View;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;

/* renamed from: tencent.f8.n */
/* loaded from: classes.dex */
public class MaterialCalendarGridView extends AccessibilityDelegateCompat {
    public MaterialCalendarGridView(com.google.android.material.datepicker.MaterialCalendarGridView materialCalendarGridView) {
    }

    @Override // tencent.p458o0.AccessibilityDelegateCompat
    /* renamed from: d */
    public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
        this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
        bVar.m5041s(null);
    }
}
