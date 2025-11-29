package android.support.p019v4.widget;

import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.widget.PopupMenu;

/* renamed from: android.support.v4.widget.PopupMenuCompat */
/* loaded from: classes2.dex */
public final class PopupMenuCompat {
    private PopupMenuCompat() {
    }

    @AbstractC0209ag
    public static View.OnTouchListener getDragToOpenListener(@AbstractC0208af Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            return ((PopupMenu) obj).getDragToOpenListener();
        }
        return null;
    }
}
