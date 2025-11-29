package androidx.core.app;

import android.app.Dialog;
import android.os.Build.VERSION;
import android.view.View;
import androidx.annotation.NonNull;

public class DialogCompat {
    private DialogCompat() {
    }

    @NonNull
    public static View requireViewById(@NonNull Dialog dialog, int i) {
        if (VERSION.SDK_INT >= 28) {
            return dialog.requireViewById(i);
        }
        dialog = dialog.findViewById(i);
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Dialog");
    }
}
