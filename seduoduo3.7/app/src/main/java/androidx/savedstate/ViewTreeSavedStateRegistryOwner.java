package androidx.savedstate;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class ViewTreeSavedStateRegistryOwner {
    /* renamed from: a */
    public static void m36793a(@NonNull View view, @Nullable SavedStateRegistryOwner savedStateRegistryOwner) {
        view.setTag(C0604R.C0605id.view_tree_saved_state_registry_owner, savedStateRegistryOwner);
    }
}
