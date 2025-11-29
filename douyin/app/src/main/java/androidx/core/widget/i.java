package androidx.core.widget;

import android.os.Build;
import android.view.View;
import android.widget.PopupMenu;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: PopupMenuCompat.java */
/* loaded from: classes.dex */
public final class i {
    private i() {
    }

    @Nullable
    public static View.OnTouchListener a(@NonNull Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            return ((PopupMenu) obj).getDragToOpenListener();
        }
        return null;
    }
}
