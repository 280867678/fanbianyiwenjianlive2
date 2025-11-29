package android.support.p022v7.widget;

import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;

/* renamed from: android.support.v7.widget.TooltipCompat */
/* loaded from: classes3.dex */
public class TooltipCompat {
    public static void setTooltipText(@AbstractC0208af View view, @AbstractC0209ag CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            TooltipCompatHandler.setTooltipText(view, charSequence);
        }
    }

    private TooltipCompat() {
    }
}
