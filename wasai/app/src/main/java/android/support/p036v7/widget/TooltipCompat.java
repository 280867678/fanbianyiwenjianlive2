package android.support.p036v7.widget;

import android.os.Build;
import android.view.View;

/* renamed from: android.support.v7.widget.bs */
/* loaded from: classes.dex */
public class TooltipCompat {
    /* renamed from: a */
    public static void m21946a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            TooltipCompatHandler.m21942a(view, charSequence);
        }
    }
}
