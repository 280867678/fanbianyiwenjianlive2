package android.support.p022v7.app;

import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.view.ActionMode;

/* renamed from: android.support.v7.app.AppCompatCallback */
/* loaded from: classes3.dex */
public interface AppCompatCallback {
    void onSupportActionModeFinished(ActionMode actionMode);

    void onSupportActionModeStarted(ActionMode actionMode);

    @AbstractC0209ag
    ActionMode onWindowStartingSupportActionMode(ActionMode.Callback callback);
}
