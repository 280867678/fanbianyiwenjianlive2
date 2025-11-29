package androidx.appcompat.app;

import androidx.annotation.Nullable;
import androidx.appcompat.view.ActionMode;

/* renamed from: androidx.appcompat.app.d */
/* loaded from: classes.dex */
public interface AppCompatCallback {
    void onSupportActionModeFinished(ActionMode bVar);

    void onSupportActionModeStarted(ActionMode bVar);

    @Nullable
    ActionMode onWindowStartingSupportActionMode(ActionMode.AbstractC0141a aVar);
}
