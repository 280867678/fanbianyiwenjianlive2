package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;

/* renamed from: androidx.appcompat.widget.i0 */
/* loaded from: classes.dex */
public class C0237i0 {
    /* renamed from: a */
    public static void m1265a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            View$OnLongClickListenerC0239j0.m1272f(view, charSequence);
        }
    }
}
