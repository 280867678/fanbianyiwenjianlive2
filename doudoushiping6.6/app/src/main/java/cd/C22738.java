package cd;

import android.support.p019v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.support.p022v7.widget.ActivityChooserView;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: cd.̗̖̗̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22738 extends View.AccessibilityDelegate {

    /* renamed from: ̗̖̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActivityChooserView f68836;

    public C22738(ActivityChooserView activityChooserView) {
        this.f68836 = activityChooserView;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCanOpenPopup(true);
    }
}
