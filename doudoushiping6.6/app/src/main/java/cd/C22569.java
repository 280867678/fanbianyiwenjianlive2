package cd;

import android.os.Build;
import android.view.View;

/* renamed from: cd.̖̙̖̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22569 {
    public static void setTooltipText(@AbstractC22905 View view, @AbstractC22926 CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            View$OnAttachStateChangeListenerC22576.setTooltipText(view, charSequence);
        }
    }

    private C22569() {
    }
}
