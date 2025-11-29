package androidx.core.widget;

import android.os.Build;
import android.view.View;
import android.widget.ListPopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.widget.f */
/* loaded from: classes.dex */
public final class ListPopupWindowCompat {
    private ListPopupWindowCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static View.OnTouchListener m34470a(Object obj, View view) {
        return m34471a((ListPopupWindow) obj, view);
    }

    @Nullable
    /* renamed from: a */
    public static View.OnTouchListener m34471a(@NonNull ListPopupWindow listPopupWindow, @NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return listPopupWindow.createDragToOpenListener(view);
        }
        return null;
    }
}
