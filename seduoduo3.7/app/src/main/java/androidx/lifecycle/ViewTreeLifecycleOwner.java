package androidx.lifecycle;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.runtime.C0464R;

/* loaded from: classes.dex */
public class ViewTreeLifecycleOwner {
    /* renamed from: a */
    public static void m38172a(@NonNull View view, @Nullable LifecycleOwner lifecycleOwner) {
        view.setTag(C0464R.C0465id.view_tree_lifecycle_owner, lifecycleOwner);
    }
}
