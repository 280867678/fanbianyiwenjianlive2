package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;

/* renamed from: androidx.appcompat.widget.i0 */
/* loaded from: classes.dex */
public class C0248i0 {
    /* renamed from: a */
    public static void m26709a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            View$OnLongClickListenerC0250j0.m26701f(view, charSequence);
        }
    }
}
