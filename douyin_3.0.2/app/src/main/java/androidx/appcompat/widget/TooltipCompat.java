package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.appcompat.widget.ah */
/* loaded from: classes.dex */
public class TooltipCompat {
    /* renamed from: a */
    public static void m37758a(@NonNull View view, @Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            TooltipCompatHandler.m37755a(view, charSequence);
        }
    }

    private TooltipCompat() {
    }
}
